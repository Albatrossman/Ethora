package com.ethora.domain.model

import com.ethora.domain.util.decimals
import com.ethora.domain.util.symbol
import kotlinx.serialization.Serializable

@Serializable
sealed class Asset {

    /**
     * Chain or network this asset lives on (Ethereum, BSC, etc.).
     * For native coins, this is the chain of the coin itself.
     */
    abstract val chain: Chain

    /** Human-readable name, e.g. "Ethereum", "USD Coin". */
    abstract val name: String

    /** Symbol like "ETH", "USDC". */
    abstract val symbol: String

    /** Number of decimals used for balances. */
    abstract val decimals: Int

    /** URL to logo. */
    abstract val logoUrl: String?

    @Serializable
    data class Coin(override val chain: Chain) : Asset() {

        override val name: String
            get() = chain.name
        override val symbol: String
            get() = chain.symbol
        override val decimals: Int
            get() = chain.decimals
        override val logoUrl: String?
            get() = null

    }

    @Serializable
    data class Token(
        override val chain: Chain,
        override val name: String,
        override val symbol: String,
        override val decimals: Int,
        val contractAddress: String,
        override val logoUrl: String?
    ) : Asset()

}