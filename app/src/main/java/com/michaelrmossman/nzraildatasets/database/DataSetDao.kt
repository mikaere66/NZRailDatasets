package com.michaelrmossman.nzraildatasets.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DataSetDao {

    @Query("SELECT * FROM $TABLE_NAME_DATA_SET")
    suspend fun getAllDataSets(): List<DataSetEntity>

    @Query("""
        SELECT * FROM $TABLE_NAME_DATA_SET
        WHERE $COLUMN_NAME_ITEM_ID = :id
    """)
    suspend fun getDataSetById(id: Int): DataSetEntity

    @Query("""
        UPDATE $TABLE_NAME_DATA_SET
        SET $COLUMN_NAME_X_COUNT = :xCount
        WHERE $COLUMN_NAME_ITEM_ID = :id
    """)
    suspend fun setDataSetCount(
        id: Int, xCount: Int
    ) : Int
}