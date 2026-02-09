package com.michaelrmossman.nzraildatasets.model

import kotlinx.serialization.Serializable

@Serializable
data class CollectionProperties(

    val count: Int? = null,
    val exceededTransferLimit: Boolean? = null
)