package com.michaelrmossman.nzraildatasets.util

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RadioButtonChecked
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.LineCodeEntity
import com.michaelrmossman.nzraildatasets.state.DataSetListState
import com.michaelrmossman.nzraildatasets.ui.theme.NZRailDatasetsTheme
import com.michaelrmossman.nzraildatasets.util.DialogUtils.ConfirmResetSettingsDialog
import com.michaelrmossman.nzraildatasets.util.DialogUtils.FilterByDialog

/**
 * Dialog utility functions used throughout the app
 */
object DialogUtils {

    // const val TAG = "DialogUtils"

    @Composable
    fun CommonSimpleDialog(
        onClickConfirm: () -> Unit,
        onClickDismiss: () -> Unit,
        @StringRes confirmId: Int,
        @StringRes dismissId: Int,
        @StringRes textId: Int,
        @StringRes titleId: Int,
        modifier: Modifier = Modifier
    ) {
        AlertDialog(
            modifier = modifier,
            onDismissRequest = {
                // Dismiss the dialog when the user clicks outside the
                // dialog or on the back button. If you want to disable
                // that functionality, simply use empty onDismissRequest
                onClickDismiss()
            },
            title = {
                Text(text = stringResource(titleId).plus("?"))
            },
            text = {
                Text(
                    text = stringResource(textId).fromHtml(),
                    textAlign = TextAlign.Justify
                )
            },
            dismissButton = {
                TextButton (
                    onClick = { onClickDismiss() }
                ) {
                    Text(text = stringResource(dismissId))
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { onClickConfirm() }
                ) {
                    Text(text = stringResource(confirmId))
                }
            }
        )
    }

    @Composable
    fun ConfirmResetSettingsDialog(
        onClickConfirm: () -> Unit,
        onClickDismiss: () -> Unit,
        modifier: Modifier = Modifier
    ) {
        CommonSimpleDialog(
            confirmId = R.string.dialog_confirm,
            dismissId = R.string.dialog_cancel,
            modifier = modifier,
            onClickConfirm = onClickConfirm,
            onClickDismiss = onClickDismiss,
            textId = R.string.settings_reset_message,
            titleId = R.string.menu_reset_settings
        )
    }

    @Composable
    private fun DialogListItem(
        paddingHorizontal: Dp,
        index: Int,
        isSelected: Boolean,
        onClickConfirm: (String?) -> Unit,
        item: String,
        paddingVertical: Dp,
        modifier: Modifier = Modifier
    ) {
        Row(
            modifier = modifier.clickable {
                onClickConfirm(
                    when (index) {
                        0 -> null
                        else -> item
                    }
                )
            },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                contentDescription = null,
                modifier = Modifier.padding(
                    end = paddingHorizontal,
                    top = when (index) {
                        0 -> 0.dp
                        else -> paddingVertical
                    }
                ),
                painter = painterResource(
                    when (isSelected) {
                        true -> R.drawable.outline_radio_button_checked_24
                        else -> R.drawable.outline_radio_button_unchecked_24
                    }
                )
            )
            Text(
                text = item,
                modifier = Modifier.padding(
                    top = when (index) {
                        0 -> 0.dp
                        else -> paddingVertical
                    }
                )
            )
        }
    }

    @Composable
    fun FilterByDialog(
        currentSelection: Int,
        filterByListItems: List<String?>,
        headerText: String,
        onClickConfirm: (String?) -> Unit,
        onClickDismiss: () -> Unit,
        @StringRes stringId: Int,
        modifier: Modifier = Modifier
    ) {
        val listState = rememberLazyListState()
        val paddingHorizontal = dimensionResource(
            R.dimen.padding_horizontal
        )
        val paddingVertical = dimensionResource(
            R.dimen.padding_vertical
        )
        val spacingVertical = dimensionResource(
            R.dimen.spacing_vertical
        )
        AlertDialog(
            modifier = modifier,
            onDismissRequest = {
                /* Refer note at BOF */
                onClickDismiss()
            },
            title = {
                Text(
                    text = stringResource(
                        stringId,
                        headerText
                    ).fromHtml()
                )
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .padding(horizontal = paddingHorizontal)
                        /* Dicey, but without it, lazy
                           composition makes list jump */
                        .width(280.dp),
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(
                        spacingVertical
                    )
                ) {
                    itemsIndexed(
                        items = filterByListItems
                    ) { index, listItem ->
                        listItem?.let { item ->
                            DialogListItem(
                                paddingHorizontal = paddingHorizontal,
                                index = index,
                                isSelected = (currentSelection == index),
                                onClickConfirm = onClickConfirm,
                                item = item,
                                paddingVertical = paddingVertical
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton (onClick = { onClickDismiss() }) {
                    Text(text = stringResource(R.string.dialog_cancel))
                }
            }
        )
        /* Jump down to selected item, if appropriate */
        if (currentSelection > 0) {
            LaunchedEffect(key1 = Unit) {
                listState.scrollToItem(currentSelection)
            }
        }
    }

    @Composable
    fun LineCodeDialog(
        onClickDismiss: () -> Unit,
        onClickSortOrder: (Int) -> Unit,
        viewState: DataSetListState,
        modifier: Modifier = Modifier
    ) {
        val listState = rememberLazyListState()
        val lineCodes = when (viewState.lineSort == 0) {
            true -> viewState.lineCodes.sortedBy { lineCodeItem ->
                lineCodeItem.lineCode
            }
            else -> viewState.lineCodes.sortedBy { lineCodeItem ->
                lineCodeItem.lineAbbrev
            }
        }
        val paddingHorizontal = dimensionResource(
            R.dimen.padding_horizontal
        )
        val paddingVertical = dimensionResource(
            R.dimen.padding_vertical
        )
        val spacingVertical = dimensionResource(
            R.dimen.spacing_vertical
        )
        AlertDialog(
            modifier = modifier,
            onDismissRequest = {
                /* Refer note at BOF */
                onClickDismiss()
            },
            title = {
                Text(
                    text = stringResource(R.string.menu_line_codes)
                )
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .padding(horizontal = paddingHorizontal)
                        /* Dicey, but without it, lazy
                           composition makes list jump */
                        .width(280.dp),
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(
                        spacingVertical
                    )
                ) {
                    stickyHeader(
                        key = -1
                    ) {
                        LineCodeHeader(
                            onClickSortOrder = onClickSortOrder,
                            selection = viewState.lineSort
                        )
                    }
                    items(
                        items = lineCodes,
                        key = { lineCodeItem ->
                            lineCodeItem.lineCode
                        }
                    ) { lineCodeEntity ->
                        LineCodeItem(
                            paddingHorizontal = paddingHorizontal,
                            lineCodeEntity = lineCodeEntity,
                            paddingVertical = paddingVertical
                        )
                    }
                }
            },
            confirmButton = {
                TextButton (onClick = { onClickDismiss() }) {
                    Text(text = stringResource(R.string.dialog_close))
                }
            }
        )
    }

    @Composable
    private fun LineCodeHeader(
        onClickSortOrder: (Int) -> Unit,
        selection: Int
    ) {
        val paddingHorizontal = dimensionResource(
            R.dimen.padding_mini
        )
        val stringArray = stringArrayResource(R.array.line_code_sort_by)
        Row(
            modifier = Modifier.background(AlertDialogDefaults.containerColor),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier.padding(end = paddingHorizontal),
                text = stringResource(R.string.line_code_sort_by)
            )
            for (i in 0..1) {
                Icon(
                    contentDescription = null,
                    modifier = Modifier
                        .clickable {
                            onClickSortOrder(i)
                        }
                        .padding(
                            horizontal = paddingHorizontal
                        ),
                    painter = painterResource(
                        when (i == selection) {
                            true -> R.drawable.outline_radio_button_checked_24
                            else -> R.drawable.outline_radio_button_unchecked_24
                        }
                    )
                )
                Text(
                    modifier = Modifier
                        .clickable {
                            onClickSortOrder(i)
                        }
                        .padding(
                            end = when (i) {
                                0 -> paddingHorizontal
                                else -> 0.dp
                            }
                        ),
                    text = stringArray[i]
                )
            }
        }
    }

    @Composable
    private fun LineCodeItem(
        paddingHorizontal: Dp,
        lineCodeEntity: LineCodeEntity,
        paddingVertical: Dp,
        modifier: Modifier = Modifier
    ) {
        Row(
            modifier = modifier.padding(
                top = paddingVertical
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = when (val lineCode = lineCodeEntity.lineCode) {
                    in 0..9 -> {
                        lineCode.toString().padStart(3,' ')
                    }
                    else -> lineCode.toString()
                },
                textAlign = TextAlign.End
            )
            Text(
                modifier = Modifier
                    .padding(
                        horizontal = paddingHorizontal
                    )
                    .weight(1F),
                text = lineCodeEntity.lineAbbrev
            )
            Text(
                maxLines = 1,
                modifier = Modifier.weight(2F),
                overflow = TextOverflow.Ellipsis,
                text = lineCodeEntity.lineName
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConfirmResetPreview() {
    NZRailDatasetsTheme {
        ConfirmResetSettingsDialog(
            onClickConfirm = {},
            onClickDismiss = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EvFilterDialogPreview() {
    NZRailDatasetsTheme {
        FilterByDialog(
            currentSelection = 2,
            filterByListItems = listOf(
                "Auckland",
                "Wellington",
                "Christchurch",
                "Dunedin"
            ),
            headerText = stringResource(
                R.string.prop_location
            ),
            onClickConfirm = {},
            onClickDismiss = {},
            stringId =
                R.string.filter_header_text
        )
    }
}