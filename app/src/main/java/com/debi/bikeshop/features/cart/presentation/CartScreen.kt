package com.debi.bikeshop.features.cart.presentation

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.debi.bikeshop.core.ui.components.PrimaryButton
import com.debi.bikeshop.core.ui.theme.DarkBackground
import com.debi.bikeshop.core.ui.theme.DeepSlate
import com.debi.bikeshop.core.ui.theme.Secondary
import com.debi.bikeshop.core.ui.theme.TextPrimary
import com.debi.bikeshop.core.ui.theme.TextSecondary

@Composable
fun CartScreen(
    viewModel: CartViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepSlate, DarkBackground)))
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "My Cart",
            color = TextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Middle Scrollable Area or Empty State Handler
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            if (state.cartItems.isEmpty()) {
                Text(
                    text = "Your cart is currently empty",
                    color = TextSecondary,
                    fontSize = 15.sp
                )
            } else {
                Text(
                    text = "${state.cartItems.size} Models Selected",
                    color = TextPrimary
                )
            }
        }

        // Checkout Calculations Summary Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF242A38).copy(alpha = 0.4f))
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.08f), Color.Transparent)),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Subtotal", color = TextSecondary)
                Text("$${state.subtotal}", color = TextPrimary, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Delivery Fee", color = TextSecondary)
                Text("$${state.deliveryFee}", color = TextPrimary, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.08f)))
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Total", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("$${state.total}", color = Secondary, fontSize = 22.sp, fontWeight = FontWeight.Black)
            }

            Spacer(modifier = Modifier.height(24.dp))

            PrimaryButton(
                text = "Proceed to Checkout",
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}