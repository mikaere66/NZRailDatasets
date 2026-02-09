package com.michaelrmossman.nzraildatasets.network

import com.michaelrmossman.nzraildatasets.model.FeatureCollection
import com.michaelrmossman.nzraildatasets.util.NZR_BASE_PATH
import com.michaelrmossman.nzraildatasets.util.NZR_COUNT_ONLY
import com.michaelrmossman.nzraildatasets.util.NZR_FEATURE
import com.michaelrmossman.nzraildatasets.util.NZR_FORMAT
import com.michaelrmossman.nzraildatasets.util.NZR_GEOMETRY
import com.michaelrmossman.nzraildatasets.util.NZR_LAYER_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_LIMIT_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_OFFSET_VAL
import com.michaelrmossman.nzraildatasets.util.NZR_OUTFIELDS
import com.michaelrmossman.nzraildatasets.util.NZR_OUT_S_R
import com.michaelrmossman.nzraildatasets.util.NZR_WHERE
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface NZRDataSetsApiService {

    @GET(NZR_BASE_PATH)
    fun getCollectionCount(
        @Path (NZR_FEATURE)   resId: String,
        @Path (NZR_LAYER_VAL) resLayer: Int,
        @Query(NZR_OUTFIELDS) outFields: String,
        @Query(NZR_WHERE)     where: String,
        @Query(NZR_COUNT_ONLY)countOnly: Boolean,
        @Query(NZR_FORMAT)    format: String
    ) : Call<FeatureCollection>

    @GET(NZR_BASE_PATH)
    fun getFeatureCollection(
        @Path (NZR_FEATURE)   resId: String,
        @Path (NZR_LAYER_VAL) resLayer: Int,
        @Query(NZR_OUTFIELDS) outFields: String,
        @Query(NZR_WHERE)     where: String,
        @Query(NZR_FORMAT)    format: String,
        @Query(NZR_GEOMETRY)  geometry: Boolean,
        @Query(NZR_LIMIT_VAL) limit: Int,
        @Query(NZR_OFFSET_VAL)offset: Int
    ) : Call<FeatureCollection>

    @GET(NZR_BASE_PATH)
    fun getGeometryByObjectId(
        @Path (NZR_FEATURE)   resId: String,
        @Path (NZR_LAYER_VAL) resLayer: Int,
        @Query(NZR_OUTFIELDS) outFields: String,
        @Query(NZR_WHERE)     where: String,
        @Query(NZR_FORMAT)    format: String,
        @Query(NZR_GEOMETRY)  geometry: Boolean,
        @Query(NZR_OUT_S_R)   outSR: Int
    ) : Call<FeatureCollection>

    @GET(NZR_BASE_PATH)
    fun getGeometryByUniqueType(
        @Path (NZR_FEATURE)   resId: String,
        @Path (NZR_LAYER_VAL) resLayer: Int,
        @Query(NZR_OUTFIELDS) outFields: String,
        @Query(NZR_WHERE)     where: String,
        @Query(NZR_FORMAT)    format: String,
        @Query(NZR_GEOMETRY)  geometry: Boolean,
        @Query(NZR_OUT_S_R)   outSR: Int,
        @Query(NZR_LIMIT_VAL) limit: Int,
        @Query(NZR_OFFSET_VAL)offset: Int
    ) : Call<FeatureCollection>
}