package com.debi.bikeshop.features.splash.presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate
import com.debi.bikeshop.core.ui.theme.Secondary
import com.debi.bikeshop.core.ui.theme.TextPrimary

@Composable
fun SplashScreen(
    onInitializationComplete: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.isLoading) {
        if (!state.isLoading) {
            onInitializationComplete()
        }
    }

    SplashContent()
}

@Composable
private fun SplashContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DeepSlate,      // Top moody blue-slate background layer
                        DarkBackground  // Bottom near-black base foundation
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Figma Ambient Radial Glow Element
        Box(
            modifier = Modifier
                .fillMaxSize(0.7f)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Secondary.copy(alpha = 0.15f), // Soft diffused cyan aura
                            Color.Transparent
                        )
                    )
                )
        )

        // Branding Typography matching the sleek look
        Text(
            text = "BIKE SHOP",
            style = MaterialTheme.typography.displaySmall.copy(
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 6.sp // Premium spacious tracking
            )
        )
    }
}