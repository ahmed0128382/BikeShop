package com.debi.bikeshop.features.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate
import com.debi.bikeshop.core.ui.theme.TextPrimary

@Composable
fun ProfileScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepSlate, DarkBackground))),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "User Profile",
            style = MaterialTheme.typography.headlineMedium.copy(color = TextPrimary)
        )
    }
}