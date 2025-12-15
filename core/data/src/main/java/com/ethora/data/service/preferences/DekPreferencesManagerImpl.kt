package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.data.util.crypto.CryptoHelper
import com.ethora.data.util.dek.DekRecord
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class DekPreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val crypto: CryptoHelper,
    private val json: Json
) : DekPreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    override suspend fun save(dek: DekRecord) {
        context.datastore.edit { preferences: MutablePreferences ->
            val json = json.encodeToString(value = dek)
            val encrypted = crypto.encrypt(value = json, aad = AAD)
            preferences[Key.dek] = encrypted
        }
    }

    override fun get(): Flow<DekRecord?> {
        return context.datastore.data.map { preferences: Preferences ->
            val decrypted = preferences[dek]?.let { crypto.decrypt(value = it, aad = AAD) }

            decrypted?.let {
                json.decodeFromString(
                    deserializer = DekRecord.serializer(),
                    string = decrypted
                )
            }
        }
    }

    override suspend fun clear() {
        context.datastore.edit { preferences: MutablePreferences ->
            preferences.remove(key = dek)
        }
    }

    private companion object Key {

        private const val FILENAME: String = "dek_datastore"

        private val AAD: ByteArray = "dek_record".toByteArray(Charsets.UTF_8)
        private val dek: Preferences.Key<String> = stringPreferencesKey(name = "dek")

    }

}