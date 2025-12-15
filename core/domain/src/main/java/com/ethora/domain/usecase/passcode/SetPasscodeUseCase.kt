package com.ethora.domain.usecase.passcode

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import javax.crypto.Cipher
import javax.inject.Inject

class SetPasscodeUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(passcode: CharArray, cipher: Cipher?): Resource<Unit> {
        return repository.setPasscode(passcode = passcode, cipher = cipher)
    }

}