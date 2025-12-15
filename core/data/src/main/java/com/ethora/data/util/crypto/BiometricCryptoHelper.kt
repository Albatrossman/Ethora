package com.ethora.data.util.crypto

import android.util.Base64
import javax.crypto.Cipher

/**
 * Requires that the passed [cipher] is the SAME instance given to BiometricPrompt
 * and returned in AuthenticationResult.cryptoObject.cipher.
 */
interface BiometricCryptoHelper {

    /** ENCRYPT: [cipher] must have been init with ENCRYPT_MODE before prompting. */
    suspend fun encrypt(cipher: Cipher, plaintext: ByteArray, aad: ByteArray? = null): BiometricCiphertext

    /** DECRYPT: [cipher] must have been init with DECRYPT_MODE + GCMParameterSpec(iv) before prompting. */
    suspend fun decrypt(cipher: Cipher, payload: BiometricCiphertext, aad: ByteArray? = null): ByteArray

    fun createEncryptCipher(): Cipher

    fun createDecryptCipher(iv: ByteArray): Cipher

    data class BiometricCiphertext(
        val version: Int,
        val iv: ByteArray,
        val ciphertext: ByteArray
    ) {

        fun encode(): String {
            val v = version.toString()
            val i = Base64.encodeToString(iv, Base64.NO_WRAP)
            val c = Base64.encodeToString(ciphertext, Base64.NO_WRAP)

            return "$v|$i|$c"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as BiometricCiphertext

            if (version != other.version) return false
            if (!iv.contentEquals(other.iv)) return false
            if (!ciphertext.contentEquals(other.ciphertext)) return false

            return true
        }

        override fun hashCode(): Int {
            var result = version
            result = 31 * result + iv.contentHashCode()
            result = 31 * result + ciphertext.contentHashCode()
            return result
        }

        companion object {

            fun decode(string: String): BiometricCiphertext {
                val parts = string.split('|')
                require(parts.size == 3) { "Invalid payload" }
                return BiometricCiphertext(
                    version = parts[0].toInt(),
                    iv = Base64.decode(parts[1], Base64.NO_WRAP),
                    ciphertext = Base64.decode(parts[2], Base64.NO_WRAP)
                )
            }

        }

    }

}