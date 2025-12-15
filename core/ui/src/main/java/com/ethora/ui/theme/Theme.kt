package com.ethora.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val DarkColorScheme = darkColorScheme(
    primary = AzureBlue80,
    onPrimary = AzureBlue20,
    primaryContainer = AzureBlue30,
    onPrimaryContainer = AzureBlue90,
    secondary = ElectricIndigo80,
    onSecondary = ElectricIndigo20,
    secondaryContainer = ElectricIndigo30,
    onSecondaryContainer = ElectricIndigo90,
    tertiary = TurquoiseSurf80,
    onTertiary = TurquoiseSurf20,
    tertiaryContainer = TurquoiseSurf30,
    onTertiaryContainer = TurquoiseSurf90,
)

private val LightColorScheme = lightColorScheme(
    primary = AzureBlue60,
    onPrimary = AzureBlue100,
    primaryContainer = AzureBlue90,
    onPrimaryContainer = AzureBlue10,
    secondary = ElectricIndigo25,
    onSecondary = ElectricIndigo100,
    secondaryContainer = ElectricIndigo90,
    onSecondaryContainer = ElectricIndigo10,
    tertiary = TurquoiseSurf60,
    onTertiary = ElectricIndigo100,
    tertiaryContainer = TurquoiseSurf90,
    onTertiaryContainer = TurquoiseSurf10,
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(value = LocalEdgeSpace provides EdgeSpace()) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = shapes,
            typography = Typography,
            content = content
        )
    }
}