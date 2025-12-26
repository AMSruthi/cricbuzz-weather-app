package com.example.cricbuzzweatherforecastapp.ui.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel

@Composable
fun ForecastList(items: List<ForecastUiModel>) {
    LazyColumn {
        items(items) { item ->
            WeatherItem(item)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ForecastListPreview() {
    ForecastList(
        items = listOf(
            ForecastUiModel(
                dateText = "Mon, 18 Sep",
                condition = "Sunny",
                description = "Clear sky",
                minTemp = 24.0,
                maxTemp = 32.0,
                icon = "01d"
            ),
            ForecastUiModel(
                dateText = "Tue, 19 Sep",
                condition = "Clouds",
                description = "Few clouds",
                minTemp = 22.0,
                maxTemp = 29.0,
                icon = "02d"
            ),
            ForecastUiModel(
                dateText = "Wed, 20 Sep",
                condition = "Rain",
                description = "Light rain",
                minTemp = 21.0,
                maxTemp = 26.0,
                icon = "10d"
            )
        )
    )
}

