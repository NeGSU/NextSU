package com.senzaproject.nextsu.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = NextSuBlue,
    onPrimary = NextSuSurfaceLight,
    background = NextSuSurfaceLight,
    surface = NextSuSurfaceLight,
)

private val DarkColors = darkColorScheme(
    primary = NextSuBlueDark,
    onPrimary = NextSuNavy,
    background = NextSuSurfaceDark,
    surface = NextSuSurfaceDark,
)

@Composable
fun NextSUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = NextSuTypography,
        content = content,
    )
}
