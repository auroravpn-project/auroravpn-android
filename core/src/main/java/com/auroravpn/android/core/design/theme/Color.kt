package com.auroravpn.android.core.design.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// 浅色色组
val LightColors = lightColorScheme(
    primary = Color(0xFF804825),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF804825),
    onPrimaryContainer = Color(0xFFFFFFFF),
    background = Color(0xFFF7F7F7),
    onBackground = Color(0xFF111111),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111111),
    onSurfaceVariant = Color(0xFF888888),
    outline = Color(0xFFD8D8D8)
)

// 深色色组
val DarkColors = darkColorScheme(
    primary = Color(0xFF804825),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF804825),
    onPrimaryContainer = Color(0xFFFFFFFF),
    background = Color(0xFF121212),
    onBackground = Color(0xFFEDEDED),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFEDEDED),
    onSurfaceVariant = Color(0xFFB0B0B0)
)

val ColorScheme.surfaceSemiTransparent: Color
    get() = this.surface.copy(alpha = 0.7f)

val ColorScheme.surfaceLightTransparent: Color
    get() = this.surface.copy(alpha = 0.3f)