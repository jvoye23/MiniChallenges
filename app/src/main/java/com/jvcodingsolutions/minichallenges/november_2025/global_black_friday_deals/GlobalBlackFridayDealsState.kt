package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals

import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.Product
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.productCatalog

data class GlobalBlackFridayDealsState(
    val language: AppLanguage = AppLanguage.English,
    val products: List<Product> = productCatalog,
)
