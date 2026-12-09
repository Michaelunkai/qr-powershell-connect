/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import android.util.Base64;
import com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BridgeEnrollment {
    public static final BridgeEnrollment INSTANCE = new BridgeEnrollment();

    private BridgeEnrollment() {
    }

    public static BridgeTicket parse$default(BridgeEnrollment bridgeEnrollment, String str) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        bridgeEnrollment.getClass();
        str.getClass();
        int length = str.length();
        if (40 > length || length >= 4097) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Scan a complete, fresh pairing QR");
            return null;
        }
        URI uri = new URI(StringsKt.trim(str).toString());
        boolean z = Intrinsics.areEqual(uri.getScheme(), "https") && Intrinsics.areEqual(uri.getHost(), "qrbridge.invalid") && uri.getPort() == -1;
        if (uri.getUserInfo() != null || uri.getQuery() != null || !Intrinsics.areEqual(uri.getPath(), "/enroll")) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Invalid pairing link");
            return null;
        }
        if (!z && (!Intrinsics.areEqual(uri.getScheme(), "http") || uri.getPort() != 8080)) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Invalid pairing link");
            return null;
        }
        String fragment = uri.getFragment();
        if (fragment == null) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6("Pairing link is incomplete");
            return null;
        }
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{40,4000}");
        patternCompile.getClass();
        if (!patternCompile.matcher(fragment).matches()) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Invalid pairing details");
            return null;
        }
        byte[] bArrDecode = Base64.decode(fragment, 10);
        bArrDecode.getClass();
        JSONObject jSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
        if (jSONObject.getInt("v") != 1) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Unsupported pairing version");
            return null;
        }
        String string = jSONObject.getString("host");
        string.getClass();
        requireMeshHost(string);
        if (!z && !Intrinsics.areEqual(uri.getHost(), string)) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Pairing hosts do not match");
            return null;
        }
        int i = jSONObject.getInt("port");
        String string2 = jSONObject.getString("pin");
        String string3 = jSONObject.getString("token");
        long j = jSONObject.getLong("expires");
        if (1024 <= i && i < 65536) {
            Pattern patternCompile2 = Pattern.compile("[a-f0-9]{64}");
            patternCompile2.getClass();
            string2.getClass();
            if (patternCompile2.matcher(string2).matches()) {
                Pattern patternCompile3 = Pattern.compile("[A-Za-z0-9_-]{43}");
                patternCompile3.getClass();
                string3.getClass();
                if (patternCompile3.matcher(string3).matches()) {
                    if (j > jCurrentTimeMillis && j <= jCurrentTimeMillis + 1800) {
                        return new BridgeTicket(string, i, string2, string3, j);
                    }
                    HappyEyeballsConnector$$ExternalSyntheticLambda1.m("QR expired. Generate a fresh QR on Windows.");
                    return null;
                }
            }
        }
        HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Invalid pairing details");
        return null;
    }

    public static void requireMeshHost(String str) {
        Pattern patternCompile = Pattern.compile("100\\.(?:[0-9]{1,3}\\.)[0-9]{1,3}\\.[0-9]{1,3}");
        patternCompile.getClass();
        if (!patternCompile.matcher(str).matches()) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Expected a Tailscale IPv4 address");
            return;
        }
        int i = 0;
        List listSplit$default = StringsKt.split$default(str, new char[]{'.'});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        int iIntValue = ((Number) arrayList.get(1)).intValue();
        if (64 <= iIntValue && iIntValue < 128) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int iIntValue2 = ((Number) obj).intValue();
                    if (iIntValue2 < 0 || iIntValue2 >= 256) {
                    }
                }
            }
            if (CollectionsKt.joinToString$default(arrayList, ".", null, null, null, 62).equals(str)) {
                return;
            }
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Invalid address format");
            return;
        }
        HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Expected a Tailscale IPv4 address");
    }
}

