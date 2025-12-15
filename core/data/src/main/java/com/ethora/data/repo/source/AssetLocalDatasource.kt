package com.ethora.data.repo.source

import com.ethora.domain.model.Asset
import kotlinx.coroutines.flow.Flow

interface AssetLocalDatasource {

    suspend fun enableAsset(asset: Asset)

    fun getAssets(): Flow<List<Asset>>

    suspend fun disableCrypto(asset: Asset)


}