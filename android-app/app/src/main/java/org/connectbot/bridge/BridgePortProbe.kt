// SPDX-License-Identifier: Apache-2.0
package org.connectbot.bridge

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket

/**
 * Probes the bridge host for an SSH service.
 *
 * Ported to clean Kotlin from the 2.0.11 decompiled source (the original
 * Kotlin was lost with the E: source clone). Behavior preserved: the
 * preferred port is checked first; otherwise every port in 2222..2241 is
 * probed concurrently and the lowest open port wins (null when none is
 * open). A port counts as SSH when it answers with an "SSH-" banner
 * within 3 seconds.
 */
object BridgePortProbe {
    val RANGE = 2222..2241

    suspend fun resolve(hostname: String, preferred: Int): Int? {
        if (withContext(Dispatchers.IO) { isSsh(hostname, preferred) }) {
            return preferred
        }
        return coroutineScope {
            val open = RANGE.filter { it != preferred }.map { port ->
                async(Dispatchers.IO) { if (isSsh(hostname, port)) port else null }
            }.awaitAll().filterNotNull()
            if (preferred in open) preferred else open.minOrNull()
        }
    }

    fun isSsh(host: String, port: Int): Boolean {
        return try {
            Socket().use { socket ->
                socket.connect(InetSocketAddress(host, port), 3000)
                socket.soTimeout = 3000
                val banner = ByteArray(4)
                val input = socket.getInputStream()
                var read = 0
                while (read < 4) {
                    val count = input.read(banner, read, 4 - read)
                    if (count < 0) break
                    read += count
                }
                read == 4 && String(banner, Charsets.US_ASCII) == "SSH-"
            }
        } catch (e: Exception) {
            false
        }
    }
}