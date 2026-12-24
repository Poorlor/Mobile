package com.example.lab7.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ShopColors = lightColorScheme(
    primary = ShopInk,
    background = Color.White,
    surface = Color.White,
    onBackground = ShopInk,
    onSurface = ShopInk
)

@Composable
fun Lab7Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShopColors,
        typography = Typography,
        content = content
    )
}
