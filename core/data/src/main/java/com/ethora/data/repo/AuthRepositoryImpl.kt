package com.ethora.data.repo

import com.ethora.common.exception.Resource
import com.ethora.data.repo.source.AuthLocalDatasource
import com.ethora.domain.repo.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.crypto.Cipher
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val local: AuthLocalDatasource
) : AuthRepository {

    override suspend fun isOnboard(): Resource<Boolean> {
        return catching {
            val passcode = local.getPasscode()
            passcode != null
        }
    }

    override suspend fun getEncryptionBiometricCipher(): Resource<Cipher> {
        return catching { local.getEncryptionBiometricCipher() }
    }

    override suspend fun getDecryptionBiometricCipher(): Resource<Cipher> {
        return catching { local.getDecryptionBiometricCipher() }
    }

    override suspend fun setPasscode(passcode: CharArray, cipher: Cipher?): Resource<Unit> {
        return catching { local.setPasscode(passcode = passcode, cipher = cipher) }
    }

    override suspend fun changePasscode(old: CharArray, new: CharArray): Resource<Unit> {
        return catching { local.changePasscode(old = old, new = new) }
    }

    override suspend fun lock(): Resource<Unit> {
        return catching { local.lock() }
    }

    override suspend fun unlock(passcode: CharArray): Resource<Unit> {
        return catching { local.unlock(passcode = passcode) }
    }

    override suspend fun unlock(cipher: Cipher): Resource<Unit> {
        return catching { local.unlock(cipher = cipher) }
    }

    override fun isLocked(): Flow<Resource<Boolean>> {
        return local.isLocked().asResourceFlow()
    }

}