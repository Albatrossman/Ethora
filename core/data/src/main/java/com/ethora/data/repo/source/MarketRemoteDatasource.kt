package com.ethora.data.repo.source

import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import com.ethora.domain.model.MarketChart

interface MarketRemoteDatasource {

    suspend fun getMarketCharts(assets: List<Asset>): Map<Asset, MarketChart>

    suspend fun getMarketData(assets: List<Asset>): List<AssetMarketData>

}