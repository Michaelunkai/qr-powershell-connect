/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.ui.screens.portforwardlist;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1;
import androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda11;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda14;
import org.connectbot.ui.components.InlinePromptKt$$ExternalSyntheticLambda27;
import org.connectbot.ui.screens.hostlist.HostListScreenKt$$ExternalSyntheticLambda7;
import org.connectbot.util.UrlUtils$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class PortForwardEditorDialogKt$$ExternalSyntheticLambda8 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ String[] f$0;
    public final /* synthetic */ ParcelableSnapshotMutableIntState f$1;
    public final /* synthetic */ MutableState f$2;

    public /* synthetic */ PortForwardEditorDialogKt$$ExternalSyntheticLambda8(String[] strArr, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = strArr;
        this.f$1 = parcelableSnapshotMutableIntState;
        this.f$2 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        int i = 0;
        MutableState mutableState = this.f$2;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.f$1;
        String[] strArr = this.f$0;
        byte b2 = 1;
        switch (b) {
            case 0:
                ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 = (ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((GapComposer) composer).changed(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1) : ((GapComposer) composer).changedInstance(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1) ? 4 : 2;
                }
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    String str = strArr[parcelableSnapshotMutableIntState.getIntValue()];
                    Modifier modifierThen = ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1.m256menuAnchor2Hz36ac$default(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1, "PrimaryNotEditable").then(SizeKt.FillWholeMaxWidth);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new UrlUtils$$ExternalSyntheticLambda0((byte) 1);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    ComposableSingletons$PortForwardEditorDialogKt.INSTANCE.getClass();
                    CardKt.OutlinedTextField(str, (Function1) objRememberedValue, modifierThen, false, true, null, ComposableSingletons$PortForwardEditorDialogKt.lambda$246220069, null, Expect_jvmKt.rememberComposableLambda(-554929304, new BridgeKeyboardKt$$ExternalSyntheticLambda14(mutableState, (byte) 5), gapComposer), null, null, false, null, null, null, false, 0, 0, null, null, gapComposer, 806903856, 0, 8388008);
                    boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new HostListScreenKt$$ExternalSyntheticLambda7(mutableState, (byte) 3);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1.m257ExposedDropdownMenuvNxi1II(zBooleanValue, (Function0) objRememberedValue2, null, null, false, null, 0L, 0.0f, Expect_jvmKt.rememberComposableLambda(-1066286847, new PortForwardEditorDialogKt$$ExternalSyntheticLambda8(strArr, parcelableSnapshotMutableIntState, mutableState, b2), gapComposer), gapComposer, 48, 6 | ((iIntValue << 3) & 112));
                    break;
                }
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    int length = strArr.length;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = i2 + 1;
                        ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-622252533, new SnackbarKt$$ExternalSyntheticLambda11(strArr[i], (byte) 9), gapComposer2);
                        boolean zChanged = gapComposer2.changed(i2);
                        Object objRememberedValue3 = gapComposer2.rememberedValue();
                        if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                            objRememberedValue3 = new InlinePromptKt$$ExternalSyntheticLambda27(i2, parcelableSnapshotMutableIntState, mutableState, (byte) 1);
                            gapComposer2.updateRememberedValue(objRememberedValue3);
                        }
                        CardKt.DropdownMenuItem(composableLambdaImplRememberComposableLambda, (Function0) objRememberedValue3, null, null, null, false, null, null, gapComposer2, 6, 508);
                        i++;
                        i2 = i3;
                    }
                    break;
                }
        }
        return unit;
    }
}

