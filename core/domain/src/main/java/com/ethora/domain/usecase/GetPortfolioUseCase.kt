package com.ethora.domain.usecase

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.Portfolio
import com.ethora.domain.model.PortfolioItem
import com.ethora.domain.usecase.balance.GetBalancesUseCase
import com.ethora.domain.usecase.market.GetMarketDataUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow

class GetPortfolioUseCase @Inject constructor(
    private val getBalancesUseCase: GetBalancesUseCase,
    private val getMarketDataUseCase: GetMarketDataUseCase
) {

    operator fun invoke(
        alias: Alias = Alias.from(value = "imported")
    ): Flow<Resource<Portfolio>> = flow {
        getBalancesUseCase(alias = alias).collect { balancesResource ->
            when (balancesResource) {
                is Resource.Failure -> {
                    emit(Resource.Failure(balancesResource.exception))
                }

                is Resource.Success -> {
                    val balances: List<AssetBalance> = balancesResource.data

                    if (balances.isEmpty()) {
                        emit(Resource.Success(emptyList()))
                        return@collect
                    }

                    val assets: List<Asset> = balances
                        .map { it.asset }
                        .distinct()

                    // Get ONE snapshot of market data for these cryptos
                    val marketResource: Resource<List<AssetMarketData>> =
                        getMarketDataUseCase(assets = assets).first()

                    when (marketResource) {
                        is Resource.Failure -> {
                            emit(Resource.Failure(marketResource.exception))
                        }

                        is Resource.Success -> {
                            val marketData: List<AssetMarketData> = marketResource.data
                            val marketByAsset: Map<Asset, AssetMarketData> =
                                marketData.associateBy { it.asset }

                            val portfolioItems: List<PortfolioItem> =
                                balances.mapNotNull { balance ->
                                    val market = marketByAsset[balance.asset]
                                        ?: return@mapNotNull null

                                    PortfolioItem(
                                        asset = balance.asset,
                                        balance = balance,
                                        market = market
                                    )
                                }

                            emit(Resource.Success(portfolioItems))
                        }
                    }
                }
            }
        }
    }
}
