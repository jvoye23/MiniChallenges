package com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe

data class HiddenDiscountSwipeState(
    val promoCodeInput: String = "",
    val isPromoApplied: Boolean = false,
    val isPromoInvalid: Boolean = false,
    val banner: HiddenDiscountSwipeBanner? = null,
)

enum class HiddenDiscountSwipeBanner {
    Copied,
    DiscountApplied,
}
