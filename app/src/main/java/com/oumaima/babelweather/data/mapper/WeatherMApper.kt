package com.oumaima.babelweather.data.mapper

import com.oumaima.babelweather.data.mapper.codeToState
import com.oumaima.babelweather.data.remote.dto.DailyDto
import com.oumaima.babelweather.data.remote.dto.ForecastResponse
import com.oumaima.babelweather.domain.model.DailyWeather
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.domain.model.WeatherState
import java.time.LocalDate

fun ForecastResponse.toWeather(): Weather {
    return Weather(
        temperature = current.temperature,
        state = codeToState(current.weatherCode),
        humidity = current.humidity,
        windSpeed = current.windSpeed,
        pressure = current.pressure,
        dailyWeather = daily.toDailyWeather()
    )
}

fun DailyDto.toDailyWeather(): List<DailyWeather> {
    val minSize = minOf(time.size, weatherCode.size, temperatureMin.size, temperatureMax.size)
    return List(minSize) { index ->
        DailyWeather(
            date = LocalDate.parse(time[index]),
            state = codeToState(weatherCode[index]),
            temperatureMin = temperatureMin[index],
            temperatureMax = temperatureMax[index]
        )
    }
}

fun codeToState(code: Int?): WeatherState {
    return when (code) {
        0 -> WeatherState.CLEAR_SKY
        1, 2, 3 -> WeatherState.MAINLY_CLEAR_OR_CLOUDY
        45, 48 -> WeatherState.FOG
        51, 53, 55 -> WeatherState.DRIZZLE
        56, 57 -> WeatherState.FREEZING_DRIZZLE
        61, 63, 65 -> WeatherState.RAIN
        66, 67 -> WeatherState.FREEZING_RAIN
        71, 73, 75 -> WeatherState.SNOW_FALL
        77 -> WeatherState.SNOW_GRAINS
        80, 81, 82 -> WeatherState.RAIN_SHOWERS
        85, 86 -> WeatherState.SNOW_SHOWERS
        95 -> WeatherState.THUNDERSTORM
        96, 99 -> WeatherState.THUNDERSTORM_WITH_HAIL
        else -> WeatherState.UNKNOWN
    }
}
