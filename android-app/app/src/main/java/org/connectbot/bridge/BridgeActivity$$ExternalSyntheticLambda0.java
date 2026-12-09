/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.activity.result.ActivityResultRegistry$register$2;
import com.journeyapps.barcodescanner.ScanOptions;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.connectbot.R;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeActivity$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ BridgeActivity f$0;

    public /* synthetic */ BridgeActivity$$ExternalSyntheticLambda0(BridgeActivity bridgeActivity, byte b) {
        this.$r8$classId = b;
        this.f$0 = bridgeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        BridgeActivity bridgeActivity = this.f$0;
        switch (b) {
            case 0:
                int i = BridgeActivity.$r8$clinit;
                break;
            case 1:
                ActivityResultRegistry$register$2 activityResultRegistry$register$2 = bridgeActivity.scanner;
                ScanOptions scanOptions = new ScanOptions();
                scanOptions.desiredBarcodeFormats = Arrays.asList("QR_CODE");
                String string = bridgeActivity.getString(R.string.bridge_scan_prompt);
                HashMap map = scanOptions.moreExtras;
                if (string != null) {
                    map.put("PROMPT_MESSAGE", string);
                }
                Boolean bool = Boolean.FALSE;
                map.put("BEEP_ENABLED", bool);
                map.put("SCAN_ORIENTATION_LOCKED", bool);
                activityResultRegistry$register$2.launch(scanOptions);
                break;
            case 2:
                int i2 = BridgeActivity.$r8$clinit;
                bridgeActivity.pair((String) bridgeActivity.link$delegate.getValue());
                break;
            default:
                int i3 = BridgeActivity.$r8$clinit;
                bridgeActivity.checkProvisioning();
                break;
        }
        return unit;
    }
}

