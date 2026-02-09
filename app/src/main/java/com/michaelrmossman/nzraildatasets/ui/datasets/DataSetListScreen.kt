package com.michaelrmossman.nzraildatasets.ui.datasets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.LifecycleOwner
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.state.DataSetListState
import com.michaelrmossman.nzraildatasets.ui.components.BottomSheetDescription
import com.michaelrmossman.nzraildatasets.ui.components.DynamicActionMenu
import com.michaelrmossman.nzraildatasets.util.formatWithCommas
import com.michaelrmossman.nzraildatasets.util.DialogUtils.LineCodeDialog
import com.michaelrmossman.nzraildatasets.util.IconUtils.getDataSetIconId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DataSetListScreen(
    datasetViewModel: DataSetViewModel,
    layoutDirection: LayoutDirection,
    onClickDataSet: (DataSetEntity, DataSetListState) -> Unit, // , Int
    modifier: Modifier = Modifier
) {
    val lazyListState = rememberLazyListState()
    val lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current
    lifecycleOwner.lifecycle.addObserver(datasetViewModel)
    val paddingHorizontal = dimensionResource(
        R.dimen.padding_mini
    )
    val paddingIcon = dimensionResource(
        R.dimen.main_icon_padding
    )
    val paddingVertical = dimensionResource(
        R.dimen.padding_small
    )
    var showBSDataSet by remember { mutableStateOf<DataSetEntity?>(null) }
    var showLineCodeDialog by remember { mutableStateOf(false) }
    val snackbarActionLabel = stringResource(
        R.string.snack_bar_action_got_it
    )
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarMessage = stringResource(
        R.string.snack_bar_long_press_for_descr
    )
    val spacingVertical = dimensionResource(
        R.dimen.padding_small
    )
    val viewState by
        datasetViewModel.datasetListState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        if (datasetViewModel.showLongPressForFullDescr()) {
            snackbarHostState.showSnackbar(
                message = snackbarMessage,
                actionLabel = snackbarActionLabel,
                duration = SnackbarDuration.Indefinite
            )
        }
    }

    showBSDataSet?.let { dataset ->
        BottomSheetDescription(
            dataset = dataset,
            onDismissRequest = { showBSDataSet = null }
        )
    }

    if (showLineCodeDialog) {
        LineCodeDialog(
            onClickDismiss = { showLineCodeDialog = false },
            onClickSortOrder = { sortOrder ->
                datasetViewModel.setLineCodesSortedBy(sortOrder)
            },
            viewState = viewState
        )
    }

    /* DynamicActionMenu Items */
    val isEnabled = listOf(
        true,
    )
    val menuLabels = listOf(
        R.string.menu_line_codes,
    ).map { stringId ->
        stringResource(stringId)
    }
    val onClickActions = listOf(
        { showLineCodeDialog = true },
    )
    /* End DynamicActionMenu */

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                actions = {
                    DynamicActionMenu(
                        isEnabled = isEnabled,
                        menuLabels = menuLabels,
                        onClickActions = onClickActions
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor =
                        MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor =
                        MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    Icon(
                        painter = painterResource(
                            getDataSetIconId(0)
                        ),
                        contentDescription = stringResource(
                            R.string.app_icon_desc
                        ),
                        modifier = Modifier.padding(
                            end = when (layoutDirection) {
                                LayoutDirection.Ltr -> 0.dp
                                LayoutDirection.Rtl -> paddingIcon
                            },
                            start = when (layoutDirection) {
                                LayoutDirection.Ltr -> paddingIcon
                                LayoutDirection.Rtl -> 0.dp
                            }
                        )
                    )
                },
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        modifier = Modifier.padding(
                            horizontal = paddingHorizontal
                        ),
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            )
        }
    ) { contentPadding ->

        LazyColumn(
            contentPadding = contentPadding,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .fillMaxSize()
                .padding(
                    horizontal = paddingHorizontal,
                    vertical = paddingVertical
                ),
            state = lazyListState,
            verticalArrangement = Arrangement.spacedBy(
                spacingVertical
            )
        ) {

            itemsIndexed(
                items = viewState.datasets
            ) { _, dataset ->

                ListItemDataSet(
                    dataset = dataset,
                    modifier = Modifier.fillMaxWidth(),
                    onClickDataSet = {
                        onClickDataSet(
                            dataset,
                            viewState,
                            // viewState.datasets.indexOf(dataset)
                        )
                    },
                    onLongClickDataSet = {
                        snackbarHostState.currentSnackbarData?.dismiss()
                        showBSDataSet = dataset
                    }
                )
            }
        }
    }
}