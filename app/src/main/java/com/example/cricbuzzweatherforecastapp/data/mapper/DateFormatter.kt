package com.example.cricbuzzweatherforecastapp.data.mapper

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDateFromSeconds(timestamp: Long): String {
    val date = Date(timestamp * 1000)
    val formatter = SimpleDateFormat("EEE, dd MMM", Locale.getDefault())
    return formatter.format(date)
}
