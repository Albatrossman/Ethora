package com.ethora.auth.setup

sealed interface AuthSetupScreenEffect {

    data object ShowConfirmationError : AuthSetupScreenEffect

}