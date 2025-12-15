package com.ethora.data.repo.source

import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import kotlinx.coroutines.flow.Flow

interface MarketLocalDatasource {

    suspend fun saveMarketData(data: AssetMarketData)

    suspend fun saveMarketData(data: List<AssetMarketData>)

    fun getMarketData(): Flow<List<AssetMarketData>>

    fun getMarketData(assets: List<Asset>): Flow<List<AssetMarketData>>

    suspend fun clearMarketData()

}