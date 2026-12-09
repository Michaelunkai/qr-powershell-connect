/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda11;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.KeepScreenOnKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.core.os.BundleKt;
import androidx.navigation.NavController$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.connectbot.service.ModifierLevel;
import org.connectbot.service.TerminalBridge;
import org.connectbot.service.TerminalEmulatorKeyDispatcher;
import org.connectbot.service.TerminalKeyListener;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BridgeKeyboardKt {

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ModifierLevel.values().length];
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

    /* JADX WARN: Removed duplicated region for block: B:191:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BridgeKeyboard(org.connectbot.service.TerminalBridge r40, boolean r41, kotlin.jvm.functions.Function0 r42, kotlin.jvm.functions.Function0 r43, final kotlin.jvm.functions.Function0 r44, final kotlin.jvm.functions.Function0 r45, androidx.compose.ui.Modifier r46, androidx.compose.runtime.Composer r47, int r48) {
        /*
            Method dump skipped, instructions count: 1998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeKeyboardKt.BridgeKeyboard(org.connectbot.service.TerminalBridge, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BridgeKeyboard$change(TerminalKeyListener terminalKeyListener, Function0 function0, Function0 function02, int i, ModifierLevel modifierLevel, boolean z) {
        ModifierLevel modifierLevel2 = ModifierLevel.TRANSIENT;
        if (!z) {
            terminalKeyListener.metaPress(i);
            if (modifierLevel == modifierLevel2) {
                terminalKeyListener.metaPress(i);
            }
        } else if (modifierLevel == ModifierLevel.OFF) {
            terminalKeyListener.metaPress(i);
            terminalKeyListener.metaPress(i);
        } else if (modifierLevel == modifierLevel2) {
            terminalKeyListener.metaPress(i);
        }
        function0.invoke();
        function02.invoke();
    }

    public static final void BridgeKeyboard$lambda$3(MutableState mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final void BridgeKeyboard$press(TerminalKeyListener terminalKeyListener, Function0 function0, Function0 function02, int i) {
        TerminalEmulatorKeyDispatcher terminalEmulatorKeyDispatcher = terminalKeyListener.keyDispatcher;
        int i2 = terminalKeyListener.ourMetaState;
        int i3 = (i2 & 48) != 0 ? 1 : 0;
        if ((i2 & 12) != 0) {
            i3 |= 2;
        }
        if ((i2 & 3) != 0) {
            i3 |= 4;
        }
        terminalEmulatorKeyDispatcher.emulator.dispatchKey(i3, i);
        terminalKeyListener.clearTransients();
        function0.invoke();
        function02.invoke();
    }

    public static final void BridgeKeyboard$tap(TerminalBridge terminalBridge, Function0 function0, MutableState mutableState, String str) {
        terminalBridge.injectString(str);
        function0.invoke();
        BridgeKeyboard$lambda$3(mutableState, false);
    }

    public static final void SheetHeading(String str, Composer composer, int i) {
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1484517280);
        if (gapComposer2.shouldExecute(i & 1, (i & 3) != 2)) {
            gapComposer = gapComposer2;
            TextKt.m290TextNvy7gAk(str, OffsetKt.m128paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 0.0f, 10.0f, 0.0f, 2.0f, 5), ColorKt.Color(4284605146L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.labelLarge, gapComposer, 438, 0, 131064);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SnackbarKt$$ExternalSyntheticLambda11(str, i);
        }
    }

    public static final void SheetKey(final String str, String str2, final Function0 function0, Composer composer, final int i) {
        int i2;
        final String str3;
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1946403886);
        if ((i & 384) == 0) {
            i2 = (gapComposer2.changed(str2) ? 256 : 128) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (gapComposer2.changedInstance(function0) ? 2048 : 1024);
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 1171) != 1170)) {
            Modifier modifierM43backgroundbw27NRU = ImageKt.m43backgroundbw27NRU(OffsetKt.m124padding3ABfNKs(RowScope.weight$default(), 2.0f), ColorKt.Color(4279905090L), RoundedCornerShapeKt.m160RoundedCornerShape0680j_4(8.0f));
            boolean z = (i3 & 896) == 256;
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new NavController$$ExternalSyntheticLambda0(str2, str, (byte) 24);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM126paddingVpY3zN4$default = OffsetKt.m126paddingVpY3zN4$default(ImageKt.m50combinedClickablehoGz1lA$default(SemanticsModifierKt.semantics(modifierM43backgroundbw27NRU, false, (Function1) objRememberedValue), null, function0, 255), 0.0f, 6.0f, 1);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.CenterHorizontally, gapComposer2, 48);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = KeepScreenOnKt.materializeModifier(gapComposer2, modifierM126paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            if (gapComposer2.inserting) {
                gapComposer2.createNode(LayoutNode.Constructor);
            } else {
                gapComposer2.useNode();
            }
            Updater.m310setimpl(gapComposer2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Updater.m310setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Updater.m310setimpl(gapComposer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Updater.m309reconcileimpl(gapComposer2);
            Updater.m310setimpl(gapComposer2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m290TextNvy7gAk(str, null, ColorKt.Color(4287623400L), BundleKt.getSp(14), null, null, 0L, null, 0L, 0, false, 1, 0, null, gapComposer2, 24966, 27648, 237546);
            str3 = str2;
            TextKt.m290TextNvy7gAk(str3, null, ColorKt.Color(4290036694L), BundleKt.getSp(11), null, null, 0L, null, 0L, 0, false, 1, 0, null, gapComposer2, ((i3 >> 6) & 14) | 24960, 27648, 237546);
            gapComposer = gapComposer2;
            gapComposer.end(true);
        } else {
            str3 = str2;
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Updater.updateChangedFlags(i | 1);
                    BridgeKeyboardKt.SheetKey(str, str3, function0, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TouchKey(final java.lang.String r31, java.lang.String r32, org.connectbot.service.ModifierLevel r33, boolean r34, kotlin.jvm.functions.Function0 r35, final kotlin.jvm.functions.Function0 r36, androidx.compose.runtime.Composer r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeKeyboardKt.TouchKey(java.lang.String, java.lang.String, org.connectbot.service.ModifierLevel, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }
}

