package com.ethora.wallet.util

import android.net.Uri
import androidx.navigation.NavType
import androidx.savedstate.SavedState
import kotlinx.serialization.json.Json

inline fun <reified T> customNavType(
    json: Json = Json,
    nullable: Boolean = false
): NavType<T> = object : NavType<T>(isNullableAllowed = nullable) {

    override fun put(bundle: SavedState, key: String, value: T) {
        bundle.putString(key, json.encodeToString(value = value))
    }

    override fun get(bundle: SavedState, key: String): T? {
        val encoded = bundle.getString(key) ?: return null
        return json.decodeFromString(string = encoded)
    }

    override fun parseValue(value: String): T {
        val decoded = Uri.decode(value)
        return json.decodeFromString(string = decoded)
    }

    override fun serializeAsValue(value: T): String {
        val raw = json.encodeToString(value = value)
        return Uri.encode(raw)
    }

}