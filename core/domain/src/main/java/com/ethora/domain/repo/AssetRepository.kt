package com.ethora.domain.repo

import com.ethora.common.exception.Repository
import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import kotlinx.coroutines.flow.Flow

interface AssetRepository : Repository {

    suspend fun enableAsset(asset: Asset): Resource<Unit>

    fun getEnabledAssets(): Flow<Resource<List<Asset>>>

    suspend fun disableAsset(asset: Asset): Resource<Unit>

}