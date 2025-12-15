package com.ethora.data.util.dek

import com.ethora.data.util.crypto.BiometricCryptoHelper
import com.ethora.data.util.crypto.RawCiphertext
import com.ethora.data.util.crypto.RawCryptoHelper
import com.ethora.domain.util.wipe
import java.security.SecureRandom
import javax.crypto.Cipher

class DekManagerImpl(
    private val raw: RawCryptoHelper,
    private val bio: BiometricCryptoHelper,
    private val secureRandom: SecureRandom = SecureRandom()
) : DekManager {

    override suspend fun create(
        cipher: Cipher,
        passcodeKey: ByteArray
    ): DekRecord {
        val dek = generateRandom32Byte()

        return try {
            val encS1 = bio.encrypt(
                cipher = cipher,
                plaintext = dek,
                aad = AAD_S1
            ).encode()

            val encS2 = raw.encrypt(
                key = passcodeKey,
                plaintext = dek,
                aad = AAD_S2
            ).encode()

            DekRecord(
                version = VERSION,
                mode = DekRecord.Mode.DUAL,
                encS1 = encS1,
                encS2 = encS2
            )
        } finally {
            dek.wipe()
            passcodeKey.wipe()
        }
    }

    override suspend fun create(passcodeKey: ByteArray): DekRecord {
        val dek = generateRandom32Byte()
        return try {
            val encDek = raw.encrypt(
                key = passcodeKey,
                plaintext = dek,
                aad = AAD_DEK
            ).encode()

            DekRecord(
                version = VERSION,
                mode = DekRecord.Mode.PASSCODE,
                encS1 = null,
                encS2 = encDek
            )
        } finally {
            dek.wipe()
            passcodeKey.wipe()
        }
    }

    override suspend fun unlock(
        cipher: Cipher,
        record: DekRecord
    ): ByteArray {
        require(value = record.mode == DekRecord.Mode.DUAL) { "No biometric wrap in PASSCODE mode" }
        requireNotNull(value = record.encS1) { "No biometric wrap" }

        return bio.decrypt(
            cipher = cipher,
            payload = BiometricCryptoHelper.BiometricCiphertext.decode(string = record.encS1),
            aad = AAD_S1
        )
    }

    override suspend fun unlock(
        passcodeKey: ByteArray,
        record: DekRecord
    ): ByteArray {
        val aad = when (record.mode) {
            DekRecord.Mode.DUAL -> AAD_S2
            DekRecord.Mode.PASSCODE -> AAD_DEK
        }

        return try {
            val dek = raw.decrypt(
                key = passcodeKey,
                payload = RawCiphertext.decode(string = record.encS2),
                aad = aad
            )

            dek
        } finally {
            passcodeKey.wipe()
        }
    }

    override suspend fun rewrapS2(
        oldPasscodeKey: ByteArray,
        newPasscodeKey: ByteArray,
        record: DekRecord
    ): DekRecord {
        return try {
            when (record.mode) {
                DekRecord.Mode.DUAL -> {
                    val dek = raw.decrypt(
                        key = oldPasscodeKey,
                        payload = RawCiphertext.decode(string = record.encS2),
                        aad = AAD_S2
                    )

                    try {
                        val encS2New = raw.encrypt(
                            key = newPasscodeKey,
                            plaintext = dek,
                            aad = AAD_S2
                        ).encode()

                        record.copy(encS2 = encS2New)
                    } finally {
                        dek.wipe()
                    }
                }

                DekRecord.Mode.PASSCODE -> {
                    val dek = raw.decrypt(
                        key = oldPasscodeKey,
                        payload = RawCiphertext.decode(string = record.encS2),
                        aad = AAD_DEK
                    )

                    try {
                        val encDekNew = raw.encrypt(
                            key = newPasscodeKey,
                            plaintext = dek,
                            aad = AAD_DEK
                        ).encode()

                        record.copy(encS2 = encDekNew)
                    } finally {
                        dek.wipe()
                    }
                }
            }
        } finally {
            oldPasscodeKey.wipe()
            newPasscodeKey.wipe()
        }
    }

    override suspend fun resealS1FromDek(
        cipher: Cipher,
        dek: ByteArray,
        record: DekRecord,
    ): DekRecord {
        require(value = record.mode == DekRecord.Mode.DUAL) { "No biometric wrap in PASSCODE mode" }

        val encS1New = bio.encrypt(
            cipher = cipher,
            plaintext = dek,
            aad = AAD_S1
        ).encode()

        return record.copy(encS1 = encS1New)
    }

    private fun generateRandom32Byte(): ByteArray {
        return ByteArray(size = 32).also(block = secureRandom::nextBytes)
    }

    private companion object {

        private const val VERSION: Int = 1

        private val AAD_S1: ByteArray = "dek.wrap.biometric".toByteArray(Charsets.UTF_8)
        private val AAD_S2: ByteArray = "dek.wrap.passcode".toByteArray(Charsets.UTF_8)
        private val AAD_DEK: ByteArray = "dek.wrap.passcode_only".toByteArray(Charsets.UTF_8)

    }

}