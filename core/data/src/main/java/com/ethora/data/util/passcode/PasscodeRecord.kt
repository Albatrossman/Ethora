package com.ethora.data.util.passcode

import kotlinx.serialization.Serializable

@Serializable
data class PasscodeRecord(
    val version: Int,
    val salt: ByteArray,
    val params: ScryptParams,
    val verifier: ByteArray
) {

    @Serializable
    data class ScryptParams(
        val costFactor: Int,
        val blockSize: Int,
        val parallelization: Int,
        val derivedKeyLengthBytes: Int = 32
    ) {

        companion object {

            fun default(): ScryptParams {
                return ScryptParams(
                    costFactor = 1 shl 14,
                    blockSize = 8,
                    parallelization = 1,
                    derivedKeyLengthBytes = 32
                )
            }

            fun strong(): ScryptParams {
                return ScryptParams(
                    costFactor = 1 shl 15,
                    blockSize = 8,
                    parallelization = 1,
                    derivedKeyLengthBytes = 32
                )
            }

        }

    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as PasscodeRecord

        if (version != other.version) return false
        if (!salt.contentEquals(other = other.salt)) return false
        if (params != other.params) return false
        if (!verifier.contentEquals(other = other.verifier)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = version
        result = 31 * result + salt.contentHashCode()
        result = 31 * result + params.hashCode()
        result = 31 * result + verifier.contentHashCode()
        return result
    }

}