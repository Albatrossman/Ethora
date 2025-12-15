package com.ethora.data.util

import com.ethora.data.util.crypto.RawCiphertext
import com.ethora.data.util.crypto.RawCryptoHelper

class WalletSealerImpl(private val crypto: RawCryptoHelper) : WalletSealer {

    override suspend fun seal(dek: ByteArray, alias: String, secret: String): String {
        val ciphertext = crypto.encrypt(
            key = dek,
            plaintext = secret.toByteArray(Charsets.UTF_8),
            aad = aad(alias = alias)
        )

        return ciphertext.encode()
    }

    override suspend fun unseal(dek: ByteArray, alias: String, ciphertext: String): String {
        val plaintext = crypto.decrypt(
            key = dek,
            payload = RawCiphertext.decode(string = ciphertext),
            aad = aad(alias = alias)
        )

        return String(bytes = plaintext, charset = Charsets.UTF_8)
    }

    private fun aad(alias: String): ByteArray {
        return "$AAD_PREFIX${alias.normalize()}".toByteArray(Charsets.UTF_8)
    }

    private fun String.normalize(): String {
        return this
            .trim()
            .lowercase()
            .replace(regex = Regex(pattern = "[^a-z0-9._-]"), replacement = "_")
    }

    private companion object {

        private const val AAD_PREFIX: String = "wallet::"

    }

}