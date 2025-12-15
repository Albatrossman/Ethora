package com.ethora.domain.util

import java.text.NumberFormat
import java.util.Locale

fun Double.toCurrency(locale: Locale = Locale.getDefault()): String {
    val formatter = NumberFormat.getCurrencyInstance(locale)
    return formatter.format(this)
}