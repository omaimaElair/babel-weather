package com.oumaima.babelweather.ui.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oumaima.babelweather.domain.repository.CityRepository
import com.oumaima.babelweather.domain.repository.WeatherRepository
import com.oumaima.babelweather.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val cityRepository: CityRepository,
    private val weatherRepository: WeatherRepository
) : ViewModel() {

    private val cityId: Int = checkNotNull(savedStateHandle["cityId"])

    private val _uiState =
        MutableStateFlow<DetailUiState>(DetailUiState.Loading)

    val uiState = _uiState.asStateFlow()

    init {
        loadWeather()
    }

    private fun loadWeather() {
        viewModelScope.launch {
            val city = cityRepository.getCityById(cityId)
            if (city == null) {
                _uiState.value = DetailUiState.Error
                return@launch
            }

            when (
                val result = weatherRepository.getWeatherByLocation(
                    city.latitude,
                    city.longitude
                )
            ) {
                is Resource.Success -> {
                    _uiState.value = DetailUiState.Success(
                        city = city,
                        weather = result.data
                    )
                }

                Resource.Error -> {
                    _uiState.value = DetailUiState.Error
                }
            }
        }
    }
}