package com.oumaima.babelweather.ui.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oumaima.babelweather.domain.repository.WeatherRepository
import com.oumaima.babelweather.domain.util.Resource
import com.oumaima.babelweather.ui.weather.WeatherUiState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(private val repository: WeatherRepository) :
    ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun getWeatherByLocation(latitude: Double, longitude: Double) {
        _uiState.value = Loading
        viewModelScope.launch {
            when (val response = repository.getWeatherByLocation(latitude, longitude)) {
                is Resource.Success -> _uiState.value = Success(response.data)
                is Resource.Error -> _uiState.value = Error
            }
        }
    }
}