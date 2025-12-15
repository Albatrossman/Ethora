package com.ethora.data.repo

import com.ethora.common.exception.Resource
import com.ethora.data.repo.source.WalletLocalDatasource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.WalletInfo
import com.ethora.domain.repo.WalletRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WalletRepositoryImpl @Inject constructor(
    private val local: WalletLocalDatasource
) : WalletRepository {

    override suspend fun createWallet(alias: String): Resource<Unit> {
        return catching { local.createWallet(alias = alias) }
    }

    override suspend fun importWallet(alias: String, mnemonic: String): Resource<Unit> {
        return catching { local.importWallet(alias = alias, mnemonic = mnemonic) }
    }

    override suspend fun getWallet(alias: Alias): Flow<Resource<WalletInfo?>> {
        return local.getWallet(alias = alias).asResourceFlow()
    }

    override suspend fun getWalletsAliases(): Flow<Resource<List<Alias>>> {
        return local.getWalletAliases().asResourceFlow()
    }

    override suspend fun getWalletsAddress(alias: Alias, asset: Asset): Resource<String> {
        return catching { local.getWalletAddress(alias = alias, asset = asset) }
    }

    override suspend fun deleteWallet(alias: Alias?): Resource<Unit> {
        return catching { local.deleteWallet(alias = alias) }
    }

}