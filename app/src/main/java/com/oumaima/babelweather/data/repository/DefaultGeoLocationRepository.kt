package com.oumaima.babelweather.data.repository

import android.util.Log
import com.oumaima.babelweather.data.mapper.toCities
import com.oumaima.babelweather.data.remote.GeocodingApi
import com.oumaima.babelweather.data.remote.dto.CityDto
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.repository.GeocodingRepository
import com.oumaima.babelweather.domain.util.Resource
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class DefaultGeocodingRepository @Inject constructor(private val api: GeocodingApi) :
    GeocodingRepository {
    override suspend fun searchForCity(name: String): Resource<List<City>> {
        return try {
            val response = api.searchForCity(name)
            Resource.Success(response.toCities())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("DefaultGeocodingRepository", "searchForCity failed", e)
            Resource.Error
        }

    }
}