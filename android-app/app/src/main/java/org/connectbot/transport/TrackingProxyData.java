/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.transport;

import androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact$EnumUnboxingSharedUtility;
import com.trilead.ssh2.ProxyData;
import java.net.Socket;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class TrackingProxyData implements ProxyData {
    public final int ipVersion;
    public volatile Socket socket;

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SpecialEffectsController$Operation$LifecycleImpact$EnumUnboxingSharedUtility.values(3).length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public TrackingProxyData(int i) {
        if (i == 0) {
            throw null;
        }
        this.ipVersion = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    @Override // com.trilead.ssh2.ProxyData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.net.Socket openConnection(int r6, int r7, java.lang.String r8) throws java.io.IOException {
        /*
            r5 = this;
            r8.getClass()
            java.net.InetAddress[] r0 = java.net.InetAddress.getAllByName(r8)
            r0.getClass()
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)
            int r1 = r5.ipVersion
            int r1 = androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact$EnumUnboxingSharedUtility.ordinal(r1)
            r2 = 1
            if (r1 == r2) goto L41
            r3 = 2
            if (r1 == r3) goto L24
            org.connectbot.transport.TrackingProxyData$openConnection$$inlined$sortedBy$1 r1 = new org.connectbot.transport.TrackingProxyData$openConnection$$inlined$sortedBy$1
            r1.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r0, r1)
            goto L5c
        L24:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof java.net.Inet6Address
            if (r4 == 0) goto L2d
            r1.add(r3)
            goto L2d
        L3f:
            r0 = r1
            goto L5c
        L41:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L4a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof java.net.Inet4Address
            if (r4 == 0) goto L4a
            r1.add(r3)
            goto L4a
        L5c:
            boolean r1 = r0.isEmpty()
            r3 = 0
            if (r1 != 0) goto L9e
            java.util.Iterator r0 = r0.iterator()
        L67:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8f
            java.lang.Object r1 = r0.next()
            java.net.InetAddress r1 = (java.net.InetAddress) r1
            java.net.Socket r3 = new java.net.Socket
            r3.<init>()
            r3.setTcpNoDelay(r2)     // Catch: java.io.IOException -> L89
            r3.setKeepAlive(r2)     // Catch: java.io.IOException -> L89
            java.net.InetSocketAddress r4 = new java.net.InetSocketAddress     // Catch: java.io.IOException -> L89
            r4.<init>(r1, r6)     // Catch: java.io.IOException -> L89
            r3.connect(r4, r7)     // Catch: java.io.IOException -> L89
            r5.socket = r3     // Catch: java.io.IOException -> L89
            return r3
        L89:
            r1 = move-exception
            r3.close()     // Catch: java.io.IOException -> L8d
        L8d:
            r3 = r1
            goto L67
        L8f:
            if (r3 == 0) goto L92
            goto L9d
        L92:
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r5 = "Could not connect to "
            java.lang.String r5 = r5.concat(r8)
            r3.<init>(r5)
        L9d:
            throw r3
        L9e:
            java.lang.String r5 = "No usable address for "
            java.lang.String r5 = r5.concat(r8)
            com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$3(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.transport.TrackingProxyData.openConnection(int, int, java.lang.String):java.net.Socket");
    }
}

