/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.TargetBasedAnimation;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import org.connectbot.service.TerminalBridge;
import org.connectbot.terminal.TerminalUrl;
import org.connectbot.terminal.UrlScanScope;
import org.connectbot.ui.screens.console.ConsoleScreenKt;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeKeyboardKt$$ExternalSyntheticLambda38 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(FocusRequester focusRequester, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        this.$r8$classId = (byte) 5;
        this.f$0 = focusRequester;
        this.f$3 = mutableState;
        this.f$1 = mutableState2;
        this.f$2 = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj = this.f$1;
        Object obj2 = this.f$0;
        Object obj3 = this.f$3;
        Object obj4 = this.f$2;
        switch (b) {
            case 0:
                BridgeKeyboardKt.BridgeKeyboard$tap((TerminalBridge) obj, (Function0) obj4, (MutableState) obj3, (String) obj2);
                break;
            case 1:
                Float f = (Float) obj2;
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) obj;
                Float f2 = (Float) obj4;
                InfiniteRepeatableSpec infiniteRepeatableSpec = (InfiniteRepeatableSpec) obj3;
                if (!f.equals(transitionAnimationState.initialValue) || !f2.equals(transitionAnimationState.targetValue)) {
                    transitionAnimationState.initialValue = f;
                    transitionAnimationState.targetValue = f2;
                    transitionAnimationState.animation = new TargetBasedAnimation(infiniteRepeatableSpec, ArcSplineKt.FloatToVector, f, f2, null);
                    InfiniteTransition.this.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                    transitionAnimationState.isFinished = false;
                    transitionAnimationState.startOnTheNextFrame = true;
                    break;
                }
                break;
            case 2:
                String str = (String) obj2;
                FocusRequester focusRequester = (FocusRequester) obj;
                BridgeKeyboardKt$$ExternalSyntheticLambda2 bridgeKeyboardKt$$ExternalSyntheticLambda2 = (BridgeKeyboardKt$$ExternalSyntheticLambda2) obj4;
                SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) obj3;
                if (str.equals("PrimaryEditable")) {
                    FocusRequester.m343requestFocus3ESFkO8$default(focusRequester);
                }
                bridgeKeyboardKt$$ExternalSyntheticLambda2.invoke();
                if (str.equals("PrimaryEditable") && softwareKeyboardController != null) {
                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                }
                break;
            case 3:
                ((DialogWrapper) obj2).updateParameters((Function0) obj4, (DialogProperties) obj, (LayoutDirection) obj3);
                break;
            case 4:
                Function2 function2 = (Function2) obj2;
                Function0 function0 = (Function0) obj4;
                Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull((String) ((MutableState) obj3).getValue());
                Integer intOrNull2 = StringsKt__StringsJVMKt.toIntOrNull((String) ((MutableState) obj).getValue());
                if (intOrNull != null && intOrNull.intValue() > 0 && intOrNull2 != null && intOrNull2.intValue() > 0) {
                    function2.invoke(intOrNull, intOrNull2);
                    function0.invoke();
                    break;
                }
                break;
            case 5:
                FocusRequester focusRequester2 = (FocusRequester) obj2;
                MutableState mutableState = (MutableState) obj4;
                Boolean bool = Boolean.FALSE;
                ((MutableState) obj3).setValue(bool);
                if (ConsoleScreenKt.ConsoleScreen$lambda$14((MutableState) obj)) {
                    mutableState.setValue(bool);
                }
                FocusRequester.m343requestFocus3ESFkO8$default(focusRequester2);
                break;
            case 6:
                TerminalBridge terminalBridge = (TerminalBridge) obj;
                MutableState mutableState2 = (MutableState) obj2;
                MutableState mutableState3 = (MutableState) obj4;
                ((MutableState) obj3).setValue(Boolean.FALSE);
                if (terminalBridge != null) {
                    List<TerminalUrl> urls = terminalBridge.terminalEmulator.getUrls(UrlScanScope.CurrentView.INSTANCE);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
                    Iterator<T> it = urls.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((TerminalUrl) it.next()).getUrl());
                    }
                    mutableState2.setValue(arrayList);
                    mutableState3.setValue(Boolean.TRUE);
                    break;
                }
                break;
            default:
                ((MutableState) obj3).setValue(Boolean.FALSE);
                ((MutableState) obj2).setValue(null);
                ((MutableState) obj).setValue("");
                ((Function0) obj4).invoke();
                break;
        }
        return unit;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(DialogWrapper dialogWrapper, Function0 function0, DialogProperties dialogProperties, LayoutDirection layoutDirection) {
        this.$r8$classId = (byte) 3;
        this.f$0 = dialogWrapper;
        this.f$2 = function0;
        this.f$1 = dialogProperties;
        this.f$3 = layoutDirection;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        this.$r8$classId = (byte) 7;
        this.f$2 = function0;
        this.f$3 = mutableState;
        this.f$0 = mutableState2;
        this.f$1 = mutableState3;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(Function2 function2, Function0 function0, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = (byte) 4;
        this.f$0 = function2;
        this.f$2 = function0;
        this.f$3 = mutableState;
        this.f$1 = mutableState2;
    }

    public /* synthetic */ BridgeKeyboardKt$$ExternalSyntheticLambda38(TerminalBridge terminalBridge, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        this.$r8$classId = (byte) 6;
        this.f$1 = terminalBridge;
        this.f$3 = mutableState;
        this.f$0 = mutableState2;
        this.f$2 = mutableState3;
    }
}

