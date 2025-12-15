package com.ethora.data.repo.source

import com.ethora.domain.model.Alias
import com.ethora.domain.model.AssetBalance
import kotlinx.coroutines.flow.Flow

interface BalanceLocalDatasource {

    suspend fun saveBalance(alias: Alias, balance: AssetBalance)

    suspend fun saveBalances(alias: Alias, balances: List<AssetBalance>)

    fun getBalances(alias: Alias): Flow<List<AssetBalance>>

    suspend fun clearBalances(alias: Alias)

}