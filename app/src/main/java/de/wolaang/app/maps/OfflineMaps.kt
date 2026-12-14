package com.emirmoot.app.maps

import android.content.Context
import com.emirmoot.app.data.FileDownloader
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

/** OpenStreetMap tabanlı indirilebilir ülke haritası. */
data class MapRegion(val id: String, val label: String) {
    val url get() = "$BASE_URL$id.map"

    private companion object {
        const val BASE_URL = "https://download.mapsforge.org/maps/v5/europe/"
    }
}

/** Telefona indirilmiş çevrimdışı harita. */
data class InstalledMap(val region: MapRegion, val file: File, val sizeBytes: Long, val lastModified: Long)

/**
 * Mapsforge v5 ülke haritaları. Haritalar cihazda çizilir ve internet bağlantısı olmadan
 * kullanılabilir. Dosyalar uygulamanın özel depolama alanında tutulur.
 */
class OfflineMaps(
    context: Context,
    private val downloader: FileDownloader,
    private val onFirstMapInstalled: () -> Unit,
) {
    private val dir = File(context.applicationContext.filesDir, "maps")
    private val _installed = MutableStateFlow(scan())
    val installed: StateFlow<List<InstalledMap>> = _installed.asStateFlow()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _downloads = MutableStateFlow<Map<String, Float>>(emptyMap())
    val downloads: StateFlow<Map<String, Float>> = _downloads.asStateFlow()
    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun startDownload(region: MapRegion) {
        if (region.id in _downloads.value) return
        _downloads.update { it + (region.id to 0f) }
        _message.value = null
        scope.launch {
            val wasEmpty = _installed.value.isEmpty()
            try {
                var lastPercent = -1
                downloader.download(region.url, fileOf(region)) { p ->
                    val percent = (p * 100).toInt()
                    if (percent != lastPercent) {
                        lastPercent = percent
                        _downloads.update { it + (region.id to p) }
                    }
                }
                _message.value = "${region.label} indirildi."
                if (wasEmpty) onFirstMapInstalled()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _message.value = "${region.label} indirilemedi: ${e.message ?: e}"
            } finally {
                _downloads.update { it - region.id }
                refresh()
            }
        }
    }

    fun delete(region: MapRegion) {
        fileOf(region).delete()
        refresh()
    }

    suspend fun remoteLastModified(region: MapRegion): Long? = downloader.remoteLastModified(region.url)

    private fun fileOf(region: MapRegion) = File(dir, "${region.id}.map")
    private fun refresh() { _installed.value = scan() }

    private fun scan(): List<InstalledMap> = REGIONS.mapNotNull { region ->
        fileOf(region).takeIf { it.isFile }?.let { InstalledMap(region, it, it.length(), it.lastModified()) }
    }

    companion object {
        val REGIONS = listOf(
            MapRegion("turkey", "Türkiye"),
            MapRegion("greece", "Yunanistan"),
            MapRegion("bulgaria", "Bulgaristan"),
            MapRegion("cyprus", "Kıbrıs"),
            MapRegion("georgia", "Gürcistan"),
            MapRegion("albania", "Arnavutluk"),
            MapRegion("macedonia", "Kuzey Makedonya"),
            MapRegion("germany", "Almanya"),
        )
    }
}
