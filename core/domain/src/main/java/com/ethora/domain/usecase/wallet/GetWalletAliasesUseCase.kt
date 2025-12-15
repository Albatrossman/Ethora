package com.ethora.domain.usecase.wallet

import com.ethora.common.exception.Resource
import com.ethora.domain.model.Alias
import com.ethora.domain.repo.WalletRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWalletAliasesUseCase @Inject constructor(private val repository: WalletRepository) {

    suspend operator fun invoke(): Flow<Resource<List<Alias>>> {
        return repository.getWalletsAliases()
    }

}