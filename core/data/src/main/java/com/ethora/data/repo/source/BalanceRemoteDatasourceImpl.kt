package com.ethora.data.repo.source

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.data.BuildConfig
import com.ethora.data.service.balance.BalanceFetcher
import com.ethora.data.service.balance.EvmBalanceFetcher
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.model.Chain
import javax.inject.Inject

class BalanceRemoteDatasourceImpl @Inject constructor(
    private val dispatchers: DispatcherProvider
) : BalanceRemoteDatasource {

    private val strategies = mapOf(
        Chain.ETHEREUM to EvmBalanceFetcher(url = "https://mainnet.infura.io/v3/${BuildConfig.INFURA_API_KEY}", dispatchers = dispatchers),
        Chain.SMARTCHAIN to EvmBalanceFetcher(url = "https://bsc-dataseed.binance.org", dispatchers = dispatchers),
    )

    override suspend fun getBalance(address: String, asset: Asset): AssetBalance {
        require(value = asset.chain == Chain.ETHEREUM) {
            "Only Ethereum is supported in this version. Requested chain: ${asset.chain}"
        }

        val fetcher: BalanceFetcher? = when (asset) {
            is Asset.Coin -> strategies[asset.chain]
            is Asset.Token -> when (asset.chain) {
                Chain.ETHEREUM -> strategies[asset.chain]
                Chain.SMARTCHAIN -> strategies[asset.chain]
                else -> throw IllegalArgumentException("Unsupported token type: ${asset.chain}")
            }
        }

        return AssetBalance(
            asset = asset,
            amount = fetcher?.fetch(address, asset) ?: 0.toBigInteger()
        )
    }

}