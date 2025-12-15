package com.ethora.data.service.price

import com.ethora.data.BuildConfig
import com.ethora.data.model.MarketChartDto
import com.ethora.data.model.MarketDataDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import javax.inject.Inject

class PriceApiServiceImpl @Inject constructor(private val client: HttpClient) : PriceApiService {

    override suspend fun getMarketChart(
        currency: String,
        cryptoId: String,
        days: Int,
        precision: String
    ): MarketChartDto {
        return client.get(urlString = "$BASE_URL/coins/$cryptoId/market_chart") {
            this.header(key = "x-cg-demo-api-key", value = BuildConfig.COINGECHO_API_KEY)
            this.parameter(key = "vs_currency", value = currency)
            this.parameter(key = "id", value = cryptoId)
            this.parameter(key = "days", value = days)
            this.parameter(key = "precision", value = precision)
        }.body()
    }

    override suspend fun getMarketData(
        currency: String,
        cryptoSymbols: List<String>,
        includeTokens: String,
        sparkline: Boolean,
        priceChangePercentage: String,
        precision: String,
        page: Int,
        pageSize: Int
    ): List<MarketDataDto> {
        if (cryptoSymbols.isEmpty()) return emptyList()

        val symbolsParam = cryptoSymbols.joinToString(separator = ",")

        return client.get(urlString = "$BASE_URL/coins/markets") {
            this.header(key = "x-cg-demo-api-key", value = BuildConfig.COINGECHO_API_KEY)
            this.parameter(key = "vs_currency", value = currency)
            this.parameter(key = "symbols", value = symbolsParam)
            this.parameter(key = "sparkline", value = sparkline)
            this.parameter(key = "price_change_percentage", value = priceChangePercentage)
            this.parameter(key = "precision", value = precision)
            this.parameter(key = "per_page", value = pageSize)
            this.parameter(key = "page", value = page)
        }.body()
    }


    companion object {

        private const val BASE_URL = "https://api.coingecko.com/api/v3"

    }

}