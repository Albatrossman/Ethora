package com.ethora.auth

import javax.crypto.Cipher

data class AuthScreenState(
    val loading: Boolean = false,
    val passcodeLength: Int = 0,
    val biometricCipher: Cipher? = null
)
