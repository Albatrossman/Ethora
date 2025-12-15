package com.ethora.data.repo.source

import com.ethora.data.service.preferences.BalancePreferencesManager
import com.ethora.domain.model.Alias
import com.ethora.domain.model.AssetBalance
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BalanceLocalDatasourceImpl @Inject constructor(
    private val source: BalancePreferencesManager
) : BalanceLocalDatasource {

    override suspend fun saveBalance(alias: Alias, balance: AssetBalance) {
        return source.save(alias = alias, balance = balance)
    }

    override suspend fun saveBalances(alias: Alias, balances: List<AssetBalance>) {
        return source.save(alias = alias, balances = balances)
    }

    override fun getBalances(alias: Alias): Flow<List<AssetBalance>> {
        return source.getAll(alias = alias)
    }

    override suspend fun clearBalances(alias: Alias) {
        return source.clear(alias = alias)
    }

}