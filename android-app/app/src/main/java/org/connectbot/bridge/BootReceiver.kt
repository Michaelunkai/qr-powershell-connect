// SPDX-License-Identifier: Apache-2.0
package org.connectbot.bridge

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.content.ContextCompat
import org.connectbot.service.TerminalManager

/**
 * Restores the PowerShell bridge after boot or app update.
 *
 * Ported to clean Kotlin from the 2.0.11 decompiled source (the original
 * Kotlin was lost with the E: source clone). Behavior preserved: only acts
 * when a bridge host is configured and the bridge is not parked.
 */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        if (action != Intent.ACTION_BOOT_COMPLETED && action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        val prefs = context.getSharedPreferences("powershell-bridge", Context.MODE_PRIVATE)
        if (prefs.getLong("host", 0) > 0 && !prefs.getBoolean("parked", false)) {
            TailscaleStartup.connectIfNeeded(context)
            val restore = Intent(context, TerminalManager::class.java)
                .setAction("org.connectbot.action.RESTORE_BRIDGE")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                ContextCompat.startForegroundService(context, restore)
            } else {
                context.startService(restore)
            }
        }
    }
}