package com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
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
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerBg
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerDisabled
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerDiscount
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerImageBg
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerImageBgEdge
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerOutline
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerSurface
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerTextAlt
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.theme.CircularStockTrackerTextSecondary

@Composable
fun CircularStockTrackerProductCard(
    @DrawableRes imageRes: Int,
    name: String,
    description: String,
    price: String,
    originalPrice: String,
    sizes: List<String>,
    selectedSize: String,
    stock: Int,
    maxStock: Int,
    onBuyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isOutOfStock = stock <= 0
    val targetProgress = if (maxStock > 0) (stock.toFloat() / maxStock).coerceIn(0f, 1f) else 0f
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "stockProgress",
    )

    val numberScale = remember { Animatable(1f) }
    var isFirstComposition by remember { mutableStateOf(true) }
    LaunchedEffect(stock) {
        if (isFirstComposition) {
            isFirstComposition = false
            return@LaunchedEffect
        }
        numberScale.animateTo(1.35f, tween(durationMillis = 120))
        numberScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        )
    }

    val imageBrush = if (isOutOfStock) {
        SolidColor(CircularStockTrackerDisabled)
    } else {
        Brush.linearGradient(
            colors = listOf(CircularStockTrackerImageBg, CircularStockTrackerImageBgEdge),
        )
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(imageBrush)

    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),

            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
            )
        }
        Column(
            modifier = Modifier
                .background(
                    color = CircularStockTrackerSurface,
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .padding(16.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,

                    ) {
                    Column(
                        modifier = Modifier
                            .weight(3f)

                    ) {
                        Text(
                            text = name,
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                            ),
                            color = CircularStockTrackerTextPrimary,
                        )
                        Text(
                            text = description,
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.Normal,
                                fontSize = 12.sp,
                                lineHeight = 14.sp,
                            ),
                            color = CircularStockTrackerTextDisabled,
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = price,
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp,
                                lineHeight = 24.sp,
                            ),
                            color = CircularStockTrackerDiscount,
                        )
                        Text(
                            text = originalPrice,
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.Normal,
                                fontSize = 14.sp,
                                lineHeight = 16.sp,
                                textDecoration = TextDecoration.LineThrough,
                            ),
                            color = CircularStockTrackerTextSecondary,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Choose your size",
                    style = TextStyle(
                        fontFamily = HostGrotesk,
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        lineHeight = 16.sp,
                    ),
                    color = CircularStockTrackerTextDisabled,
                )
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    sizes.forEach { size ->
                        SizeChip(
                            label = size,
                            selected = size == selectedSize,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                Spacer(modifier = Modifier.height(15.dp))

                HorizontalDivider(
                    color = CircularStockTrackerOutline
                )

                Spacer(modifier = Modifier.height(12.dp))


                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier.size(40.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator(
                            progress = { animatedProgress },
                            modifier = Modifier.size(40.dp),
                            color = CircularStockTrackerDiscount,
                            trackColor = CircularStockTrackerOutline,
                            strokeWidth = 3.dp,
                        )
                        Text(
                            text = stock.toString(),
                            style = TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                                lineHeight = 16.sp,
                            ),
                            color = CircularStockTrackerTextPrimary,
                            modifier = Modifier.graphicsLayer {
                                scaleX = numberScale.value
                                scaleY = numberScale.value
                            },
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Remaining at discounted price",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.Normal,
                            fontSize = 12.sp,
                            lineHeight = 14.sp,
                        ),
                        color = CircularStockTrackerTextSecondary,
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onBuyClick,
                    enabled = !isOutOfStock,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CircularStockTrackerTextPrimary,
                        contentColor = CircularStockTrackerTextAlt,
                        disabledContainerColor = CircularStockTrackerDisabled,
                        disabledContentColor = CircularStockTrackerTextDisabled,
                    ),
                ) {
                    Text(
                        text = if (isOutOfStock) "Out of stock" else "Buy",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp,
                            lineHeight = 20.sp,
                        ),
                    )
                }
            }
        }

    }
}

@Composable
private fun SizeChip(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (selected) CircularStockTrackerTextSecondary else CircularStockTrackerSurface,
            )
            .border(
                width = 1.dp,
                color = CircularStockTrackerOutline,
                shape = RoundedCornerShape(8.dp),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                lineHeight = 18.sp,
            ),
            color = if (selected) CircularStockTrackerTextAlt else CircularStockTrackerTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Clip,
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
private fun CircularStockTrackerProductCardFullStockPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CircularStockTrackerBg)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CircularStockTrackerProductCard(
            imageRes = R.drawable.nike_shoe,
            name = "Nike Air Zoom Pegasus 41",
            description = "Legendary running shoes with Air Zoom technology and ReactX cushioning for daily training and marathons.",
            price = "$100",
            originalPrice = "$160",
            sizes = listOf("39", "40", "41", "42", "43", "44"),
            selectedSize = "42",
            stock = 12,
            maxStock = 12,
            onBuyClick = {},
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
private fun CircularStockTrackerProductCardPartialStockPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CircularStockTrackerBg)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CircularStockTrackerProductCard(
            imageRes = R.drawable.nike_shoe,
            name = "Nike Air Zoom Pegasus 41",
            description = "Legendary running shoes with Air Zoom technology and ReactX cushioning for daily training and marathons.",
            price = "$100",
            originalPrice = "$160",
            sizes = listOf("39", "40", "41", "42", "43", "44"),
            selectedSize = "42",
            stock = 5,
            maxStock = 12,
            onBuyClick = {},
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
private fun CircularStockTrackerProductCardOutOfStockPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CircularStockTrackerBg)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        CircularStockTrackerProductCard(
            imageRes = R.drawable.nike_shoe,
            name = "Nike Air Zoom Pegasus 41",
            description = "Legendary running shoes with Air Zoom technology and ReactX cushioning for daily training and marathons.",
            price = "$100",
            originalPrice = "$160",
            sizes = listOf("39", "40", "41", "42", "43", "44"),
            selectedSize = "42",
            stock = 0,
            maxStock = 12,
            onBuyClick = {},
        )
    }
}
