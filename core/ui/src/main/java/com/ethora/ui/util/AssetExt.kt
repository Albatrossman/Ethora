package com.ethora.ui.util

import androidx.annotation.DrawableRes
import com.ethora.domain.model.Asset
import com.ethora.ui.R

val Asset.iconResId: Int
    @DrawableRes
    get() = when (this.symbol) {
        "BTC" -> R.drawable.ic_asset_bitcoin
        "ETH" -> R.drawable.ic_asset_ethereum
        "USDT" -> R.drawable.ic_asset_tether
        "TRX" -> R.drawable.ic_asset_tron
        else -> R.drawable.ic_primary_send_light_24
    }