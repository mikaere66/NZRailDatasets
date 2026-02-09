package com.michaelrmossman.nzraildatasets.data

import android.content.Context
import com.michaelrmossman.nzraildatasets.database.NZRDataSetsDatabase
import com.michaelrmossman.nzraildatasets.model.Geometry
import com.michaelrmossman.nzraildatasets.network.NZRDataSetsApiService
import com.michaelrmossman.nzraildatasets.util.DEBUG_SHOW_RETROFIT_MESSAGES
import com.michaelrmossman.nzraildatasets.util.NZR_BASE_URL
import com.michaelrmossman.nzraildatasets.util.NZR_DATA_TYPE
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

interface AppContainer {

    val nzrDataSetsDb: NZRDataSetsDatabase

    val datasetRepository: DataSetRepository

    val networkRepository: NetworkRepository

    val settingRepository: SettingRepository
}

class DefaultAppContainer(context: Context): AppContainer {

    private val appModule = SerializersModule {
        polymorphic(Geometry::class) {
            subclass(Geometry.LineString::class)
            subclass(Geometry.MultiLine::class)
            subclass(Geometry.MultiPolygon::class)
            subclass(Geometry.Point::class)
            subclass(Geometry.Polygon::class)
            subclass(Geometry.Rings::class)
        }
    }
    private val json = Json {
        serializersModule = appModule
        ignoreUnknownKeys = false
    }
    @Suppress("KotlinConstantConditions")
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        when (DEBUG_SHOW_RETROFIT_MESSAGES) { // was BASIC | BODY | HEADERS
            true -> setLevel(HttpLoggingInterceptor.Level.BASIC)
            else -> setLevel(HttpLoggingInterceptor.Level.NONE)
        }
    }
    /* The above solution shows logcat messages similar to the previous
       Retrofit method, using setLogLevel(RestAdapter.LogLevel.FULL) */
    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30,TimeUnit.SECONDS)
        .writeTimeout(30,TimeUnit.SECONDS)
        .build()
    private val retrofit = Retrofit.Builder()
        .addConverterFactory(
            json.asConverterFactory(
                NZR_DATA_TYPE.toMediaType()
            )
        )
        .baseUrl(NZR_BASE_URL)
        .client(client)
        .build()
    private val retrofitService: NZRDataSetsApiService by lazy {
        retrofit.create(NZRDataSetsApiService::class.java)
    }

    override val nzrDataSetsDb = NZRDataSetsDatabase.getDatabase(context)

    override val datasetRepository: DataSetRepository by lazy {
        DataSetRepository(
            nzrDataSetsDb.dataSetDao(),
            nzrDataSetsDb.lineCodeDao(),
            nzrDataSetsDb.settingDao()
        )
    }

    override val networkRepository: NetworkRepository by lazy {
        NetworkRepository(retrofitService)
    }

    override val settingRepository: SettingRepository by lazy {
        SettingRepository(nzrDataSetsDb.settingDao())
    }
}