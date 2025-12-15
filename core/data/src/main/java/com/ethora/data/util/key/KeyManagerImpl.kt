package com.ethora.data.util.key

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyInfo
import android.security.keystore.KeyProperties
import android.security.keystore.StrongBoxUnavailableException
import java.security.KeyStore
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.SecretKeyFactory

class KeyManagerImpl(private val context: Context) : KeyManager {

    private val keyStore: KeyStore = KeyStore.getInstance(KEYSTORE_TYPE).apply { load(null) }

    override val isStrongBoxSupported: Boolean
        get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P && context.packageManager.hasSystemFeature(PackageManager.FEATURE_STRONGBOX_KEYSTORE)

    override fun getSymmetricKey(alias: String, biometric: Boolean): SecretKey {
        (keyStore.getKey(alias, null) as? SecretKey)?.let { key ->
            if (matches(alias, requireAuth = biometric)) return key
            keyStore.deleteEntry(alias)
        }

        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, KEYSTORE_TYPE)
        val specSb = spec(alias, biometric, strongBox = isStrongBoxSupported)

        return try {
            gen.init(specSb)
            gen.generateKey()
        } catch (_: StrongBoxUnavailableException) {
            val specTee = spec(alias, biometric, strongBox = false)
            gen.init(specTee)
            gen.generateKey()
        }
    }

    private fun spec(
        alias: String,
        biometric: Boolean,
        strongBox: Boolean
    ): KeyGenParameterSpec {
        val b = KeyGenParameterSpec.Builder(
            alias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .setRandomizedEncryptionRequired(true)

        if (biometric) {
            b.setUserAuthenticationRequired(true)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                b.setUnlockedDeviceRequired(true)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                b.setUserAuthenticationParameters(0, KeyProperties.AUTH_BIOMETRIC_STRONG)
                b.setInvalidatedByBiometricEnrollment(true)
            } else {
                b.setUserAuthenticationValidityDurationSeconds(120)
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P && strongBox) {
            b.setIsStrongBoxBacked(true)
        }

        return b.build()
    }

    private fun matches(alias: String, requireAuth: Boolean): Boolean {
        return try {
            val key = keyStore.getKey(alias, null) as? SecretKey ?: return false
            val info = SecretKeyFactory.getInstance(KeyProperties.KEY_ALGORITHM_AES, KEYSTORE_TYPE)
                .getKeySpec(key, KeyInfo::class.java) as KeyInfo

            val authOk = if (requireAuth) info.isUserAuthenticationRequired else !info.isUserAuthenticationRequired
            authOk && info.keySize == 256 && info.blockModes.contains(KeyProperties.BLOCK_MODE_GCM)
        } catch (_: Throwable) {
            false
        }
    }

    private companion object {

        const val KEYSTORE_TYPE: String = "AndroidKeyStore"

    }

}