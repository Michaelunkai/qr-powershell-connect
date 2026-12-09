/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.connectbot.terminal.CellData;
import org.connectbot.terminal.VTermKey;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ MutableState f$1;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda12(Function0 function0, MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = function0;
        this.f$1 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$1;
        Function0 function0 = this.f$0;
        switch (b) {
            case 0:
                BridgeKeyboardKt.BridgeKeyboard$lambda$3(mutableState, true);
                function0.invoke();
                break;
            case 1:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 3:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 4:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 5:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 6:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 7:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 8:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 9:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 10:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case VTermKey.HOME /* 11 */:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 12:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case VTermKey.PAGEUP /* 13 */:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case VTermKey.PAGEDOWN /* 14 */:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 15:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case CellData.CODE_POINTS /* 16 */:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 17:
                mutableState.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 18:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case 19:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            case CellData.STRIDE /* 20 */:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
            default:
                mutableState.setValue(Boolean.valueOf(false));
                function0.invoke();
                break;
        }
        return unit;
    }
}

