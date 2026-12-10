// SPDX-License-Identifier: Apache-2.0
package org.connectbot.simplesocks

import timber.log.Timber
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.net.InetAddress
import java.nio.ByteBuffer
import java.nio.charset.Charset

/**
 * Minimal SOCKS5 request reader used by the bridge port forwarding.
 *
 * Ported to clean Kotlin from the 2.0.11 decompiled source (the original
 * Kotlin was lost with the E: source clone). Behavior preserved exactly,
 * including its quirks: only IPv4 and domain-name address types yield a
 * successful result (an IPv6 request is consumed but returns false), and
 * the port is read little-endian, as in the original.
 */
class Socks5Server(inputStream: InputStream, outputStream: OutputStream) {
    enum class Command {
        CONNECT,
        BIND
    }

    enum class ResponseCode(val code: Byte) {
        SUCCESS(0),
        GENERAL_FAILURE(1),
        RULESET_DENIED(2),
        NETWORK_UNREACHABLE(3),
        HOST_UNREACHABLE(4),
        CONNECTION_REFUSED(5),
        TTL_EXPIRED(6),
        COMMAND_NOT_SUPPORTED(7),
        ADDRESS_TYPE_NOT_SUPPORTED(8)
    }

    private val input = DataInputStream(inputStream)
    private val output = DataOutputStream(outputStream)

    var command: Command? = null
    var address: InetAddress? = null
    var hostName: String? = null
    var port: Int = -1

    @Throws(IOException::class)
    fun readRequest(): Boolean {
        if (input.read() != 5) {
            Timber.w("Unsupported protocol")
            return false
        }
        command = when (input.read()) {
            1 -> Command.CONNECT
            2 -> Command.BIND
            else -> null
        }
        var valid = command != null
        if (input.read() != 0) valid = false
        when (val addressType = input.read()) {
            1 -> {
                val bytes = ByteArray(4)
                input.readFully(bytes)
                address = InetAddress.getByAddress(bytes)
            }
            3 -> {
                val bytes = ByteArray(input.read())
                input.readFully(bytes)
                hostName = Charset.forName("US-ASCII").newDecoder().decode(ByteBuffer.wrap(bytes)).toString()
            }
            else -> {
                if (addressType == 4) {
                    val bytes = ByteArray(16)
                    input.readFully(bytes)
                    address = InetAddress.getByAddress(bytes)
                }
                port = input.read() or (input.read() shl 8)
                return false
            }
        }
        port = input.read() or (input.read() shl 8)
        return valid
    }

    @Throws(IOException::class)
    fun sendReply(responseCode: ResponseCode) {
        output.write(byteArrayOf(5, responseCode.code, 0, 1, 0, 0, 0, 0, 0, 0))
    }
}