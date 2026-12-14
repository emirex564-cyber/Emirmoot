package com.emirmoot.app.ui.map

import android.graphics.Color
import com.emirmoot.app.data.model.TourType

/**
 * Line colors on the map, chosen for contrast against the tiles: neon colors on the dark
 * map, saturated magenta / deep blue (colors OSM itself doesn't use) on the light one.
 */
object RouteColors {
    private val NEON_GREEN = Color.parseColor("#39FF14")
    private val NEON_CYAN = Color.parseColor("#00E5FF")
    private val NEON_RED = Color.parseColor("#FF1744")
    private val MAGENTA = Color.parseColor("#D500F9")
    private val DEEP_BLUE = Color.parseColor("#0D47A1")
    private val RED = Color.parseColor("#D50000")

    /** Planned route, also while navigating along it. */
    fun planned(dark: Boolean): Int = if (dark) NEON_GREEN else MAGENTA

    /** Recorded tour: hikes like planned routes, bike tours in a second color. */
    fun tour(type: TourType, dark: Boolean): Int = when {
        type == TourType.BIKE -> if (dark) NEON_CYAN else DEEP_BLUE
        else -> planned(dark)
    }

    /** Live track of the running recording and the dashed line back to the route. */
    fun liveTrack(dark: Boolean): Int = if (dark) NEON_RED else RED
}
