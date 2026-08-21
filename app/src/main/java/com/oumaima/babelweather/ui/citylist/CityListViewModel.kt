package com.oumaima.babelweather.ui.citylist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oumaima.babelweather.domain.model.City
import com.oumaima.babelweather.domain.model.CityForecast
import com.oumaima.babelweather.domain.model.Weather
import com.oumaima.babelweather.domain.repository.CityRepository
import com.oumaima.babelweather.domain.repository.GeocodingRepository
import com.oumaima.babelweather.domain.repository.WeatherRepository
import com.oumaima.babelweather.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class CityListViewModel @Inject constructor(
    private val cityRepository: CityRepository,
    private val weatherRepository: WeatherRepository,
    private val geocodingRepository: GeocodingRepository
) : ViewModel() {
    private val cities: StateFlow<List<City>> = cityRepository.getCities()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    private val _weatherByCityId =
        MutableStateFlow<Map<Int, Weather?>>(emptyMap())
    private val _isRefreshing = MutableStateFlow(false)
    private val _citySearchQuery: MutableStateFlow<String> = MutableStateFlow("")
    val citySearchQuery: StateFlow<String> = _citySearchQuery.asStateFlow()

    private val isFirstCall:MutableStateFlow<Boolean> = MutableStateFlow(true)

    init {
        loadInitialWeather()
    }

    val uiState = combine(
        cities,
        _weatherByCityId,
        _isRefreshing,
        _citySearchQuery,
        isFirstCall

    ) { cities, weatherMap, isRefreshing, searchQuery,isFirstCall ->
        if(isFirstCall){
            return@combine CityListUiState.Loading
        }
        val filteredCities =
            if (searchQuery.isNotEmpty()) cities.filter { city ->
                city.name.contains(
                    searchQuery,
                    ignoreCase = true
                )
            } else cities
        CityListUiState.Success(
            cities = filteredCities.map { city ->
                CityForecast(
                    city = city,
                    weather = weatherMap[city.id]
                )
            },
            isRefreshing = isRefreshing
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        CityListUiState.Loading
    )


    private fun loadInitialWeather() {
        viewModelScope.launch {
            val initialCities = cities.first { it.isNotEmpty() }
            getCitiesWeather(initialCities)
            isFirstCall.value=false
        }
    }

    private suspend fun getCitiesWeather(cities: List<City>) = supervisorScope {
        cities.map { city ->
            async {
                val weather = when (
                    val response = weatherRepository.getWeatherByLocation(
                        city.latitude,
                        city.longitude
                    )
                ) {
                    is Resource.Success -> response.data
                    Resource.Error -> null
                }

                city.id to weather

            }
        }.awaitAll()
            .toMap()
            .also { result ->
                _weatherByCityId.value = result
            }
    }


    fun refresh() {
        if (_isRefreshing.value) return
        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                val currentCities = cities.value
                val refreshedWeather = getCitiesWeather(currentCities)
                _weatherByCityId.update { currentWeather ->
                    currentWeather + refreshedWeather
                }
            } finally {
                _isRefreshing.value = false
            }
        }
    }


    fun deleteCity(id: Int) {
        viewModelScope.launch {
            cityRepository.deleteCity(id)
        }
        _weatherByCityId.update {
            it - id
        }
    }

    fun addCity(city: City) {
        viewModelScope.launch {
            val response = weatherRepository.getWeatherByLocation(city.latitude, city.longitude)
            val wetaher = when (response) {
                is Resource.Error -> null
                is Resource.Success -> response.data
            }
            _weatherByCityId.update {
                it + (city.id to wetaher)
            }
            cityRepository.addCity(city)
        }
    }


    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery


    @OptIn(ExperimentalCoroutinesApi::class)
    val geoState: StateFlow<GeoUiState> =
        _searchQuery.map { it.trim() }.distinctUntilChanged().transformLatest { query ->
            if (query.length >= 3) {
                delay(300.milliseconds)
                emit(GeoUiState.Loading)
                when (val response = geocodingRepository.searchForCity(query)) {
                    Resource.Error -> emit(GeoUiState.Error)
                    is Resource.Success -> emit(GeoUiState.Success(response.data))
                }
            } else {
                emit(GeoUiState.Idle)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GeoUiState.Idle)

    fun queryChanged(query: String) {
        _searchQuery.value = query
    }

    fun clearSearch() {
        _searchQuery.value = ""
    }

    fun onCitySearchqueryChanged(query: String) {
        _citySearchQuery.value = query.trim()
    }
}