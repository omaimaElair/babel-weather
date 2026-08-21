package com.oumaima.babelweather.ui.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.ui.theme.PrimaryText
import com.oumaima.babelweather.ui.theme.SecondaryText
import com.oumaima.babelweather.ui.toIconRes
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oumaima.babelweather.domain.model.DailyWeather
import com.oumaima.babelweather.ui.common.toStringDate


@Composable
fun WeatherDetailScreen(
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    when (val uiState = state) {
        DetailUiState.Loading -> {
            CircularProgressIndicator()
        }

        DetailUiState.Error -> {
            Text("Weather unavailable")
        }

        is DetailUiState.Success -> {
            WeatherDetails(
                city = uiState.city,
                weather = uiState.weather
            )
        }
    }
}

@Composable
private fun WeatherDetails(
    city: City,
    weather: Weather
) {
    val location =
        if (city.admin != null) {
            "${city.admin}, ${city.country}"
        } else {
            city.country
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = city.name,
            color = PrimaryText,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = location,
            color = SecondaryText,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            weather.state.toIconRes()?.let { icon ->
                Image(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(90.dp)
                )
            }

            Spacer(Modifier.width(16.dp))

            Text(
                text = "${weather.temperature.toInt()}°",
                color = PrimaryText,
                fontSize = 56.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            WeatherInfo(
                label = "Humidity",
                value = "${weather.humidity.toInt()}%"
            )

            WeatherInfo(
                label = "Wind",
                value = "${weather.windSpeed.toInt()} km/h"
            )

            WeatherInfo(
                label = "Pressure",
                value = "${weather.pressure.toInt()} hPa"
            )
        }

        Spacer(Modifier.height(28.dp))

        Text(
            text = "5-day forecast",
            color = PrimaryText,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(weather.dailyWeather) { day ->
                DailyForecastRow(day)
            }
        }
    }
}


@Composable
private fun WeatherInfo(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = PrimaryText,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            text = label,
            color = SecondaryText,
            fontSize = 13.sp
        )
    }
}

@Composable
private fun DailyForecastRow(
    day: DailyWeather
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = day.date.toStringDate(),
            modifier = Modifier.weight(1f),
            color = PrimaryText
        )

        day.state.toIconRes()?.let { icon ->
            Image(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(Modifier.width(12.dp))

        Text(
            text = "${day.temperatureMax.toInt()}° / ${day.temperatureMin.toInt()}°",
            color = SecondaryText
        )
    }
}