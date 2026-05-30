package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.components.GlobalBlackFridayDealsCard
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.ArrowLeft
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.ArrowRight
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsBg
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsSurface
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.GlobalBlackFridayDealsTextPrimary
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.theme.Shopping

@Composable
fun GlobalBlackFridayDealsScreenRoot(
    viewModel: GlobalBlackFridayDealsViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = GlobalBlackFridayDealsBg
    ) { paddingValues ->
        GlobalBlackFridayDealsScreen(
            modifier = Modifier.padding(paddingValues),
            state = state,
            onLanguageSelected = viewModel::onLanguageSelected,
        )
    }
}

@Composable
private fun GlobalBlackFridayDealsScreen(
    modifier: Modifier = Modifier,
    state: GlobalBlackFridayDealsState,
    onLanguageSelected: (AppLanguage) -> Unit,
) {
    // Mirror the whole interface when the selected language is RTL (Arabic).
    CompositionLocalProvider(LocalLayoutDirection provides state.language.layoutDirection) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(GlobalBlackFridayDealsBg)
        ) {
            GlobalBlackFridayDealsTopBar(
                language = state.language,
                onLanguageSelected = onLanguageSelected,
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(state.products, key = { it.id }) { product ->
                    GlobalBlackFridayDealsCard(
                        modifier = Modifier.fillMaxWidth(),
                        productImageResId = product.imageRes,
                        name = product.name(state.language),
                        price = product.formattedNewPrice(state.language),
                        oldPrice = product.formattedOldPrice(state.language),
                        discountLabel = product.discountLabel,
                        isFavorite = false,
                        onFavoriteClick = {},
                    )
                }
            }
        }
    }
}

@Composable
private fun GlobalBlackFridayDealsTopBar(
    language: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
) {
    val isRtl = language.layoutDirection == LayoutDirection.Rtl
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .padding(horizontal = 16.dp)
    ) {
        // Back arrow (decorative, inactive). Points "back" relative to the reading direction.
        Icon(
            imageVector = if (isRtl) ArrowRight else ArrowLeft,
            contentDescription = null,
            tint = GlobalBlackFridayDealsTextPrimary,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(24.dp)
        )
        Text(
            text = "SALE",
            modifier = Modifier.align(Alignment.Center),
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Bold,
                color = GlobalBlackFridayDealsTextPrimary,
                fontSize = 18.sp,
                lineHeight = 24.sp,
            )
        )
        Row(
            modifier = Modifier.align(Alignment.CenterEnd),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Cart icon (decorative, inactive).
            Icon(
                imageVector = Shopping,
                contentDescription = null,
                tint = GlobalBlackFridayDealsTextPrimary,
                modifier = Modifier.size(24.dp)
            )
            LanguageSwitcher(
                language = language,
                onLanguageSelected = onLanguageSelected,
            )
        }
    }
}

@Composable
private fun LanguageSwitcher(
    language: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Image(
            painter = painterResource(id = language.flagRes),
            contentDescription = "Change language",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 28.dp, height = 28.dp)
                .clip(RoundedCornerShape(4.dp))
                .clickable { expanded = true }
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            shape = RoundedCornerShape(12.dp),
            containerColor = GlobalBlackFridayDealsSurface,
            shadowElevation = 4.dp,
        ) {
            // List only the languages that are not currently selected.
            AppLanguage.entries
                .filter { it != language }
                .forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = option.displayName,
                                style = TextStyle(
                                    fontFamily = HostGrotesk,
                                    fontWeight = FontWeight.Medium,
                                    color = GlobalBlackFridayDealsTextPrimary,
                                    fontSize = 14.sp,
                                    lineHeight = 16.sp,
                                )
                            )
                        },
                        trailingIcon = {
                            Image(
                                painter = painterResource(id = option.flagRes),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(width = 24.dp, height = 18.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                        },
                        onClick = {
                            expanded = false
                            onLanguageSelected(option)
                        },
                    )
                }
        }
    }
}

@Preview(showBackground = true, device = PIXEL_9_PRO, apiLevel = 34, name = "English (LTR)")
@Composable
private fun GlobalBlackFridayDealsScreenEnglishPreview() {
    GlobalBlackFridayDealsScreen(
        state = GlobalBlackFridayDealsState(language = AppLanguage.English),
        onLanguageSelected = {},
    )
}

@Preview(showBackground = true, device = PIXEL_9_PRO, apiLevel = 34, name = "Arabic (RTL)")
@Composable
private fun GlobalBlackFridayDealsScreenArabicPreview() {
    GlobalBlackFridayDealsScreen(
        state = GlobalBlackFridayDealsState(language = AppLanguage.Arabic),
        onLanguageSelected = {},
    )
}
