package com.ethora.data.service.balance

import com.ethora.domain.model.Asset
import java.math.BigInteger

interface BalanceFetcher {

    suspend fun fetch(address: String, asset: Asset): BigInteger

}