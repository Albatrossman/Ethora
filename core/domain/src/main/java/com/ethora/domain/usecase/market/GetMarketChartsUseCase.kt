package com.ethora.domain.usecase.market

import com.ethora.common.exception.DomainException
import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.model.MarketChart
import com.ethora.domain.repo.MarketRepository
import com.ethora.domain.usecase.asset.GetEnabledAssetsUseCase
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject

class GetMarketChartsUseCase @Inject constructor(
    private val getEnabledAssetsUseCase: GetEnabledAssetsUseCase,
    private val repository: MarketRepository
) {

    suspend operator fun invoke(): Resource<Map<Asset, MarketChart>> {
        val cryptos = when (val cryptosResource = getEnabledAssetsUseCase().firstOrNull()) {
            is Resource.Success -> cryptosResource.data
            is Resource.Failure -> return cryptosResource
            null -> return Resource.Failure(DomainException.Unknown)
        }

        if (cryptos.isEmpty()) {
            return Resource.Success(data = emptyMap())
        }

        return repository.getMarketCharts(assets = cryptos)
    }

}