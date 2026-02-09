package com.michaelrmossman.nzraildatasets.data

import com.michaelrmossman.nzraildatasets.NZRDataSetsApplication.Companion.instance
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.database.DataSetDao
import com.michaelrmossman.nzraildatasets.database.LineCodeDao
import com.michaelrmossman.nzraildatasets.database.SETTING_SORT_L_CODES_BY
import com.michaelrmossman.nzraildatasets.database.SettingDao
import com.michaelrmossman.nzraildatasets.enum.DataSet
import com.michaelrmossman.nzraildatasets.enum.DataSetFilter
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.state.DataSetListState
import com.michaelrmossman.nzraildatasets.state.DataSetUiState
import com.michaelrmossman.nzraildatasets.util.distinctElement
import com.michaelrmossman.nzraildatasets.util.sortBy
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class DataSetRepository(
    private val datasetDao : DataSetDao,
    private val lineCodeDao: LineCodeDao,
    private val settingDao : SettingDao
) {
    private val _datasetListState by lazy {
        MutableStateFlow(DataSetListState())
    }
    val datasetListState: StateFlow<DataSetListState>
        get() = _datasetListState

    private suspend fun getAllDataSets(): List<DataSetEntity> =
        datasetDao.getAllDataSets()

    private suspend fun getAllLineCodes(): List<LineCodeEntity> =
        lineCodeDao.getAllLineCodes()

    private suspend fun getLineCodesSortedBy(): Int =
        settingDao.getSettingById(
            settingId = SETTING_SORT_L_CODES_BY
        )

    fun resetFeatureState() {
        _datasetListState.update { currentState ->
            currentState.copy(
                ftsMultMap = emptyList(),
                uiState = DataSetUiState.Downloading
            )
        }
    }

    fun resetListState(
        dataset: DataSetEntity?,
        updateDataset: Boolean = false
    ) {
        _datasetListState.update { currentState ->
            currentState.copy(
                dataset = dataset,
                features = emptyList(),
                ftsDloaded = 0,
                message = null,
                uiState = when (updateDataset) {
                    true -> DataSetUiState.Downloading
                    else -> DataSetUiState.Loading
                }
            )
        }
    }

    suspend fun setDataSetCount(
        datasetId: Int,
        xCount: Int
    ) {
        if (datasetDao.setDataSetCount(
            id = datasetId,
            xCount = xCount
        ) > 0) {
            _datasetListState.update { currentState ->
                currentState.copy(
                    dataset = currentState.dataset?.copy(
                        xCount = xCount
                    ),
                    datasets = currentState.datasets.map { dataset ->
                        when (dataset.id) {
                            datasetId -> dataset.copy(
                                xCount = xCount
                            )
                            else -> dataset
                        }
                    }
                )
            }
        }
    }

    suspend fun setFilterListBy(
        filterListBy: String?
    ) : Long = datasetListState.value.dataset?.dataSet?.let { dataSet ->
        settingDao.upsertFilterBy(
            FilterEntity(
                dataSet = dataSet,
                filterBy = filterListBy
            )
        )
    } ?: 0L

    /* Update State */

    fun setStateEmpty() {
        _datasetListState.update { currentState ->
            currentState.copy(
                uiState = DataSetUiState.Invalid
            )
        }
    }

    fun setStateError() {
        _datasetListState.update { currentState ->
            currentState.copy(
                uiState = DataSetUiState.Error
            )
        }
    }

    fun setStateExisting(
        existingListState: DataSetListState
    ) {
        _datasetListState.update { currentState ->
            currentState.copy(
                datasets = existingListState.datasets
            )
        }
    }

    fun setStateFeature(feature: Feature) {
        _datasetListState.update { currentState ->
            currentState.copy(
                ftsMultMap = listOf(feature),
                uiState = DataSetUiState.Success
            )
        }
    }

    suspend fun setStateInit() {
        if (datasetListState.value.datasets.isEmpty()) {
            _datasetListState.update { currentState ->
                currentState.copy(
                    datasets = getAllDataSets(),
                    lineCodes = getAllLineCodes(),
                    lineSort = getLineCodesSortedBy()
                )
            }
        }
    }

    suspend fun setStateLineCodes(sortOrder: Int) {
        val settingEntity = SettingEntity(
            settingId = SETTING_SORT_L_CODES_BY,
            setting = sortOrder
        )
        /* Upsert returns new rowId if inserted,
           or -1L if updating an existing row */
        if (settingDao.upsertSetting(settingEntity) != 0L) {
            _datasetListState.update { currentState ->
                currentState.copy(
                    lineSort = sortOrder
                )
            }
        }
    }

    fun setStateMultiGeo(
        features: List<Feature>,
        startFrom: Int
    ) {
        _datasetListState.update { currentState ->
            currentState.copy(
                ftsMultMap = when (startFrom) {
                    0    -> features
                    else -> currentState.ftsMultMap.plus(features)
                },
                uiState = DataSetUiState.Success
            )
        }
    }

    fun setStateMultiMap(feature: Feature) {
        _datasetListState.update { currentState ->
            currentState.copy(
                ftsMultMap = currentState.ftsMultMap.plus(feature)
            )
        }
    }

    suspend fun setStateSuccess(
        dataset: DataSetEntity,
        features: List<Feature>,
        startFrom: Int
    ) {
        val filterDatasetBy = settingDao.getFilterById(
            dataSet = dataset.dataSet
        )
        /* If user has opted to filter list, then do so */
        val featuresFiltered = when (filterDatasetBy) {
            null -> features
            else -> features.filter { feature ->
                (filterDatasetBy
                ==
                feature.distinctElement(dataset))
            }
        }
        /* Regardless of filter, sort by logical element */
        val featuresSorted = when (DataSet.valueOf(dataset.dataSet)) {
            DataSet.Culvert,DataSet.KmPost -> {
                featuresFiltered.sortedBy { feature ->
                    feature.sortBy(dataset)?.toDouble()
                }
            }
            else -> featuresFiltered.sortedBy { feature ->
                feature.sortBy(dataset)
            }
        }.filter { feature ->
            /* e.g. 3 items in TFI have NO name|details */
            feature.sortBy(dataset) != null
        }
        /* Again, get the distinct elements to filter
           relevant list, for the "Filter by" dialog */
        val filterByList = when (
            DataSetFilter.entries.map { entry ->
                entry.name
            }.contains(dataset.dataSet)
        ) {
            true -> features.distinctBy { feature ->
                feature.distinctElement(dataset)
            }.mapNotNull { feature ->
                feature.distinctElement(dataset)
            }.sortedBy { element ->
                /* Sort alphabetically, allowing
                   for Māori special characters */
                element // .replaceMacrons()
            }.toMutableList().apply {
                add(0,instance.getString(
                    R.string.filter_show_all
                ))
            }
            else -> emptyList()
        }

        _datasetListState.update { currentState ->
            currentState.copy(
                features = when (startFrom) {
                    0 -> featuresSorted
                    else -> currentState.features.plus(
                        featuresSorted
                    )
                },
                ftsDloaded = when (startFrom) {
                    0 -> features.size
                    else -> currentState.ftsDloaded.plus(
                        features.size
                    )
                },
                filter = filterDatasetBy,
                filterBy = filterByList,
                uiState = DataSetUiState.Success
            )
        }

        /* Now that "list" & "count" are
           updated, update "canDownload" */
        _datasetListState.update { currentState ->
            currentState.copy(
                canDLMore = (
                    currentState.ftsDloaded
                    <
                    dataset.xCount
                )
            )
        }
    }

    fun setStateUi(
        message: String?,
        resultCode: Int
    ) {
        message?.let { msg -> println(msg) }

        _datasetListState.update { currentState ->
            currentState.copy(
                message = message,
                uiState = when (resultCode) {
                    202  -> DataSetUiState.Unavailable
                    404  -> DataSetUiState.NotFound
                    else -> DataSetUiState.Error
                }
            )
        }
    }
}