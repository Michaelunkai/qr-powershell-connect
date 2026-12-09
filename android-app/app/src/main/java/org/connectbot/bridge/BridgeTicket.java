/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BridgeTicket {
    public final long expires;
    public final String host;
    public final String pin;
    public final int port;
    public final String token;

    public BridgeTicket(String str, int i, String str2, String str3, long j) {
        this.host = str;
        this.port = i;
        this.pin = str2;
        this.token = str3;
        this.expires = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BridgeTicket)) {
            return false;
        }
        BridgeTicket bridgeTicket = (BridgeTicket) obj;
        return this.host.equals(bridgeTicket.host) && this.port == bridgeTicket.port && this.pin.equals(bridgeTicket.pin) && this.token.equals(bridgeTicket.token) && this.expires == bridgeTicket.expires;
    }

    public final int hashCode() {
        return Long.hashCode(this.expires) + ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(ObjectListKt$$ExternalSyntheticOutline0.m(this.port, this.host.hashCode() * 31, 31), 31, this.pin), 31, this.token);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BridgeTicket(host=");
        sb.append(this.host);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", pin=");
        ObjectListKt$$ExternalSyntheticOutline0.m(sb, this.pin, ", token=", this.token, ", expires=");
        sb.append(this.expires);
        sb.append(")");
        return sb.toString();
    }
}

