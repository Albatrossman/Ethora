package com.ethora.domain.usecase.wallet

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.WalletRepository
import javax.inject.Inject

class ImportWalletUseCase @Inject constructor(private val repository: WalletRepository) {

    suspend operator fun invoke(alias: String, mnemonic: String): Resource<Unit> {
        return repository.importWallet(alias = alias, mnemonic = mnemonic)
    }

}