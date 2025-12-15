package com.ethora.data.util.key

import javax.crypto.SecretKey

interface KeyManager {

    /**
     * Checks if StrongBox is supported on the device.
     */
    val isStrongBoxSupported: Boolean

    fun getSymmetricKey(alias: String, biometric: Boolean): SecretKey

}