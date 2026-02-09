package com.michaelrmossman.nzraildatasets.network

import com.michaelrmossman.nzraildatasets.model.FeatureCollection

data class UrlResponse(

    val collection: FeatureCollection? = null,

    val responseMessage: String? = null,

    val responseCode: Int = 0
)