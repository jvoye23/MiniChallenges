package com.jvcodingsolutions.minichallenges.april_2026.guided_feature_tour

enum class TutorialStep(
    val stepNumber: Int,
    val totalSteps: Int,
    val description: String,
    val buttonText: String
) {
    SEARCH_ICON(1, 4, "Use search to quickly find your tasks", "Next"),
    FILTER_ROW(2, 4, "Filter your tasks by status", "Next"),
    TASK_LIST(3, 4, "Your tasks will appear here", "Next"),
    FAB(4, 4, "Tap here to create a new task", "Finish");

    fun next(): TutorialStep? = entries.getOrNull(ordinal + 1)
}

data class GuidedFeatureTourState(
    val showStartDialog: Boolean = false,
    val isTutorialActive: Boolean = false,
    val currentStep: TutorialStep? = null
)
