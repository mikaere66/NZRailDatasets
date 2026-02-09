package com.michaelrmossman.nzraildatasets.util

import com.michaelrmossman.nzraildatasets.R

const val NZR_BASE_PATH  = "{feature}/FeatureServer/{layer}/query"
const val NZR_BASE_URL   = "https://services6.arcgis.com/eqX2HMCD3H8MUs6Q/arcgis/rest/services/"
const val NZR_COUNT_ONLY = "returnCountOnly"
const val NZR_DATA_TYPE  = "application/json"
const val NZR_FEATURE    = "feature"
const val NZR_FORMAT     = "f"
const val NZR_FORMAT_VAL = "geojson"
const val NZR_GEOMETRY   = "returnGeometry"
const val NZR_LAYER_VAL  = "layer"
const val NZR_LIMIT_VAL  = "resultRecordCount"
const val NZR_OBJECT_ID  = "FID"
const val NZR_OFFSET_VAL = "resultOffset"
const val NZR_OUT_S_R    = "outSR"
const val NZR_OUT_SR_VAL = 4326
const val NZR_OUTFIELDS  = "outFields"
const val NZR_OUT_F_VAL  = "*"
const val NZR_WHERE      = "where"
const val NZR_WHERE_VAL  = "1=1"

const val BATCH_DOWNLOAD_DELAY = 500L

const val DEBUG_SHOW_ADDITIONAL_MESSAGES = false
const val DEBUG_SHOW_RETROFIT_MESSAGES = false

const val FULL_DATE_FORMAT = "EEE, dd MMM yyyy"
/* e.g. 2017-04-01T00:00:00Z */
const val JOINED_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'"

val JSON_ZIP_RAW_RES_ID = R.raw.json_all_files_no_geometry

const val MAP_MARKER_BACKGROUND_ALPHA = 0.6F
/* Midway betwn Otorohanga/Tokoroa */
const val MAP_MIDDLE_NI_LAT = -38.20
const val MAP_MIDDLE_NI_LON = 175.57
/* Just west/Tadmore: Upper Sth Is */
const val MAP_MIDDLE_NZ_LAT = -41.45
const val MAP_MIDDLE_NZ_LON = 172.45
/* Tekapo Canal: Mid South Island */
const val MAP_MIDDLE_SI_LAT = -44.07
const val MAP_MIDDLE_SI_LON = 170.27
/* Alpha calculated at 33% of 256 */
const val MAP_POLYGON_FILL_ALPHA = 85.333336F
/* Polygon default stroke is 10F */
const val MAP_POLYGON_STROKE_NARROW = 2F
const val MAP_POLYGON_STROKE_THICK  = 8F
/* Polyline default width is 10F */
const val MAP_POLYLINE_WIDTH = 12F
/* Higher num gives "closer" zoom */
const val MAP_ZOOM_IN_OUT = 5.5F
const val MAP_ZOOM_NTH_IS = 6.45F
const val MAP_ZOOM_PADDING = 100
const val MAP_ZOOM_SINGLE  = 10.5F
const val MAP_ZOOM_STH_IS = 6.0F