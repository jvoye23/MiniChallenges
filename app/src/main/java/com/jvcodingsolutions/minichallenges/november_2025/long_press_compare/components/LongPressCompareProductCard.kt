package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareBg
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareBrand
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareDiscount
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareSurface
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextAlt
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextSecondary

@Composable
fun LongPressCompareProductCard(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onLongClick:() -> Unit,
    isSelected: Boolean,
    productImageResId: Int,
    name: String,
    price: String,
    oldPrice: String?
) {
    Card(
        border = if (isSelected) {
            BorderStroke(
                width = 2.dp,
                color = LongPressCompareBrand
            )
        } else null,
        modifier = modifier
            .padding(0.dp)
            .combinedClickable(
                onLongClick = {
                    onLongClick()
                },
                onClick = {
                    onClick()
                }
            ),
        colors = CardDefaults.cardColors(
            containerColor = LongPressCompareSurface
        )

    ) {

        Box(
            modifier = Modifier
                .size(170.dp)
                .align(alignment = Alignment.CenterHorizontally)
                .padding(8.dp)
                .background(
                    color = LongPressCompareSurface
                )
        ) {
            Image(
                painter = painterResource(id = productImageResId),
                contentDescription = "Google Pixel 9 Pro",
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            if(oldPrice != null) {
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopEnd)
                        .offset(x = (-2).dp, y = 2.dp)
                        .background(
                            color = LongPressCompareDiscount,
                            shape = RoundedCornerShape(100.dp)
                        )
                        .padding(horizontal = 6.dp)
                        .padding(top = 2.5.dp)
                        .padding(bottom = 1.5.dp)
                ) {
                    Text(
                        text = "-38%",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.Medium,
                            color = LongPressCompareTextAlt,
                            fontSize = 10.sp,
                            lineHeight = 14.sp
                        )
                    )
                }
            }

        }
        Spacer(modifier = Modifier.height(6.dp))
        Column(
            modifier = Modifier
                .padding(8.dp)
        ) {
            Text(
                text = name,
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Medium,
                    color = LongPressCompareTextSecondary,
                    fontSize = 14.sp,
                    lineHeight = 16.sp
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
            ){
                Text(
                    text = price,
                    modifier = Modifier.alignByBaseline(),
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Bold,
                        color = if (oldPrice != null) LongPressCompareDiscount else LongPressCompareTextPrimary,
                        fontSize = 18.sp,
                        lineHeight = 24.sp
                    )
                )
                if (oldPrice != null) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = oldPrice,
                        modifier = Modifier.alignByBaseline(),
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.Bold,
                            color = LongPressCompareTextDisabled,
                            fontSize = 14.sp,
                            lineHeight = 16.sp,
                            textDecoration = TextDecoration.LineThrough
                        )
                    )
                }

            }
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                modifier = Modifier
                    .fillMaxWidth(),
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = LongPressCompareBrand,
                    contentColor = LongPressCompareTextAlt
                )
            ) {
                Text(
                    text = "Buy",
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        lineHeight = 16.sp
                    )
                )

            }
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
private fun LongPressCompareProductCardPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = LongPressCompareBg),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LongPressCompareProductCard(
            modifier = Modifier
                .width(182.dp),
            onLongClick = {},
            onClick = {},
            isSelected = true,
            productImageResId = R.drawable.google_pixel_9_mint,
            name = "Google Pixel 9 Pro",
            price = "$899",
            oldPrice = "$999"
        )
    }
}
