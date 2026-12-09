/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.connectbot.service.ModifierState;
import org.connectbot.service.TerminalKeyListener;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda17 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState f$0;
    public final /* synthetic */ TerminalKeyListener f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ Function0 f$3;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda17(MutableState mutableState, TerminalKeyListener terminalKeyListener, Function0 function0, Function0 function02, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
        this.f$1 = terminalKeyListener;
        this.f$2 = function0;
        this.f$3 = function02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Function0 function0 = this.f$3;
        Function0 function02 = this.f$2;
        TerminalKeyListener terminalKeyListener = this.f$1;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case 0:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 1, ((ModifierState) mutableState.getValue()).ctrlState, true);
                break;
            case 1:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 1, ((ModifierState) mutableState.getValue()).ctrlState, false);
                break;
            case 2:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 4, ((ModifierState) mutableState.getValue()).altState, true);
                break;
            case 3:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 4, ((ModifierState) mutableState.getValue()).altState, false);
                break;
            case 4:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 16, ((ModifierState) mutableState.getValue()).shiftState, true);
                break;
            case 5:
                BridgeKeyboardKt.BridgeKeyboard$change(this.f$1, this.f$2, this.f$3, 16, ((ModifierState) mutableState.getValue()).shiftState, false);
                break;
            case 6:
                BridgeKeyboardKt.BridgeKeyboard$press(terminalKeyListener, function02, function0, 9);
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                BridgeKeyboardKt.BridgeKeyboard$press(terminalKeyListener, function02, function0, 10);
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda17(TerminalKeyListener terminalKeyListener, Function0 function0, Function0 function02, MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$1 = terminalKeyListener;
        this.f$2 = function0;
        this.f$3 = function02;
        this.f$0 = mutableState;
    }
}

