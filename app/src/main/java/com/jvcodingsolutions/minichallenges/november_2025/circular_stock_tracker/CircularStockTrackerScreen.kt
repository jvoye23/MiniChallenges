package com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.components.CircularStockTrackerProductCard
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerBg

@Composable
fun CircularStockTrackerScreen(modifier: Modifier = Modifier) {
    val maxStock = 12
    var stock by rememberSaveable { mutableIntStateOf(maxStock) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CircularStockTrackerBg)
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        CircularStockTrackerProductCard(
            imageRes = R.drawable.nike_shoe,
            name = "Nike Air Zoom Pegasus 41",
            description = "Legendary running shoes with Air Zoom technology and ReactX cushioning for daily training and marathons.",
            price = "$100",
            originalPrice = "$160",
            sizes = listOf("39", "40", "41", "42", "43", "44"),
            selectedSize = "42",
            stock = stock,
            maxStock = maxStock,
            onBuyClick = { if (stock > 0) stock-- },
        )
    }
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun CircularStockTrackerScreenPreview() {
    CircularStockTrackerScreen()
}
