package com.ethora.domain.repo

import com.ethora.common.exception.Repository
import com.ethora.common.exception.Resource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import kotlinx.coroutines.flow.Flow

interface BalanceRepository : Repository {

    suspend fun saveBalances(alias: Alias, balances: List<AssetBalance>): Resource<Unit>

    fun getBalances(alias: Alias): Flow<Resource<List<AssetBalance>>>

    suspend fun getBalance(address: String, asset: Asset): Resource<AssetBalance>

}