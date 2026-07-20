package com.debi.bikeshop.features.details.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.debi.bikeshop.core.ui.components.AppIconButton
import com.debi.bikeshop.core.ui.components.PrimaryButton
import com.debi.bikeshop.core.ui.theme.BikeIcons
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate
import com.debi.bikeshop.core.ui.theme.Secondary
import com.debi.bikeshop.core.ui.theme.TextPrimary
import com.debi.bikeshop.core.ui.theme.TextSecondary
// Import the asset painter utility from the presentation components package
import com.debi.bikeshop.features.home.presentation.components.rememberAssetImagePainter

@Composable
fun ProductDetailsScreen(
    bikeId: String,
    onBackClick: () -> Unit,
    viewModel: ProductDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepSlate, DarkBackground)))
    ) {
        state.bike?.let { bike ->
            Column(modifier = Modifier.fillMaxSize()) {
                // Header Bar Section
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppIconButton(icon = BikeIcons.ArrowBack, onClick = onBackClick)
                    Text(text = "Details", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    AppIconButton(icon = BikeIcons.FavoriteBorder, onClick = {})
                }

                // High-Fidelity Unmanaged Asset Showcase Frame
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Call the helper to load the dynamic path string from assets
                    val imageBitmap = rememberAssetImagePainter(assetFileName = bike.imagePath)

                    if (imageBitmap != null) {
                        Image(
                            bitmap = imageBitmap,
                            contentDescription = bike.name,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize(0.85f)
                        )
                    } else {
                        Text("No Model Graphic Found", color = TextSecondary)
                    }
                }

                // Description Frosted Glass Panel Layout
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                        .background(Color(0xFF242A38).copy(alpha = 0.6f))
                        .border(
                            width = 1.dp,
                            brush = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.1f), Color.Transparent)),
                            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Text(text = bike.name, color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text(text = bike.category, color = Secondary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = bike.description,
                        color = TextSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Total Price", color = TextSecondary, fontSize = 13.sp)
                            Text("$${bike.price}", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Black)
                        }

                        PrimaryButton(
                            text = "Add to Cart",
                            onClick = {},
                            modifier = Modifier.width(200.dp)
                        )
                    }
                }
            }
        }
    }
}