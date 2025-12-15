package com.ethora.domain.usecase.passcode

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import javax.inject.Inject

class ChangePasscodeUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(old: CharArray, new: CharArray): Resource<Unit> {
        return repository.changePasscode(old = old, new = new)
    }

}