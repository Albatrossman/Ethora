package com.ethora.data.service.preferences

import com.ethora.data.util.dek.DekRecord
import kotlinx.coroutines.flow.Flow

interface DekPreferencesManager {

    suspend fun save(dek: DekRecord)

    fun get(): Flow<DekRecord?>

    suspend fun clear()

}