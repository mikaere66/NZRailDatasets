package com.michaelrmossman.nzraildatasets.navigation

import androidx.navigation3.runtime.NavKey
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.state.DataSetListState
import kotlinx.serialization.Serializable

sealed interface CurrentScreen: NavKey {

    @Serializable
    data object AppSettings: CurrentScreen

    @Serializable
    data class DatasetDetails(
        val dataset: DataSetEntity,
        val datasetListState: DataSetListState,
        val initialPage: Int
    ) : CurrentScreen

    @Serializable
    data object DatasetList: CurrentScreen

    @Serializable
    data class DatasetMap(
        val dataset: DataSetEntity,
        val feature: Feature
    ) : CurrentScreen

    @Serializable
    data class DatasetMultiMap(
        val dataset: DataSetEntity
    ) : CurrentScreen

    @Serializable
    data class FeatureDetails(
        val dataset: DataSetEntity,
        val datasetListState: DataSetListState,
        val initialPage: Int
    ) : CurrentScreen

    @Serializable
    data class FeatureList(
        val dataset: DataSetEntity,
        val datasetListState: DataSetListState,
        // val initialPage: Int
    ) : CurrentScreen
}