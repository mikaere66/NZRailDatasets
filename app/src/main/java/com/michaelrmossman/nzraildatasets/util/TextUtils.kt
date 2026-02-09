package com.michaelrmossman.nzraildatasets.util

import androidx.annotation.DimenRes
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.sp
import com.michaelrmossman.nzraildatasets.NZRDataSetsApplication.Companion.instance
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import java.util.Comparator

/**
 * Text utility functions used throughout the app
 */
object TextUtils {

    @Composable
    @ReadOnlyComposable
    fun fontDimensionResource(@DimenRes id: Int) =
        dimensionResource(id = id).value.sp

    fun getDatasetMapLoadingStringId(fromFile: Boolean): Int {
        return when (fromFile) {
            true -> R.string.loading_from_file
            else -> R.string.loading_from_cloud
        }
    }

    @Composable
    fun getFeaturesSubtitle(
        dataset : DataSetEntity,
        ftsSize: Int,
        ftsDloaded: Int,
        xCount: Int
    ) : String {
        return when (ftsDloaded) {
            xCount -> stringResource(
                R.string.dataset_subtitle,
                dataset.title, // .trim(),
                ftsSize.formatWithCommas()
            )
            else -> stringResource(
                R.string.dataset_subtitle_filtered,
                dataset.title, // .trim(),
                ftsSize.formatWithCommas(),
                xCount.formatWithCommas()
            )
        }
    }

    /* Map feature-list is ALWAYS filtered */
    @Composable
    fun getMapsSubtitle(
        dataset : DataSetEntity,
        ftsMulti: Int,
        ftsSize: Int
    ) : String {
        return stringResource(
            R.string.dataset_subtitle_filtered,
            dataset.title,
            ftsMulti.formatWithCommas(),
            ftsSize.formatWithCommas()
        )
    }

    @Composable
    fun getPropertyText(
        property: Any,
        @StringRes stringId: Int
    ) : AnnotatedString {
        return stringResource(
            R.string.feature_format,
            stringResource(stringId),
            property
        ).fromHtml()
    }

    @Composable
    fun getUndefinedText(): String =
        stringResource(R.string.text_undefined)
}