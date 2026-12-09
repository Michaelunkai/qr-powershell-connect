/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.material3.ExposedDropdownMenuAnchorType;
import androidx.compose.runtime.MutableState;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Function f$3;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda2(MutableState mutableState, String str, Function1 function1, boolean z) {
        this.f$1 = mutableState;
        this.f$2 = str;
        this.f$3 = function1;
        this.f$0 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        boolean z = this.f$0;
        Function function = this.f$3;
        Object obj = this.f$2;
        Object obj2 = this.f$1;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj2;
                Function0 function02 = (Function0) obj;
                Function0 function03 = (Function0) function;
                if (z) {
                    function0.invoke();
                } else {
                    function02.invoke();
                }
                function03.invoke();
                break;
            default:
                ((MutableState) obj2).setValue(new ExposedDropdownMenuAnchorType((String) obj));
                ((Function1) function).invoke(Boolean.valueOf(!z));
                break;
        }
        return unit;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda2(boolean z, Function0 function0, Function0 function02, Function0 function03) {
        this.f$0 = z;
        this.f$1 = function0;
        this.f$2 = function02;
        this.f$3 = function03;
    }
}

