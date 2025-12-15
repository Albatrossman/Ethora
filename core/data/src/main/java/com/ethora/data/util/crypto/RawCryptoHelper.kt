package com.ethora.data.util.crypto

interface RawCryptoHelper {

    suspend fun encrypt(key: ByteArray, plaintext: ByteArray, aad: ByteArray? = null): RawCiphertext

    suspend fun decrypt(key: ByteArray, payload: RawCiphertext, aad: ByteArray? = null): ByteArray

}