package com.jvcodingsolutions.minichallenges

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.jvcodingsolutions.minichallenges.navigation.GlobalBlackFridayDealsRoute
import com.jvcodingsolutions.minichallenges.navigation.LongPressCompareDetailRoute
import com.jvcodingsolutions.minichallenges.navigation.LongPressCompareListRoute
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.GlobalBlackFridayDealsScreenRoot
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.LongPressCompareDetailScreenRoot
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.LongPressCompareScreenRoot
import com.jvcodingsolutions.minichallenges.november_2025.long_press_compare.productsToCompare
import com.jvcodingsolutions.minichallenges.ui.theme.MiniChallengesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniChallengesTheme {
                val backStack = rememberNavBackStack(GlobalBlackFridayDealsRoute)
                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = entryProvider<NavKey> {
                        entry<GlobalBlackFridayDealsRoute> {
                            GlobalBlackFridayDealsScreenRoot()
                        }
                        entry<LongPressCompareListRoute> {
                            LongPressCompareScreenRoot(
                                navigateToCompareDetailScreen = { productAId, productBId ->
                                    backStack.add(
                                        LongPressCompareDetailRoute(
                                            productAId = productAId,
                                            productBId = productBId
                                        )
                                    )
                                }
                            )
                        }
                        entry<LongPressCompareDetailRoute> { route ->
                            val productA = productsToCompare.first { it.id == route.productAId }
                            val productB = productsToCompare.first { it.id == route.productBId }
                            LongPressCompareDetailScreenRoot(
                                productA = productA,
                                productB = productB,
                                onBackClick = { backStack.removeLastOrNull() }
                            )
                        }
                    }
                )

                //CircularStockTrackerScreen()
                //StickyAddBannerScreen()
                //HiddenDiscountSwipeScreenRoot()

                // NavigationRoot for April 2026 MiniChallenges
                //NavigationRoot()
            }
        }
    }
}
