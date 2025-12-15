package com.ethora.domain.model

import java.time.ZonedDateTime

data class MarketChart(
    val prices: List<TimedValue>,
    val marketCaps: List<TimedValue>,
    val totalVolumes: List<TimedValue>
)

data class TimedValue(
    val datetime: ZonedDateTime,
    val value: Double
)
