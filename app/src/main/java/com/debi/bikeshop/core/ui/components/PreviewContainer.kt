package com.debi.bikeshop.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.debi.bikeshop.core.ui.theme.BikeShopTheme
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate

@Composable
fun PreviewContainer(
    content: @Composable () -> Unit
) {
    BikeShopTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DeepSlate, DarkBackground)
                    )
                )
                .padding(16.dp)
        ) {
            content()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewContainerPreview() {
    PreviewContainer {
        // Content items will show up against the true dark theme gradient here
    }
}