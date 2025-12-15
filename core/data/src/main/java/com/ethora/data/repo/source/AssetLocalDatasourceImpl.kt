package com.ethora.data.repo.source

import com.ethora.data.service.preferences.CryptoPreferencesManager
import com.ethora.domain.model.Asset
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AssetLocalDatasourceImpl @Inject constructor(
    private val source: CryptoPreferencesManager
) : AssetLocalDatasource {

    override suspend fun enableAsset(asset: Asset) {
        return source.add(asset = asset)
    }

    override fun getAssets(): Flow<List<Asset>> {
        return source.getAll()
    }

    override suspend fun disableCrypto(asset: Asset) {
        return source.remove(asset = asset)
    }

}