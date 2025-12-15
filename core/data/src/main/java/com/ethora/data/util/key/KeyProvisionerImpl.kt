package com.ethora.data.util.key

class KeyProvisionerImpl(private val key: KeyManager) : KeyProvisioner {

    override fun provision() {
        key.getSymmetricKey(alias = KeyProvisioner.Alias.MASTER_KEY, biometric = false)
        key.getSymmetricKey(alias = KeyProvisioner.Alias.BIO_KEK, biometric = true)
    }

}