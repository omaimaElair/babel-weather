package com.oumaima.babelweather.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponse(
    val current: CurrentDto,
    val daily: DailyDto
)

@Serializable
data class CurrentDto(
    @SerialName("temperature_2m")
    val temperature: Double,
    @SerialName("relative_humidity_2m")
    val humidity: Double,
    @SerialName("wind_speed_10m")
    val windSpeed: Double,
    @SerialName("pressure_msl")
    val pressure: Double,
    @SerialName("weather_code")
    val weatherCode: Int
)

@Serializable
data class DailyDto(
    val time: List<String>,
    @SerialName("weather_code")
    val weatherCode: List<Int>,
    @SerialName("temperature_2m_min")
    val temperatureMin: List<Double>,
    @SerialName("temperature_2m_max")
    val temperatureMax: List<Double>
)
