package com.ethora.data.mapper

import com.ethora.data.model.MarketChartDto
import com.ethora.domain.model.MarketChart
import com.ethora.domain.model.TimedValue
import java.time.Instant
import java.time.ZoneOffset
import java.time.ZonedDateTime

fun MarketChartDto.domain(): MarketChart {
    return MarketChart(
        prices = this.prices.map { it.toTimedValue() },
        marketCaps = this.marketCaps.map { it.toTimedValue() },
        totalVolumes = this.totalVolumes.map { it.toTimedValue() }
    )
}

private fun List<Double>.toTimedValue(): TimedValue {
    require(value = size >= 2) {
        "TimestampedValue must have at least 2 elements: [timestampMs, value]"
    }

    return TimedValue(
        datetime = this[0].toZonedDateTime(),
        value = this[1]
    )
}

private fun Double.toZonedDateTime(): ZonedDateTime {
    return ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(this.toLong()),
        ZoneOffset.UTC
    )
}