package com.fnmusic.tv.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.tv.material3.LocalContentColor
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme

object FnColors {
    val Background = Color(0xFF0E1013)
    val Surface = Color(0xFF16191F)
    val SurfaceElevated = Color(0xFF1B1F26)
    val Text = Color(0xFFF5F3EE)
    val Muted = Color(0xFFA8ACB5)
    val Coral = Color(0xFFFF7657)
    val CoralBright = Color(0xFFFF8A6E)
    val FocusFill = lerp(Coral, Surface, 0.32f)
    val Teal = Color(0xFF55C5A5)
    val Warning = Color(0xFFE8C36A)
    val Border = Color(0x26FFFFFF)
}

/**
 * 全局背景氛围渐变：从左上角一抹珊瑚橙暗调，过渡到右下角青绿暗调，
 * 中间保持深色底，营造微妙的层次感而不喧宾夺主。
 */
val BackgroundGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF241418),
        Color(0xFF0E1013),
        Color(0xFF0E1614),
    ),
)

@Composable
fun FnMusicTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = FnColors.Coral,
            secondary = FnColors.Teal,
            background = FnColors.Background,
            surface = FnColors.Surface,
            onPrimary = FnColors.Background,
            onSecondary = FnColors.Background,
            onBackground = FnColors.Text,
            onSurface = FnColors.Text,
        ),
    ) {
        CompositionLocalProvider(LocalContentColor provides FnColors.Text, content = content)
    }
}
