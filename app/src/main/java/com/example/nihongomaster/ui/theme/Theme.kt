package com.example.nihongomaster.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
private val NihongoDarkColorScheme = darkColorScheme(
    primary = CrimsonPrimary,
    secondary = GoldAccent,
    tertiary = PinkAccent,
    background = BgDark,
    surface = SurfaceCard,
    onPrimary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun NihongoMasterTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NihongoDarkColorScheme,
        typography = Typography,
        content = content
    )
}