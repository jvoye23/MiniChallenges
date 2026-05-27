package com.jvcodingsolutions.minichallenges.may_2026

import kotlin.time.Duration

data class TimerState(
    val isRunning: Boolean,
    val duration: Duration
)


// Questions: Timer across all screens in a SharedViewModel