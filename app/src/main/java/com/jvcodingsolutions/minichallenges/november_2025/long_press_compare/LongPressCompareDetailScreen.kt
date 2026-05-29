package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.components.LongPressCompareProductCard
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.BackArrow
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareBg
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareOutline
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareSurface
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextSecondary

@Composable
fun LongPressCompareDetailScreenRoot(
    productA: ProductsToCompare,
    productB: ProductsToCompare,
    onBackClick: () -> Unit
) {
    LongPressCompareDetailScreen(
        productA = productA,
        productB = productB,
        onBackClick = onBackClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LongPressCompareDetailScreen(
    productA: ProductsToCompare,
    productB: ProductsToCompare,
    onBackClick: () -> Unit
) {
    Scaffold(
        containerColor = LongPressCompareBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Comparison",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.SemiBold,
                            color = LongPressCompareTextPrimary,
                            fontSize = 22.sp,
                            lineHeight = 28.sp
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = BackArrow,
                            contentDescription = "Back",
                            tint = LongPressCompareTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LongPressCompareBg
                ),
                contentPadding = PaddingValues(horizontal = 8.dp)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .background(
                    color = LongPressCompareSurface,
                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                )

                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)

        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LongPressCompareProductCard(
                    modifier = Modifier.weight(1f),
                    onClick = {},
                    onLongClick = {},
                    isSelected = false,
                    productImageResId = productA.productImageResId,
                    name = productA.name,
                    price = productA.price,
                    oldPrice = productA.oldPrice
                )
                LongPressCompareProductCard(
                    modifier = Modifier.weight(1f),
                    onClick = {},
                    onLongClick = {},
                    isSelected = false,
                    productImageResId = productB.productImageResId,
                    name = productB.name,
                    price = productB.price,
                    oldPrice = productB.oldPrice
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            GroupDivider()

            SpecRow(label = "Display", valueA = productA.display, valueB = productB.display)

            GroupDivider()

            SpecRow(label = "Main Camera", valueA = productA.mainCamera, valueB = productB.mainCamera)
            SpecRow(label = "Front Camera", valueA = productA.frontCamera, valueB = productB.frontCamera)

            GroupDivider()

            SpecRow(label = "Processor", valueA = productA.processor, valueB = productB.processor)
            SpecRow(label = "RAM", valueA = productA.ram, valueB = productB.ram)
            SpecRow(label = "Storage", valueA = productA.storage, valueB = productB.storage)

            GroupDivider()

            SpecRow(label = "Battery (mAh)", valueA = productA.battery, valueB = productB.battery)

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SpecRow(
    label: String,
    valueA: String,
    valueB: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Medium,
                color = LongPressCompareTextSecondary,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = valueA,
                modifier = Modifier.weight(1f),
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Medium,
                    color = LongPressCompareTextPrimary,
                    fontSize = 14.sp,
                    lineHeight = 16.sp
                )
            )
            Text(
                text = valueB,
                modifier = Modifier.weight(1f),
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Medium,
                    color = LongPressCompareTextPrimary,
                    fontSize = 14.sp,
                    lineHeight = 18.sp
                )
            )
        }
    }
}

@Composable
private fun GroupDivider() {
    Spacer(modifier = Modifier.height(8.dp))
    HorizontalDivider(
        thickness = 1.dp,
        color = LongPressCompareOutline
    )
    Spacer(modifier = Modifier.height(8.dp))
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    device = PIXEL_9_PRO,
    apiLevel = 34
)
@Composable
private fun LongPressCompareDetailScreenPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = LongPressCompareBg),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LongPressCompareDetailScreen(
            productA = productsToCompare[1],
            productB = productsToCompare[2],
            onBackClick = {}
        )
    }
}
