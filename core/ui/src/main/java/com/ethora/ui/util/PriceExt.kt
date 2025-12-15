package com.ethora.ui.util

import android.icu.text.NumberFormat
import android.icu.util.Currency
import com.ethora.domain.model.Price

val Price.formatted: String
    get() {
        val formatter = NumberFormat.getCurrencyInstance().apply {
            this.currency = Currency.getInstance(this@formatted.currency.code)
            this.maximumFractionDigits = 2
            this.minimumFractionDigits = 2
        }

        val formatted = formatter.format(this.value)

        return formatted
    }