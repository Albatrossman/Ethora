package com.ethora.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MarketChartDto(
    @SerialName(value = "prices")
    val prices: List<TimestampedValue>,
    @SerialName(value = "market_caps")
    val marketCaps: List<TimestampedValue>,
    @SerialName(value = "total_volumes")
    val totalVolumes: List<TimestampedValue>
)

typealias TimestampedValue = List<Double>