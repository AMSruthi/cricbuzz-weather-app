package com.example.cricbuzzweatherforecastapp.ui.state

import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel

sealed class WeatherUiState {
    object Initial : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val data: List<ForecastUiModel>) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}