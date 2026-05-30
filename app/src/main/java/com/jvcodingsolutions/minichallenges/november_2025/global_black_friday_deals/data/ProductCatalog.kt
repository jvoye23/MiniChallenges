package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data

import com.jvcodingsolutions.minichallenges.R
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage.Arabic
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage.English
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage.Spanish

/**
 * Hardcoded product catalog with EN/ES/AR translations and USD/EUR/AED prices,
 * taken directly from the challenge spec. Demonstration data only.
 */
val productCatalog: List<Product> = listOf(
    Product(
        id = 1,
        imageRes = R.drawable.global_black_friday_deals_image6,
        discountPercent = 38,
        names = mapOf(
            English to "Guess VINCENT Sneakers",
            Spanish to "Zapatillas Guess VINCENT",
            Arabic to "أحذية رياضية غيس فنسنت",
        ),
        newPrice = mapOf(English to 100, Spanish to 92, Arabic to 370),
        oldPrice = mapOf(English to 160, Spanish to 148, Arabic to 599),
    ),
    Product(
        id = 2,
        imageRes = R.drawable.global_black_friday_deals_image1,
        discountPercent = 56,
        names = mapOf(
            English to "Armani Exchange T-Shirt 2-pack",
            Spanish to "Pack de 2 Camisetas Armani Exchange",
            Arabic to "حزمة من 2 تي شيرت من أرماني إكستشينج",
        ),
        newPrice = mapOf(English to 35, Spanish to 32, Arabic to 129),
        oldPrice = mapOf(English to 81, Spanish to 75, Arabic to 299),
    ),
    Product(
        id = 3,
        imageRes = R.drawable.global_black_friday_deals_image2,
        discountPercent = 19,
        names = mapOf(
            English to "Gant Cotton T-Shirt",
            Spanish to "Camiseta de Algodón Gant",
            Arabic to "تي شيرت قطني من غانت",
        ),
        newPrice = mapOf(English to 46, Spanish to 42, Arabic to 169),
        oldPrice = mapOf(English to 57, Spanish to 52, Arabic to 209),
    ),
    Product(
        id = 4,
        imageRes = R.drawable.global_black_friday_deals_image4,
        discountPercent = 33,
        names = mapOf(
            English to "United Colors of Benetton Cotton Shirt",
            Spanish to "Camisa de Algodón United Colors of Benetton",
            Arabic to "قميص قطني من يونايتد كولورز أوف بينيتون",
        ),
        newPrice = mapOf(English to 27, Spanish to 25, Arabic to 100),
        oldPrice = mapOf(English to 40, Spanish to 37, Arabic to 149),
    ),
    Product(
        id = 5,
        imageRes = R.drawable.global_black_friday_deals_image7,
        discountPercent = 32,
        names = mapOf(
            English to "United Colors of Benetton Linen Blend Polo",
            Spanish to "Polo de Lino United Colors of Benetton",
            Arabic to "بولو بخليط الكتان من يونايتد كولورز أوف بينيتون",
        ),
        newPrice = mapOf(English to 51, Spanish to 47, Arabic to 190),
        oldPrice = mapOf(English to 75, Spanish to 70, Arabic to 279),
    ),
    Product(
        id = 6,
        imageRes = R.drawable.global_black_friday_deals_image,
        discountPercent = 13,
        names = mapOf(
            English to "Daniel Wellington Watch",
            Spanish to "Reloj Daniel Wellington",
            Arabic to "ساعة دانيال ويلينغتون",
        ),
        newPrice = mapOf(English to 153, Spanish to 142, Arabic to 565),
        oldPrice = mapOf(English to 177, Spanish to 165, Arabic to 659),
    ),
    Product(
        id = 7,
        imageRes = R.drawable.global_black_friday_deals_image3,
        discountPercent = 61,
        names = mapOf(
            English to "Calvin Klein Polo",
            Spanish to "Polo Calvin Klein",
            Arabic to "بولو كالفن كلاين",
        ),
        newPrice = mapOf(English to 40, Spanish to 37, Arabic to 150),
        oldPrice = mapOf(English to 103, Spanish to 96, Arabic to 389),
    ),
    Product(
        id = 8,
        imageRes = R.drawable.global_black_friday_deals_image5,
        discountPercent = 21,
        names = mapOf(
            English to "Columbia Skien Valley Outdoor Jacket",
            Spanish to "Chaqueta Outdoor Columbia Skien Valley",
            Arabic to "سترة خارجية كولومبيا سكيين فالي",
        ),
        newPrice = mapOf(English to 86, Spanish to 80, Arabic to 320),
        oldPrice = mapOf(English to 111, Spanish to 103, Arabic to 409),
    ),
)
