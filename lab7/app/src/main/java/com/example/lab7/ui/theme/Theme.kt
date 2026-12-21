package com.example.lab7.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = DashboardRed,
    background = DashboardBackground,
    surface = DashboardBackground,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun Lab7Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
