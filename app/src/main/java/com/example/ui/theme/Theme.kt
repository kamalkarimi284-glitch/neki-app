package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = EmeraldGreen,
    onPrimary = Color.White,
    primaryContainer = EmeraldSageTint,
    onPrimaryContainer = DarkForestGreen,
    secondary = AntiqueGold,
    onSecondary = DarkForestGreen,
    secondaryContainer = GoldContainerLight,
    onSecondaryContainer = Color(0xFF4F3B12),
    tertiary = DarkForestGreen,
    onTertiary = AntiqueGold,
    background = IvoryBackground,
    onBackground = InkText,
    surface = CardWhite,
    onSurface = InkText,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = MutedInkLight,
    outline = OutlineLight,
    outlineVariant = Color(0xFFE4EAE4)
)

private val DarkColorScheme = darkColorScheme(
    primary = AntiqueGold,
    onPrimary = DarkForestGreen,
    primaryContainer = EmeraldContainerDark,
    onPrimaryContainer = Color(0xFFD3ECE0),
    secondary = EmeraldLightAccent,
    onSecondary = DarkForestGreen,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = Color(0xFFF3DDA9),
    tertiary = EmeraldGreen,
    onTertiary = Color.White,
    background = NightForestBackground,
    onBackground = IvoryTextDark,
    surface = NightForestCard,
    onSurface = IvoryTextDark,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = MutedTextDark,
    outline = OutlineDark,
    outlineVariant = Color(0xFF1F362E)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun FreeShiaLibraryTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
