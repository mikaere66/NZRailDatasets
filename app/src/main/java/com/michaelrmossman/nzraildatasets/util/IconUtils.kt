package com.michaelrmossman.nzraildatasets.util

import com.michaelrmossman.nzraildatasets.R

/**
 * Icon utility functions used throughout the app
 */
object IconUtils {

    fun getDataSetIconId(datasetId: Int): Int {
        return when (datasetId) {
            /* Location */    9 -> R.drawable.outline_place_24
            /* RailNetwork */ 8 -> R.drawable.outline_polyline_24
            /* Tunnel */      7 -> R.drawable.icons_lib_tunnel_24
            /* TrackCentre */ 6 -> R.drawable.icons_lib_line_24
            /* LandHolding */ 5 -> R.drawable.outline_landscape_24
            /* KmPost */      4 -> R.drawable.outline_signpost_24
            /* Electric */    3 -> R.drawable.outline_tram_24
            /* Bridge */      2 -> R.drawable.icons_lib_bridge_24
            /* Culvert */     1 -> R.drawable.icons_lib_pipe_24
            /* (0) Home screen (or backstop, to prevent index out-of-bounds) */
            else -> R.drawable.outline_directions_railway_2_24
        }
    }
}