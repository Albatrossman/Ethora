package com.ethora.data.service.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.model.Chain
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.time.ZonedDateTime
import javax.inject.Inject

class BalancePreferencesManagerImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val json: Json
) : BalancePreferencesManager {

    private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name = FILENAME)

    override suspend fun save(alias: Alias, balance: AssetBalance) {
        context.datastore.edit { preferences: MutablePreferences ->
            val key = key(
                alias = alias.value,
                type = balance.asset.chain,
                contractAddress = (balance.asset as? Asset.Token)?.contractAddress
            )

            val stored = StoredBalance(
                alias = alias.value,
                type = balance.asset.chain.name,
                symbol = balance.asset.symbol,
                decimals = balance.asset.decimals,
                contractAddress = (balance.asset as? Asset.Token)?.contractAddress,
                amount = balance.amount.toString(),
                lastModified = ZonedDateTime.now()
            )

            preferences[key] = json.encodeToString(value = stored)
        }
    }

    override suspend fun save(alias: Alias, balances: Collection<AssetBalance>) {
        if (balances.isEmpty()) {
            return
        }

        context.datastore.edit { preferences: MutablePreferences ->
            balances.forEach { balance ->
                val key = key(
                    alias = alias.value,
                    type = balance.asset.chain,
                    contractAddress = (balance.asset as? Asset.Token)?.contractAddress
                )

                val stored = StoredBalance(
                    alias = alias.value,
                    type = balance.asset.chain.name,
                    symbol = balance.asset.symbol,
                    decimals = balance.asset.decimals,
                    contractAddress = (balance.asset as? Asset.Token)?.contractAddress,
                    amount = balance.amount.toString(),
                    lastModified = ZonedDateTime.now()
                )

                preferences[key] = json.encodeToString(value = stored)
            }
        }
    }

    override fun getAll(alias: Alias): Flow<List<AssetBalance>> {
        val prefix = prefix(alias = alias.value)

        return context.datastore.data.map { preferences: Preferences ->
            preferences.asMap()
                .filterKeys { it.name.startsWith(prefix) }
                .mapNotNull { (_, value) ->
                    val encoded = value as? String ?: return@mapNotNull null

                    val stored: StoredBalance = json.decodeFromString(string = encoded)

                    val asset: Asset = if (stored.contractAddress == null) {
                        Asset.Coin(chain = Chain.valueOf(value = stored.type))
                    } else {
                        Asset.Token(
                            chain = Chain.valueOf(value = stored.type),
                            name = "",
                            symbol = stored.symbol,
                            decimals = stored.decimals,
                            contractAddress = stored.contractAddress,
                            logoUrl = null
                        )
                    }

                    AssetBalance(
                        asset = asset,
                        amount = stored.amount.toBigInteger()
                    )
                }
        }
    }

    override suspend fun clear(alias: Alias) {
        val prefix = prefix(alias = alias.value)

        context.datastore.edit { preferences: MutablePreferences ->
            preferences.asMap()
                .keys
                .filter { it.name.startsWith(prefix) }
                .forEach { preferences.remove(key = it) }
        }
    }

    private fun prefix(alias: String): String {
        return "$KEY_PREFIX${alias.normalize()}::"
    }

    private fun key(alias: String, type: Chain, contractAddress: String?): Preferences.Key<String> {
        val normalizedAlias = alias.normalize()
        val chain = type.name.lowercase()
        val ca = contractAddress?.lowercase().orEmpty().ifEmpty { "native" }

        return stringPreferencesKey(name = "$KEY_PREFIX${normalizedAlias}::$chain::$ca")
    }

    private fun String.normalize(): String {
        return trim()
            .lowercase()
            .replace(regex = Regex(pattern = "[^a-z0-9._-]"), replacement = "_")
    }

    @Serializable
    data class StoredBalance(
        val alias: String,
        val type: String,
        val symbol: String,
        val decimals: Int,
        val contractAddress: String?,
        val amount: String,
        @Contextual
        val lastModified: ZonedDateTime
    )

    private companion object {

        private const val FILENAME: String = "balance_datastore"
        private const val KEY_PREFIX: String = "balance::"
    }

}