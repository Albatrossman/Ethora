package com.ethora.domain.usecase.market

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.repo.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMarketDataUseCase @Inject constructor(private val repository: MarketRepository) {

    suspend operator fun invoke(assets: List<Asset>): Flow<Resource<List<AssetMarketData>>> {
        return repository.getMarketData(assets = assets)
    }

}