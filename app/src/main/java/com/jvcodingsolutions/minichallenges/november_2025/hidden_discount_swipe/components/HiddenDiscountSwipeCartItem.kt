package com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeOutline
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeSurface
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.Minus
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.Plus

@Composable
fun HiddenDiscountSwipeCartItem(
    @DrawableRes imageRes: Int,
    name: String,
    description: String,
    price: String,
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    originalPrice: String? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(HiddenDiscountSwipeSurface),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = name,
            modifier = Modifier
                .padding(8.dp)
                .size(96.dp),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(all = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = name,
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    lineHeight = 20.sp,
                ),
                color = HiddenDiscountSwipeTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = description,
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 14.sp,
                ),
                color = HiddenDiscountSwipeTextDisabled,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(18.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                QuantityStepper(
                    quantity = quantity,
                    onIncrement = onIncrement,
                    onDecrement = onDecrement,
                )
                Spacer(modifier = Modifier.weight(1f))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = price,
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            lineHeight = 28.sp,
                        ),
                        color = HiddenDiscountSwipeTextPrimary,
                    )
                    if (originalPrice != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = originalPrice,
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.Normal,
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                textDecoration = TextDecoration.LineThrough,
                            ),
                            color = HiddenDiscountSwipeTextDisabled,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuantityStepper(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        StepperButton(
            icon = Minus,
            contentDescription = "Decrease quantity",
            onClick = onDecrement,
        )
        Box(
            modifier = Modifier.width(36.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = quantity.toString(),
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    lineHeight = 20.sp
                ),
                color = HiddenDiscountSwipeTextPrimary,
            )
        }
        StepperButton(
            icon = Plus,
            contentDescription = "Increase quantity",
            onClick = onIncrement,
        )
    }
}

@Composable
private fun StepperButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .border(
                width = 1.dp,
                color = HiddenDiscountSwipeOutline,
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = HiddenDiscountSwipeTextPrimary,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun HiddenDiscountSwipeCartItemPreview() {
    HiddenDiscountSwipeCartItem(
        imageRes = R.drawable.pixel_buds,
        name = "Google Pixel Buds Pro",
        description = "Noise-cancelling wireless earbuds with rich sound and long battery life.",
        price = "$199",
        quantity = 1,
        onIncrement = {},
        onDecrement = {},
    )
}
