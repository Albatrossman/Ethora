package com.ethora.data.service.preferences

import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import kotlinx.coroutines.flow.Flow

interface MarketDataPreferencesManager {

    suspend fun save(data: AssetMarketData)

    suspend fun save(data: Collection<AssetMarketData>)

    fun getAll(): Flow<List<AssetMarketData>>

    fun getAll(assets: List<Asset>): Flow<List<AssetMarketData>>

    suspend fun clear()

}