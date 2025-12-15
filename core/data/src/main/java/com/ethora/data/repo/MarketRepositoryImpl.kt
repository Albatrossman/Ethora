package com.ethora.data.repo

import com.ethora.common.exception.Resource
import com.ethora.data.repo.source.MarketLocalDatasource
import com.ethora.data.repo.source.MarketRemoteDatasource
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.MarketChart
import com.ethora.domain.repo.MarketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MarketRepositoryImpl @Inject constructor(
    private val local: MarketLocalDatasource,
    private val remote: MarketRemoteDatasource
) : MarketRepository {

    override suspend fun getMarketCharts(assets: List<Asset>): Resource<Map<Asset, MarketChart>> {
        return catching { remote.getMarketCharts(assets = assets) }
    }

    override suspend fun refreshMarketData(assets: List<Asset>): Resource<Unit> {
        return catching {
            val data = remote.getMarketData(assets = assets)
            local.saveMarketData(data = data)
        }
    }

    override suspend fun getMarketData(assets: List<Asset>): Flow<Resource<List<AssetMarketData>>> {
        return local.getMarketData().asResourceFlow()
    }

}