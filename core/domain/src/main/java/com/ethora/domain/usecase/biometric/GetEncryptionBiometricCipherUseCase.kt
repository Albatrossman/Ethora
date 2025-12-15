package com.ethora.domain.usecase.biometric

import com.ethora.common.exception.Resource
import com.ethora.domain.repo.AuthRepository
import javax.crypto.Cipher
import javax.inject.Inject

class GetEncryptionBiometricCipherUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(): Resource<Cipher> {
        return repository.getEncryptionBiometricCipher()
    }

}