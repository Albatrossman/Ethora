package com.ethora.data.service.preferences

import com.ethora.domain.model.Alias
import com.ethora.domain.model.WalletInfo
import kotlinx.coroutines.flow.Flow

interface WalletPreferencesManager {

    suspend fun save(wallet: WalletInfo)

    fun get(alias: Alias): Flow<WalletInfo?>

    fun getAliases(): Flow<List<Alias>>

    suspend fun clear(alias: Alias? = null)

}