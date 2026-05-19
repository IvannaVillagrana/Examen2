package com.example.examen2.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary             = Red700,
    onPrimary           = Color.White,
    primaryContainer    = RedContainer,
    onPrimaryContainer  = Red900,
    secondary           = Amber700,
    onSecondary         = DarkBrown,
    secondaryContainer  = AmberLight,
    onSecondaryContainer = DarkBrown,
    background          = Cream,
    surface             = Color.White,
    onBackground        = DarkBrown,
    onSurface           = DarkBrown,
)

private val DarkColorScheme = darkColorScheme(
    primary             = RedLight,
    onPrimary           = Color(0xFF601010),
    primaryContainer    = Red900,
    onPrimaryContainer  = RedContainer,
    secondary           = AmberDark,
    onSecondary         = DarkBrown,
    background          = DarkSurface,
    surface             = Color(0xFF2C1200),
    onBackground        = Color(0xFFFFF8E1),
    onSurface           = Color(0xFFFFF8E1),
)

@Composable
fun Examen2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
