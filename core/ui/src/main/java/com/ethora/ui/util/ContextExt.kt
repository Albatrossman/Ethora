package com.ethora.ui.util

import android.content.Context
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricManager.Authenticators.DEVICE_CREDENTIAL
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.ethora.common.logger.Log
import com.ethora.ui.R
import javax.crypto.Cipher

val Context.isBiometricAvailable: Boolean
    get() {
        val biometric = BiometricManager.from(this)

        return when (biometric.canAuthenticate(BIOMETRIC_STRONG or DEVICE_CREDENTIAL)) {
            BiometricManager.BIOMETRIC_SUCCESS -> {
                Log.d(message = "Device supports biometric authentication.")
                true
            }
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                Log.e(message = "No biometric hardware on this device.")
                false
            }
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                Log.e(message = "Biometric hardware currently unavailable.")
                false
            }
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                Log.e(message = "No biometric credentials enrolled.")
                false
            }
            else -> false
        }
    }

fun Context.launchBiometricAuth(
    cipher: Cipher,
    onSuccess: (cipher: Cipher?) -> Unit,
    onFailure: (() -> Unit)? = null,
) {
    val fragmentActivity = this as? FragmentActivity

    if (fragmentActivity == null) {
        Log.e(message = "BiometricPrompt requires a FragmentActivity context.")
        onFailure?.invoke()

        return
    }

    val title: String = this.getString(R.string.title_biometric_unlock)
    val subtitle: String = this.getString(R.string.description_biometric_unlock)
    val biometric: BiometricManager = BiometricManager.from(fragmentActivity)
    val authenticators = BIOMETRIC_STRONG

    val canAuth = biometric.canAuthenticate(authenticators)

    if (canAuth != BiometricManager.BIOMETRIC_SUCCESS) {
        Log.e(
            message = when (canAuth) {
                BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> "No biometric hardware found."
                BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> "Biometric hardware unavailable."
                BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> "No biometrics enrolled."
                else -> "Biometric authentication not available."
            }
        )
        onFailure?.invoke()

        return
    }

    val executor = ContextCompat.getMainExecutor(fragmentActivity)
    val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle(title)
        .setSubtitle(subtitle)
        .setAllowedAuthenticators(authenticators)
        .setNegativeButtonText(this.getString(R.string.label_passcode))
        .build()

    val biometricPrompt = BiometricPrompt(
        fragmentActivity,
        executor,
        object : BiometricPrompt.AuthenticationCallback() {

            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                onSuccess(result.cryptoObject?.cipher)
            }

            override fun onAuthenticationError(errorCode: Int, errorString: CharSequence) {
                Log.e(message = "Error code: $errorCode | Cause: $errorString")
                onFailure?.invoke()
            }

            override fun onAuthenticationFailed() {
                onFailure?.invoke()
            }

        }
    )

    biometricPrompt.authenticate(promptInfo, BiometricPrompt.CryptoObject(cipher))
}