package com.emirmoot.app

import android.app.Application
import android.content.Context
import com.emirmoot.app.data.AppContainer
import org.osmdroid.config.Configuration
import org.osmdroid.mapsforge.MapsForgeTileSource
import java.io.File

class EmirmootApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)

        // Global osmdroid configuration. Tile cache stays in app-private storage,
        // so no external-storage permission is needed (works on API 26+).
        Configuration.getInstance().apply {
            load(this@EmirmootApp, getSharedPreferences("osmdroid", Context.MODE_PRIVATE))
            userAgentValue = packageName
            osmdroidBasePath = File(cacheDir, "osmdroid")
            osmdroidTileCache = File(cacheDir, "osmdroid/tiles")
        }
        // Mapsforge renderer for the offline maps.
        MapsForgeTileSource.createInstance(this)
    }
}
