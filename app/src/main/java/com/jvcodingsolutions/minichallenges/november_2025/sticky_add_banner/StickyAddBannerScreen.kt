package com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.components.AddBanner
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.components.ShoppingCartItem
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.Menu
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.ShoppingCart
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerSurface
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextPrimary

@Composable
fun StickyAddBannerScreen() {

    val listState = rememberLazyGridState()
    var isBannerVisible by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        containerColor = StickyAddBannerSurface,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "TechDeals",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.SemiBold,
                            color = StickyAddBannerTextPrimary,
                            fontSize = 22.sp,
                            lineHeight = 28.sp
                        ),
                        color = StickyAddBannerTextPrimary
                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Menu,
                        contentDescription = "Menu Icon",
                        tint = StickyAddBannerTextPrimary
                    )
                },
                actions = {
                    Icon(
                        imageVector = ShoppingCart,
                        contentDescription = "Shopping Cart Icon",
                        tint = StickyAddBannerTextPrimary
                    )
                },
                contentPadding = PaddingValues(horizontal = 16.dp),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = StickyAddBannerSurface
                )
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            modifier = Modifier
                .padding(paddingValues),
            columns = GridCells.Fixed(2),
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = shoppingItems.take(2),
                key = { it.id }
            ) { item ->
                ShoppingCartItem(
                    modifier = Modifier.fillMaxSize(),
                    productImageResId = item.productImageResId,
                    name = item.name,
                    price = item.price
                )
            }

            if (isBannerVisible) {
                stickyHeader(key = "add_banner") {
                    AddBanner(
                        onCloseClick = { isBannerVisible = false }
                    )
                }
            }
            items(
                items = shoppingItems.drop(2),
                key = { it.id }
            ) { item ->
                ShoppingCartItem(
                    modifier = Modifier.fillMaxSize(),
                    productImageResId = item.productImageResId,
                    name = item.name,
                    price = item.price
                )
            }
        }
    }
}

data class ShoppingItem(
    val id: Int,
    val productImageResId: Int,
    val name: String,
    val price: String
)

private val shoppingItems = listOf(
    ShoppingItem(
        id = 1,
        productImageResId = R.drawable.google_pixel_9_pro,
        name = "Google Pixel 9 Pro",
        price = "$999"
    ),
    ShoppingItem(
        id = 2,
        productImageResId = R.drawable.google_pixel_9,
        name = "Google Pixel 9",
        price = "$799"
    ),
    ShoppingItem(
        id = 3,
        productImageResId = R.drawable.google_pixel_fold,
        name = "Google Pixel Fold",
        price = "$1799"
    ),
    ShoppingItem(
        id = 4,
        productImageResId = R.drawable.google_pixel_tablet,
        name = "Google Pixel Tablet",
        price = "$499"
    ),
    ShoppingItem(
        id = 5,
        productImageResId = R.drawable.google_pixel_watch_2,
        name = "Google Pixel Watch 2",
        price = "$349"
    ),
    ShoppingItem(
        id = 6,
        productImageResId = R.drawable.google_pixel_buds_pro,
        name = "Google Pixel Buds Pro",
        price = "$199"
    ),
    ShoppingItem(
        id = 7,
        productImageResId = R.drawable.google_nest_hub_2nd_gen,
        name = "Google Nest Hub (2nd Gen)",
        price = "$99"
    ),
    ShoppingItem(
        id = 8,
        productImageResId = R.drawable.google_nest_audio,
        name = "Google Pixel Nest Audio",
        price = "$99"
    )
)


@Preview(
    showSystemUi = true,
    showBackground = true,
    device = PIXEL_9_PRO,
    apiLevel = 34
)
@Composable
private fun ShoppingCartItemPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = StickyAddBannerSurface),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StickyAddBannerScreen()
    }
}