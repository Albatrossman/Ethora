package com.ethora.data.repo.source

import com.ethora.data.service.preferences.DekPreferencesManager
import com.ethora.data.service.preferences.PasscodePreferencesManager
import com.ethora.data.util.crypto.BiometricCryptoHelper
import com.ethora.data.util.dek.DekManager
import com.ethora.data.util.passcode.PasscodeHelper
import com.ethora.data.util.passcode.PasscodeRecord
import com.ethora.domain.util.session.Session
import com.ethora.domain.util.wipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.crypto.Cipher
import javax.inject.Inject

class AuthLocalDatasourceImpl @Inject constructor(
    private val biometricCryptoHelper: BiometricCryptoHelper,
    private val passcodePreferencesManager: PasscodePreferencesManager,
    private val dekPreferencesManager: DekPreferencesManager,
    private val passcodeHelper: PasscodeHelper,
    private val dekManager: DekManager,
    private val session: Session
): AuthLocalDatasource {

    override suspend fun getEncryptionBiometricCipher(): Cipher {
        return biometricCryptoHelper.createEncryptCipher()
    }

    override suspend fun getDecryptionBiometricCipher(): Cipher {
        val record = dekPreferencesManager.get().firstOrNull() ?: throw IllegalStateException("DekRecord missing")
        val payload = BiometricCryptoHelper.BiometricCiphertext.decode(record.encS1!!)
        return biometricCryptoHelper.createDecryptCipher(iv = payload.iv)
    }


    override suspend fun getPasscode(): PasscodeRecord? {
        return passcodePreferencesManager.get().firstOrNull()
    }

    override suspend fun setPasscode(passcode: CharArray, cipher: Cipher?) {
        return try {
            val passcodeRecord = passcodeHelper.enroll(passcode)
            passcodePreferencesManager.save(passcode = passcodeRecord)

            val key = passcodeHelper.deriveKey(passcode, passcodeRecord)
            val dekRecord = if (cipher == null) {
                dekManager.create(passcodeKey = key)
            } else {
                dekManager.create(passcodeKey = key, cipher = cipher)
            }

            dekPreferencesManager.save(dek = dekRecord)
            unlock(passcode = passcode)
        } finally {
            passcode.wipe()
        }
    }

    override suspend fun changePasscode(old: CharArray, new: CharArray) {
        val passcodeRecord = passcodePreferencesManager.get().firstOrNull() ?: error("PasscodeRecord missing")

        require(value = passcodeHelper.verify(passcode = old, record = passcodeRecord)) { "Invalid passcode" }

        val newPasscodeRecord = passcodeHelper.enroll(passcode = new)
        passcodePreferencesManager.save(passcode = newPasscodeRecord)

        val oldKey = passcodeHelper.deriveKey(old, passcodeRecord)
        val newKey = passcodeHelper.deriveKey(new, newPasscodeRecord)

        val dekRec = dekPreferencesManager.get().firstOrNull() ?: error("DekRecord missing")
        val updated = dekManager.rewrapS2(oldPasscodeKey = oldKey, newPasscodeKey = newKey, record = dekRec)
        dekPreferencesManager.save(dek = updated)

        old.wipe(); new.wipe()
    }

    override suspend fun lock() {
        return session.close()
    }

    override suspend fun unlock(passcode: CharArray) {
        val dekRecord = dekPreferencesManager.get().firstOrNull() ?: error("DekRecord missing")
        val passcodeRecord = passcodePreferencesManager.get().firstOrNull() ?: error("PasscodeRecord missing")
        val passcodeKey = this.passcodeHelper.deriveKey(passcode = passcode, record = passcodeRecord)
        val dek = dekManager.unlock(passcodeKey = passcodeKey, record = dekRecord)
        session.open(dek = dek)

        passcode.wipe()
    }

    override suspend fun unlock(cipher: Cipher) {
        val dekRecord = dekPreferencesManager.get().firstOrNull() ?: error("DekRecord missing")
        val dek = dekManager.unlock(cipher = cipher, record = dekRecord)

        session.open(dek = dek)
    }

    override fun isLocked(): Flow<Boolean> {
        return session.isActive.map { !it }
    }

}