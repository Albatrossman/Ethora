package com.ethora.data.mapper

import com.ethora.data.model.MarketDataDto
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.Price
import java.math.BigDecimal

internal fun MarketDataDto.domain(asset: Asset): AssetMarketData {
    return AssetMarketData(
        asset = asset,
        price = Price.from(value = this.currentPrice.toBigDecimal()),
        high24h = Price.from(value = this.high24h?.toBigDecimal() ?: BigDecimal.ZERO),
        low24h = low24h?.let { Price.from(value = it.toBigDecimal()) } ?: Price.Zero,
        priceChange24h = Price.from(value = priceChange24h.toBigDecimal()),
        priceChange24hPercent = priceChangePercentage24h,
        marketCap = marketCap?.toBigDecimal(),
        marketCapRank = marketCapRank,
        marketCapChange24h = marketCapChange24h?.toBigDecimal(),
        marketCapChange24hPercent = marketCapChangePercentage24h,
        fullyDilutedValuation = fullyDilutedValuation?.toBigDecimal(),
        volume24h = this.totalVolume?.toBigDecimal(),
        circulatingSupply = this.circulatingSupply?.toBigDecimal(),
        totalSupply = this.totalSupply?.toBigDecimal(),
        maxSupply = this.maxSupply?.toBigDecimal(),
        allTimeHigh = Price.from(value = ath.toBigDecimal()),
        allTimeHighChangePercent = athChangePercentage,
        allTimeHighDate = athDate,
        allTimeLow = Price.from(value = atl.toBigDecimal()),
        allTimeLowChangePercent = atlChangePercentage,
        allTimeLowDate = atlDate,
        updatedAt = updatedAt,
    )
}