package com.finora.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Palet ala BRImo: biru BRI sebagai warna utama.
// Bukan aset/logo BRI, hanya inspirasi warna dan tata letak.
private val BriPrimary = Color(0xFF00529C)
private val BriDark = Color(0xFF003D7A)
private val BriDeep = Color(0xFF002E5E)
private val BriLightBackground = Color(0xFFF2F6FB)
private val BriDarkBackground = Color(0xFF0A1F33)
private val BriDarkSurface = Color(0xFF122E4A)

private val LightColors = lightColorScheme(
    primary = BriPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE9F5),
    onPrimaryContainer = BriDark,
    secondary = BriDark,
    onSecondary = Color.White,
    background = BriLightBackground,
    onBackground = Color(0xFF0F2A44),
    surface = Color.White,
    onSurface = Color(0xFF0F2A44),
    surfaceVariant = Color(0xFFE8EEF5),
    onSurfaceVariant = Color(0xFF5B6B7F),
    error = Color(0xFFEF4444)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF7AB8E8),
    onPrimary = BriDeep,
    primaryContainer = BriDark,
    onPrimaryContainer = Color(0xFFDCE9F5),
    secondary = Color(0xFF7AB8E8),
    onSecondary = BriDeep,
    background = BriDarkBackground,
    onBackground = Color(0xFFF2F6FB),
    surface = BriDarkSurface,
    onSurface = Color(0xFFF2F6FB),
    surfaceVariant = Color(0xFF1B3A5C),
    onSurfaceVariant = Color(0xFFB9C9DB),
    error = Color(0xFFF87171)
)

@Composable
fun FinoraTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
