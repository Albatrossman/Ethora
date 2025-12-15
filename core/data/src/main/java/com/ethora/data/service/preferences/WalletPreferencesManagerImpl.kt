package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.data.util.crypto.CryptoHelper
import com.ethora.domain.model.Alias
import com.ethora.domain.model.WalletInfo
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class WalletPreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val crypto: CryptoHelper,
    private val json: Json
) : WalletPreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    override suspend fun save(wallet: WalletInfo) {
        context.datastore.edit { preferences: MutablePreferences ->
            val key = key(alias = wallet.alias.value)
            val json = json.encodeToString(value = wallet)
            preferences[key] = crypto.encrypt(value = json, aad = aad(alias = wallet.alias.value))
        }
    }

    override fun get(alias: Alias): Flow<WalletInfo?> {
        return context.datastore.data.map { preferences: Preferences ->
            val key = key(alias = alias.value)
            preferences[key]?.let {
                val decrypted = crypto.decrypt(value = it, aad = aad(alias = alias.value))
                json.decodeFromString(string = decrypted)
            }
        }
    }

    override fun getAliases(): Flow<List<Alias>> {
        return context.datastore.data.map { preferences: Preferences ->
            val aliases = mutableListOf<Alias>()

            preferences.asMap().entries
                .forEach { entry ->
                    val encrypted = entry.value as? String ?: return@forEach
                    val normalizedAlias = entry.key.name.removePrefix(prefix = KEY_PREFIX)
                    val decrypted = crypto.decrypt(value = encrypted, aad = aad(alias = normalizedAlias))
                    val wallet: WalletInfo = json.decodeFromString(string = decrypted)

                    aliases.add(wallet.alias)
                }

            aliases.distinctBy { it.value }.sortedBy { it.value }
        }
    }

    override suspend fun clear(alias: Alias?) {
        context.datastore.edit { preferences: MutablePreferences ->
            alias?.let {
                preferences.remove(key = key(alias = it.value))
            } ?: preferences.clear()
        }
    }

    private fun key(alias: String): Preferences.Key<String> {
        return stringPreferencesKey(name = "$KEY_PREFIX${alias.normalize()}")
    }

    private fun aad(alias: String): ByteArray {
        return "$AAD_PREFIX${alias.normalize()}".toByteArray(charset = Charsets.UTF_8)
    }

    private fun String.normalize(): String {
        return this
            .trim()
            .lowercase()
            .replace(regex = Regex(pattern = "[^a-z0-9._-]"), replacement = "_")
    }

    private companion object Key {

        private const val FILENAME: String = "wallet_datastore"
        private const val KEY_PREFIX: String = "wallet::"
        private const val AAD_PREFIX: String = "wallet_secret::"

    }

}