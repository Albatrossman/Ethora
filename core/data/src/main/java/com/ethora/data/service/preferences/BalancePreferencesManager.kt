package com.ethora.data.service.preferences

import com.ethora.domain.model.Alias
import com.ethora.domain.model.AssetBalance
import kotlinx.coroutines.flow.Flow

interface BalancePreferencesManager {

    suspend fun save(alias: Alias, balance: AssetBalance)

    suspend fun save(alias: Alias, balances: Collection<AssetBalance>)

    fun getAll(alias: Alias): Flow<List<AssetBalance>>

    suspend fun clear(alias: Alias)

}