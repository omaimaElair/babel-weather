package com.oumaima.babelweather.domain.repository

import com.oumaima.babelweather.data.remote.dto.ForecastResponse
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.domain.util.Resource

interface WeatherRepository {
    suspend fun getWeatherByLocation(latitude: Double, longitude: Double): Resource<Weather>
}
