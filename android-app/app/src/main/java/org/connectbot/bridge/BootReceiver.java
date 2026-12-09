/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.view.MenuItemCompat$Api26Impl;
import org.connectbot.service.TerminalManager;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 798292259) {
                if (iHashCode != 1737074039 || !action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
                    return;
                }
            } else if (!action.equals("android.intent.action.BOOT_COMPLETED")) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("powershell-bridge", 0);
            if (sharedPreferences.getLong("host", 0L) > 0 && !sharedPreferences.getBoolean("parked", false)) {
                TailscaleStartup.INSTANCE.getClass();
                TailscaleStartup.connectIfNeeded(context);
                Intent action2 = new Intent(context, (Class<?>) TerminalManager.class).setAction("org.connectbot.action.RESTORE_BRIDGE");
                if (Build.VERSION.SDK_INT >= 26) {
                    MenuItemCompat$Api26Impl.startForegroundService(context, action2);
                } else {
                    context.startService(action2);
                }
            }
        }
    }
}

