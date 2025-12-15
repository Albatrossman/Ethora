package com.ethora.auth.setup

import javax.crypto.Cipher

sealed interface AuthSetupScreenEvent {

    class OnDigit(val value: Char) : AuthSetupScreenEvent

    data object OnBackspace : AuthSetupScreenEvent

    data object OnBiometricDialogDismissRequest : AuthSetupScreenEvent

    class OnBiometricSuccess(val cipher: Cipher?) : AuthSetupScreenEvent

}