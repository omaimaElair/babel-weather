package com.oumaima.babelweather.ui.citylist

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.model.CityForecast
import com.oumaima.babelweather.domain.model.DailyWeather
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.domain.model.WeatherState
import com.oumaima.babelweather.ui.toIconRes
import java.time.LocalDate
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.oumaima.babelweather.ui.common.toStringDate
import com.oumaima.babelweather.ui.theme.PrimaryText
import com.oumaima.babelweather.ui.theme.SecondaryText
import com.oumaima.babelweather.ui.theme.WeatherCardBackground
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.oumaima.babelweather.R

@Composable
fun CityListScreen(
    viewModel: CityListViewModel = hiltViewModel(),
    onCityClicked: (id: Int) -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchState by viewModel.geoState.collectAsStateWithLifecycle()
    val citySearchQuery by viewModel.citySearchQuery.collectAsStateWithLifecycle()
    var showAddCitySheet by rememberSaveable {
        mutableStateOf(false)
    }
    Box(
        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {

        when (val uiState = state) {
            CityListUiState.Loading -> {
                CircularProgressIndicator()
            }

            CityListUiState.Error -> {}
            is CityListUiState.Success -> CityList(
                uiState.cities,
                uiState.isRefreshing,
                viewModel::refresh,
                viewModel::deleteCity,
                onCityClicked,
                citySearchQuery,
                viewModel::onCitySearchqueryChanged
            )
        }
        FloatingActionButton(
            onClick = {
                showAddCitySheet = true
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("+")
        }
    }
    if (showAddCitySheet) {
        AddCitySheet(
            query = query,
            searchState = searchState,
            onQueryChanged = viewModel::queryChanged,
            onAddCity = {
                viewModel.addCity(it)
                viewModel.clearSearch()
                showAddCitySheet = false
            },
            onDismiss = {
                showAddCitySheet = false
                viewModel.clearSearch()
            }
        )
    }
}

@Composable
fun CityList(
    cities: List<CityForecast>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onDeleteCity: (city: Int) -> Unit,
    onCityClicked: (id: Int) -> Unit, searchQuery: String,
    onValueChange: (String) -> Unit
) {
    Column {
        TextField(searchQuery, onValueChange = onValueChange, Modifier.fillMaxWidth(),label ={ Text(stringResource(
            R.string.search_city
        ))})
        PullToRefreshBox(
            isRefreshing = isRefreshing, onRefresh = onRefresh, modifier = Modifier.fillMaxSize()
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                if (cities.isNotEmpty()) {
                    items(cities, key = { it.city.id }) { city ->
                        CityCard(city, { onCityClicked(city.city.id) }, onDeleteCity)
                    }
                } else {
                    item {
                        Text(
                            text = stringResource(R.string.no_cities_found),
                            color = SecondaryText
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun CityCard(
    cityForecast: CityForecast, onCityClick: (city: Int) -> Unit, onDeleteCity: (id: Int) -> Unit
) {
    val city = cityForecast.city
    val weather = cityForecast.weather
    val today = weather?.dailyWeather?.firstOrNull()
    val location = if (city.admin != null) "${city.admin}, ${city.country}" else city.country
    Card(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = { onCityClick(city.id) }),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = WeatherCardBackground
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 10.dp, vertical = 10.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = city.name,
                    color = PrimaryText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )


                Spacer(Modifier.height(4.dp))

                Text(
                    text = location, color = SecondaryText, fontSize = 15.sp
                )

                Spacer(Modifier.height(3.dp))
                today?.date?.let {
                    Text(
                        text = it.toStringDate(), color = SecondaryText, fontSize = 14.sp
                    )
                }

            }
            if (weather != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    weather.state.toIconRes()?.let {
                        Column(horizontalAlignment = Alignment.CenterHorizontally){
                        Image(
                            painter = painterResource(it),
                            contentDescription = null,
                            modifier = Modifier.size(50.dp)
                        )
                            Text(text=weather.state.name.lowercase(), color = PrimaryText, fontSize = 12.sp)

                        }


                    }
                    Spacer(Modifier.width(5.dp))
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "${weather.temperature.toInt()}°",
                            color = PrimaryText,
                            fontSize = 38.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        today?.let {
                            Text(
                                text = "${it.temperatureMin.toInt()}° / ${it.temperatureMax.toInt()}°",
                                color = SecondaryText,
                                fontSize = 16.sp
                            )
                        }

                    }
                }
            } else {
                Text(color = PrimaryText, text = stringResource(R.string.weather_unavailable))
            }
            IconButton(
                onClick = { onDeleteCity(city.id) }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete city",
                    tint = SecondaryText
                )
            }
        }

    }
}

@Preview(showSystemUi = true, showBackground = true, backgroundColor = 0xFF090909)
@Composable
fun CityCardPreview(@PreviewParameter(CityForecastPreviewProvider::class) cityForecast: CityForecast) {
    CityCard(cityForecast, {}, {})
}

class CityForecastPreviewProvider : PreviewParameterProvider<CityForecast> {

    override val values = sequenceOf(
        CityForecast(
            city = City(
                id = 2548885,
                name = "Fes",
                latitude = 34.03313,
                longitude = -5.00028,
                country = "Morocco",
                countryCode = "MA",
                admin = "Fes-Meknes"
            ), weather = Weather(
                temperature = 27.0,
                state = WeatherState.CLEAR,
                humidity = 35.0,
                windSpeed = 12.0,
                pressure = 1015.0,
                dailyWeather = listOf(
                    DailyWeather(
                        date = LocalDate.now(),
                        state = WeatherState.CLEAR,
                        temperatureMin = 16.0,
                        temperatureMax = 31.0
                    )
                )
            )
        ), CityForecast(
            city = City(
                id = 2553604,
                name = "Casablanca",
                latitude = 33.5731,
                longitude = -7.5898,
                country = "Morocco",
                countryCode = "MA",
                admin = "Casablanca-Settat"
            ), weather = null
        )
    )
}


