package com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices.PIXEL_9_PRO
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.april_2026.adaptive_design_tokens.presentation.theme.HostGrotesk
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.components.HiddenDiscountSwipeCartItem
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.components.PromoCodeCartItem
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.ArrowLeft
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeBg
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeDiscount
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeOutline
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeSnackBar
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextAlt
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextDisabled
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.theme.HiddenDiscountSwipeTextPrimary
import kotlin.math.roundToInt

private enum class SwipeAnchor { Default, Revealed }

private val CartHeight = 130.dp

@Composable
fun HiddenDiscountSwipeScreenRoot(
    viewModel: HiddenDiscountSwipeViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val clipboardManager = LocalClipboardManager.current
    val focusManager = LocalFocusManager.current

    Scaffold(
        containerColor = HiddenDiscountSwipeBg
    ) { paddingValues ->
        HiddenDiscountSwipeScreen(
            modifier = Modifier
                .padding(paddingValues),
            state = state,
            onPromoCodeChange = viewModel::onPromoCodeChange,
            onCopyPromoCode = {
                clipboardManager.setText(AnnotatedString(HiddenDiscountSwipeViewModel.VALID_PROMO_CODE))
                viewModel.onCopyPromoCode()
            },
            onApplyPromoCode = {
                viewModel.onApplyPromoCode()
                focusManager.clearFocus()
            },
            onBackClick = {},
        )

    }

}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun HiddenDiscountSwipeScreen(
    modifier: Modifier = Modifier,
    state: HiddenDiscountSwipeState,
    onPromoCodeChange: (String) -> Unit,
    onCopyPromoCode: () -> Unit,
    onApplyPromoCode: () -> Unit,
    onBackClick: () -> Unit,
) {
    val swipeState = remember {
        AnchoredDraggableState(initialValue = SwipeAnchor.Default)
    }

    LaunchedEffect(state.isPromoApplied) {
        if (state.isPromoApplied && swipeState.currentValue != SwipeAnchor.Default) {
            swipeState.animateTo(SwipeAnchor.Default)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HiddenDiscountSwipeBg)
            .navigationBarsPadding()
            .imePadding(),
    ) {
        TopBar(onBackClick = onBackClick)
        Spacer(modifier = Modifier.height(8.dp))
        SwipeableCartRow(
            isPromoApplied = state.isPromoApplied,
            swipeState = swipeState,
            onCopyPromoCode = onCopyPromoCode,
        )
        Spacer(modifier = Modifier.weight(1f))
        BottomSection(
            state = state,
            onPromoCodeChange = onPromoCodeChange,
            onApplyPromoCode = onApplyPromoCode,
        )
    }
}

@Composable
private fun TopBar(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Cart",
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                lineHeight = 24.sp,
            ),
            color = HiddenDiscountSwipeTextPrimary,
        )
        Icon(
            imageVector = ArrowLeft,
            contentDescription = "Back",
            tint = HiddenDiscountSwipeTextPrimary,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 16.dp)
                .size(24.dp)
                .clickable(onClick = onBackClick),
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SwipeableCartRow(
    isPromoApplied: Boolean,
    swipeState: AnchoredDraggableState<SwipeAnchor>,
    onCopyPromoCode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(CartHeight),
    ) {
        val widthPx = constraints.maxWidth.toFloat()
        LaunchedEffect(widthPx) {
            swipeState.updateAnchors(
                DraggableAnchors {
                    SwipeAnchor.Default at 0f
                    SwipeAnchor.Revealed at -widthPx
                },
            )
        }

        PromoCodeCartItem(
            headline = "BLACK FRIDAY SALE",
            discountPercent = "25%",
            discountSuffix = "OFF",
            code = "BF2025",
            onCopyClick = onCopyPromoCode,
            modifier = Modifier.matchParentSize(),
        )

        HiddenDiscountSwipeCartItem(
            imageRes = R.drawable.pixel_buds,
            name = "Google Pixel Buds Pro",
            description = "Noise-cancelling wireless earbuds with rich sound and long battery life.",
            price = if (isPromoApplied) "$149" else "$199",
            originalPrice = if (isPromoApplied) "$199" else null,
            quantity = 1,
            onIncrement = {},
            onDecrement = {},
            modifier = Modifier
                .matchParentSize()
                .offset {
                    val offset = swipeState.offset
                    IntOffset(if (offset.isNaN()) 0 else offset.roundToInt(), 0)
                }
                .anchoredDraggable(
                    state = swipeState,
                    orientation = Orientation.Horizontal,
                ),
        )
    }
}

@Composable
private fun BottomSection(
    state: HiddenDiscountSwipeState,
    onPromoCodeChange: (String) -> Unit,
    onApplyPromoCode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .border(
                    width = 1.dp,
                    color = HiddenDiscountSwipeOutline
                )
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PromoCodeInputField(
                value = state.promoCodeInput,
                onValueChange = onPromoCodeChange,
                isError = state.isPromoInvalid,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
            ApplyButton(
                isApplied = state.isPromoApplied,
                onClick = onApplyPromoCode,
                modifier = Modifier.fillMaxHeight(),
            )
        }
        if (state.isPromoInvalid) {
            Text(
                text = "Invalid code",
                style = TextStyle(
                    fontFamily = HostGrotesk,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                ),
                color = HiddenDiscountSwipeDiscount,
                modifier = Modifier.padding(start = 20.dp, top = 4.dp),
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        BuyButton()
        AnimatedVisibility(visible = state.banner != null) {
            ConfirmationBanner(state.banner)
        }
    }
}

@Composable
private fun PromoCodeInputField(
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean,
    modifier: Modifier = Modifier,
) {
    val borderColor = if (isError) HiddenDiscountSwipeDiscount else Color.Transparent
    val containerColor = HiddenDiscountSwipeBg

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(2.dp))
            .background(containerColor)
            .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(2.dp))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 20.sp,
                color = HiddenDiscountSwipeTextPrimary,
            ),
            cursorBrush = SolidColor(HiddenDiscountSwipeTextPrimary),
            modifier = Modifier
                .fillMaxWidth(),
            decorationBox = { innerTextField ->
                if (value.isEmpty()) {
                    Text(
                        text = "Enter Promo Code",
                        style = TextStyle(
                            fontFamily = HostGrotesk,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            lineHeight = 20.sp,
                        ),
                        color = HiddenDiscountSwipeTextDisabled,
                    )
                }
                innerTextField()
            },
        )
    }
}

@Composable
private fun ApplyButton(
    isApplied: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .width(96.dp)
            .background(
                color = if (isApplied) {
                    HiddenDiscountSwipeOutline.copy(alpha = 0.8f)
                } else {
                    HiddenDiscountSwipeOutline
                },
            )
            .clickable(enabled = !isApplied, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = if (isApplied) "Applied" else "Apply",
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                lineHeight = 20.sp,
            ),
            color = HiddenDiscountSwipeTextPrimary,
        )
    }
}

@Composable
private fun BuyButton(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(56.dp)
            .background(HiddenDiscountSwipeSnackBar),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Buy",
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 20.sp,
            ),
            color = HiddenDiscountSwipeTextAlt,
        )
    }
}

@Composable
private fun ConfirmationBanner(
    banner: HiddenDiscountSwipeBanner?,
    modifier: Modifier = Modifier,
) {
    val text = when (banner) {
        HiddenDiscountSwipeBanner.Copied -> "Copied!"
        HiddenDiscountSwipeBanner.DiscountApplied -> "Discount applied"
        null -> ""
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 16.dp)
            .height(48.dp)
            .background(HiddenDiscountSwipeSnackBar.copy(alpha = 0.55f)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = TextStyle(
                fontFamily = HostGrotesk,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                lineHeight = 18.sp,
            ),
            color = HiddenDiscountSwipeTextAlt,
        )
    }
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun HiddenDiscountSwipeScreenDefaultPreview() {
    HiddenDiscountSwipeScreen(
        state = HiddenDiscountSwipeState(),
        onPromoCodeChange = {},
        onCopyPromoCode = {},
        onApplyPromoCode = {},
        onBackClick = {},
    )
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun HiddenDiscountSwipeScreenAppliedPreview() {
    HiddenDiscountSwipeScreen(
        state = HiddenDiscountSwipeState(
            promoCodeInput = "BF2025",
            isPromoApplied = true,
            banner = HiddenDiscountSwipeBanner.DiscountApplied,
        ),
        onPromoCodeChange = {},
        onCopyPromoCode = {},
        onApplyPromoCode = {},
        onBackClick = {},
    )
}

@Preview(device = PIXEL_9_PRO)
@Composable
private fun HiddenDiscountSwipeScreenInvalidPreview() {
    HiddenDiscountSwipeScreen(
        state = HiddenDiscountSwipeState(
            promoCodeInput = "XYZ",
            isPromoInvalid = true,
        ),
        onPromoCodeChange = {},
        onCopyPromoCode = {},
        onApplyPromoCode = {},
        onBackClick = {},
    )
}
