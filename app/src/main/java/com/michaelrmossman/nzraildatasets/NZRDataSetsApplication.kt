package com.michaelrmossman.nzraildatasets

import android.app.Application
import com.michaelrmossman.nzraildatasets.R
import com.michaelrmossman.nzraildatasets.data.AppContainer
import com.michaelrmossman.nzraildatasets.data.DefaultAppContainer

class NZRDataSetsApplication: Application() {

    /* AppContainer instance, used to obtain dependencies */
    lateinit var container: AppContainer

    companion object {

        lateinit var instance: NZRDataSetsApplication
    }

    override fun onCreate() {
        super.onCreate()
        /* Returns: /storage/emulated/0/Android/data/com.michaelrmossman.nzraildatasets/files
        android.util.Log.d("HEY","${ this.getExternalFilesDir(null)?.absolutePath }") */

        container = DefaultAppContainer(applicationContext)

        instance = this
    }
}