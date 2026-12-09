/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifierNode;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.FloatingActionButtonMenuKt$$ExternalSyntheticLambda15;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.KeepScreenOnKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import java.util.Collections;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import org.connectbot.terminal.TerminalEmulatorImpl;
import org.connectbot.ui.screens.console.ConsoleScreenKt$$ExternalSyntheticLambda67;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeActivity$$ExternalSyntheticLambda5 implements Function3 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BridgeActivity$$ExternalSyntheticLambda5(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner) {
        this.$r8$classId = (byte) 6;
        this.f$0 = mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.$r8$classId;
        boolean z = false;
        byte b2 = 1;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.f$0;
        switch (b) {
            case 0:
                BridgeActivity bridgeActivity = (BridgeActivity) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int i = BridgeActivity.$r8$clinit;
                ((ColumnScopeInstance) obj).getClass();
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    Modifier modifierM124padding3ABfNKs = OffsetKt.m124padding3ABfNKs(Modifier.Companion.$$INSTANCE, 20.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement$SpacedAligned(12.0f, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0((byte) 2)), Alignment.Companion.Start, gapComposer, 6);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = KeepScreenOnKt.materializeModifier(gapComposer, modifierM124padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(LayoutNode.Constructor);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater.m310setimpl(gapComposer, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m310setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m310setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m309reconcileimpl(gapComposer);
                    Updater.m310setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    if (bridgeActivity.getBusy()) {
                        gapComposer.startReplaceGroup(-431726794);
                        ProgressIndicatorKt.m268LinearProgressIndicatorrIrjwxo(SizeKt.FillWholeMaxWidth, 0L, 0L, 0, 0.0f, gapComposer, 6, 30);
                    } else {
                        gapComposer.startReplaceGroup(-498582596);
                    }
                    gapComposer.end(false);
                    TextKt.m290TextNvy7gAk((String) bridgeActivity.message$delegate.getValue(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer, 0, 0, 262142);
                    gapComposer.end(true);
                    break;
                }
            case 1:
                CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = (CoreTextFieldSemanticsModifierNode) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue2 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(iIntValue3);
                }
                if (coreTextFieldSemanticsModifierNode.enabled) {
                    long j = coreTextFieldSemanticsModifierNode.value.selection;
                    int i2 = TextRange.$r8$clinit;
                    if (iIntValue2 != ((int) (j >> 32)) || iIntValue3 != ((int) (j & 4294967295L))) {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        HandleState handleState = HandleState.None;
                        if (iMin < 0 || Math.max(iIntValue2, iIntValue3) > coreTextFieldSemanticsModifierNode.value.annotatedString.text.length()) {
                            TextFieldSelectionManager textFieldSelectionManager = coreTextFieldSemanticsModifierNode.manager;
                            textFieldSelectionManager.updateFloatingToolbar(false);
                            textFieldSelectionManager.setHandleState(handleState);
                        } else {
                            if (zBooleanValue || iIntValue2 == iIntValue3) {
                                TextFieldSelectionManager textFieldSelectionManager2 = coreTextFieldSemanticsModifierNode.manager;
                                textFieldSelectionManager2.updateFloatingToolbar(false);
                                textFieldSelectionManager2.setHandleState(handleState);
                            } else {
                                coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                            }
                            coreTextFieldSemanticsModifierNode.state.onValueChange.invoke(new TextFieldValue(coreTextFieldSemanticsModifierNode.value.annotatedString, TextRangeKt.TextRange(iIntValue2, iIntValue3), (TextRange) null));
                            z = true;
                        }
                    }
                }
                break;
            case 2:
                TextFieldSelectionManager textFieldSelectionManager3 = (TextFieldSelectionManager) obj4;
                Modifier modifier = (Modifier) obj;
                ((Integer) obj3).getClass();
                GapComposer gapComposer2 = (GapComposer) ((Composer) obj2);
                gapComposer2.startReplaceGroup(1980580247);
                Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
                Object objRememberedValue = gapComposer2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = Updater.mutableStateOf$default(new IntSize(0L));
                    gapComposer2.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState = (MutableState) objRememberedValue;
                boolean zChangedInstance = gapComposer2.changedInstance(textFieldSelectionManager3);
                Object objRememberedValue2 = gapComposer2.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new Recomposer$$ExternalSyntheticLambda6((Object) textFieldSelectionManager3, (Object) mutableState, (byte) 14);
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                boolean zChanged = gapComposer2.changed(density);
                Object objRememberedValue3 = gapComposer2.rememberedValue();
                if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new ConsoleScreenKt$$ExternalSyntheticLambda67(density, mutableState, b2);
                    gapComposer2.updateRememberedValue(objRememberedValue3);
                }
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                Modifier modifierThen = modifier.then(new ComposedModifier(new FloatingActionButtonMenuKt$$ExternalSyntheticLambda15(function0, (Function1) objRememberedValue3)));
                gapComposer2.end(false);
                break;
            case 3:
                Constraints constraints = (Constraints) obj3;
                ((Ref$ObjectRef) obj4).element = constraints;
                Placeable placeableMo540measureBRTryo0 = ((Measurable) obj2).mo540measureBRTryo0(constraints.value);
                break;
            case 4:
                SliderState sliderState = (SliderState) obj4;
                MeasureScope measureScope = (MeasureScope) obj;
                Placeable placeableMo540measureBRTryo02 = ((Measurable) obj2).mo540measureBRTryo0(((Constraints) obj3).value);
                int iMo84roundToPx0680j_4 = Dp.m711equalsimpl0(Float.NaN, Float.NaN) ? sliderState.isVertical() ? placeableMo540measureBRTryo02.width / 2 : placeableMo540measureBRTryo02.height / 2 : measureScope.mo84roundToPx0680j_4(Float.NaN);
                int i3 = placeableMo540measureBRTryo02.width;
                int i4 = placeableMo540measureBRTryo02.height;
                Map mapSingletonMap = Collections.singletonMap(SliderKt.CornerSizeAlignmentLine, Integer.valueOf(iMo84roundToPx0680j_4));
                mapSingletonMap.getClass();
                break;
            case 5:
                ((AbstractMap$$ExternalSyntheticLambda0) obj4).invoke((Throwable) obj);
                break;
            case 6:
                MutexImpl mutexImpl = (MutexImpl) obj4;
                MutexImpl.owner$volatile$FU.set(mutexImpl, null);
                mutexImpl.unlock(null);
                break;
            case 7:
                ((SemaphoreAndMutexImpl) obj4).release();
                break;
            default:
                String str = (String) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                TerminalEmulatorImpl.Companion companion = TerminalEmulatorImpl.Companion;
                str.getClass();
                ((TerminalEmulatorImpl) obj4).onOscSequence(1337, str, iIntValue4, iIntValue5);
                break;
        }
        return unit;
    }

    public /* synthetic */ BridgeActivity$$ExternalSyntheticLambda5(Object obj, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
    }
}

