package com.ethora.data.util.passcode

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.domain.util.wipe
import kotlinx.coroutines.withContext
import org.bouncycastle.crypto.generators.SCrypt
import java.nio.CharBuffer
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

class PasscodeHelperImpl(
    private val dispatchers: DispatcherProvider,
    private val secureRandom: SecureRandom = SecureRandom()
) : PasscodeHelper {

    override suspend fun enroll(passcode: CharArray): PasscodeRecord {
        val salt = newSalt()
        val params = PasscodeRecord.ScryptParams.default()
        val k = deriveInternal(passcode = passcode, salt = salt, params = params)

        return try {
            PasscodeRecord(
                version = VERSION,
                salt = salt,
                params = params,
                verifier = makeVerifier(k)
            )
        } finally {
            k.wipe()
        }
    }

    override suspend fun verify(
        passcode: CharArray,
        record: PasscodeRecord
    ): Boolean {
        val k = deriveInternal(
            passcode = passcode,
            salt = record.salt,
            params = record.params
        )

        return try {
            secureEq(a = makeVerifier(k = k), b = record.verifier)
        } finally {
            k.wipe()
        }
    }

    override suspend fun deriveKey(
        passcode: CharArray,
        record: PasscodeRecord
    ): ByteArray {
        return deriveInternal(passcode = passcode, salt = record.salt, params = record.params)
    }

    override fun needsUpgrade(record: PasscodeRecord): Boolean {
        val params = PasscodeRecord.ScryptParams.default()
        return record.version != VERSION || record.params.costFactor < params.costFactor || record.params.blockSize < params.blockSize || record.params.parallelization < params.parallelization || record.params.derivedKeyLengthBytes != params.derivedKeyLengthBytes
    }

    override suspend fun upgrade(
        passcode: CharArray,
        record: PasscodeRecord
    ): PasscodeRecord {
        val salt = newSalt()
        val params = PasscodeRecord.ScryptParams.default()
        val k = deriveInternal(passcode = passcode, salt = salt, params = params)

        return try {
            PasscodeRecord(
                version = VERSION,
                salt = salt,
                params = params,
                verifier = makeVerifier(k)
            )
        } finally {
            k.wipe()
        }
    }

    override suspend fun change(
        old: CharArray,
        new: CharArray,
        record: PasscodeRecord
    ): PasscodeRecord {
        if (!verify(passcode = old, record = record)) error("Invalid PIN")

        return enroll(passcode = new)
    }

    private suspend fun deriveInternal(
        passcode: CharArray,
        salt: ByteArray,
        params: PasscodeRecord.ScryptParams
    ): ByteArray {
        return withContext(context = dispatchers.default) {
            val password = passcode.toUTF8()

            try {
                SCrypt.generate(
                    password,
                    salt,
                    params.costFactor,
                    params.blockSize,
                    params.parallelization,
                    params.derivedKeyLengthBytes
                )
            } finally {
                password.wipe()
            }
        }
    }

    private fun newSalt(): ByteArray {
        val out = ByteArray(SALT_LENGTH)
        secureRandom.nextBytes(out)
        return out
    }

    private fun makeVerifier(k: ByteArray): ByteArray {
        val mac = Mac.getInstance(HMAC_ALG)
        mac.init(SecretKeySpec(k, HMAC_ALG))
        return mac.doFinal(VERIFIER_MSG)
    }

    private fun secureEq(a: ByteArray, b: ByteArray): Boolean {
        if (a.size != b.size) return false
        var r = 0
        for (i in a.indices) r = r or (a[i].toInt() xor b[i].toInt())
        return r == 0
    }

    private fun CharArray.toUTF8(): ByteArray {
        val encoded = (UTF8).newEncoder().encode(CharBuffer.wrap(this))
        val out = ByteArray(encoded.remaining())
        encoded.get(out)
        return out
    }

    private companion object {

        const val VERSION: Int = 1
        const val SALT_LENGTH: Int = 16
        const val HMAC_ALG: String = "HmacSHA256"

        val UTF8: Charset = StandardCharsets.UTF_8
        val VERIFIER_MSG: ByteArray = "passcode.v1".toByteArray(charset = StandardCharsets.US_ASCII)

    }

}