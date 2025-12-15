package com.ethora.domain.util

import java.util.Arrays

fun CharArray.wipe() {
    Arrays.fill(this, Char.Empty)
}

val Char.Companion.Empty
    get() = '\u0000'