package com.ethora.domain.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.math.BigDecimal

@Serializable
data class Price(
    @Contextual
    val value: BigDecimal,
    val currency: FiatCurrency
) {

    operator fun plus(other: Price): Price {
        require(value = this.currency == other.currency) {
            "Cannot add prices with different currencies: $currency vs ${other.currency}"
        }

        return from(value = this.value + other.value, currency = currency)
    }

    operator fun minus(other: Price): Price {
        require(value = this.currency == other.currency) {
            "Cannot subtract prices with different currencies: $currency vs ${other.currency}"
        }

        return from(value = this.value - other.value, currency = currency)
    }

    operator fun unaryMinus(): Price {
        return from(value = this.value.negate(), currency = currency)
    }

    operator fun times(quantity: BigDecimal): Price {
        return from(value = value.multiply(quantity))
    }

    fun format(
        currency: FiatCurrency = FiatCurrency.USD,
        rate: BigDecimal? = null
    ): String {
        val value = value

        val final = if (currency == FiatCurrency.USD) {
            value
        } else {
            if (rate == null) return "—"
            value.multiply(rate)
        }

        val scaled = final.setScale(2, java.math.RoundingMode.HALF_UP)
        return currency.symbol + scaled.format()
    }

    private fun BigDecimal.format(): String {
        val plain = this.toPlainString()
        val parts = plain.split(".")

        val integer = parts[0]
            .reversed()
            .chunked(size = 3)
            .joinToString(separator = ",")
            .reversed()

        return if (parts.size == 1) integer else integer + "." + parts[1]
    }

    companion object {

        val Zero: Price = from(value = BigDecimal.ZERO)

        fun from(value: BigDecimal, currency: FiatCurrency = FiatCurrency.USD): Price {
            return Price(value = value, currency = currency)
        }

    }

}