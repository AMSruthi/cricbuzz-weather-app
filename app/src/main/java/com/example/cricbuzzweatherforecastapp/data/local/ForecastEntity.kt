package com.example.cricbuzzweatherforecastapp.data.local

import androidx.room.Entity

@Entity(
    tableName = "forecast",
    primaryKeys = ["city", "date"]
)
data class ForecastEntity(
    val date: Long,
    val city: String,
    val minTemp: Double,
    val maxTemp: Double,
    val condition: String,
    val description: String,
    val icon: String
)
