package com.ethora.domain.usecase.asset

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Asset
import com.ethora.domain.repo.AssetRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEnabledAssetsUseCase @Inject constructor(private val repository: AssetRepository) {

    operator fun invoke(): Flow<Resource<List<Asset>>> {
        return repository.getEnabledAssets()
    }

}