package com.ethora.data.util.crypto

interface CryptoHelper {

    suspend fun encrypt(value: String): String

    suspend fun encrypt(value: String, aad: ByteArray?): String

    suspend fun decrypt(value: String): String

    suspend fun decrypt(value: String, aad: ByteArray?): String

}