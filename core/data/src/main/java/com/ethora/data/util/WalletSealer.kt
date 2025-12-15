package com.ethora.data.util

/**
 * Stores the wallet secret under DEK:
 * - Option A (recommended): random password P for web3j keystore.json, store P under DEK.
 * - Option B: raw seed/private key under DEK (if you’re not using web3j file).
 */
interface WalletSealer {

    /** Seal a random password P with DEK (or seal a given secret). Returns ciphertext string. */
    suspend fun seal(dek: ByteArray, alias: String, secret: String): String

    /** Unseal ciphertext with DEK and return the UTF-8 secret. */
    suspend fun unseal(dek: ByteArray, alias: String, ciphertext: String): String

}