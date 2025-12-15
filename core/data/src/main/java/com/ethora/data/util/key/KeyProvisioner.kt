package com.ethora.data.util.key

interface KeyProvisioner {

    fun provision()

    companion object Alias {

        const val MASTER_KEY: String = "master_key"
        const val BIO_KEK: String = "bio_kek"

    }

}