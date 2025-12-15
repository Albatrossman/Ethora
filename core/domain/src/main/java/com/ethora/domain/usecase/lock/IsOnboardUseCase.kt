package com.ethora.domain.usecase.lock

import com.ethora.common.exception.DomainException
import com.ethora.common.exception.Resource
import com.ethora.common.exception.map
import com.ethora.domain.repo.WalletRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class IsOnboardUseCase @Inject constructor(private val repository: WalletRepository) {

    suspend operator fun invoke(): Resource<Boolean> {
        return try {
            repository.getWalletsAliases()
                .first()
                .map { it.isNotEmpty() }
        } catch (_: Exception) {
            Resource.Failure(exception = DomainException.Unknown)
        }
    }

}