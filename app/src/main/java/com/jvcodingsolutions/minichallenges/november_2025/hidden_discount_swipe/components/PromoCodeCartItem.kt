package com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.Copy
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeBg
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeDiscount
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeOutline
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeSurface
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextAlt

@Composable
fun PromoCodeCartItem(
    headline: String,
    discountPercent: String,
    discountSuffix: String,
    code: String,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(112.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFD33F3F),
                        Color(0xFF7C1414)
                    ),
                ),
            ),
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(0.7f)
                    .fillMaxHeight()
                    .padding(all = 12.dp),
            ) {
                Text(
                    text = headline,
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        lineHeight = 14.sp,
                    ),
                    color = HiddenDiscountSwipeTextAlt,
                )
                Text(
                    modifier = Modifier
                        .align(alignment = Alignment.BottomStart)
                        .offset(y = (-8).dp),
                    text = discountPercent,
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Bold,
                        fontSize = 40.sp,
                    ),
                    color = HiddenDiscountSwipeTextAlt,
                )
                Text(
                    modifier = Modifier
                        .align(alignment = Alignment.BottomStart),
                    text = discountSuffix,
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp,
                        lineHeight = 20.sp,
                    ),
                    color = HiddenDiscountSwipeTextAlt,
                )

            }

            Spacer(modifier = Modifier.width(1.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                PromoCodeBox(
                    code = code,
                    onCopyClick = onCopyClick,
                )
            }
        }

        DashedDivider(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = (-40).dp)
                .fillMaxHeight()
                .width(1.dp),
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-12).dp, x = (-40).dp)
                .size(24.dp)
                .background(HiddenDiscountSwipeBg, CircleShape),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = 12.dp, x = (-40).dp)
                .size(24.dp)
                .background(HiddenDiscountSwipeBg, CircleShape),
        )
    }
}

@Composable
private fun PromoCodeBox(
    code: String,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .height(56.dp)
            .border(
                width = 1.dp,
                color = HiddenDiscountSwipeOutline.copy(alpha = 0.2f),
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = code,
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Medium,
                    fontSize = 24.sp,
                    lineHeight = 28.sp,
                ),
                color = HiddenDiscountSwipeTextAlt,
            )
        }
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(48.dp)
                .background(HiddenDiscountSwipeSurface)
                .clickable(onClick = onCopyClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Copy,
                contentDescription = "Copy promo code",
                tint = HiddenDiscountSwipeDiscount,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Composable
private fun DashedDivider(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        drawLine(
            color = HiddenDiscountSwipeOutline.copy(alpha = 0.2f),
            start = Offset(size.width / 2f, 0f),
            end = Offset(size.width / 2f, size.height),
            strokeWidth = 1.dp.toPx(),
            cap = StrokeCap.Round,
            pathEffect = PathEffect.dashPathEffect(
                intervals = floatArrayOf(10.dp.toPx(), 10.dp.toPx()),
                phase = 0f,
            ),
        )
    }
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun PromoCodeCartItemPreview() {
    Box(modifier = Modifier.background(HiddenDiscountSwipeBg).padding(16.dp)) {
        PromoCodeCartItem(
            headline = "BLACK FRIDAY SALE",
            discountPercent = "25%",
            discountSuffix = "OFF",
            code = "BF2025",
            onCopyClick = {},
        )
    }
}
