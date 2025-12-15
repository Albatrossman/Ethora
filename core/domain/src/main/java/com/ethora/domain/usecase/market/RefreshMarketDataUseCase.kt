package com.ethora.domain.usecase.market

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.repo.MarketRepository
import javax.inject.Inject

class RefreshMarketDataUseCase @Inject constructor(private val repository: MarketRepository) {

    suspend operator fun invoke(assets: List<Asset>): Resource<Unit> {
        if (assets.isEmpty()) {
            return Resource.Success(data = Unit)
        }

        return repository.refreshMarketData(assets = assets)
    }

}