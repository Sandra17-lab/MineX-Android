package com.example.proyectominex.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VerdeMilitar,
    secondary = VerdeSalvia,
    tertiary = AmarilloPrecaucion
)

private val LightColorScheme = lightColorScheme(
    primary = VerdeMilitar,
    secondary = VerdeSalvia,
    tertiary = AmarilloPrecaucion
)

@Composable
fun ProyectoMineXTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}