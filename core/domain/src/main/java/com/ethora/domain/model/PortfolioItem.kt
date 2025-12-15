package com.ethora.domain.model

data class PortfolioItem(
    val asset: Asset,
    val balance: AssetBalance,
    val market: AssetMarketData
)

typealias Portfolio = List<PortfolioItem>