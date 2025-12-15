package com.ethora.dashboard

import com.ethora.domain.model.Alias
import com.ethora.domain.model.Chain
import com.ethora.domain.model.Asset

data class ReceiveScreenState(
    val loading: Boolean = false,
    val alias: Alias? = null,
    val asset: Asset? = Asset.Coin(chain = Chain.ETHEREUM),
    val address: String? = "0x71C7656EC7ab88b098defB751B7401B5f6d8976F"
)
