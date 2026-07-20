package com.debi.bikeshop.core.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// The Figma design relies purely on an immersive dark theme layout
private val DarkColors = darkColorScheme(
    primary = Primary,
    secondary = Secondary,
    background = DarkBackground,
    surface = DeepSlate,
    error = Error,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

/**
 * Custom global Modifier to instantly give any container the exact
 * glassmorphic neon-rim look used across the Figma cards.
 */
fun Modifier.bikeShopGlassCard(
    cornerRadius: Dp = 24.dp,
    borderWidth: Dp = 1.dp
): Modifier = composed {
    this.then(
        Modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(cornerRadius),
                ambientColor = AccentGlow,
                spotColor = AccentGlow
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(GlassSurface, DarkBackground.copy(alpha = 0.8f))
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
            .border(
                width = borderWidth,
                brush = Brush.verticalGradient(
                    colors = listOf(GlassBorder, Color.Transparent)
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
    )
}

@Composable
fun BikeShopTheme(
    darkTheme: Boolean = true, // Forced true to enforce the beautiful dark UI theme uniformly
    content: @Composable () -> Unit
) {
    // Falls back gracefully if your project uses AppShapes, otherwise defaults to Material3 shapes
    val customShapes = try { AppShapes } catch (e: Exception) { MaterialTheme.shapes }

    MaterialTheme(
        colorScheme = DarkColors,
        typography = AppTypography,
        shapes = customShapes,
        content = content
    )
}