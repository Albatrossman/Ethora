package com.ethora.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class WalletInfo(
    val alias: Alias,
    val mnemonic: String
)