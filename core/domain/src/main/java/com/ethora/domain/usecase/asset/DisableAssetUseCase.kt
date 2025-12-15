package com.ethora.domain.usecase.asset

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.repo.AssetRepository
import javax.inject.Inject

class DisableAssetUseCase @Inject constructor(private val repository: AssetRepository) {

    suspend operator fun invoke(asset: Asset): Resource<Unit> {
        return repository.disableAsset(asset = asset)
    }

}