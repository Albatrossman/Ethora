package com.ethora.data.repo.source

import com.ethora.data.service.preferences.MarketDataPreferencesManager
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MarketLocalDatasourceImpl @Inject constructor(
    private val source: MarketDataPreferencesManager
) : MarketLocalDatasource {

    override suspend fun saveMarketData(data: AssetMarketData) {
        return source.save(data = data)
    }

    override suspend fun saveMarketData(data: List<AssetMarketData>) {
        return source.save(data = data)
    }

    override fun getMarketData(): Flow<List<AssetMarketData>> {
        return source.getAll()
    }

    override fun getMarketData(assets: List<Asset>): Flow<List<AssetMarketData>> {
        return source.getAll(assets = assets)
    }

    override suspend fun clearMarketData() {
        return source.clear()
    }

}