package com.ethora.ui.util.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Section {

    @Serializable
    data object Onboarding : Section()

    @Serializable
    data object Dashboard : Section()

    @Serializable
    data object Analyze : Section()

    @Serializable
    data object Settings : Section()

}