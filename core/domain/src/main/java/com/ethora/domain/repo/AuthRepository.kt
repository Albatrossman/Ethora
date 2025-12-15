package com.ethora.domain.repo

import com.ethora.common.exception.Repository
import com.ethora.common.exception.Resource
import kotlinx.coroutines.flow.Flow
import javax.crypto.Cipher

interface AuthRepository : Repository {

    suspend fun isOnboard(): Resource<Boolean>

    suspend fun getEncryptionBiometricCipher(): Resource<Cipher>

    suspend fun getDecryptionBiometricCipher(): Resource<Cipher>

    suspend fun setPasscode(passcode: CharArray, cipher: Cipher?): Resource<Unit>

    suspend fun changePasscode(old: CharArray, new: CharArray): Resource<Unit>

    suspend fun lock(): Resource<Unit>

    suspend fun unlock(passcode: CharArray): Resource<Unit>

    suspend fun unlock(cipher: Cipher): Resource<Unit>

    fun isLocked(): Flow<Resource<Boolean>>

}