package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetMarketData
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class MarketDataPreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val json: Json
) : MarketDataPreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    override suspend fun save(data: AssetMarketData) {
        context.datastore.edit { prefs ->
            val key = key(asset = data.asset)
            val serialized = json.encodeToString(data)
            prefs[key] = serialized
        }
    }

    override suspend fun save(data: Collection<AssetMarketData>) {
        if (data.isEmpty()) return

        context.datastore.edit { preferences: MutablePreferences ->
            for (item in data) {
                val key = key(asset = item.asset)
                val serialized = json.encodeToString(value = item)

                preferences[key] = serialized
            }
        }

    }

    override fun getAll(): Flow<List<AssetMarketData>> {
        return context.datastore.data.map { preferences: Preferences ->
            preferences
                .asMap()
                .mapNotNull { (prefKey, value) ->
                    if (!prefKey.name.startsWith(KEY_PREFIX)) return@mapNotNull null
                    val stringValue = value as? String ?: return@mapNotNull null

                    runCatching {
                        json.decodeFromString<AssetMarketData>(stringValue)
                    }.getOrNull()
                }
        }
    }

    override fun getAll(assets: List<Asset>): Flow<List<AssetMarketData>> {
        if (assets.isEmpty()) {
            return context.datastore.data.map { emptyList() }
        }

        val keys = assets.map { key(asset = it) }.toSet()

        return context.datastore.data.map { preferences: Preferences ->
            keys.mapNotNull { key ->
                val stringValue = preferences[key] ?: return@mapNotNull null

                runCatching {
                    json.decodeFromString<AssetMarketData>(stringValue)
                }.getOrNull()
            }
        }
    }

    override suspend fun clear() {
        context.datastore.edit { preferences: MutablePreferences ->
            val keysToRemove = preferences.asMap()
                .keys
                .filter { it.name.startsWith(KEY_PREFIX) }

            keysToRemove.forEach { preferences.remove(key = it) }
        }

    }

    private fun key(asset: Asset): Preferences.Key<String> {
        val id = asset.symbol

        return stringPreferencesKey(name = "$KEY_PREFIX$id")
    }

    private companion object {

        private const val FILENAME: String = "market_datastore"
        private const val KEY_PREFIX: String = "market::"

    }

}