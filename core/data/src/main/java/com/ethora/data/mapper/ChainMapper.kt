package com.ethora.data.mapper

import com.ethora.domain.model.Chain

fun Chain.wallet(): wallet.core.jni.CoinType {
    return wallet.core.jni.CoinType.valueOf(value = this.name)
}