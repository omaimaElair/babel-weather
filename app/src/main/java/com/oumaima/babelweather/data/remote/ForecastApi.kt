package com.oumaima.babelweather.data.remote


import com.oumaima.babelweather.data.remote.dto.ForecastResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ForecastApi {
    @GET("forecast")
    suspend fun getWeatherByLocation(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = CURRENT_PARAMS,
        @Query("daily") daily: String = DAILY_PARAMS,
        @Query("forecast_days") forecastDays: Int = 5,
        @Query("timezone") timezone: String = "auto"
    ): ForecastResponse

}

private const val CURRENT_PARAMS =
    "temperature_2m,relative_humidity_2m,wind_speed_10m,pressure_msl,weather_code"

private const val DAILY_PARAMS =
    "weather_code,temperature_2m_max,temperature_2m_min"