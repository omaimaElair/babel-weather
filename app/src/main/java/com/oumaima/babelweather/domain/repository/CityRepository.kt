package com.oumaima.babelweather.domain.repository

import com.oumaima.babelweather.domain.model.City
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    fun getCities(): Flow<List<City>>
    suspend fun addCity(city: City)
    suspend fun deleteCity(id: Int)

    suspend fun getCityById(id: Int):City?

}