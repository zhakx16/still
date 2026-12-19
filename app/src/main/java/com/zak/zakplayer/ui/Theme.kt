package com.zak.zakplayer.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Clean minimal dark (Zak's choice) — near-black background, white text,
// one green accent used sparingly (play button / progress).
private val DarkColors = darkColorScheme(
    primary = Color(0xFF1ED760),
    onPrimary = Color.Black,
    secondary = Color(0xFFB3B3B3),
    background = Color(0xFF0B0B0F),
    onBackground = Color.White,
    surface = Color(0xFF0B0B0F),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF17171C),
    onSurfaceVariant = Color(0xFFB3B3B3),
    outline = Color(0xFF2A2A32),
)

@Composable
fun ZakTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, content = content)
}
