package com.ethora.domain.repo

import com.ethora.common.exception.Repository
import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.MarketChart
import kotlinx.coroutines.flow.Flow

interface MarketRepository : Repository {

    suspend fun getMarketCharts(assets: List<Asset>): Resource<Map<Asset, MarketChart>>

    suspend fun refreshMarketData(assets: List<Asset>): Resource<Unit>

    suspend fun getMarketData(assets: List<Asset>): Flow<Resource<List<AssetMarketData>>>

}