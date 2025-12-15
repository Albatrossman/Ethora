package com.ethora.data.util.crypto

import android.util.Base64

data class RawCiphertext(
    val version: Int,
    val iv: ByteArray,
    val ciphertext: ByteArray
) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as RawCiphertext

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

    fun encode(): String {
        val v = version.toString()
        val i = Base64.encodeToString(iv, Base64.NO_WRAP)
        val c = Base64.encodeToString(ciphertext, Base64.NO_WRAP)
        return "$v|$i|$c"
    }

    companion object {

        fun decode(string: String): RawCiphertext {
            val p = string.split('|')
            require(p.size == 3) { "Invalid payload" }
            return RawCiphertext(
                version = p[0].toInt(),
                iv = Base64.decode(p[1], Base64.NO_WRAP),
                ciphertext = Base64.decode(p[2], Base64.NO_WRAP)
            )
        }

    }

}
