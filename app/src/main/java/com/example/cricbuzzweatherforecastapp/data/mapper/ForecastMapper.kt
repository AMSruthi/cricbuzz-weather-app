package com.example.cricbuzzweatherforecastapp.data.mapper

import com.example.cricbuzzweatherforecastapp.data.local.ForecastEntity
import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel

fun ForecastEntity.toUiModel(): ForecastUiModel =
    ForecastUiModel(
        dateText = formatDateFromSeconds(date),
        condition = condition,
        description = description,
        minTemp = minTemp,
        maxTemp = maxTemp,
        icon = icon
    )
