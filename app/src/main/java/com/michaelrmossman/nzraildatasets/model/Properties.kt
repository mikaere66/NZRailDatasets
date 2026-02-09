package com.michaelrmossman.nzraildatasets.model

import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.enum.PropertyType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement

/* Non-null values were found to have actual values in
   Json & are not accessed by the iterator() at EOF */
@Serializable
data class Properties( // @OptIn(ExperimentalUuidApi::class) constructor

    /* Common */
    /* Number refers to number of underscores */
    @SerialName("Shape_Area")
    val shapeArea1: Double? = null,
    @SerialName("SHAPE_Leng")
    val shapeLength0: Double? = null,
    @SerialName("Shape_Leng")
    val shapeLength1: Double? = null,
    @SerialName("Shape__Length")
    val shapeLength2: Double? = null,

    /* [Culvert]s */
    @SerialName("FID")
    val fId: Int? = null, // ignored in iterator
    @SerialName("KRSTARTOFF")
    val krStartOff: Double? = null,
    @SerialName("MATERIAL")
    val material: String? = null,
    @SerialName("FORM")
    val form: String? = null,
    @SerialName("WIDTH")
    val width: Double? = null,
    @SerialName("DEPTH")
    val depth: Double? = null,
    @SerialName("HEIGHT")
    val height: Double? = null,
    @SerialName("DIAMETER")
    val diameter: Double? = null,
    @SerialName("OBJECTID")
    val _objectId: JsonElement? = null, // string OR int
    @SerialName("MULTI")
    val multi: Double? = null,
    @SerialName("ASSETNUM")
    val assetNum: String? = null,

    /* [Bridge]s */
    // FID
    @SerialName("BRIDGE_NUM")
    val bridgeNum: String? = null,
    @SerialName("LINE_NAME")
    val lineName: String? = null,
    @SerialName("BRIDGE_NAM")
    val bridgeName: String? = null,
    @SerialName("BRIDGE_TYP")
    val bridgeType: String? = null,
    @SerialName("ID_Maximo")
    val idMaximo: String? = null,
    @SerialName("TLA_Name")
    val tlaName: String? = null,
    @SerialName("LAT")
    val lat1: Double? = null,
    @SerialName("LON")
    val lon1: Double? = null,
    @SerialName("GlobalID")
    // actual UUID, i.e. curly braces
    val globalId: String? = null,

    /* [Electric] */
    // FID
    // OBJECTID
    @SerialName("Location")
    val location: String? = null,
    @SerialName("Reference")
    val reference: String? = null,
    // Shape_Leng
    // GlobalID : actual UUID

    /* [KmPost]s */
    // FID
    @SerialName("KM")
    val km: Double? = null,
    @SerialName("LINE")
    val line: String? = null,
    @SerialName("KPOST")
    val kmPost: String? = null,
    @SerialName("LINECODE")
    val lineCode1: String? = null,
    @SerialName("LINE_ABBRV")
    val lineAbbrev: String? = null,
    // TLA_Name
    @SerialName("NEEDSCHECK")
    val needsCheck: String? = null,
    // GlobalID : actual UUID

    /* [LandHolding]s */
    // FID
    @SerialName("NEARESTSTN")
    val nearestStn: String? = null,
    @SerialName("LINESECTIO")
    val lineSection: String? = null,
    @SerialName("ACCURACY")
    val accuracy: String? = null,
    // Shape_Leng
    // Shape_Area
    // GlobalID : plain text

    /* [TrackCentre] */
    // FID
    @SerialName("TrackInfo")
    val trackInfo: String? = null,
    // Location
    // Reference
    @SerialName("Type")
    val type: String? = null,
    @SerialName("Comments")
    val comments: String? = null,
    // ID_Maximo
    // Shape_Leng
    // Shape__Length

    /* [Tunnel]s */
    // FID
    @SerialName("TUNNEL_NUM")
    val tunnelNum: String? = null,
    // LINE_NAME
    @SerialName("TUNNEL_NAM")
    val tunnelName: String? = null,
    // ID_Maximo
    // SHAPE_Leng
    @SerialName("Lat")
    val lat2: Double? = null,
    @SerialName("Lon")
    val lon2: Double? = null,
    // TLA_Name
    // GlobalID : actual UUID

    /* [RailNetwork] */
    // FID
    // OBJECTID
    // LINESECTIO
    // LINECODE
    // Shape__Length

    /* [Location]s */
    // FID
    @SerialName("NAME")
    val name: String? = null,
    @SerialName("Km_ref")
    val kmRef: Int? = null,
    @SerialName("LineCode")
    val lineCode2: Int? = null,
    @SerialName("Status")
    val status: String? = null,
    @SerialName("POINT_X")
    val pointX: Double? = null,
    @SerialName("POINT_Y")
    val pointY: Double? = null,
    @SerialName("Priority")
    val priority: String? = null,
    // GlobalID : actual UUID
) {
    val objectId: String? get() = when (_objectId) {
        is JsonNull -> null
        is JsonObject -> Json.decodeFromJsonElement(_objectId)
        else -> null
    }
    // @OptIn(ExperimentalUuidApi::class)
    fun iterator(): List<Pair<Int, Pair<Any?, PropertyType>>> {
        return listOf(
            /* Common (see also EOF) */
            R.string.prop_object_id to Pair(objectId,PropertyType.Integer),
            R.string.prop_global_id to Pair(globalId,PropertyType.String),
            /* [Culvert]s */
            // FID ignored
            R.string.prop_kr_start_off to Pair(krStartOff,PropertyType.Double),
            R.string.prop_material to Pair(material,PropertyType.String),
            R.string.prop_form to Pair(form,PropertyType.String),
            R.string.prop_width to Pair(width,PropertyType.Double),
            R.string.prop_depth to Pair(depth,PropertyType.Double),
            R.string.prop_height to Pair(height,PropertyType.Double),
            R.string.prop_diameter to Pair(diameter,PropertyType.Double),
            R.string.prop_multi to Pair(multi,PropertyType.Double),
            R.string.prop_asset_num to Pair(assetNum,PropertyType.String),

            /* [Bridge]s */
            R.string.prop_bridge_num to Pair(bridgeNum,PropertyType.String),
            R.string.prop_line_name to Pair(lineName,PropertyType.String),
            R.string.prop_bridge_name to Pair(bridgeName,PropertyType.String),
            R.string.prop_bridge_type to Pair(bridgeType,PropertyType.String),
            R.string.prop_id_maximo to Pair(idMaximo,PropertyType.String),
            R.string.prop_tla_name to Pair(tlaName,PropertyType.String),
            R.string.prop_latitude to Pair(lat1,PropertyType.Double),
            R.string.prop_longitude to Pair(lon1,PropertyType.Double),

            /* [Electric] */
            R.string.prop_location to Pair(location,PropertyType.String),
            R.string.prop_reference to Pair(reference,PropertyType.String),

            /* [KmPost]s */
            R.string.prop_km to Pair(km,PropertyType.Double),
            R.string.prop_line to Pair(line,PropertyType.String),
            R.string.prop_km_post to Pair(kmPost,PropertyType.String),
            R.string.prop_line_code to Pair(lineCode1,PropertyType.String),
            R.string.prop_line_code to Pair(lineCode2,PropertyType.Integer),
            R.string.prop_line_abbrev to Pair(lineAbbrev,PropertyType.String),
            R.string.prop_needs_check to Pair(needsCheck,PropertyType.String),

            /* [LandHolding]s */
            R.string.prop_nearest_stn to Pair(nearestStn,PropertyType.String),
            R.string.prop_line_section to Pair(lineSection,PropertyType.String),
            R.string.prop_accuracy to Pair(accuracy,PropertyType.String),

            /* [TrackCentre] */
            R.string.prop_track_info to Pair(trackInfo,PropertyType.String),
            R.string.prop_type to Pair(type,PropertyType.String),
            R.string.prop_comments to Pair(comments,PropertyType.String),
            R.string.prop_latitude to Pair(lat2,PropertyType.Double),
            R.string.prop_longitude to Pair(lon2,PropertyType.Double),

            /* [Tunnel]s */
            R.string.prop_tunnel_num to Pair(tunnelNum,PropertyType.String),
            R.string.prop_tunnel_name to Pair(tunnelName,PropertyType.String),

            /* [RailNetwork] : (Nothing New) */

            /* [Location]s */
            R.string.prop_name to Pair(name,PropertyType.String),
            R.string.prop_km_ref to Pair(kmRef,PropertyType.Integer),
            R.string.prop_status to Pair(status,PropertyType.String),
            R.string.prop_point_x to Pair(pointX,PropertyType.Double),
            R.string.prop_point_y to Pair(pointY,PropertyType.Double),
            R.string.prop_priority to Pair(priority,PropertyType.String),

            /* Common */
            R.string.prop_shape_area to Pair(shapeArea1,PropertyType.Double),
            R.string.prop_shape_length to Pair(shapeLength0,PropertyType.Double),
            R.string.prop_shape_length to Pair(shapeLength1,PropertyType.Double),
            R.string.prop_shape_length to Pair(shapeLength2,PropertyType.Double),
        )
    }
}