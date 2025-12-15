package com.ethora.domain.usecase.lock

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import javax.inject.Inject

class LockUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(): Resource<Unit> {
        return repository.lock()
    }

}