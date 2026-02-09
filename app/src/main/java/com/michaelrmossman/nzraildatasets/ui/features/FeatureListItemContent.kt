package com.michaelrmossman.nzraildatasets.ui.features

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.util.TextUtils.getPropertyText
import com.michaelrmossman.nzraildatasets.util.TextUtils.getUndefinedText
import com.michaelrmossman.nzraildatasets.util.fromHtml
import com.michaelrmossman.nzraildatasets.util.toTwoDecimalPlaces

@Composable
fun FeatureListItemContent(
    // dataset: DataSetEntity,
    feature: Feature,
    fullText: Boolean,
    /* Modifier used by all [Feature] text items */
    modifier: Modifier = Modifier
) {
    var inclLineSection = true

    /* [Culvert]s */
    feature.properties.krStartOff?.let { krStartOff ->
        Text(
            modifier = modifier,
            text = stringResource(
                R.string.feature_start_off,
                krStartOff.toString()
            ).fromHtml()
        )

        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val materialText = when (
                val material = feature.properties.material
            ) {
                null -> getUndefinedText()
                else -> material
            }
            Text(
                modifier = Modifier.weight(1F),
                text = getPropertyText(
                    property = materialText,
                    stringId = R.string.prop_material
                )
            )

            val formText = when (
                val form = feature.properties.form
            ) {
                null -> getUndefinedText()
                else -> form
            }
            Text(
                modifier = Modifier,
                text = getPropertyText(
                    property = formText,
                    stringId = R.string.prop_form
                )
            )
        }
    }

    /* [Bridge]s and [Tunnel]s */
    feature.properties.lineName?.let { lineName ->
        /* Because this "lineName" block is shared by Bridges and
           Tunnels, we need to make allowances for the "other" */

        feature.properties.bridgeNum?.let {
            val bridgeNameText = when (
                val name = feature.properties.bridgeName
            ) {
                null -> getUndefinedText()
                /* 10 bridge names contain empty string */
                else -> when (name.trim().isNotBlank()) {
                    true -> name
                    else -> getUndefinedText()
                }
            }
            Text(
                modifier = modifier,
                text = getPropertyText(
                    property = bridgeNameText,
                    stringId = R.string.prop_bridge_name
                )
            )
        }

        feature.properties.tunnelNum?.let {
            val tunnelNameText = when (
                val name = feature.properties.tunnelName
            ) {
                null -> getUndefinedText()
                /* 1 tunnel name contains empty string */
                else -> when (name.trim().isNotBlank()) {
                    true -> name
                    else -> getUndefinedText()
                }
            }
            Text(
                modifier = modifier,
                text = getPropertyText(
                    property = tunnelNameText,
                    stringId = R.string.prop_tunnel_name
                )
            )
        }

        Text(
            modifier = modifier,
            text = getPropertyText(
                property = lineName,
                stringId = R.string.prop_line_name
            )
        )
    }

    /* [Electric] and [TrackCentre] */
    feature.properties.location?.let { location ->
        /* 3 trackCentre items have NO location, but
           they also have very little OTHER info */

        Text(
            modifier = modifier,
            text = getPropertyText(
                property = location,
                stringId = R.string.prop_location
            )
        )

        val refText = when (
            val ref = feature.properties.reference
        ) {
            null -> getUndefinedText()
            /* 10 trackCentre refs contain empty string */
            else -> when (ref.trim().isNotBlank()) {
                    true -> ref
                    else -> getUndefinedText()
            }
        }
        Text(
            modifier = modifier,
            text = getPropertyText(
                property = refText,
                stringId = R.string.prop_reference
            )
        )
    }

    /* [KmPost]s */
    feature.properties.line?.let { line ->
        Text(
            modifier = modifier,
            text = getPropertyText(
                property = line,
                stringId = R.string.prop_line
            )
        )

        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            feature.properties.km?.let { km ->
                Text(
                    modifier = Modifier.weight(1F),
                    text = getPropertyText(
                        property = km,
                        stringId = R.string.prop_km
                    )
                )
            }
            feature.properties.lineAbbrev?.let { lineAbbrev ->
                Text(
                    modifier = Modifier,
                    text = getPropertyText(
                        property = lineAbbrev,
                        stringId = R.string.prop_line_abbrev
                    )
                )
            }
        }
    }

    /* [LandHolding]s */
    feature.properties.nearestStn?.let { nearestStn ->
        /* Set flag to indicate that "lineSection" has been
           covered. Done this way because there's no logical
           label within RailNetwork to distinguish itself */
        inclLineSection = false

        /* 1 landHolding item has NO location, but
           it also has very little OTHER info */

        Text(
            modifier = modifier,
            text = getPropertyText(
                property = nearestStn,
                stringId = R.string.prop_nearest_stn
            )
        )

        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            feature.properties.lineSection?.let { lineSection ->
                Text(
                    maxLines = 1,
                    modifier = Modifier.weight(1F),
                    overflow = TextOverflow.Ellipsis,
                    text = stringResource(
                        R.string.feature_line_section,
                        lineSection
                    ).fromHtml()
                )
            }
            feature.properties.shapeArea1?.let { shapeArea ->
                Text(
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_micro)
                    ),
                    text = stringResource(
                        R.string.feature_shape_area,
                        shapeArea.toTwoDecimalPlaces()
                    ).fromHtml()
                )
            }
        }
    }

    /* [RailNetwork] */
    if (inclLineSection) { // Refer note for [LandHolding]s
        feature.properties.lineSection?.let { lineSection ->
            Text(
                modifier = modifier,
                text = getPropertyText(
                    property = lineSection,
                    stringId = R.string.prop_line_section
                )
            )

            val lineCodeText = when (
                val lineCode = feature.properties.lineCode1
            ) {
                null -> getUndefinedText()
                else -> lineCode
            }
            Text(
                modifier = modifier,
                text = getPropertyText(
                    property = lineCodeText,
                    stringId = R.string.prop_line_code
                )
            )
        }
    }

    /* [Location]s */
    feature.properties.name?.let { name ->
        Text(
            modifier = modifier,
            text = getPropertyText(
                property = name,
                stringId = R.string.prop_name
            )
        )

        feature.properties.status?.let { status ->
            Text(
                modifier = modifier,
                text = getPropertyText(
                    property = status,
                    stringId = R.string.prop_status
                )
            )
        }
    }
}