package com.example.cricbuzzweatherforecastapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cricbuzzweatherforecastapp.data.repository.WeatherRepository
import com.example.cricbuzzweatherforecastapp.ui.state.WeatherUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<WeatherUiState>(WeatherUiState.Initial)
    val state: StateFlow<WeatherUiState> = _state

    fun fetchWeather(city: String) {
        repository.getForecast(city)
            .onEach { list ->

                _state.value = WeatherUiState.Success(list)
            }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            try {
                _state.value = WeatherUiState.Loading
                repository.refreshForecast(city)
            } catch (e: Exception) {
                if (_state.value !is WeatherUiState.Success) {
                    _state.value =
                        WeatherUiState.Error("Offline mode: showing cached data")
                }
            }
        }
    }
}