package com.jvcodingsolutions.minichallenges.november_2025.global_black_friday_deals.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** App-scoped DataStore holding the user's selected language. */
val Context.languageDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "global_black_friday_deals"
)

/**
 * Persists and observes the selected [AppLanguage] so the choice survives app restarts
 * and process death.
 */
class LanguagePreferences(
    private val dataStore: DataStore<Preferences>,
) {
    val languageFlow: Flow<AppLanguage> = dataStore.data.map { prefs ->
        AppLanguage.fromTag(prefs[LANGUAGE_KEY])
    }

    suspend fun setLanguage(language: AppLanguage) {
        dataStore.edit { prefs ->
            prefs[LANGUAGE_KEY] = language.tag
        }
    }

    private companion object {
        val LANGUAGE_KEY = stringPreferencesKey("language")
    }
}
