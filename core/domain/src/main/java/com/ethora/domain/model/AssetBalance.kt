package com.ethora.domain.model

import java.math.BigDecimal
import java.math.BigInteger

data class AssetBalance(
    val asset: Asset,
    val amount: BigInteger
) {

    val decimal: BigDecimal
        get() = amount
            .toBigDecimal()
            .movePointLeft(asset.decimals)
            .stripTrailingZeros()

    val formatted: String
        get() = decimal.toPlainString()

}