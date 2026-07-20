package com.debi.bikeshop.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.debi.bikeshop.core.ui.theme.Secondary
import com.debi.bikeshop.core.ui.theme.TextPrimary

@Composable
fun SectionTitle(
    title: String,
    modifier: Modifier = Modifier, // Added missing modifier parameter
    actionText: String = "See All",
    showAction: Boolean = true,
    onActionClick: () -> Unit = {}
) {
    Row(
        modifier = modifier.fillMaxWidth(), // Applied the modifier here
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                color = TextPrimary
            )
        )

        if (showAction) {
            TextButton(
                onClick = onActionClick
            ) {
                Text(
                    text = actionText,
                    color = Secondary
                )
            }
        }
    }
}