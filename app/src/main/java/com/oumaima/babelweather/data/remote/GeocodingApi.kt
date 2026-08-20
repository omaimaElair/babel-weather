package com.oumaima.babelweather.data.remote

import com.oumaima.babelweather.data.remote.dto.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {
    @GET("search")
    suspend fun searchForCity(
        @Query("name") name: String
    ): SearchResponse
}