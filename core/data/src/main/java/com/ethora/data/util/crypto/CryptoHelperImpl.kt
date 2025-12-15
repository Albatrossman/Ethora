package com.ethora.data.util.crypto

import android.content.Context
import android.util.Base64
import com.ethora.common.dispatchers.DispatcherProvider
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeyTemplates
import com.google.crypto.tink.RegistryConfiguration
import com.google.crypto.tink.config.TinkConfig
import com.google.crypto.tink.integration.android.AndroidKeysetManager
import kotlinx.coroutines.withContext

class CryptoHelperImpl(
    context: Context,
    keyAlias: String,
    private val dispatchers: DispatcherProvider
) : CryptoHelper {

    private val aead: Aead

    init {
        TinkConfig.register()

        val handle = AndroidKeysetManager.Builder()
            .withKeyTemplate(KeyTemplates.get("AES256_GCM"))
            .withSharedPref(context, KEYSET, FILENAME)
            .withMasterKeyUri("android-keystore://$keyAlias")
            .build()
            .keysetHandle

        aead = handle.getPrimitive(
            RegistryConfiguration.get(),
            Aead::class.java
        )
    }

    override suspend fun encrypt(value: String): String {
        return withContext(context = dispatchers.default) {
            Base64.encodeToString(
                aead.encrypt(value.toByteArray(), null),
                Base64.NO_WRAP
            )
        }
    }

    override suspend fun encrypt(value: String, aad: ByteArray?): String {
        return withContext(context = dispatchers.default) {
            Base64.encodeToString(
                aead.encrypt(value.toByteArray(), aad),
                Base64.NO_WRAP
            )
        }
    }

    override suspend fun decrypt(value: String): String {
        return withContext(context = dispatchers.default) {
            String(
                bytes = aead.decrypt(Base64.decode(value, Base64.NO_WRAP), null),
                charset = Charsets.UTF_8
            )
        }
    }

    override suspend fun decrypt(value: String, aad: ByteArray?): String {
        return withContext(context = dispatchers.default) {
            String(
                bytes = aead.decrypt(Base64.decode(value, Base64.NO_WRAP), aad),
                charset = Charsets.UTF_8
            )
        }
    }

    private companion object {

        private const val KEYSET: String = "ethora_keyset"
        private const val FILENAME: String = "ethora_secure_file"

    }

}