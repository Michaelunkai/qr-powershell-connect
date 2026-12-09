/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class TailscaleStartup {
    public static final TailscaleStartup INSTANCE = new TailscaleStartup();

    private TailscaleStartup() {
    }

    public static void connectIfNeeded(Context context) {
        int i;
        context.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                List<LinkAddress> linkAddresses = linkProperties != null ? linkProperties.getLinkAddresses() : null;
                if (linkAddresses == null) {
                    linkAddresses = EmptyList.INSTANCE;
                }
                if (linkAddresses.isEmpty()) {
                    continue;
                } else {
                    Iterator<T> it = linkAddresses.iterator();
                    while (it.hasNext()) {
                        byte[] address = ((LinkAddress) it.next()).getAddress().getAddress();
                        if (address.length == 4 && (address[0] & 255) == 100 && 64 <= (i = address[1] & 255) && i < 128) {
                            return;
                        }
                    }
                }
            }
        }
        context.sendBroadcast(new Intent("com.tailscale.ipn.CONNECT_VPN").setComponent(new ComponentName("com.tailscale.ipn", "com.tailscale.ipn.IPNReceiver")).addFlags(32));
    }
}

