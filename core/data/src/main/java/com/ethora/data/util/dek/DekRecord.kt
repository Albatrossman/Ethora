package com.ethora.data.util.dek

import kotlinx.serialization.Serializable

@Serializable
data class DekRecord(
    val version: Int,
    val mode: Mode,
    val encS1: String?,
    val encS2: String
) {

    @Serializable
    enum class Mode {
        DUAL,
        PASSCODE
    }

}
