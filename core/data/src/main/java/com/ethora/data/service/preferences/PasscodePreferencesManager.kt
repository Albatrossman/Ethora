package com.ethora.data.service.preferences

import com.ethora.data.util.passcode.PasscodeRecord
import kotlinx.coroutines.flow.Flow

interface PasscodePreferencesManager {

    suspend fun save(passcode: PasscodeRecord)

    fun get(): Flow<PasscodeRecord?>

    suspend fun clear()

}