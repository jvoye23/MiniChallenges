package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data

import androidx.annotation.DrawableRes

/**
 * A single product in the Black Friday catalog.
 *
 * Names and prices are stored per [AppLanguage]. Prices are distinct values per currency
 * (not currency conversions) and come straight from the challenge spec.
 */
data class Product(
    val id: Int,
    @DrawableRes val imageRes: Int,
    val discountPercent: Int,
    val names: Map<AppLanguage, String>,
    val newPrice: Map<AppLanguage, Int>,
    val oldPrice: Map<AppLanguage, Int>,
) {
    fun name(language: AppLanguage): String = names[language].orEmpty()

    fun formattedNewPrice(language: AppLanguage): String =
        language.formatPrice(newPrice[language] ?: 0)

    fun formattedOldPrice(language: AppLanguage): String =
        language.formatPrice(oldPrice[language] ?: 0)

    val discountLabel: String get() = "-$discountPercent%"
}
