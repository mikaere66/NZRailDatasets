package com.michaelrmossman.nzraildatasets.ui.features

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.Dp
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.util.fromHtml

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeatureItemPageContent(
    dataset: DataSetEntity,
    feature: Feature,
    paddingHorizontal: Dp,
    paddingVertical: Dp,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .padding(
                horizontal = paddingHorizontal,
                vertical = paddingVertical
            )
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.padding_small)
        )
    ) {

        FeatureListItemContent(
            feature = feature,
            fullText = true,
            modifier = modifier
        )

        Text(
            text = dataset.extrasHtml.fromHtml(),
            modifier = modifier
        )

        FeatureItemContent(
            dataset = dataset,
            feature = feature,
            modifier = modifier
        )
    }
}