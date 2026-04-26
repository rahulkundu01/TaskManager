package com.taskmanager.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ─── Color Palette ────────────────────────────────────────────────────────────

val Blue50 = Color(0xFFE6F1FB)
val Blue400 = Color(0xFF378ADD)
val Blue600 = Color(0xFF185FA5)

val Teal50 = Color(0xFFE1F5EE)
val Teal600 = Color(0xFF0F6E56)

val Amber50 = Color(0xFFFAEEDA)
val Amber600 = Color(0xFF854F0B)

val Red50 = Color(0xFFFCEBEB)
val Red600 = Color(0xFFA32D2D)

val Purple50 = Color(0xFFEEEDFE)
val Purple600 = Color(0xFF534AB7)
val Purple800 = Color(0xFF3C3489)

val Green50 = Color(0xFFEAF3DE)
val Green600 = Color(0xFF3B6D11)

val StatusTodo = Color(0xFF4F8EF7)
val StatusInProgress = Color(0xFFF5A623)
val StatusDone = Color(0xFF27C281)
val StatusBlocked = Color(0xFFE24B4A)

val PriorityHigh = Color(0xFFE24B4A)
val PriorityMed = Color(0xFFF5A623)
val PriorityLow = Color(0xFF27C281)

// Tag colors
val TagDesignBg = Color(0xFFEEEDFE); val TagDesignFg = Color(0xFF3C3489)
val TagDevBg = Color(0xFFE6F1FB);    val TagDevFg = Color(0xFF0C447C)
val TagQaBg = Color(0xFFEAF3DE);     val TagQaFg = Color(0xFF3B6D11)
val TagResearchBg = Color(0xFFFAEEDA); val TagResearchFg = Color(0xFF633806)
val TagMarketingBg = Color(0xFFFBEAF0); val TagMarketingFg = Color(0xFF72243E)

// ─── Light Color Scheme ───────────────────────────────────────────────────────

private val LightColors = lightColorScheme(
    primary = Blue600,
    onPrimary = Color.White,
    primaryContainer = Blue50,
    onPrimaryContainer = Blue600,
    secondary = Purple600,
    onSecondary = Color.White,
    background = Color(0xFFF8F7F4),
    onBackground = Color(0xFF1C1C1A),
    surface = Color.White,
    onSurface = Color(0xFF1C1C1A),
    surfaceVariant = Color(0xFFF1EFE8),
    onSurfaceVariant = Color(0xFF5F5E5A),
    outline = Color(0xFFD3D1C7),
    outlineVariant = Color(0xFFE8E6E0)
)

private val DarkColors = darkColorScheme(
    primary = Blue400,
    onPrimary = Color(0xFF042C53),
    primaryContainer = Color(0xFF0C447C),
    onPrimaryContainer = Color(0xFFB5D4F4),
    secondary = Color(0xFFAFA9EC),
    onSecondary = Color(0xFF26215C),
    background = Color(0xFF16150F),
    onBackground = Color(0xFFEBE9E0),
    surface = Color(0xFF22211A),
    onSurface = Color(0xFFEBE9E0),
    surfaceVariant = Color(0xFF2C2C2A),
    onSurfaceVariant = Color(0xFFB4B2A9),
    outline = Color(0xFF444441),
    outlineVariant = Color(0xFF333330)
)

@Composable
fun TaskManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
