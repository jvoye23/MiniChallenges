package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare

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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.components.LongPressCompareProductCard
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.BackArrow
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.Scale
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.Menu
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerSurface
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.theme.StickyAddBannerTextPrimary

import androidx.lifecycle.viewmodel.compose.viewModel
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.theme.LongPressCompareSurface

@Composable
fun LongPressCompareScreenRoot(
    navigateToCompareDetailScreen: (productAId: Int, productBId: Int) -> Unit,
    viewModel: LongPressCompareViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LongPressCompareScreen(
        onAction = { action ->
            when(action) {
                LongPressCompareAction.OnCompareClick -> {
                    val ids = state.selectedProductIds
                    if (ids.size == 2) {
                        navigateToCompareDetailScreen(ids[0], ids[1])
                    }
                }
                else -> Unit
            }
            viewModel.onAction(action)
        },
        state = state
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LongPressCompareScreen(
    onAction: (LongPressCompareAction) -> Unit,
    state: LongPressCompareUiState
) {
    val listState = rememberLazyGridState()

    Scaffold(
        containerColor = StickyAddBannerSurface,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = when(state.numberOfSelectedItems) {
                            1 -> "1 item selected"
                            2 -> "2 items selected"
                            else -> "TechStore"
                        },
                        style = if (state.numberOfSelectedItems == 0) {
                            TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.SemiBold,
                                color = LongPressCompareTextPrimary,
                                fontSize = 22.sp,
                                lineHeight = 28.sp
                            )
                        } else {
                            TextStyle(
                                fontFamily = HostGrotesk,
                                fontWeight = FontWeight.SemiBold,
                                color = LongPressCompareTextDisabled,
                                fontSize = 16.sp,
                                lineHeight = 20.sp
                            )
                        },

                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = if (state.numberOfSelectedItems == 0) Menu else BackArrow,
                        contentDescription = "Menu Icon",
                        tint = StickyAddBannerTextPrimary
                    )
                },
                actions = {
                    IconButton(
                        enabled = state.numberOfSelectedItems == 2,
                        onClick = { onAction(LongPressCompareAction.OnCompareClick) },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = LongPressCompareTextPrimary,
                            disabledContentColor = LongPressCompareTextDisabled
                        )
                    ) {
                        Icon(
                            imageVector = Scale,
                            contentDescription = "Shopping Cart Icon",

                        )

                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = StickyAddBannerSurface
                ),
                contentPadding = PaddingValues(horizontal = 16.dp)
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
                items = state.products,
                key = { it.id }
            ) { item ->
                LongPressCompareProductCard(
                    modifier = Modifier,
                    onLongClick = {onAction(LongPressCompareAction.OnProductLongClick(item.id)) },
                    onClick = {onAction(LongPressCompareAction.OnProductClick(item.id))},
                    isSelected = item.isSelected,
                    productImageResId = item.productImageResId,
                    name = item.name,
                    price = item.price,
                    oldPrice = item.oldPrice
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
private fun LongPressCompareScreenPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = LongPressCompareSurface),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LongPressCompareScreen(
            onAction = {},
            state = LongPressCompareUiState(
                numberOfSelectedItems = 2
            )
        )
    }
}
