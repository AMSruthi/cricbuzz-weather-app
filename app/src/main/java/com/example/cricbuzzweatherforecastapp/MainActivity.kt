package com.example.cricbuzzweatherforecastapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.example.cricbuzzweatherforecastapp.ui.screen.WeatherScreen
import com.example.cricbuzzweatherforecastapp.ui.theme.CricbuzzWeatherForecastAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            CricbuzzWeatherForecastAppTheme {
                WeatherScreen()
            }
        }
    }
}