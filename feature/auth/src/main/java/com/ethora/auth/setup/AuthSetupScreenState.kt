package com.ethora.auth.setup

import javax.crypto.Cipher

data class AuthSetupScreenState(
    val loading: Boolean = false,
    val step: Step = Step.SETUP,
    val passcodeLength: Int = 0,
    val confirmationFailed: Boolean = false,
    val biometricPrompt: Boolean = false,
    val biometricCipher: Cipher? = null
) {

    enum class Step {
        SETUP,
        VERIFY
    }

}