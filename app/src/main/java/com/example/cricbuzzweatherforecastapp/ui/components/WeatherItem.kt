package com.example.cricbuzzweatherforecastapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cricbuzzweatherforecastapp.data.mapper.formatDateFromSeconds
import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel

@Composable
fun WeatherItem(item: ForecastUiModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
        ) {
            AsyncImage(
                model = "https://openweathermap.org/img/wn/${item.icon}@2x.png",
                contentDescription = null,
                modifier = Modifier.padding(8.dp)
            )
        }

        Column(Modifier.padding(start = 12.dp)) {
            Text(
                text = item.dateText,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = item.condition,
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = item.description)
            Text(text = "Min ${item.minTemp}°  Max ${item.maxTemp}°")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherItemPreview() {
    WeatherItem(
        item = ForecastUiModel(
            dateText = formatDateFromSeconds(System.currentTimeMillis()),
            condition = "Rain",
            description = "Moderate rain",
            minTemp = 22.0,
            maxTemp = 28.0,
            icon = "10d"
        )
    )
}

