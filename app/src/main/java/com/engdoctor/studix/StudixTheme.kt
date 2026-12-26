
package com.engdoctor.studix

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val StudixBackground = Color(0xFF0B0B14)
val StudixSurface = Color(0xFF19182A)
val StudixPurple = Color(0xFF7655FF)
val StudixBlue = Color(0xFF19A7FF)
val StudixText = Color(0xFFFFFFFF)
val StudixMuted = Color(0xFFB8B8C8)

private val StudixDarkColors = darkColorScheme(
    primary = StudixPurple,
    secondary = StudixBlue,
    background = StudixBackground,
    surface = StudixSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = StudixText,
    onSurface = StudixText
)

@Composable
fun StudixTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StudixDarkColors,
        content = content
    )
}
