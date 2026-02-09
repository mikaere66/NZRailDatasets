package com.michaelrmossman.nzraildatasets.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.michaelrmossman.nzraildatasets.database.COLUMN_NAME_DATA_SET
import com.michaelrmossman.nzraildatasets.database.COLUMN_NAME_OUT_FIELDS
import com.michaelrmossman.nzraildatasets.database.COLUMN_NAME_ITEM_ID
import com.michaelrmossman.nzraildatasets.database.TABLE_NAME_DATA_SET
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = TABLE_NAME_DATA_SET) // 9
data class DataSetEntity(

    @PrimaryKey(autoGenerate = false)
    @ColumnInfo(name = COLUMN_NAME_ITEM_ID)
    val id: Int,

    @ColumnInfo
    val title: String,

    @ColumnInfo(name = COLUMN_NAME_DATA_SET)
    val dataSet: String,

    @ColumnInfo
    val description: String,

    @ColumnInfo
    val extrasHtml: String,

    @ColumnInfo
    val inField: String?,

    /* When requesting Geometry, get these 2 or 3 data
       fields as well, for use with Maps title/snippet */
    @ColumnInfo(name = COLUMN_NAME_OUT_FIELDS)
    val outFields: String,

    /* Maximum number of results returned by a request */
    @ColumnInfo
    val resCount: Int,

    /* The identifier portion of the request URL */
    @ColumnInfo
    val resId: String,

    /* The "layer" portion of the request URL */
    @ColumnInfo
    val resLayer: Int,

    @ColumnInfo
    val webUrl1: String,

    @ColumnInfo
    val webUrl2: String,

    @ColumnInfo
    val xCount: Int
)