package com.michaelrmossman.nzraildatasets.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.michaelrmossman.nzraildatasets.database.TABLE_NAME_LINE_CODE
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = TABLE_NAME_LINE_CODE)
data class LineCodeEntity( // 45

    @PrimaryKey(autoGenerate = false)
    @ColumnInfo
    val lineCode: Int,

    @ColumnInfo
    val lineAbbrev: String,

    @ColumnInfo
    val lineName: String
)