package com.ethora.dashboard

import com.ethora.domain.model.Alias
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.model.Portfolio
import com.ethora.domain.model.Price
import java.math.BigDecimal
import java.math.MathContext

data class DashboardScreenState(
    val loading: Boolean = false,
    val walletAliases: List<Alias> = emptyList(),
    val portfolio: Portfolio = emptyList(),
    val balances: List<AssetBalance> = emptyList(),
    val chartData: List<Double> = emptyList()
) {

    private val totalCurrentValue: BigDecimal = portfolio.fold(BigDecimal.ZERO) { acc, item ->
        acc + (item.market.price * item.balance.decimal).value
    }

    private val totalPreviousValue: BigDecimal =
        portfolio.fold(BigDecimal.ZERO) { acc, item ->
            val currentValue = (item.market.price * item.balance.decimal).value

            val changePercent = item.market.priceChange24hPercent.toBigDecimal()
            // p% -> multiplier = 1 + p/100
            val multiplier = BigDecimal.ONE + changePercent.movePointLeft(2)

            // avoid division by zero if some API returns -100%
            val previousValue =
                if (multiplier.compareTo(BigDecimal.ZERO) == 0) {
                    currentValue // fallback: treat as unchanged
                } else {
                    currentValue.divide(multiplier, MathContext.DECIMAL128)
                }

            acc + previousValue
        }

    val balance: Price = Price.from(
        value = portfolio.sumOf { (it.market.price * it.balance.decimal).value }
    )

    val growth: Float = if (totalPreviousValue.compareTo(BigDecimal.ZERO) == 0) {
        0f
    } else {
        totalCurrentValue
            .subtract(totalPreviousValue)
            .divide(totalPreviousValue, MathContext.DECIMAL128)
            .multiply(BigDecimal(100))
            .toFloat()
    }

}