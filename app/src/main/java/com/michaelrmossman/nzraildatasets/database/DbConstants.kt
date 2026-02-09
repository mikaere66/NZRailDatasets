package com.michaelrmossman.nzraildatasets.database

const val COLUMN_NAME_DATA_SET   = "dataSet"
const val COLUMN_NAME_DATA_TITLE = "title"
const val COLUMN_NAME_DESCRIPT   = "description"
const val COLUMN_NAME_FILTER_BY  = "filterBy"
const val COLUMN_NAME_ITEM_ID    = "id"
const val COLUMN_NAME_LINE_ABBR  = "lineAbbrev"
const val COLUMN_NAME_LINE_CODE  = "lineCode"
const val COLUMN_NAME_OUT_FIELDS = "outFields"
const val COLUMN_NAME_REGION     = "region"
const val COLUMN_NAME_SETTING_ID = "settingId"
const val COLUMN_NAME_SETTING    = "setting"
const val COLUMN_NAME_X_COUNT    = "xCount"

const val DATABASE_FILE_NAME   = "NZRDataSetsDatabase"
const val DATABASE_IMPORT_NAME = "databases/NZRData.db"
const val DATABASE_VERSION = 1
const val EXPORT_SCHEMA = false

const val RECORD_SEPARATOR = "\u001E" //  (Record Separator)

const val SETTING_DISABLE_POPUPS  = "disable_popups"
const val SETTING_GET_NUM_RESULTS = "num_results"
const val SETTING_SATELLITE_VIEW  = "satellite_view"
const val SETTING_SORT_L_CODES_BY = "sort_line_codes_by"
const val SETTING_TIP_LONG_DESCR  = "tip_long_descr"

const val TABLE_NAME_DATA_SET  = "data_set_table"
const val TABLE_NAME_FILTER_BY = "filter_by_table"
const val TABLE_NAME_LINE_CODE = "line_code_table"
const val TABLE_NAME_SETTING   = "setting_table"