package com.michaelrmossman.nzraildatasets.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.DataSetEntity
import com.michaelrmossman.nzraildatasets.data.FilterEntity
import com.michaelrmossman.nzraildatasets.data.LineCodeEntity
import com.michaelrmossman.nzraildatasets.data.SettingEntity
import com.michaelrmossman.nzraildatasets.util.FileUtils.unzipRawToFilesDir
import com.michaelrmossman.nzraildatasets.util.JSON_ZIP_RAW_RES_ID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        DataSetEntity::class,
        FilterEntity::class,
        LineCodeEntity::class,
        SettingEntity::class
    ],
    exportSchema = EXPORT_SCHEMA,
    version = DATABASE_VERSION
)
abstract class NZRDataSetsDatabase: RoomDatabase() {

    abstract fun dataSetDao() : DataSetDao
    abstract fun lineCodeDao(): LineCodeDao
    abstract fun settingDao() : SettingDao

    companion object {
        @Volatile
        private var instance: NZRDataSetsDatabase? = null

        fun getDatabase(context: Context): NZRDataSetsDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    NZRDataSetsDatabase::class.java,
                    DATABASE_FILE_NAME
                )
                .createFromAsset(DATABASE_IMPORT_NAME)
                //.fallbackToDestructiveMigration(false) // TODO
                .addCallback(object: Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Unzip the .geojson files on the I/O thread
                        CoroutineScope(Dispatchers.IO).launch {
                            unzipRawToFilesDir(context,JSON_ZIP_RAW_RES_ID)
                        }
                    }
                })
                .build()
                .also { instance = it}
            }
        }
    }
}