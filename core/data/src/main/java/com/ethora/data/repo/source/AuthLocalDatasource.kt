package com.ethora.data.repo.source

import com.ethora.data.util.passcode.PasscodeRecord
import kotlinx.coroutines.flow.Flow
import javax.crypto.Cipher

interface AuthLocalDatasource {

    suspend fun getEncryptionBiometricCipher(): Cipher

    suspend fun getDecryptionBiometricCipher(): Cipher

    suspend fun getPasscode(): PasscodeRecord?

    suspend fun setPasscode(passcode: CharArray, cipher: Cipher?)

    suspend fun changePasscode(old: CharArray, new: CharArray)

    suspend fun lock()

    suspend fun unlock(passcode: CharArray)

    suspend fun unlock(cipher: Cipher)

    fun isLocked(): Flow<Boolean>

}