package com.school3.helper.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    secondary = TealSecondary,
    background = WarmSurfaceLight,
    surface = CardSurfaceLight
)

private val DarkColors = darkColorScheme(
    primary = BluePrimaryDark,
    secondary = TealSecondaryDark,
    background = WarmSurfaceDark,
    surface = CardSurfaceDark
)

@Composable
fun School3HelperTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
