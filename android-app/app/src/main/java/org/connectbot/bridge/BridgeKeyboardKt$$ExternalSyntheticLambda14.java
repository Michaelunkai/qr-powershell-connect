/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda7;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda6;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.connectbot.terminal.TerminalKt$$ExternalSyntheticLambda14;
import org.connectbot.ui.screens.hostlist.HostListScreenKt$$ExternalSyntheticLambda7;
import org.connectbot.ui.screens.portforwardlist.ComposableSingletons$PortForwardListScreenKt;
import org.connectbot.ui.screens.settings.ComposableSingletons$SettingsScreenKt;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda14(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new TerminalKt$$ExternalSyntheticLambda14(mutableState, (byte) 13);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    ComposableSingletons$BridgeKeyboardKt.INSTANCE.getClass();
                    CardKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$BridgeKeyboardKt.f19lambda$2033117494, gapComposer, 805306374, 510);
                    break;
                }
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new SaversKt$$ExternalSyntheticLambda6((byte) 18);
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    AndroidDialog_androidKt.DialogLayout(SemanticsModifierKt.semantics(Modifier.Companion.$$INSTANCE, false, (Function1) objRememberedValue2), (Function2) mutableState.getValue(), gapComposer2, 0);
                    break;
                }
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (!gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gapComposer3.skipToGroupEnd();
                    break;
                } else {
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(((Boolean) mutableState.getValue()).booleanValue(), null, gapComposer3, 384);
                    break;
                }
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                GapComposer gapComposer4 = (GapComposer) composer4;
                if (!gapComposer4.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    gapComposer4.skipToGroupEnd();
                    break;
                } else {
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(((Boolean) mutableState.getValue()).booleanValue(), null, gapComposer4, 384);
                    break;
                }
            case 4:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                GapComposer gapComposer5 = (GapComposer) composer5;
                if (!gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    gapComposer5.skipToGroupEnd();
                    break;
                } else {
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(((Boolean) mutableState.getValue()).booleanValue(), null, gapComposer5, 384);
                    break;
                }
            case 5:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                GapComposer gapComposer6 = (GapComposer) composer6;
                if (!gapComposer6.shouldExecute(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    gapComposer6.skipToGroupEnd();
                    break;
                } else {
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(((Boolean) mutableState.getValue()).booleanValue(), null, gapComposer6, 384);
                    break;
                }
            case 6:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                GapComposer gapComposer7 = (GapComposer) composer7;
                if (!gapComposer7.shouldExecute(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    gapComposer7.skipToGroupEnd();
                    break;
                } else {
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(((Boolean) mutableState.getValue()).booleanValue(), null, gapComposer7, 384);
                    break;
                }
            case 7:
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                GapComposer gapComposer8 = (GapComposer) composer8;
                if (!gapComposer8.shouldExecute(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    gapComposer8.skipToGroupEnd();
                    break;
                } else {
                    Object objRememberedValue3 = gapComposer8.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new HostListScreenKt$$ExternalSyntheticLambda7(mutableState, (byte) 7);
                        gapComposer8.updateRememberedValue(objRememberedValue3);
                    }
                    Modifier modifierM128paddingqDBjuR0$default = OffsetKt.m128paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 0.0f, 16.0f, 16.0f, 3);
                    ComposableSingletons$PortForwardListScreenKt.INSTANCE.getClass();
                    FloatingActionButtonKt.m258FloatingActionButtonXz6DiA((Function0) objRememberedValue3, modifierM128paddingqDBjuR0$default, null, 0L, 0L, null, ComposableSingletons$PortForwardListScreenKt.f132lambda$1778912650, gapComposer8, 12582966, 124);
                    break;
                }
            case 8:
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                GapComposer gapComposer9 = (GapComposer) composer9;
                if (!gapComposer9.shouldExecute(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    gapComposer9.skipToGroupEnd();
                    break;
                } else {
                    String str = (String) mutableState.getValue();
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    Object objRememberedValue4 = gapComposer9.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy) {
                        objRememberedValue4 = new TooltipKt$$ExternalSyntheticLambda7(mutableState, (byte) 24);
                        gapComposer9.updateRememberedValue(objRememberedValue4);
                    }
                    ComposableSingletons$SettingsScreenKt.INSTANCE.getClass();
                    CardKt.OutlinedTextField(str, (Function1) objRememberedValue4, fillElement, false, false, null, ComposableSingletons$SettingsScreenKt.lambda$94706234, null, null, null, null, false, null, null, null, true, 0, 0, null, null, gapComposer9, 1573296, 12582912, 8257464);
                    break;
                }
            default:
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                GapComposer gapComposer10 = (GapComposer) composer10;
                if (!gapComposer10.shouldExecute(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    gapComposer10.skipToGroupEnd();
                    break;
                } else {
                    String str2 = (String) mutableState.getValue();
                    FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                    Object objRememberedValue5 = gapComposer10.rememberedValue();
                    if (objRememberedValue5 == neverEqualPolicy) {
                        objRememberedValue5 = new TooltipKt$$ExternalSyntheticLambda7(mutableState, (byte) 23);
                        gapComposer10.updateRememberedValue(objRememberedValue5);
                    }
                    CardKt.OutlinedTextField(str2, (Function1) objRememberedValue5, fillElement2, false, false, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, gapComposer10, 432, 12582912, 8257528);
                    break;
                }
        }
        return unit;
    }
}

