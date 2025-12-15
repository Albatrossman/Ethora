package com.ethora.data.repo

import com.ethora.common.exception.Resource
import com.ethora.data.repo.source.AssetLocalDatasource
import com.ethora.domain.model.Asset
import com.ethora.domain.repo.AssetRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AssetRepositoryImpl @Inject constructor(
    private val local: AssetLocalDatasource
) : AssetRepository {

    override suspend fun enableAsset(asset: Asset): Resource<Unit> {
        return catching { local.enableAsset(asset = asset) }
    }

    override fun getEnabledAssets(): Flow<Resource<List<Asset>>> {
        return local.getAssets().asResourceFlow()
    }

    override suspend fun disableAsset(asset: Asset): Resource<Unit> {
        return catching { local.disableCrypto(asset = asset) }
    }

}