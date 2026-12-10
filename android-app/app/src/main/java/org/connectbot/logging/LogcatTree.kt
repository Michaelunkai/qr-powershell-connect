// SPDX-License-Identifier: Apache-2.0
package org.connectbot.logging

import android.util.Log
import timber.log.Timber

/**
 * Timber tree that mirrors logcat output for INFO and above.
 *
 * Ported to clean Kotlin from the 2.0.11 decompiled source (the original
 * Kotlin was lost with the E: source clone). Behavior preserved: messages
 * below INFO are dropped, a null tag defaults to "ConnectBot", and a
 * throwable is appended as a stack trace.
 */
class LogcatTree : Timber.Tree() {
    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        if (priority < Log.INFO) return
        val finalTag = tag ?: "ConnectBot"
        if (t == null) {
            Log.println(priority, finalTag, message)
        } else {
            Log.println(priority, finalTag, message + "\n" + Log.getStackTraceString(t))
        }
    }
}