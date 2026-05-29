package com.jvcodingsolutions.minichallenges.november_2025.long_press_compare

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LongPressCompareViewModel: ViewModel() {
    private val _state = MutableStateFlow(LongPressCompareUiState())
    val state = _state.asStateFlow()

    fun onAction(action: LongPressCompareAction) {
        when(action) {
            is LongPressCompareAction.OnProductLongClick -> onProductLongClick(action.productId)
            is LongPressCompareAction.OnProductClick -> onProductClick(action.productId)
            else -> Unit
        }
    }

    private fun onProductLongClick(productId: Int) {

        val currentSelectedIds = state.value.selectedProductIds

        if (currentSelectedIds.contains(productId)) {
            return
        }
        val newSelection = if (currentSelectedIds.size < 2) {
            val updated = currentSelectedIds + productId
            updated
        } else {
            // Take the first item and add the new one (replacing the second)
            val updated = listOf(currentSelectedIds[0], productId)
            updated
        }
        updateState(newSelection)
    }

    private fun onProductClick(productId: Int) {
        val currentSelected = state.value.selectedProductIds.toMutableList()

        if (currentSelected.contains(productId)) {
            currentSelected.remove(productId)
            updateState(currentSelected)
        }
    }

    private fun updateState(selectedIds: List<Int>) {
        val updatedProducts = state.value.products.map { product ->
            product.copy(isSelected = selectedIds.contains(product.id))
        }
        _state.update { it.copy(
            products = updatedProducts,
            selectedProductIds = selectedIds,
            numberOfSelectedItems = selectedIds.size,
            areTwoProductsSelected = selectedIds.size == 2
        ) }
    }
}
