package com.ethora.onboarding.setup

sealed interface OnboardingScreenEvent {

    data object OnCreateWalletClick : OnboardingScreenEvent

    data object OnImportWalletClick : OnboardingScreenEvent

}