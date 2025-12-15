package com.ethora.domain.repo

import com.ethora.common.exception.Repository
import com.ethora.common.exception.Resource
import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.WalletInfo
import kotlinx.coroutines.flow.Flow

interface WalletRepository : Repository {

    suspend fun createWallet(alias: String): Resource<Unit>

    suspend fun importWallet(alias: String, mnemonic: String): Resource<Unit>

    suspend fun getWallet(alias: Alias): Flow<Resource<WalletInfo?>>

    suspend fun getWalletsAliases(): Flow<Resource<List<Alias>>>

    suspend fun getWalletsAddress(alias: Alias, asset: Asset): Resource<String>

    suspend fun deleteWallet(alias: Alias?): Resource<Unit>

}