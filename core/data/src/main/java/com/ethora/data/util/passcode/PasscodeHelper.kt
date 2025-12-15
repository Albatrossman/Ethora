package com.ethora.data.util.passcode

/**
 * High-level PASSCODE auth/KDF. Owns salt/params; app never touches them directly.
 */
interface PasscodeHelper {

    /**
     * First-time setup: derive K_passcode, compute a verifier, and return a record to store.
     */
    suspend fun enroll(passcode: CharArray): PasscodeRecord

    /**
     * Quick check before expensive work. No secrets returned.
     */
    suspend fun verify(passcode: CharArray, record: PasscodeRecord): Boolean

    /**
     * Derive K_passcode (32 bytes) for decrypting the PASSCODE share (S2). Caller must zeroize after use.
     */
    suspend fun deriveKey(passcode: CharArray, record: PasscodeRecord): ByteArray

    /**
     * Decide if the stored record should be migrated to stronger params.
     */
    fun needsUpgrade(record: PasscodeRecord): Boolean

    /**
     * Re-enroll with stronger params using the same PASSCODE (used after login).
     */
    suspend fun upgrade(passcode: CharArray, record: PasscodeRecord): PasscodeRecord

    /**
     * Change: returns a fresh record for the new PASSCODE (you will rewrap S2 with it).
     */
    suspend fun change(old: CharArray, new: CharArray, record: PasscodeRecord): PasscodeRecord

}