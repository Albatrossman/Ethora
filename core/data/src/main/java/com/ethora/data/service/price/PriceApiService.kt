package com.ethora.data.service.price

import com.ethora.data.model.MarketChartDto
import com.ethora.data.model.MarketDataDto

interface PriceApiService {

    suspend fun getMarketChart(
        currency: String = "usd",
        cryptoId: String,
        days: Int = 7,
        precision: String = "full"
    ): MarketChartDto

    suspend fun getMarketData(
        currency: String = "usd",
        cryptoSymbols: List<String>,
        includeTokens: String = "all",
        sparkline: Boolean = true,
        priceChangePercentage: String = "24h",
        precision: String = "full",
        page: Int = 1,
        pageSize: Int = 250
    ): List<MarketDataDto>

}