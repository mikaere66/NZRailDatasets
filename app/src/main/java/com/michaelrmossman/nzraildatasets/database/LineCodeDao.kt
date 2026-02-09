package com.michaelrmossman.nzraildatasets.database

import androidx.room.Dao
import androidx.room.Query
import com.michaelrmossman.nzraildatasets.data.LineCodeEntity

@Dao
interface LineCodeDao {

    @Query("SELECT * FROM $TABLE_NAME_LINE_CODE")
    suspend fun getAllLineCodes(): List<LineCodeEntity>
}