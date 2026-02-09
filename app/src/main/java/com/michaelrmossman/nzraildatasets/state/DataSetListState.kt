package com.michaelrmossman.nzraildatasets.state

import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.data.LineCodeEntity
import com.michaelrmossman.nzraildatasets.model.Feature
import kotlinx.serialization.Serializable

@Serializable
data class DataSetListState(

    val canDLMore: Boolean = false,

    val dataset  : DataSetEntity? = null,
    val datasets : List<DataSetEntity> = emptyList(),

    val features : List<Feature> = emptyList(),
    val ftsDloaded: Int = 0,
    val ftsMultMap: List<Feature> = emptyList(), /* Temp */

    val filter   : String? = null,
    val filterBy : List<String?> = emptyList(),

    val lineCodes: List<LineCodeEntity> = emptyList(),
    val lineSort : Int = 0,

    val message  : String? = null,

    val uiState  : DataSetUiState = DataSetUiState.Loading
)