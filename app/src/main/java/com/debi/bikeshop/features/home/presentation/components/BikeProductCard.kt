package com.debi.bikeshop.features.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.debi.bikeshop.core.ui.theme.Secondary
import com.debi.bikeshop.core.ui.theme.TextPrimary
import com.debi.bikeshop.core.ui.theme.TextSecondary
import com.debi.bikeshop.features.home.domain.model.Bike

@Composable
fun BikeProductCard(
    bike: Bike,
    onBikeClick: (String) -> Unit,
    onFavoriteToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF242A38).copy(alpha = 0.4f))
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.1f), Color.Transparent)
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .clickable { onBikeClick(bike.id) }
            .padding(12.dp)
    ) {
        // High-Fidelity Unmanaged Asset Showcase Frame
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            // Load the dynamic PNG asset using our context stream helper
            val imageBitmap = rememberAssetImagePainter(assetFileName = bike.imagePath)

            if (imageBitmap != null) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = bike.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Text(
                    text = "No Preview Available",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = bike.name,
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        Text(
            text = bike.category,
            color = TextSecondary,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$${bike.price}",
                color = Secondary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}