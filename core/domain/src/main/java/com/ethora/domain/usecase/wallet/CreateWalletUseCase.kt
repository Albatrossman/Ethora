package com.ethora.domain.usecase.wallet

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.WalletRepository
import javax.inject.Inject

class CreateWalletUseCase @Inject constructor(private val repository: WalletRepository) {

    suspend operator fun invoke(name: String): Resource<Unit> {
        return repository.createWallet(alias = name)
    }

}