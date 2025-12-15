package com.ethora.data.util.crypto

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.data.util.key.KeyManager
import com.ethora.data.util.key.KeyProvisioner
import kotlinx.coroutines.withContext
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class BiometricCryptoHelperImpl(
    private val keyManager: KeyManager,
    private val dispatchers: DispatcherProvider
) : BiometricCryptoHelper {

    override suspend fun encrypt(
        cipher: Cipher,
        plaintext: ByteArray,
        aad: ByteArray?
    ): BiometricCryptoHelper.BiometricCiphertext {
        if (aad != null) {
            cipher.updateAAD(aad)
        }

        val ciphertext = withContext(context = dispatchers.default) {
            cipher.doFinal(plaintext)
        }

        val iv = cipher.iv ?: error("Missing IV")

        return BiometricCryptoHelper.BiometricCiphertext(
            version = VERSION,
            iv = iv,
            ciphertext = ciphertext
        )
    }

    override suspend fun decrypt(
        cipher: Cipher,
        payload: BiometricCryptoHelper.BiometricCiphertext,
        aad: ByteArray?
    ): ByteArray {
        if (aad != null) {
            cipher.updateAAD(aad)
        }

        return withContext(context = dispatchers.default) {
            cipher.doFinal(payload.ciphertext)
        }
    }

    override fun createEncryptCipher(): Cipher {
        val secretKey: SecretKey = keyManager.getSymmetricKey(
            alias = KeyProvisioner.Alias.BIO_KEK,
            biometric = true
        )

        return Cipher.getInstance(TRANSFORMATION).apply {
            init(Cipher.ENCRYPT_MODE, secretKey)
        }
    }

    override fun createDecryptCipher(iv: ByteArray): Cipher {
        val secretKey: SecretKey =
            keyManager.getSymmetricKey(
                alias = KeyProvisioner.Alias.BIO_KEK,
                biometric = true
            )

        return Cipher.getInstance(TRANSFORMATION).apply {
            init(
                Cipher.DECRYPT_MODE,
                secretKey,
                GCMParameterSpec(128, iv)
            )
        }
    }

    private companion object {

        private const val VERSION: Int = 1
        private const val TRANSFORMATION: String = "AES/GCM/NoPadding"

    }

}