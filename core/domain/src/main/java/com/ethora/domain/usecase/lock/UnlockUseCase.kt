package com.ethora.domain.usecase.lock

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import javax.crypto.Cipher
import javax.inject.Inject

class UnlockUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(passcode: CharArray): Resource<Unit> {
        return repository.unlock(passcode = passcode)
    }

    suspend operator fun invoke(cipher: Cipher): Resource<Unit> {
        return repository.unlock(cipher = cipher)
    }

}