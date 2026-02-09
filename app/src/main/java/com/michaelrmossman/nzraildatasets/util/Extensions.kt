package com.michaelrmossman.nzraildatasets.util

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.text.style.TextDecoration
import com.google.android.gms.maps.model.LatLng
import com.michaelrmossman.nzraildatasets.NZRDataSetsApplication.Companion.instance
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.enum.DataSet
import com.michaelrmossman.nzraildatasets.enum.DataSetFilter
import com.michaelrmossman.nzraildatasets.enum.PolygonType
import com.michaelrmossman.nzraildatasets.enum.PolylineType
import com.michaelrmossman.nzraildatasets.model.Feature
import com.michaelrmossman.nzraildatasets.model.Geometry
import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Extension functions used throughout the app
 */

fun Double.toTwoDecimalPlaces(): String {
    val df = DecimalFormat("#.##")
    df.roundingMode = RoundingMode.FLOOR
    /* Also, format with commas.
       Note toDouble(), because
       decFormat returns obj */
    return NumberFormat.getNumberInstance(
        Locale.getDefault()
    ).format(df.format(this).toDouble())
}

/* Used for Filter By dialog. Only datasets with logical element included */
fun Feature.distinctElement(dataset: DataSetEntity): String? {
    /* Number shows unique items returned by filter, not including "null" */
    return when (DataSetFilter.valueOf(dataset.dataSet)) {
        /* 11 */ DataSetFilter.Culvert     -> this.properties.material
        /* 10 */ DataSetFilter.Bridge      -> this.properties.bridgeType
        /*       DataSetFilter.Electric */
        /* 44 */ DataSetFilter.KmPost      -> this.properties.lineAbbrev
        /* 51 */ DataSetFilter.LandHolding -> this.properties.lineSection
        /*  7 */ DataSetFilter.TrackCentre -> this.properties.type
        /* 15 */ DataSetFilter.Tunnel      -> this.properties.lineName
        /*       DataSetFilter.RailNetwork */
        /*  5 */ DataSetFilter.Location    -> this.properties.status
    }
}

fun Feature.mapMarkerSnippet(dataSet: String): String {
    return this.outFields(DataSet.valueOf(dataSet)).second ?: String()
}

fun Feature.mapMarkerTitle(dataSet: String): String {
    return this.outFields(DataSet.valueOf(dataSet)).first ?: String()
}

private fun Feature.outFields(dataSet: DataSet): Pair<String?, String?> {
    /* All datasets have two [outfields], except the
       Distrib Of datasets, plus Freedom Camping */
    return with (this.properties) {
        when (dataSet) {
            DataSet.Culvert     -> instance.getString(
                R.string.map_snippet_culvert,material,form
            ) to instance.getString(
                R.string.map_snippet_diameter,diameter.toString()
            )
            DataSet.Bridge      -> bridgeName to lineName
            DataSet.Electric    -> location to instance.getString(
                R.string.map_snippet_length,shapeLength1.toString()
            )
            DataSet.KmPost      -> instance.getString(
                R.string.map_snippet_km_post,km.toString()
            ) to line
            DataSet.LandHolding -> nearestStn to lineSection
            DataSet.TrackCentre -> reference to location
            DataSet.Tunnel      -> tunnelName to lineName
            DataSet.RailNetwork -> lineSection to lineCode1
            DataSet.Location    -> status to name
        }
    }
}

fun Feature.sortBy(dataset: DataSetEntity): String? {
    return when (DataSet.valueOf(dataset.dataSet)) {
        DataSet.Culvert -> {
            /* For padStart(), allow for before & after the decimal point */
            this.properties.krStartOff.toString().padStart(7,'0')
        }
        DataSet.Bridge      -> this.properties.bridgeName
        DataSet.Electric    -> this.properties.fId.toString() /* Unsorted */
        DataSet.KmPost      -> this.properties.km.toString()
        DataSet.LandHolding -> {
            this.properties.nearestStn
            // fId.toString().padStart(3,'0')
        }
        DataSet.TrackCentre -> this.properties.location
        DataSet.Tunnel      -> this.properties.tunnelName
        DataSet.RailNetwork -> this.properties.lineSection
        DataSet.Location    -> this.properties.name
    }
}

fun Geometry.coordsListPolygon(
    polyType: PolygonType
) : List<List<List<LatLng>>> {
    when (polyType) {
        PolygonType.Polygon, PolygonType.Ring -> {
            val coordsList = mutableListOf<List<LatLng>>()
            (this as Geometry.Polygon).coordinates.forEach { coords ->
                coordsList.add(coords.map { doubles ->
                    doubles.getLatLng()
                })
            }
            return listOf(coordsList)
        }
        PolygonType.MultiPolygon -> {
            val coordsList = mutableListOf<List<List<LatLng>>>()
            (this as Geometry.MultiPolygon).coordinates.forEach { coords ->
                val innerList = mutableListOf<List<LatLng>>()
                coords.forEach { innerCoords ->
                    innerList.add(innerCoords.map { doubles ->
                        doubles.getLatLng()
                    })
                }
                coordsList.add(innerList)
            }
            return coordsList
        }
    }
}

fun Geometry.coordsListPolyline(
    polyType: PolylineType
) : List<List<LatLng>> {
    when (polyType) {
        PolylineType.LineString -> {
            return listOf(
                (this as Geometry.LineString).coordinates.map { doubles ->
                    doubles.getLatLng()
                }
            )
        }
        PolylineType.MultiLine -> {
            val coordsList = mutableListOf<List<LatLng>>()
            (this as Geometry.MultiLine).coordinates.forEach { coords ->
                coordsList.add(coords.map { doubles ->
                    doubles.getLatLng()
                })
            }
            return coordsList
        }
    }
}

infix fun Int.ceilDiv(divisor: Int): Int {
   return Math.ceilDiv(this, divisor)
}

fun Int.formatWithCommas(): String {
    return NumberFormat.getNumberInstance(
        Locale.getDefault()
    ).format(this)
}

fun List<Double>.getLatLng(): LatLng {
    /* Latitude/longitude are reversed in Json.
       Some coordinates may incl. elevation */
    val latitude = when (this.size) {
        // e.g. Latitude: -41.5276939
        2 -> when (val first = this.first()) {
            in 0.0..Double.MAX_VALUE -> this.last()
            else -> first
        }
        else -> this[1]
    }
    val longitude = when (this.size) {
        // e.g. Longitude: 171.9375505
        2 -> when (val last = this.last()) {
            in 0.0..Double.MAX_VALUE -> last
            else -> this.first()
        }
        else -> this.first()
    }
    return LatLng(latitude,longitude)
}

fun Long.parseMillisToDate(): String {
    return SimpleDateFormat(
        FULL_DATE_FORMAT, Locale.getDefault()
    ).format(Date(this))
}

@Composable
fun String.fromHtml(): AnnotatedString {
    return AnnotatedString.Companion.fromHtml(
        htmlString = this,
        linkStyles = TextLinkStyles(
            style = SpanStyle(
                textDecoration = TextDecoration.Underline,
                color = MaterialTheme.colorScheme.primary
            )
        )
    )
}

/* ignoreCase does not seem to work */
fun String.replaceMacrons(): String {
    /* Locale("mi","NZ") deprecated */
    return this
        .replace("Ā","A")
        .replace("Ē","E")
        .replace("Ī","I")
        .replace("Ō","O")
        .replace("Ū","U")
}
