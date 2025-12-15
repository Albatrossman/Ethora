package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.domain.model.Asset
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class CryptoPreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val json: Json
) : CryptoPreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    override suspend fun add(asset: Asset) {
        context.datastore.edit { preferences: MutablePreferences ->
            val key = key(asset)
            val encoded = json.encodeToString(value = asset)

            preferences[key] = encoded
        }
    }

    override fun getAll(): Flow<List<Asset>> {
        return context.datastore.data.map { preferences: Preferences ->
            preferences.asMap().mapNotNull { (_, value) ->
                (value as? String)?.let { encoded ->
                    json.decodeFromString<Asset>(string = encoded)
                }
            }
        }
    }

    override suspend fun remove(asset: Asset) {
        context.datastore.edit { preferences: MutablePreferences ->
            val key = key(asset = asset)

            preferences.remove(key = key)
        }
    }

    private fun key(asset: Asset): Preferences.Key<String> {
        val id: String = when (asset) {
            is Asset.Coin -> "coin::${asset.chain.name.lowercase()}"
            is Asset.Token -> "token::${asset.chain.name.lowercase()}::${asset.contractAddress.lowercase()}"
        }

        return stringPreferencesKey(name = "$KEY_PREFIX$id")
    }

    private companion object Key {

        private const val FILENAME: String = "asset_datastore"
        private const val KEY_PREFIX: String = "asset::"

    }

}