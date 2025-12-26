package com.example.cricbuzzweatherforecastapp.ui.model

data class ForecastUiModel(
    val dateText: String,
    val condition: String,
    val description: String,
    val minTemp: Double,
    val maxTemp: Double,
    val icon: String
)