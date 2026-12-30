package com.example.eventmuseindividual.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EventMuseColorScheme = lightColorScheme(
    primary = Purple,
    onPrimary = Ink,
    secondary = PurpleDark,
    background = Color.White,
    surface = Color.White,
    onBackground = Ink,
    onSurface = Ink
)

@Composable
fun EventMuseIndividualTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EventMuseColorScheme,
        typography = Typography,
        content = content
    )
}