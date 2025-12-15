package com.ethora.domain.util

import java.util.Arrays

fun ByteArray.wipe() {
    Arrays.fill(this, 0.toByte())
}