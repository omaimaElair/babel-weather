package com.oumaima.babelweather.domain.repository

import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.util.Resource

interface GeocodingRepository {
    suspend fun searchForCity(name:String): Resource<List<City>>
}