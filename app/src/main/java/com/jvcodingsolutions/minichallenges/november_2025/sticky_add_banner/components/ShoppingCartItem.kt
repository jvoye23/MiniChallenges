package com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerOutline
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextSecondary

@Composable
fun ShoppingCartItem(
    modifier: Modifier = Modifier,
    productImageResId: Int,
    name: String,
    price: String
) {
    Column() {
        Box(
            modifier = modifier
                .background(
                    color = StickyAddBannerOutline,
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            Image(
                painter = painterResource(id = productImageResId),
                contentDescription = "Google Pixel 9 Pro",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = name,
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Medium,
                color = StickyAddBannerTextSecondary,
                fontSize = 14.sp,
                lineHeight = 16.sp
            )
        )
        Text(
            text = price,
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Bold,
                color = StickyAddBannerTextPrimary,
                fontSize = 18.sp,
                lineHeight = 24.sp
            )
        )
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    device = PIXEL_9_PRO,
    apiLevel = 34
)
@Composable
private fun ShoppingCartItemPreview() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ShoppingCartItem(
            modifier = Modifier
                .size(182.dp),
            productImageResId = R.drawable.google_pixel_9_pro,
            name = "Google Pixel 9 Pro",
            price = "$999"
        )
    }
}