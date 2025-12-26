package com.example.cricbuzzweatherforecastapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cricbuzzweatherforecastapp.ui.components.EmptyWeatherState
import com.example.cricbuzzweatherforecastapp.ui.components.ForecastList
import com.example.cricbuzzweatherforecastapp.ui.model.ForecastUiModel
import com.example.cricbuzzweatherforecastapp.ui.state.WeatherUiState
import com.example.cricbuzzweatherforecastapp.ui.theme.DarkBlue
import com.example.cricbuzzweatherforecastapp.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    WeatherScreenContent(
        state = state,
        onFetchWeather = viewModel::fetchWeather
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreenContent(
    state: WeatherUiState,
    onFetchWeather: (String) -> Unit
) {
    var city by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather Forecast") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkBlue,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(20.dp)
        ) {

            TextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Enter your city") },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = DarkBlue,
                    unfocusedIndicatorColor = DarkBlue.copy(alpha = 0.6f),
                    focusedLabelColor = DarkBlue,
                    unfocusedLabelColor = DarkBlue.copy(alpha = 0.6f),
                    cursorColor = DarkBlue
                )
            )

            Button(
                onClick = { onFetchWeather(city) },
                modifier = Modifier.padding(top = 8.dp),
                shape = RoundedCornerShape(8.dp),
                enabled = state !is WeatherUiState.Loading && city.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkBlue,
                    contentColor = Color.White,
                    disabledContainerColor = DarkBlue.copy(alpha = 0.4f),
                    disabledContentColor = Color.White.copy(alpha = 0.7f)
                )
            ) {
                Text(
                    if (state is WeatherUiState.Loading) "Fetching..." else "Fetch Weather Data"
                )
            }


            Spacer(Modifier.height(16.dp))

            when (state) {
                is WeatherUiState.Initial ->
                    EmptyWeatherState()

                is WeatherUiState.Loading -> {
                    // Loader in button
                }

                is WeatherUiState.Success ->
                    ForecastList(state.data)

                is WeatherUiState.Error -> {

                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WeatherScreenPreview() {
    WeatherScreenContent(
        state = WeatherUiState.Success(
            data = listOf(
                ForecastUiModel(
                    dateText = "Mon, 18 Sep",
                    condition = "Sunny",
                    description = "Clear sky",
                    minTemp = 25.0,
                    maxTemp = 33.0,
                    icon = "01d"
                ),
                ForecastUiModel(
                    dateText = "Tue, 19 Sep",
                    condition = "Rain",
                    description = "Moderate rain",
                    minTemp = 22.0,
                    maxTemp = 27.0,
                    icon = "10d"
                )
            )
        ),
        onFetchWeather = {}
    )
}