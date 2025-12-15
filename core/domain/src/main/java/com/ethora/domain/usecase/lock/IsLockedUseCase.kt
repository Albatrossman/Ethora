package com.ethora.domain.usecase.lock

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsLockedUseCase @Inject constructor(private val repository: AuthRepository) {

    operator fun invoke(): Flow<Resource<Boolean>> {
        return repository.isLocked()
    }

}