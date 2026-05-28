package com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextAlt
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextSecondary
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.X

@Composable
fun AddBanner(
    onCloseClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .background(
                color = StickyAddBannerOutline,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Image(
            painter = painterResource(id = R.drawable.add_banner_bg),
            contentDescription = "Google Pixel 9 Pro",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(alignment = Alignment.Center)
        ) {
            Column(
                horizontalAlignment = Alignment.Start

            ) {
                Text(
                    text = "Black Friday Deals",
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Medium,
                        color = StickyAddBannerTextAlt.copy(alpha = 0.7f),
                        fontSize = 14.sp,
                        lineHeight = 16.sp
                    )
                )
                Text(
                    text = "-50%",
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Bold,
                        color = StickyAddBannerTextAlt,
                        fontSize = 44.sp,
                        lineHeight = 44.sp
                    )
                )
            }
        }

        IconButton(
            modifier = Modifier
                .align(alignment = Alignment.TopEnd),
            onClick = onCloseClick,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = Color.Transparent
            )
        ) {
            Icon(
                imageVector = X,
                contentDescription = "Hide Banner Button",
                modifier = Modifier
                    .size(20.dp),
                tint = StickyAddBannerTextAlt.copy(alpha = 0.7f)
            )
        }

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
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AddBanner(
            onCloseClick = {}
        )
    }
}