/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda7;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.KeepScreenOnKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusOwnerImpl$$ExternalSyntheticLambda1;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda3;
import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda0;
import androidx.lifecycle.ViewModel;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.compose.DialogNavigator;
import androidx.navigation.compose.NavHostKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.connectbot.R;
import org.connectbot.service.PromptRequest;
import org.connectbot.service.TerminalBridge;
import org.connectbot.service.TerminalKeyListener;
import org.connectbot.terminal.CellData;
import org.connectbot.terminal.VTermKey;
import org.connectbot.ui.components.InlinePromptKt;
import org.connectbot.ui.screens.console.ConsoleScreenKt;
import org.connectbot.ui.screens.console.ConsoleViewModel;
import org.connectbot.ui.screens.profiles.ProfileListScreenKt;
import org.connectbot.ui.screens.profiles.ProfileListViewModel;
import org.connectbot.ui.screens.pubkeylist.PubkeyListScreenKt;
import org.connectbot.ui.screens.pubkeylist.PubkeyListViewModel;
import org.connectbot.ui.screens.settings.SettingsScreenKt;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(Modifier modifier, MutableState mutableState, ComposableLambdaImpl composableLambdaImpl, BasicTextContextMenuProvider basicTextContextMenuProvider, Function0 function0) {
        this.$r8$classId = (byte) 1;
        this.f$0 = modifier;
        this.f$2 = mutableState;
        this.f$4 = composableLambdaImpl;
        this.f$3 = basicTextContextMenuProvider;
        this.f$1 = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v44 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        final MutableState mutableState;
        final MutableState mutableState2;
        MutableState mutableState3;
        String str;
        TerminalBridge terminalBridge;
        TerminalKeyListener terminalKeyListener;
        byte b = this.$r8$classId;
        SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetModifier;
        SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetCompositeKeyHash;
        SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        SaversKt$$ExternalSyntheticLambda0 saversKt$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetMeasurePolicy;
        LayoutNode$$ExternalSyntheticLambda3 layoutNode$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
        Object obj3 = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$3;
        Object obj5 = this.f$2;
        Object obj6 = this.f$4;
        final byte b2 = 9;
        Object obj7 = this.f$1;
        Object obj8 = this.f$0;
        switch (b) {
            case 0:
                final TerminalBridge terminalBridge2 = (TerminalBridge) obj8;
                final Function0 function0 = (Function0) obj7;
                MutableState mutableState4 = (MutableState) obj5;
                TerminalKeyListener terminalKeyListener2 = (TerminalKeyListener) obj4;
                final Function0 function02 = (Function0) obj6;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                Arrangement$End$1 arrangement$End$1 = OffsetKt.f5Start;
                GapComposer gapComposer = (GapComposer) composer;
                if (gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierVerticalScroll$default = ImageKt.verticalScroll$default(companion, scrollStateRememberScrollState, false, 14);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = KeepScreenOnKt.materializeModifier(gapComposer, modifierVerticalScroll$default);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, columnMeasurePolicy, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier, saversKt$$ExternalSyntheticLambda0);
                    TextKt.m290TextNvy7gAk(androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer, R.string.bridge_modifier_help), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.bodySmall, gapComposer, 0, 0, 131070);
                    BridgeKeyboardKt.SheetHeading("nano", gapComposer, 6);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 0);
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = KeepScreenOnKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, rowMeasurePolicy, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier2, saversKt$$ExternalSyntheticLambda0);
                    boolean zChangedInstance = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == obj3) {
                        mutableState = mutableState4;
                        final byte b3 = 0;
                        objRememberedValue = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b4) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue);
                    } else {
                        mutableState = mutableState4;
                    }
                    BridgeKeyboardKt.SheetKey("^O", "Write", (Function0) objRememberedValue, gapComposer, 438);
                    boolean zChangedInstance2 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == obj3) {
                        objRememberedValue2 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b2;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b4) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    BridgeKeyboardKt.SheetKey("^W", "Find", (Function0) objRememberedValue2, gapComposer, 438);
                    boolean zChangedInstance3 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue3 = gapComposer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == obj3) {
                        final byte b4 = 10;
                        objRememberedValue3 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b4;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue3);
                    }
                    BridgeKeyboardKt.SheetKey("^\\", "Replace", (Function0) objRememberedValue3, gapComposer, 438);
                    boolean zChangedInstance4 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue4 = gapComposer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue4 == obj3) {
                        final byte b5 = 11;
                        objRememberedValue4 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b5;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue4);
                    }
                    BridgeKeyboardKt.SheetKey("^_", "Go to line", (Function0) objRememberedValue4, gapComposer, 438);
                    gapComposer.end(true);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 0);
                    int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = KeepScreenOnKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, rowMeasurePolicy2, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier3, saversKt$$ExternalSyntheticLambda0);
                    boolean zChangedInstance5 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue5 = gapComposer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue5 == obj3) {
                        final byte b6 = 12;
                        objRememberedValue5 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b6;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue5);
                    }
                    BridgeKeyboardKt.SheetKey("^K", "Cut line", (Function0) objRememberedValue5, gapComposer, 438);
                    boolean zChangedInstance6 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue6 = gapComposer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue6 == obj3) {
                        final byte b7 = 13;
                        objRememberedValue6 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b7;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue6);
                    }
                    BridgeKeyboardKt.SheetKey("^U", "Paste", (Function0) objRememberedValue6, gapComposer, 438);
                    boolean zChangedInstance7 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue7 = gapComposer.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue7 == obj3) {
                        final byte b8 = 14;
                        objRememberedValue7 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b8;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue7);
                    }
                    BridgeKeyboardKt.SheetKey("M-U", "Undo", (Function0) objRememberedValue7, gapComposer, 438);
                    boolean zChangedInstance8 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue8 = gapComposer.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue8 == obj3) {
                        final byte b9 = 15;
                        objRememberedValue8 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b9;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue8);
                    }
                    BridgeKeyboardKt.SheetKey("M-E", "Redo", (Function0) objRememberedValue8, gapComposer, 438);
                    gapComposer.end(true);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 0);
                    int iHashCode4 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = KeepScreenOnKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, rowMeasurePolicy3, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier4, saversKt$$ExternalSyntheticLambda0);
                    boolean zChangedInstance9 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue9 = gapComposer.rememberedValue();
                    if (zChangedInstance9 || objRememberedValue9 == obj3) {
                        final byte b10 = 16;
                        objRememberedValue9 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b10;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue9);
                    }
                    BridgeKeyboardKt.SheetKey("M-A", "Mark", (Function0) objRememberedValue9, gapComposer, 438);
                    boolean zChangedInstance10 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue10 = gapComposer.rememberedValue();
                    if (zChangedInstance10 || objRememberedValue10 == obj3) {
                        final byte b11 = 17;
                        objRememberedValue10 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b11;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue10);
                    }
                    BridgeKeyboardKt.SheetKey("M-6", "Copy", (Function0) objRememberedValue10, gapComposer, 438);
                    boolean zChangedInstance11 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue11 = gapComposer.rememberedValue();
                    if (zChangedInstance11 || objRememberedValue11 == obj3) {
                        final byte b12 = 1;
                        objRememberedValue11 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b12;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue11);
                    }
                    BridgeKeyboardKt.SheetKey("^G", "Help", (Function0) objRememberedValue11, gapComposer, 438);
                    boolean zChangedInstance12 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue12 = gapComposer.rememberedValue();
                    if (zChangedInstance12 || objRememberedValue12 == obj3) {
                        final byte b13 = 2;
                        objRememberedValue12 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b13;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState5 = mutableState;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState5, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue12);
                    }
                    BridgeKeyboardKt.SheetKey("M-#", "Line nums", (Function0) objRememberedValue12, gapComposer, 438);
                    gapComposer.end(true);
                    BridgeKeyboardKt.SheetHeading("PowerShell", gapComposer, 6);
                    BiasAlignment.Vertical vertical2 = vertical;
                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical2, gapComposer, 0);
                    MutableState mutableState5 = mutableState;
                    int iHashCode5 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = KeepScreenOnKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, rowMeasurePolicy4, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier5, saversKt$$ExternalSyntheticLambda0);
                    boolean zChangedInstance13 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue13 = gapComposer.rememberedValue();
                    final byte b14 = 3;
                    if (zChangedInstance13 || objRememberedValue13 == obj3) {
                        mutableState2 = mutableState5;
                        objRememberedValue13 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b14;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue13);
                    } else {
                        mutableState2 = mutableState5;
                    }
                    BridgeKeyboardKt.SheetKey("^R", "History", (Function0) objRememberedValue13, gapComposer, 438);
                    boolean zChangedInstance14 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue14 = gapComposer.rememberedValue();
                    final byte b15 = 4;
                    if (zChangedInstance14 || objRememberedValue14 == obj3) {
                        objRememberedValue14 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b15;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue14);
                    }
                    BridgeKeyboardKt.SheetKey("^L", "Clear", (Function0) objRememberedValue14, gapComposer, 438);
                    boolean zChangedInstance15 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue15 = gapComposer.rememberedValue();
                    final byte b16 = 5;
                    if (zChangedInstance15 || objRememberedValue15 == obj3) {
                        objRememberedValue15 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b16;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue15);
                    }
                    BridgeKeyboardKt.SheetKey("â‡§Tab", "Prev match", (Function0) objRememberedValue15, gapComposer, 438);
                    boolean zChangedInstance16 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue16 = gapComposer.rememberedValue();
                    if (zChangedInstance16 || objRememberedValue16 == obj3) {
                        final byte b17 = 6;
                        objRememberedValue16 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b17;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue16);
                    }
                    BridgeKeyboardKt.SheetKey("^Space", "Menu", (Function0) objRememberedValue16, gapComposer, 438);
                    gapComposer.end(true);
                    RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical2, gapComposer, 0);
                    int iHashCode6 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer.currentCompositionLocalScope();
                    Arrangement$End$1 arrangement$End$12 = arrangement$End$1;
                    Modifier modifierMaterializeModifier6 = KeepScreenOnKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    Modifier.Companion companion2 = companion;
                    if (gapComposer.inserting) {
                        gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, rowMeasurePolicy5, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, saversKt$$ExternalSyntheticLambda03);
                    ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier6, saversKt$$ExternalSyntheticLambda0);
                    String strStringResource = androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer, R.string.bridge_eof);
                    boolean zChangedInstance17 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue17 = gapComposer.rememberedValue();
                    if (zChangedInstance17 || objRememberedValue17 == obj3) {
                        final byte b18 = 7;
                        objRememberedValue17 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b18;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue17);
                    }
                    BridgeKeyboardKt.SheetKey("^D", strStringResource, (Function0) objRememberedValue17, gapComposer, 54);
                    boolean zChangedInstance18 = gapComposer.changedInstance(terminalBridge2) | gapComposer.changed(function0);
                    Object objRememberedValue18 = gapComposer.rememberedValue();
                    if (zChangedInstance18 || objRememberedValue18 == obj3) {
                        final byte b19 = 8;
                        objRememberedValue18 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b19;
                                Unit unit2 = Unit.INSTANCE;
                                MutableState mutableState52 = mutableState2;
                                Function0 function03 = function0;
                                TerminalBridge terminalBridge3 = terminalBridge2;
                                switch (b42) {
                                    case 0:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000f");
                                        break;
                                    case 1:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0007");
                                        break;
                                    case 2:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b#");
                                        break;
                                    case 3:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0012");
                                        break;
                                    case 4:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\f");
                                        break;
                                    case 5:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b[Z");
                                        break;
                                    case 6:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0000");
                                        break;
                                    case 7:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0004");
                                        break;
                                    case 8:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001a");
                                        break;
                                    case 9:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0017");
                                        break;
                                    case 10:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001c");
                                        break;
                                    case VTermKey.HOME /* 11 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001f");
                                        break;
                                    case 12:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u000b");
                                        break;
                                    case VTermKey.PAGEUP /* 13 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u0015");
                                        break;
                                    case VTermKey.PAGEDOWN /* 14 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001bu");
                                        break;
                                    case 15:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001be");
                                        break;
                                    case CellData.CODE_POINTS /* 16 */:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001ba");
                                        break;
                                    default:
                                        BridgeKeyboardKt.BridgeKeyboard$tap(terminalBridge3, function03, mutableState52, "\u001b6");
                                        break;
                                }
                                return unit2;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue18);
                    }
                    BridgeKeyboardKt.SheetKey("^Z", "Undo", (Function0) objRememberedValue18, gapComposer, 438);
                    TerminalKeyListener terminalKeyListener3 = terminalKeyListener2;
                    boolean zChangedInstance19 = gapComposer.changedInstance(terminalKeyListener3) | gapComposer.changed(function0) | gapComposer.changed(function02);
                    Object objRememberedValue19 = gapComposer.rememberedValue();
                    if (zChangedInstance19 || objRememberedValue19 == obj3) {
                        mutableState3 = mutableState2;
                        objRememberedValue19 = new BridgeKeyboardKt$$ExternalSyntheticLambda17(terminalKeyListener3, function0, function02, mutableState3, (byte) 6);
                        gapComposer.updateRememberedValue(objRememberedValue19);
                    } else {
                        mutableState3 = mutableState2;
                    }
                    BridgeKeyboardKt.SheetKey("Ins", "Insert", (Function0) objRememberedValue19, gapComposer, 438);
                    boolean zChangedInstance20 = gapComposer.changedInstance(terminalKeyListener3) | gapComposer.changed(function0) | gapComposer.changed(function02);
                    Object objRememberedValue20 = gapComposer.rememberedValue();
                    if (zChangedInstance20 || objRememberedValue20 == obj3) {
                        objRememberedValue20 = new BridgeKeyboardKt$$ExternalSyntheticLambda17(terminalKeyListener3, function0, function02, mutableState3, (byte) 7);
                        gapComposer.updateRememberedValue(objRememberedValue20);
                    }
                    BridgeKeyboardKt.SheetKey("Del", "Delete", (Function0) objRememberedValue20, gapComposer, 438);
                    gapComposer.end(true);
                    BridgeKeyboardKt.SheetHeading("Function keys", gapComposer, 6);
                    gapComposer.startReplaceGroup(1039364537);
                    int i = 0;
                    while (i < 3) {
                        Arrangement$End$1 arrangement$End$13 = arrangement$End$12;
                        RowMeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(arrangement$End$13, vertical2, gapComposer, 0);
                        int i2 = i;
                        int iHashCode7 = Long.hashCode(gapComposer.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer.currentCompositionLocalScope();
                        TerminalBridge terminalBridge3 = terminalBridge2;
                        Modifier.Companion companion3 = companion2;
                        BiasAlignment.Vertical vertical3 = vertical2;
                        Modifier modifierMaterializeModifier7 = KeepScreenOnKt.materializeModifier(gapComposer, companion3);
                        ComposeUiNode.Companion.getClass();
                        gapComposer.startReusableNode();
                        if (gapComposer.inserting) {
                            gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                        } else {
                            gapComposer.useNode();
                        }
                        Updater.m310setimpl(gapComposer, rowMeasurePolicy6, saversKt$$ExternalSyntheticLambda04);
                        Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, saversKt$$ExternalSyntheticLambda03);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                        Updater.m310setimpl(gapComposer, modifierMaterializeModifier7, saversKt$$ExternalSyntheticLambda0);
                        gapComposer.startReplaceGroup(198000137);
                        int i3 = 1;
                        while (i3 < 5) {
                            final int i4 = (i2 * 4) + i3;
                            String strM = ObjectListKt$$ExternalSyntheticOutline0.m("F", i4);
                            boolean zChangedInstance21 = gapComposer.changedInstance(terminalKeyListener3) | gapComposer.changed(function0) | gapComposer.changed(function02) | gapComposer.changed(i4);
                            Object objRememberedValue21 = gapComposer.rememberedValue();
                            if (zChangedInstance21 || objRememberedValue21 == obj3) {
                                final TerminalKeyListener terminalKeyListener4 = terminalKeyListener3;
                                final MutableState mutableState6 = mutableState3;
                                objRememberedValue21 = new Function0() { // from class: org.connectbot.bridge.BridgeKeyboardKt$$ExternalSyntheticLambda37
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        BridgeKeyboardKt.BridgeKeyboard$press(terminalKeyListener4, function0, function02, i4 + 256);
                                        mutableState6.setValue(Boolean.FALSE);
                                        return Unit.INSTANCE;
                                    }
                                };
                                terminalKeyListener = terminalKeyListener4;
                                mutableState3 = mutableState6;
                                gapComposer.updateRememberedValue(objRememberedValue21);
                            } else {
                                terminalKeyListener = terminalKeyListener3;
                            }
                            BridgeKeyboardKt.TouchKey(strM, null, null, false, null, (Function0) objRememberedValue21, gapComposer, 6, 30);
                            i3++;
                            terminalKeyListener3 = terminalKeyListener;
                        }
                        gapComposer.end(false);
                        gapComposer.end(true);
                        i = i2 + 1;
                        arrangement$End$12 = arrangement$End$13;
                        terminalKeyListener3 = terminalKeyListener3;
                        vertical2 = vertical3;
                        terminalBridge2 = terminalBridge3;
                        companion2 = companion3;
                    }
                    TerminalBridge terminalBridge4 = terminalBridge2;
                    Arrangement$End$1 arrangement$End$14 = arrangement$End$12;
                    Modifier.Companion companion4 = companion2;
                    BiasAlignment.Vertical vertical4 = vertical2;
                    gapComposer.end(false);
                    BridgeKeyboardKt.SheetHeading("Symbols", gapComposer, 6);
                    gapComposer.startReplaceGroup(1039373837);
                    ?? r11 = 0;
                    Iterator it = UnsignedKt.listOf((Object[]) new List[]{UnsignedKt.listOf((Object[]) new String[]{"|", "\\", "/", "~", "-"}), UnsignedKt.listOf((Object[]) new String[]{"$", "`", "{", "}", "@"}), UnsignedKt.listOf((Object[]) new String[]{"[", "]", "'", "\"", "#"}), UnsignedKt.listOf((Object[]) new String[]{"<", ">", "&", ";", "%"})}).iterator();
                    while (it.hasNext()) {
                        List<String> list = (List) it.next();
                        BiasAlignment.Vertical vertical5 = vertical4;
                        RowMeasurePolicy rowMeasurePolicy7 = RowKt.rowMeasurePolicy(arrangement$End$14, vertical5, gapComposer, r11);
                        int iHashCode8 = Long.hashCode(gapComposer.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer.currentCompositionLocalScope();
                        Iterator it2 = it;
                        Modifier.Companion companion5 = companion4;
                        Modifier modifierMaterializeModifier8 = KeepScreenOnKt.materializeModifier(gapComposer, companion5);
                        ComposeUiNode.Companion.getClass();
                        gapComposer.startReusableNode();
                        if (gapComposer.inserting) {
                            gapComposer.createNode(layoutNode$$ExternalSyntheticLambda3);
                        } else {
                            gapComposer.useNode();
                        }
                        Updater.m310setimpl(gapComposer, rowMeasurePolicy7, saversKt$$ExternalSyntheticLambda04);
                        Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, saversKt$$ExternalSyntheticLambda03);
                        ObjectListKt$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer, saversKt$$ExternalSyntheticLambda02, gapComposer);
                        Updater.m310setimpl(gapComposer, modifierMaterializeModifier8, saversKt$$ExternalSyntheticLambda0);
                        gapComposer.startReplaceGroup(-1938033148);
                        for (String str2 : list) {
                            TerminalBridge terminalBridge5 = terminalBridge4;
                            boolean zChangedInstance22 = gapComposer.changedInstance(terminalBridge5) | gapComposer.changed(function0) | gapComposer.changed(str2);
                            Object objRememberedValue22 = gapComposer.rememberedValue();
                            if (zChangedInstance22 || objRememberedValue22 == obj3) {
                                str = str2;
                                terminalBridge = terminalBridge5;
                                objRememberedValue22 = new BridgeKeyboardKt$$ExternalSyntheticLambda38(str, terminalBridge, function0, mutableState3, (byte) 0);
                                gapComposer.updateRememberedValue(objRememberedValue22);
                            } else {
                                str = str2;
                                terminalBridge = terminalBridge5;
                            }
                            BridgeKeyboardKt.TouchKey(str, null, null, false, null, (Function0) objRememberedValue22, gapComposer, 6, 30);
                            terminalBridge4 = terminalBridge;
                        }
                        r11 = 0;
                        gapComposer.end(false);
                        gapComposer.end(true);
                        it = it2;
                        vertical4 = vertical5;
                        companion4 = companion5;
                    }
                    gapComposer.end(r11);
                    TextKt.m290TextNvy7gAk(androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer, R.string.bridge_copy_help), OffsetKt.m128paddingqDBjuR0$default(companion4, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.bodySmall, gapComposer, 48, 0, 131068);
                    gapComposer.end(true);
                    break;
                } else {
                    gapComposer.skipToGroupEnd();
                    break;
                }
            case 1:
                Modifier modifier = (Modifier) obj8;
                MutableState mutableState7 = (MutableState) obj5;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) obj6;
                BasicTextContextMenuProvider basicTextContextMenuProvider = (BasicTextContextMenuProvider) obj4;
                Function0 function03 = (Function0) obj7;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objRememberedValue23 = gapComposer2.rememberedValue();
                    if (objRememberedValue23 == obj3) {
                        objRememberedValue23 = new TooltipKt$$ExternalSyntheticLambda7(mutableState7, (byte) 6);
                        gapComposer2.updateRememberedValue(objRememberedValue23);
                    }
                    Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(modifier, (Function1) objRememberedValue23);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int iHashCode9 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = gapComposer2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier9 = KeepScreenOnKt.materializeModifier(gapComposer2, modifierOnGloballyPositioned);
                    ComposeUiNode.Companion.getClass();
                    gapComposer2.startReusableNode();
                    if (gapComposer2.inserting) {
                        gapComposer2.createNode(layoutNode$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer2.useNode();
                    }
                    Updater.m310setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, saversKt$$ExternalSyntheticLambda04);
                    Updater.m310setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, saversKt$$ExternalSyntheticLambda03);
                    Updater.m310setimpl(gapComposer2, Integer.valueOf(iHashCode9), saversKt$$ExternalSyntheticLambda02);
                    Updater.m309reconcileimpl(gapComposer2);
                    Updater.m310setimpl(gapComposer2, modifierMaterializeModifier9, saversKt$$ExternalSyntheticLambda0);
                    composableLambdaImpl.invoke((Object) gapComposer2, (Object) 0);
                    basicTextContextMenuProvider.ContextMenu(function03, gapComposer2, 6);
                    gapComposer2.end(true);
                    break;
                } else {
                    gapComposer2.skipToGroupEnd();
                    break;
                }
            case 2:
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj8;
                DialogNavigator dialogNavigator = (DialogNavigator) obj7;
                SaveableStateHolder saveableStateHolder = (SaveableStateHolder) obj6;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj5;
                DialogNavigator.Destination destination = (DialogNavigator.Destination) obj4;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zChangedInstance23 = gapComposer3.changedInstance(navBackStackEntry) | gapComposer3.changedInstance(dialogNavigator);
                    Object objRememberedValue24 = gapComposer3.rememberedValue();
                    if (zChangedInstance23 || objRememberedValue24 == obj3) {
                        objRememberedValue24 = new FocusOwnerImpl$$ExternalSyntheticLambda1((Object) snapshotStateList, (Object) navBackStackEntry, (Object) dialogNavigator, (byte) 22);
                        gapComposer3.updateRememberedValue(objRememberedValue24);
                    }
                    Updater.DisposableEffect(navBackStackEntry, (Function1) objRememberedValue24, gapComposer3);
                    NavHostKt.LocalOwnersProvider(navBackStackEntry, saveableStateHolder, Expect_jvmKt.rememberComposableLambda(-497631156, new ButtonKt$$ExternalSyntheticLambda5((Object) destination, (Object) navBackStackEntry, (byte) 21), gapComposer3), gapComposer3, 384);
                    break;
                } else {
                    gapComposer3.skipToGroupEnd();
                    break;
                }
            case 3:
                ((Integer) obj2).getClass();
                InlinePromptKt.InlinePrompt((PromptRequest) obj8, (Function1) obj5, (Function0) obj7, (Modifier) obj4, (Function0) obj6, (Composer) obj, Updater.updateChangedFlags(9));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ConsoleScreenKt.ConsoleScreen((Function0) obj7, (Function1) obj8, (Modifier) obj5, (Function0) obj6, (ConsoleViewModel) obj4, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ProfileListScreenKt.ProfileListScreen((Function0) obj7, (Function1) obj8, (Modifier) obj5, (Function0) obj6, (ProfileListViewModel) obj4, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                PubkeyListScreenKt.PubkeyListScreen((Function0) obj7, (Function0) obj6, (Function1) obj8, (Modifier) obj5, (PubkeyListViewModel) obj4, (Composer) obj, Updater.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                SettingsScreenKt.TextPreference((String) obj8, (String) obj7, (String) obj6, (Function1) obj5, (Modifier) obj4, (Composer) obj, Updater.updateChangedFlags(1));
                break;
        }
        return unit;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(NavBackStackEntry navBackStackEntry, DialogNavigator dialogNavigator, SaveableStateHolderImpl saveableStateHolderImpl, SnapshotStateList snapshotStateList, DialogNavigator.Destination destination) {
        this.$r8$classId = (byte) 2;
        this.f$0 = navBackStackEntry;
        this.f$1 = dialogNavigator;
        this.f$4 = saveableStateHolderImpl;
        this.f$2 = snapshotStateList;
        this.f$3 = destination;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(String str, String str2, String str3, Function1 function1, Modifier modifier, int i) {
        this.$r8$classId = (byte) 7;
        this.f$0 = str;
        this.f$1 = str2;
        this.f$4 = str3;
        this.f$2 = function1;
        this.f$3 = modifier;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(Function0 function0, Function0 function02, Function1 function1, Modifier modifier, PubkeyListViewModel pubkeyListViewModel, int i) {
        this.$r8$classId = (byte) 6;
        this.f$1 = function0;
        this.f$4 = function02;
        this.f$0 = function1;
        this.f$2 = modifier;
        this.f$3 = pubkeyListViewModel;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(Function0 function0, Function1 function1, Modifier modifier, Function0 function02, ViewModel viewModel, int i, byte b) {
        this.$r8$classId = b;
        this.f$1 = function0;
        this.f$0 = function1;
        this.f$2 = modifier;
        this.f$4 = function02;
        this.f$3 = viewModel;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(PromptRequest promptRequest, Function1 function1, Function0 function0, Modifier modifier, Function0 function02, int i) {
        this.$r8$classId = (byte) 3;
        this.f$0 = promptRequest;
        this.f$2 = function1;
        this.f$1 = function0;
        this.f$3 = modifier;
        this.f$4 = function02;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda15(TerminalBridge terminalBridge, Function0 function0, MutableState mutableState, TerminalKeyListener terminalKeyListener, Function0 function02) {
        this.$r8$classId = (byte) 0;
        this.f$0 = terminalBridge;
        this.f$1 = function0;
        this.f$2 = mutableState;
        this.f$3 = terminalKeyListener;
        this.f$4 = function02;
    }
}

