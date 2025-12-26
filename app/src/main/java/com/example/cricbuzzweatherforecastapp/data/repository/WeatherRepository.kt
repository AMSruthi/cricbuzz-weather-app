package com.example.cricbuzzweatherforecastapp.data.repository

import com.example.cricbuzzweatherforecastapp.data.local.ForecastDao
import com.example.cricbuzzweatherforecastapp.data.local.ForecastEntity
import com.example.cricbuzzweatherforecastapp.data.mapper.toUiModel
import com.example.cricbuzzweatherforecastapp.data.remote.WeatherApi
import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val api: WeatherApi,
    private val dao: ForecastDao
) {
    fun getForecast(city: String): Flow<List<ForecastUiModel>> {
        val normalizedCity = normalizeCity(city)

        return dao.getForecast(normalizedCity)
            .map { entities ->
                entities.map { entity ->
                    entity.toUiModel()
                }
            }
    }


    suspend fun refreshForecast(city: String) {
        val normalizedCity = normalizeCity(city)

        val response = api.getForecast(
            city = city,
            apiKey = "1e00d425618563b47e23250bbed85fb4"
        )

        val entities = response.list
            .groupBy { it.dt / 86400 }
            .values
            .take(3)
            .map {
                val minTemp = it.minOf { f -> f.main.temp_min }
                val maxTemp = it.maxOf { f -> f.main.temp_max }
                val weather = it.first().weather.first()

                ForecastEntity(
                    date = it.first().dt,
                    city = normalizedCity,
                    minTemp = minTemp,
                    maxTemp = maxTemp,
                    condition = weather.main,
                    description = weather.description,
                    icon = weather.icon
                )
            }

        dao.clearCity(normalizedCity)
        dao.insertAll(entities)
    }

    private fun normalizeCity(city: String) =
        city.trim().lowercase()

}
