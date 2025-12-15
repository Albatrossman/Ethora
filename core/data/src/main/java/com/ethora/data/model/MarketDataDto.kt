package com.ethora.data.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.time.ZonedDateTime

@Serializable
data class MarketDataDto(
    @SerialName("id")
    val id: String,
    @SerialName("symbol")
    val symbol: String,
    @SerialName("name")
    val name: String,
    @SerialName(value = "image")
    val image: String,
    @SerialName(value = "current_price")
    val currentPrice: Double,
    @SerialName(value = "market_cap")
    val marketCap: Double? = null,
    @SerialName(value = "market_cap_rank")
    val marketCapRank: Int? = null,
    @SerialName(value = "fully_diluted_valuation")
    val fullyDilutedValuation: Double? = null,
    @SerialName(value = "total_volume")
    val totalVolume: Double? = null,
    @SerialName(value = "high_24h")
    val high24h: Double? = null,
    @SerialName(value = "low_24h")
    val low24h: Double? = null,
    @SerialName(value = "price_change_24h")
    val priceChange24h: Double,
    @SerialName(value = "price_change_percentage_24h")
    val priceChangePercentage24h: Float,
    @SerialName(value = "market_cap_change_24h")
    val marketCapChange24h: Double? = null,
    @SerialName(value = "market_cap_change_percentage_24h")
    val marketCapChangePercentage24h: Float? = null,
    @SerialName(value = "circulating_supply")
    val circulatingSupply: Double? = null,
    @SerialName(value = "total_supply")
    val totalSupply: Double? = null,
    @SerialName(value = "max_supply")
    val maxSupply: Double? = null,
    @SerialName(value = "ath")
    val ath: Double,
    @SerialName(value = "ath_change_percentage")
    val athChangePercentage: Float,
    @Contextual
    @SerialName(value = "ath_date")
    val athDate: ZonedDateTime,
    @SerialName(value = "atl")
    val atl: Double,
    @SerialName(value = "atl_change_percentage")
    val atlChangePercentage: Float,
    @Contextual
    @SerialName(value = "atl_date")
    val atlDate: ZonedDateTime,
    @Contextual
    @SerialName(value = "last_updated")
    val updatedAt: ZonedDateTime
)