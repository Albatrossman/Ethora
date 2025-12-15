package com.ethora.ui.util.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    data object Onboarding : Screen()

    @Serializable
    data class Setup(val action: OnboardingAction) : Screen()

    @Serializable
    data object CreateWallet : Screen()

    @Serializable
    data object ImportWallet : Screen()

    @Serializable
    data object Auth : Screen()

    @Serializable
    data object Dashboard : Screen()

    @Serializable
    data object Receive : Screen()

    @Serializable
    data object Analyze : Screen()

    @Serializable
    data object Settings : Screen()

}