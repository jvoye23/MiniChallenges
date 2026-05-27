package com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HiddenDiscountSwipeViewModel : ViewModel() {

    private val _state = MutableStateFlow(HiddenDiscountSwipeState())
    val state = _state.asStateFlow()

    private var bannerJob: Job? = null

    fun onPromoCodeChange(input: String) {
        _state.update { current ->
            current.copy(
                promoCodeInput = input,
                isPromoInvalid = false,
            )
        }
    }

    fun onCopyPromoCode() {
        showBanner(HiddenDiscountSwipeBanner.Copied)
    }

    fun onApplyPromoCode() {
        val current = _state.value
        if (current.isPromoApplied) return

        val normalized = current.promoCodeInput.trim().uppercase()
        if (normalized == VALID_PROMO_CODE) {
            _state.update {
                it.copy(
                    isPromoApplied = true,
                    isPromoInvalid = false,
                )
            }
            showBanner(HiddenDiscountSwipeBanner.DiscountApplied)
        } else {
            _state.update { it.copy(isPromoInvalid = true) }
        }
    }

    private fun showBanner(banner: HiddenDiscountSwipeBanner) {
        bannerJob?.cancel()
        _state.update { it.copy(banner = banner) }
        bannerJob = viewModelScope.launch {
            delay(BANNER_DURATION_MS)
            _state.update { it.copy(banner = null) }
        }
    }

    companion object {
        const val VALID_PROMO_CODE = "BF2025"
        private const val BANNER_DURATION_MS = 2_000L
    }
}
