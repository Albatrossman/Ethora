package com.ethora.auth

import javax.crypto.Cipher

sealed interface AuthScreenEvent {

    class OnDigit(val value: Char) : AuthScreenEvent

    data object OnBackspace : AuthScreenEvent

    class OnBiometricSuccess(val cipher: Cipher?) : AuthScreenEvent

}