/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.logging;

import android.util.Log;
import timber.log.Timber;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class LogcatTree extends Timber.Tree {
    @Override // timber.log.Timber.Tree
    public final void log(int i, String str, String str2, Throwable th) {
        if (i < 4) {
            return;
        }
        if (str == null) {
            str = "ConnectBot";
        }
        if (th == null) {
            Log.println(i, str, str2);
            return;
        }
        Log.println(i, str, str2 + "\n" + Log.getStackTraceString(th));
    }
}

