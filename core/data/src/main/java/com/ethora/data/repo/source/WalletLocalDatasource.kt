package com.ethora.data.repo.source

import com.ethora.domain.model.Alias
import com.ethora.domain.model.Asset
import com.ethora.domain.model.WalletInfo
import kotlinx.coroutines.flow.Flow

interface WalletLocalDatasource {

    suspend fun createWallet(alias: String)

    suspend fun importWallet(alias: String, mnemonic: String)

    suspend fun getWallet(alias: Alias): Flow<WalletInfo?>

    suspend fun getWalletAliases(): Flow<List<Alias>>

    suspend fun getWalletAddress(alias: Alias, asset: Asset): String

    suspend fun deleteWallet(alias: Alias?)

}