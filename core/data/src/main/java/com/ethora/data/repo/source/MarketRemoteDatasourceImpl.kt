package com.ethora.data.repo.source

import com.ethora.common.dispatchers.DispatcherProvider
import com.ethora.data.mapper.domain
import com.ethora.data.service.price.PriceApiService
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.MarketChart
import kotlinx.coroutines.async
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MarketRemoteDatasourceImpl @Inject constructor(
    private val source: PriceApiService,
    private val dispatchers: DispatcherProvider
) : MarketRemoteDatasource {

    override suspend fun getMarketCharts(assets: List<Asset>): Map<Asset, MarketChart> {
        if (assets.isEmpty()) {
            return emptyMap()
        }

        return withContext(context = dispatchers.io) {
            val semaphore: Semaphore = Semaphore(permits = 3)

            assets.associateWith { crypto ->
                async {
                    semaphore.withPermit {
                        source.getMarketChart(cryptoId = crypto.name.lowercase()).domain()
                    }
                }
            }.mapValues { (_, deferred) -> deferred.await() }
        }
    }

    override suspend fun getMarketData(assets: List<Asset>): List<AssetMarketData> {
        if (assets.isEmpty()) {
            return emptyList()
        }

        return source.getMarketData(cryptoSymbols = assets.map { it.symbol }).map {
            it.domain(
                asset = assets.first { crypto ->
                    crypto.symbol.equals(
                        other = it.symbol,
                        ignoreCase = true
                    )
                }
            )
        }
    }

}