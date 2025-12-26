package com.example.cricbuzzweatherforecastapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ForecastResponse(
    val list: List<ForecastDto>,
    val city: CityDto
)

data class ForecastDto(
    val dt: Long,
    val main: MainDto,
    val weather: List<WeatherDto>,
    val wind: WindDto?,
    val clouds: CloudsDto?,
    val rain: RainDto?
)

data class MainDto(
    val temp: Double,
    val feels_like: Double,
    val temp_min: Double,
    val temp_max: Double,
    val pressure: Int,
    val humidity: Int
)

data class WeatherDto(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)

data class WindDto(
    val speed: Double,
    val deg: Int
)

data class CloudsDto(val all: Int)

data class RainDto(
    @SerializedName("1h")
    val oneHour: Double?
)

data class CityDto(
    val name: String,
    val country: String
)

