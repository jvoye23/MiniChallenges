package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare

sealed interface LongPressCompareAction {
    data object OnCompareClick: LongPressCompareAction
    data class OnProductClick(val productId: Int): LongPressCompareAction
    data class OnProductLongClick(val productId: Int): LongPressCompareAction
}