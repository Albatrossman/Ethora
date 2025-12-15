package com.ethora.wallet.main

import com.ethora.ui.util.navigation.Section

data class MainScreenState(
    val onboard: Boolean = false,
    val locked: Boolean? = null,
    val startDestination: Section = Section.Onboarding,
)
