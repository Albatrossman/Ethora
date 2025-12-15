package com.ethora.ui.util

fun Float.formatAsPercentage(): String {
    return "%+.2f%%".format(this)
}