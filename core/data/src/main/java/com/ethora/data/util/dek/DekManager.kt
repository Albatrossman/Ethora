package com.ethora.data.util.dek

import javax.crypto.Cipher

/**
 * Splits DEK (Data Encryption Key) into S1 (biometric) and S2 (PIN). Never stores DEK in storage.
 */
interface DekManager {

    /**
     * First-time setup:
     *  - generate DEK (32B)
     *  - S1 = random 32B, S2 = DEK xor S1
     *  - encS1 = encrypt S1 with biometric cipher (BIO_KEK) [aad="dek_s1"]
     *  - encS2 = encrypt S2 with Tink AEAD using K_pin         [aad="dek_s2"]
     * Returns a DekRecord to persist.
     *
     * @param cipher Authenticated (via BiometricPrompt) ENCRYPT cipher for BIO_KEK.
     * @param passcodeKey   32B key derived via PasscodeHelper. Caller must wipe after use.
     */
    suspend fun create(cipher: Cipher, passcodeKey: ByteArray): DekRecord

    /**
     * First-time setup:
     *  - generate DEK (32B)
     *  - S1 = random 32B, S2 = DEK xor S1
     *  - encS1 = encrypt S1 with biometric cipher (BIO_KEK) [aad="dek_s1"]
     *  - encS2 = encrypt S2 with Tink AEAD using K_pin         [aad="dek_s2"]
     * Returns a DekRecord to persist.
     *
     * @param passcodeKey   32B key derived via PasscodeHelper. Caller must wipe after use.
     */
    suspend fun create(passcodeKey: ByteArray): DekRecord

    /**
     * Unlock:
     *  - decrypt S1 using biometric DECRYPT cipher [aad="dek_s1"]
     *  - decrypt S2 using K_pin                    [aad="dek_s2"]
     *  - DEK = S1 xor S2   (returned; caller must wipe)
     *
     * @param cipher Authenticated (via BiometricPrompt) DECRYPT cipher for BIO_KEK with payload IV.
     */
    suspend fun unlock(cipher: Cipher, record: DekRecord): ByteArray

    /**
     * Unlock:
     *  - decrypt S1 using biometric DECRYPT cipher [aad="dek_s1"]
     *  - decrypt S2 using K_pin                    [aad="dek_s2"]
     *  - DEK = S1 xor S2   (returned; caller must wipe)
     */
    suspend fun unlock(passcodeKey: ByteArray, record: DekRecord): ByteArray

    /**
     * Rewrap S2 when PIN changes:
     *  - decrypt S2 with old K_pin, re-encrypt with new K_pin. S1 unchanged.
     */
    suspend fun rewrapS2(oldPasscodeKey: ByteArray, newPasscodeKey: ByteArray, record: DekRecord): DekRecord

    /**
     * Reseal S1 under a new biometric key (e.g., after re-enrollment) IF you still hold DEK in memory:
     *  - S1 = DEK xor S2(old)
     *  - encS1' = encrypt with new biometric ENCRYPT cipher [aad="dek_s1"]
     */
    suspend fun resealS1FromDek(cipher: Cipher, dek: ByteArray, record: DekRecord): DekRecord

}