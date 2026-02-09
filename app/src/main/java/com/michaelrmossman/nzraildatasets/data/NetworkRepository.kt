package com.michaelrmossman.nzraildatasets.data

import android.content.Context
import com.michaelrmossman.nzraildatasets.model.FeatureCollection
import com.michaelrmossman.nzraildatasets.network.NZRDataSetsApiService
import com.michaelrmossman.nzraildatasets.network.UrlResponse
import com.michaelrmossman.nzraildatasets.util.NZR_FORMAT_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_OBJECT_ID
import com.michaelrmossman.nzraildatasets.util.NZR_OUT_F_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_OUT_SR_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_WHERE_VAL
import com.michaelrmossman.nzraildatasets.util.FeatureCollectionDataSerializer
import java.io.File
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.io.path.Path
import kotlin.io.path.deleteIfExists

class NetworkRepository(
    private val apiService: NZRDataSetsApiService
) {

    companion object { const val TAG = "NetworkRepository" }

    fun getCollectionCount(
        callback: (UrlResponse) -> Unit,
        resId: String,
        resLayer: Int
    ) {
        val call = apiService.getCollectionCount(
            resId = resId,
            resLayer = resLayer,
            outFields = NZR_OUT_F_VAL,
            where = NZR_WHERE_VAL,
            countOnly = true,
            format = NZR_FORMAT_VAL
        )
        call.enqueue(object: Callback<FeatureCollection> {
            override fun onResponse(
                call:     Call<FeatureCollection>,
                response: Response<FeatureCollection>
            ) {
                if (response.errorBody() != null) {
                    callback(
                        UrlResponse(
                            responseCode = response.code()
                        )
                    )

                } else if (response.isSuccessful) {

                    response.body()?.let { responseBody ->
                        callback(
                            UrlResponse(
                                collection = responseBody,
                                responseCode = response.code()
                            )
                        )
                    }
                }
            }

            override fun onFailure(
                call: Call<FeatureCollection>,
                throwable: Throwable
            ) {
                callback(UrlResponse(responseCode = 0))
                println(throwable)
            }
        })
    }

    fun getFeatureCollection(
        callback: (UrlResponse) -> Unit,
        context: Context,
        filename: String,
        limit: Int,
        offset: Int,
        resId: String,
        resLayer: Int,
        updateDataset: Boolean
    ) {
        val call = apiService.getFeatureCollection(
            resId = resId,
            resLayer = resLayer,
            outFields = NZR_OUT_F_VAL,
            where = NZR_WHERE_VAL,
            format = NZR_FORMAT_VAL,
            geometry = false,
            limit = limit,
            offset = offset
        )
        call.enqueue(object: Callback<FeatureCollection> {
            override fun onResponse(
                call:     Call<FeatureCollection>,
                response: Response<FeatureCollection>
            ) {
                if (response.errorBody() != null) {
                    callback(
                        UrlResponse(
                            responseCode = response.code(),
                            responseMessage =
                                response.errorBody()?.toString()
                        )
                    )

                } else if (response.isSuccessful) {

                    response.body()?.let { responseBody ->

                        if (updateDataset) {
                            val file = File(context.filesDir,filename)
                            Path(file.absolutePath).deleteIfExists()
                        }

                        val serializer =
                            FeatureCollectionDataSerializer(context)
                        val existingCollection =
                            serializer.deserializeFeatureCollectionFromFile(
                                filename = filename
                            )
                        serializer.serializeFeatureCollectionToFile(
                            collection = when (existingCollection) {
                                null -> responseBody
                                else -> {
                                    val existingFeatures =
                                        existingCollection.features
                                    FeatureCollection(
                                        crs = existingCollection.crs,
                                        existingFeatures.plus(
                                            responseBody.features
                                        )
                                    )
                                }
                            },
                            filename = filename
                        )

                        callback(
                            UrlResponse(
                                collection = responseBody,
                                responseCode = response.code()
                            )
                        )
                    }

                } else {
                    callback(
                        UrlResponse(
                            responseCode = response.code()
                        )
                    )
                }
            }

            override fun onFailure(
                call: Call<FeatureCollection>, throwable: Throwable
            ) {
                callback(UrlResponse(
                    responseMessage = throwable.message,
                    responseCode = 0)
                )
                println(throwable)
            }
        })
    }

    fun getGeometryByObjectId(
        callback: (UrlResponse) -> Unit,
        objectId: String,
        outFields: String,
        resId: String,
        resLayer: Int
    ) {
        val call = apiService.getGeometryByObjectId(
            resId = resId,
            resLayer = resLayer,
            outFields = outFields,
            where = "$NZR_OBJECT_ID=$objectId",
            format = NZR_FORMAT_VAL,
            geometry = true,
            outSR = NZR_OUT_SR_VAL
        )
        call.enqueue(object: Callback<FeatureCollection> {
            override fun onResponse(
                call:     Call<FeatureCollection>,
                response: Response<FeatureCollection>
            ) {
                if (response.isSuccessful) {

                    response.body()?.let { responseBody ->
                        callback(
                            UrlResponse(
                                collection = responseBody,
                                responseCode = response.code()
                            )
                        )
                    }
                }
            }

            override fun onFailure(
                call: Call<FeatureCollection>, throwable: Throwable
            ) {
                callback(UrlResponse(responseCode = 0))
                println(throwable)
            }
        })
    }

    fun getGeometryByUniqueType(
        callback: (UrlResponse) -> Unit,
        limit: Int,
        offset: Int,
        outFields: String,
        resId: String,
        resLayer: Int,
        type: String,
        uniqueType: String?
    ) {
        val call = apiService.getGeometryByUniqueType(
            resId = resId,
            resLayer = resLayer,
            outFields = outFields,
            where = "$type='$uniqueType'",
            format = NZR_FORMAT_VAL,
            geometry = true,
            outSR = NZR_OUT_SR_VAL,
            limit = limit,
            offset = offset
        )
        call.enqueue(object: Callback<FeatureCollection> {
            override fun onResponse(
                call:     Call<FeatureCollection>,
                response: Response<FeatureCollection>
            ) {
                if (response.isSuccessful) {

                    response.body()?.let { responseBody ->
                        callback(
                            UrlResponse(
                                collection = responseBody,
                                responseCode = response.code()
                            )
                        )
                    }
                }
            }

            override fun onFailure(
                call: Call<FeatureCollection>, throwable: Throwable
            ) {
                callback(UrlResponse(responseCode = 0))
                println(throwable)
            }
        })
    }
}