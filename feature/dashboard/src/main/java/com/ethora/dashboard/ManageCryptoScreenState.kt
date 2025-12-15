package com.ethora.dashboard

import com.ethora.domain.model.Asset

data class ManageCryptoScreenState(
    val assets: List<Asset> = emptyList()
)
