package com.ethora.data.service.preferences

import com.ethora.domain.model.Asset
import kotlinx.coroutines.flow.Flow

interface CryptoPreferencesManager {

    suspend fun add(asset: Asset)

    fun getAll(): Flow<List<Asset>>

    suspend fun remove(asset: Asset)

}