package com.ethora.data.util.crypto

import com.ethora.common.dispatchers.DispatcherProvider
import kotlinx.coroutines.withContext
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

class RawCryptoHelperImpl(
    private val dispatchers: DispatcherProvider,
    private val secureRandom: SecureRandom
) : RawCryptoHelper {

    override suspend fun encrypt(
        key: ByteArray,
        plaintext: ByteArray,
        aad: ByteArray?
    ): RawCiphertext {
        val iv = ByteArray(size = 12).also(block = secureRandom::nextBytes)
        val c = Cipher.getInstance(TRANSFORMATION)
        c.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(TAG_BITS, iv))
        if (aad != null) c.updateAAD(aad)
        val ct = withContext(context = dispatchers.default) { c.doFinal(plaintext) }
        return RawCiphertext(version = VERSION, iv = iv, ciphertext = ct)
    }

    override suspend fun decrypt(
        key: ByteArray,
        payload: RawCiphertext,
        aad: ByteArray?
    ): ByteArray {
        val c = Cipher.getInstance(TRANSFORMATION)
        c.init(Cipher.DECRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(TAG_BITS, payload.iv))
        if (aad != null) c.updateAAD(aad)
        return withContext(dispatchers.default) { c.doFinal(payload.ciphertext) }
    }

    private companion object {

        const val VERSION: Int = 1
        const val TRANSFORMATION: String = "AES/GCM/NoPadding"
        const val TAG_BITS: Int = 128

    }

}