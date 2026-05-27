package com.jvcodingsolutions.minichallenges.april_2026.guided_feature_tour

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GuidedFeatureTourViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _state = MutableStateFlow(GuidedFeatureTourState())
    val state = _state.asStateFlow()

    init {
        val completed = prefs.getBoolean(KEY_TOUR_COMPLETED, false)
        val skipped = prefs.getBoolean(KEY_TOUR_SKIPPED, false)
        if (!completed && !skipped) {
            _state.update { it.copy(showStartDialog = true) }
        }
    }

    fun onSkipTour() {
        prefs.edit().putBoolean(KEY_TOUR_SKIPPED, true).apply()
        _state.update { it.copy(showStartDialog = false) }
    }

    fun onStartTour() {
        _state.update {
            it.copy(
                showStartDialog = false,
                isTutorialActive = true,
                currentStep = TutorialStep.SEARCH_ICON
            )
        }
    }

    fun onNextStep() {
        val next = _state.value.currentStep?.next() ?: return
        _state.update { it.copy(currentStep = next) }
    }

    fun onFinishTour() {
        prefs.edit().putBoolean(KEY_TOUR_COMPLETED, true).apply()
        _state.update {
            it.copy(
                isTutorialActive = false,
                currentStep = null
            )
        }
    }

    companion object {
        private const val PREFS_NAME = "guided_feature_tour_prefs"
        private const val KEY_TOUR_COMPLETED = "tour_completed"
        private const val KEY_TOUR_SKIPPED = "tour_skipped"
    }
}
