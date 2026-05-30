package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.unit.LayoutDirection
import com.jvcodingsolutions.minichallenges.R

/**
 * The languages supported by the Global Black Friday Deals catalog.
 *
 * Each language carries everything the UI needs to localize itself: a persistence [tag],
 * the [flagRes] shown in the switcher, the native [displayName] used in the dropdown, and
 * the [layoutDirection] applied to the whole screen (Arabic flips the interface to RTL).
 */
enum class AppLanguage(
    val tag: String,
    @DrawableRes val flagRes: Int,
    val displayName: String,
    val layoutDirection: LayoutDirection,
) {
    English("en", R.drawable.lang_english, "English", LayoutDirection.Ltr),
    Spanish("es", R.drawable.lang_spanish, "Español", LayoutDirection.Ltr),
    Arabic("ar", R.drawable.lang_arab, "العربية", LayoutDirection.Rtl);

    /** Formats a whole-number [amount] using this language's currency symbol and placement. */
    fun formatPrice(amount: Int): String = when (this) {
        English -> "$$amount"
        Spanish -> "€$amount"
        Arabic -> "$amount د.إ"
    }

    companion object {
        fun fromTag(tag: String?): AppLanguage =
            entries.firstOrNull { it.tag == tag } ?: English
    }
}
