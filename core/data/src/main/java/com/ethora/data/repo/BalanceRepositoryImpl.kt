package com.ethora.data.repo

import com.ethora.common.exception.Resource
import com.ethora.data.repo.source.BalanceLocalDatasource
import com.ethora.data.repo.source.BalanceRemoteDatasource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance
import com.ethora.domain.repo.BalanceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BalanceRepositoryImpl @Inject constructor(
    private val local: BalanceLocalDatasource,
    private val remote: BalanceRemoteDatasource
) : BalanceRepository {

    override suspend fun saveBalances(alias: Alias, balances: List<AssetBalance>): Resource<Unit> {
        return catching { local.saveBalances(alias = alias, balances = balances) }
    }

    override fun getBalances(alias: Alias): Flow<Resource<List<AssetBalance>>> {
        return local.getBalances(alias = alias).asResourceFlow()
    }

    override suspend fun getBalance(address: String, asset: Asset): Resource<AssetBalance> {
        return catching { remote.getBalance(address = address, asset = asset) }
    }

}