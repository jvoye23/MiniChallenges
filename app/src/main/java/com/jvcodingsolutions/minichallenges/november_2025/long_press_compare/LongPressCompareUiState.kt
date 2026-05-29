package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare

data class LongPressCompareUiState(
    val products: List<ProductsToCompare> = productsToCompare,
    val numberOfSelectedItems: Int = 0,
    val areTwoProductsSelected: Boolean = false,
    val selectedProductIds: List<Int> = emptyList()
)
