package com.oumaima.babelweather.data.repository

import android.util.Log
import com.oumaima.babelweather.data.mapper.toWeather
import com.oumaima.babelweather.data.remote.ForecastApi
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.domain.repository.WeatherRepository
import com.oumaima.babelweather.domain.util.Resource
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class DefaultWeatherRepository @Inject constructor(private val api: ForecastApi) :
    WeatherRepository {
    override suspend fun getWeatherByLocation(
        latitude: Double,
        longitude: Double
    ): Resource<Weather> {
        return try {
            val response = api.getWeatherByLocation(latitude, longitude)
            Resource.Success(response.toWeather())
        }
        catch (e: CancellationException){
            throw e
        }
        catch (e: Exception) {
            Log.e("WeatherRepoistory", "getWeatherByLocation failed",e )
            Resource.Error
        }

    }

}