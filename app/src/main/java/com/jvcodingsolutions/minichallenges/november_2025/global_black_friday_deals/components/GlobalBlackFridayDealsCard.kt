package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsBg
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsDiscount
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsSurface
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsTextAlt
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.Heart
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.ShoppingCart

@Composable
fun GlobalBlackFridayDealsCard(
    modifier: Modifier = Modifier,
    productImageResId: Int,
    name: String,
    price: String,
    oldPrice: String,
    discountLabel: String,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .background(GlobalBlackFridayDealsSurface)
            .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(218.dp)
                .background(color = GlobalBlackFridayDealsTextDisabled)
        ) {
            Image(
                painter = painterResource(id = productImageResId),
                contentDescription = name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Icon(
                imageVector = Heart,
                contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                tint = if (isFavorite) GlobalBlackFridayDealsDiscount else GlobalBlackFridayDealsTextPrimary,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(16.dp)
                    .clickable(onClick = onFavoriteClick)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .background(GlobalBlackFridayDealsDiscount)
                    .padding(
                        PaddingValues(
                            start = 8.dp,
                            end = 4.dp,
                            top = 2.dp,
                            bottom = 2.dp
                        )
                    )
            ) {
                Text(
                    text = discountLabel,
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Medium,
                        color = GlobalBlackFridayDealsTextAlt,
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                )
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = name,
                modifier = Modifier
                    .fillMaxWidth()
                    .alpha(0.8f),
                // Reserve two lines so single-line names still occupy the same height,
                // keeping every product card uniform.
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Medium,
                    color = GlobalBlackFridayDealsTextPrimary,
                    fontSize = 14.sp,
                    lineHeight = 16.sp
                )
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = price,
                    modifier = Modifier.alignByBaseline(),
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.SemiBold,
                        color = GlobalBlackFridayDealsDiscount,
                        fontSize = 18.sp,
                        lineHeight = 24.sp
                    )
                )
                Text(
                    text = oldPrice,
                    modifier = Modifier.alignByBaseline(),
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Medium,
                        color = GlobalBlackFridayDealsTextDisabled,
                        fontSize = 14.sp,
                        lineHeight = 16.sp,
                        textDecoration = TextDecoration.LineThrough
                    )
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    device = PIXEL_9_PRO,
    apiLevel = 34,
    name = "LTR"
)
@Composable
private fun GlobalBlackFridayDealsCardLtrPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GlobalBlackFridayDealsBg)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GlobalBlackFridayDealsCard(
            modifier = Modifier.width(169.dp),
            productImageResId = R.drawable.iphone,
            name = "Guess VINCENT Sneakers",
            price = "$100",
            oldPrice = "$160",
            discountLabel = "-38%",
            isFavorite = false,
            onFavoriteClick = {}
        )
        Spacer(modifier = Modifier.height(16.dp))
        GlobalBlackFridayDealsCard(
            modifier = Modifier.width(169.dp),
            productImageResId = R.drawable.iphone,
            name = "Guess VINCENT Sneakers",
            price = "$100",
            oldPrice = "$160",
            discountLabel = "-38%",
            isFavorite = true,
            onFavoriteClick = {}
        )
    }
}

@Preview(
    showBackground = true,
    device = PIXEL_9_PRO,
    apiLevel = 34,
    name = "RTL"
)
@Composable
private fun GlobalBlackFridayDealsCardRtlPreview() {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(GlobalBlackFridayDealsBg)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GlobalBlackFridayDealsCard(
                modifier = Modifier.width(169.dp),
                productImageResId = R.drawable.shoe,
                name = "Guess VINCENT Sneakers",
                price = "$100",
                oldPrice = "$160",
                discountLabel = "-38%",
                isFavorite = false,
                onFavoriteClick = {}
            )
        }
    }
}
