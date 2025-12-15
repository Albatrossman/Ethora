package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.data.util.key.KeyManager
import com.ethora.data.util.crypto.CryptoHelper
import com.ethora.data.util.passcode.PasscodeRecord
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class PasscodePreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    key: KeyManager,
    private val crypto: CryptoHelper,
    private val json: Json
) : PasscodePreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    init {
        key.getSymmetricKey(
            alias = "passcode",
            biometric = false
        )
    }

    override suspend fun save(passcode: PasscodeRecord) {
        context.datastore.edit { preferences: MutablePreferences ->
            val json = json.encodeToString(value = passcode)
            val encrypted = crypto.encrypt(value = json, aad = AAD)
            preferences[Key.passcode] = encrypted
        }
    }

    override fun get(): Flow<PasscodeRecord?> {
        return context.datastore.data.map { preferences: Preferences ->
            val decrypted = preferences[passcode]?.let { crypto.decrypt(value = it, aad = AAD) }

            decrypted?.let {
                json.decodeFromString(
                    deserializer = PasscodeRecord.serializer(),
                    string = decrypted
                )
            }
        }
    }

    override suspend fun clear() {
        context.datastore.edit { preferences: MutablePreferences ->
            preferences.remove(key = passcode)
        }
    }

    private companion object Key {

        private const val FILENAME: String = "passcode_datastore"

        private val AAD: ByteArray = "passcode_record".toByteArray(Charsets.UTF_8)
        private val passcode: Preferences.Key<String> = stringPreferencesKey(name = "passcode")

    }

}