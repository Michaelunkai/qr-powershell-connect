// SPDX-License-Identifier: Apache-2.0
package org.connectbot.bridge

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.connectbot.util.PubkeyUtils
import org.junit.Assert.assertArrayEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.security.KeyPairGenerator
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.SecretKey

@RunWith(AndroidJUnit4::class)
class BridgeKeyVaultDeviceTest {
    @Test
    fun legacyBlobDecryptsWithTheShippedAliasThroughPubkeyUtils() {
        val pair = KeyPairGenerator.getInstance("RSA").apply { initialize(2048) }.generateKeyPair()
        // Initialize the app's wrapping key, then construct the legacy wire format independently.
        BridgeKeyVault.wrap(byteArrayOf(0))
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        val wrappingKey = store.getKey("powershell-connect-wrapping-v1", null) as SecretKey
        val cipher = Cipher.getInstance("AES/GCM/NoPadding").apply { init(Cipher.ENCRYPT_MODE, wrappingKey) }
        val legacy = "PSKEY1".toByteArray(Charsets.US_ASCII) + cipher.iv + cipher.doFinal(pair.private.encoded)

        assertArrayEquals(pair.private.encoded, BridgeKeyVault.unwrapIfNeeded(legacy))
        assertArrayEquals(pair.private.encoded, PubkeyUtils.decodePrivate(legacy, "RSA")!!.encoded)
    }
}
