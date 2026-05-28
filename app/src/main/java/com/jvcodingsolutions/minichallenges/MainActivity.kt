package com.jvcodingsolutions.minichallenges

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jvcodingsolutions.minichallenges.navigation.NavigationRoot
import com.jvcodingsolutions.minichallenges.november_2025.circular_stock_tracker.CircularStockTrackerScreen
import com.jvcodingsolutions.minichallenges.november_2025.hidden_discount_swipe.HiddenDiscountSwipeScreenRoot
import com.jvcodingsolutions.minichallenges.november_2025.sticky_add_banner.StickyAddBannerScreen
import com.jvcodingsolutions.minichallenges.ui.theme.MiniChallengesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniChallengesTheme {

                CircularStockTrackerScreen()
                //StickyAddBannerScreen()
                //HiddenDiscountSwipeScreenRoot()

                // NavigationRoot for April 2026 MiniChallenges
                //NavigationRoot()
            }
        }
    }
}
