package com.ethora.data.repo.source

import com.ethora.domain.model.Asset
import com.ethora.domain.model.AssetBalance

interface BalanceRemoteDatasource {

    suspend fun getBalance(address: String, asset: Asset): AssetBalance

}