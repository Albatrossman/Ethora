package com.ethora.domain.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.math.BigDecimal
import java.time.ZonedDateTime

/**
 * Represents market information for a given cryptocurrency at a specific point in time.
 * ────────────────────────────────────────────────────────────────────────────────
 * PRICE INFORMATION
 * ────────────────────────────────────────────────────────────────────────────────
 * • currentPrice:
 *      The latest traded price of the crypto asset in a given fiat currency.
 *      This is the primary value displayed to the user and used in all portfolio
 *      and valuation calculations.
 *
 * • high24h / low24h:
 *      The highest and lowest recorded prices within the past 24 hours.
 *      These values help visualize intraday volatility and range strength.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * 24-HOUR PRICE MOVEMENT
 * ────────────────────────────────────────────────────────────────────────────────
 * • priceChange24h:
 *      The absolute price movement over the last 24 hours (in fiat currency),
 *      indicating how much value the asset has gained or lost.
 *
 * • priceChange24hPercent:
 *      The percentage change over the same window, allowing relative comparison
 *      across different assets regardless of price level.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * MARKET CAPITALIZATION METRICS
 * ────────────────────────────────────────────────────────────────────────────────
 * • marketCap:
 *      The estimated total valuation of all circulating units of the asset.
 *      Commonly used for ranking cryptocurrency size and maturity.
 *
 * • marketCapRank:
 *      The global ranking position of the asset when sorted by marketCap.
 *      Useful for displaying leaderboards or filtering major assets.
 *
 * • marketCapChange24h / marketCapChange24hPercent:
 *      Absolute and percentage changes to the asset’s total valuation over the
 *      last 24 hours. These metrics reveal whether capital is flowing in or out,
 *      beyond simple price changes.
 *
 * • fullyDilutedValuation:
 *      The theoretical market valuation if all possible units (max supply) were
 *      in circulation. Indicates how issuance schedules affect long-term value.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * TRADING ACTIVITY
 * ────────────────────────────────────────────────────────────────────────────────
 * • volume24h:
 *      The total traded value of the asset over the last 24 hours. Reflects
 *      liquidity, market interest, and volatility strength.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * SUPPLY STRUCTURE
 * ────────────────────────────────────────────────────────────────────────────────
 * • circulatingSupply:
 *      The estimated number of units currently in public circulation. This value
 *      forms the basis of marketCap and determines float availability.
 *
 * • totalSupply:
 *      The total units currently created, including locked or non-circulating
 *      tokens. Helps analyze inflation and emission schedules.
 *
 * • maxSupply:
 *      The maximum number of units that can ever exist, if the asset has a capped
 *      monetary policy. Important for evaluating scarcity and long-term valuation.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * HISTORICAL EXTREMES
 * ────────────────────────────────────────────────────────────────────────────────
 * • allTimeHigh:
 *      The highest price ever recorded for this asset. Used for performance
 *      comparisons and assessing long-term recovery potential.
 *
 * • allTimeHighChangePercent:
 *      How far the current price is from its all-time-high, expressed as a
 *      percentage. Negative values indicate "distance below ATH".
 *
 * • allTimeHighDate:
 *      The date when the ATH occurred. Helps contextualize market cycles.
 *
 * • allTimeLow:
 *      The lowest recorded price since inception.
 *
 * • allTimeLowChangePercent:
 *      Percentage increase from the all-time-low to the current price.
 *      Very high values indicate long-term asset appreciation.
 *
 * • allTimeLowDate:
 *      The date when the ATL occurred.
 *
 *
 * ────────────────────────────────────────────────────────────────────────────────
 * METADATA
 * ────────────────────────────────────────────────────────────────────────────────
 * • updatedAt:
 *      The timestamp indicating when this market snapshot was last refreshed.
 *      Ensures UI and calculations use consistent and recent data.
 *
 *
 * This model is intentionally domain-centric:
 *  - does not depend on any external API naming convention
 *  - uses strong, descriptive terminology consistent with financial analytics
 *  - is suitable for portfolio computation, UI display, and analytics layers
 */
@Serializable
data class AssetMarketData(
    val asset: Asset,
    val price: Price,
    val high24h: Price?,
    val low24h: Price?,
    val priceChange24h: Price,
    val priceChange24hPercent: Float,
    @Contextual
    val marketCap: BigDecimal?,
    val marketCapRank: Int?,
    @Contextual
    val marketCapChange24h: BigDecimal?,
    val marketCapChange24hPercent: Float?,
    @Contextual
    val fullyDilutedValuation: BigDecimal?,
    @Contextual
    val volume24h: BigDecimal?,
    @Contextual
    val circulatingSupply: BigDecimal?,
    @Contextual
    val totalSupply: BigDecimal?,
    @Contextual
    val maxSupply: BigDecimal?,
    val allTimeHigh: Price,
    val allTimeHighChangePercent: Float,
    @Contextual
    val allTimeHighDate: ZonedDateTime,
    val allTimeLow: Price,
    val allTimeLowChangePercent: Float,
    @Contextual
    val allTimeLowDate: ZonedDateTime,
    @Contextual
    val updatedAt: ZonedDateTime
)