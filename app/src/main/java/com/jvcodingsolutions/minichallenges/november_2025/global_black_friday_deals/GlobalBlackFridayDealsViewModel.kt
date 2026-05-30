package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.AppLanguage
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.LanguagePreferences
import com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data.languageDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class GlobalBlackFridayDealsViewModel(
    application: Application,
) : AndroidViewModel(application) {

    private val preferences = LanguagePreferences(application.languageDataStore)

    // Read the persisted language synchronously once so the very first frame already renders
    // in the correct language/direction (no flash) after a process restart.
    private val initialLanguage: AppLanguage = runBlocking { preferences.languageFlow.first() }

    val state = preferences.languageFlow
        .map { GlobalBlackFridayDealsState(language = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = GlobalBlackFridayDealsState(language = initialLanguage),
        )

    fun onLanguageSelected(language: AppLanguage) {
        viewModelScope.launch {
            preferences.setLanguage(language)
        }
    }
}
