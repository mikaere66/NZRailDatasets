package com.michaelrmossman.nzraildatasets.ui.features

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.enum.PropertyType
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.util.TextUtils.getPropertyText
import com.michaelrmossman.nzraildatasets.util.parseMillisToDate

@Composable
fun FeatureItemContent(
    dataset: DataSetEntity,
    feature: Feature,
    modifier: Modifier = Modifier
) {
    /* Refer to EOF in Properties::class.java for iterator() */
    for ((stringId, pair) in feature.properties.iterator()) {
        pair.first?.let { property ->
            if (property.toString().trim().isNotBlank()) {
                val propertyText: Any? = when (pair.second) {
                    PropertyType.Integer -> {
                        try {
                            /* Allow for default objectId */
                            when (property as Int) {
                                0 -> null
                                else -> property
                            }
                        } catch (exception: ClassCastException) {
                            exception.message?.let { message ->
                                android.util.Log.e(
                                    "FeatureItemContent",
                                    message
                                )
                            }
                            property
                        }
                    }
                    PropertyType.Long -> {
                        try {
                            /* Long types represent dates */
                            (property as Long).parseMillisToDate()
                        } catch (exception: ClassCastException) {
                            exception.message?.let { message ->
                                android.util.Log.e(
                                    "FeatureItemContent",
                                    message
                                )
                            }
                            property
                        }
                    }
                    else -> property
                }
                propertyText?.let { prop ->
                    Text(
                        modifier = modifier,
                        text =
                            getPropertyText(
                                property = prop,
                                stringId = stringId
                            )
                    )
                }
            }
        }
    }
}