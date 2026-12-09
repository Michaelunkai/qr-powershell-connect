/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState$$ExternalSyntheticLambda1;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.KeepScreenOnKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.font.FontWeight;
import androidx.core.os.BundleKt;
import kotlin.Unit;
import kotlin.collections.AbstractMap$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.connectbot.R;
import org.connectbot.ui.theme.ThemeKt;
import org.connectbot.util.ThemeMode;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final /* synthetic */ class BridgeActivity$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ BridgeActivity f$0;

    public /* synthetic */ BridgeActivity$$ExternalSyntheticLambda2(BridgeActivity bridgeActivity, byte b) {
        this.$r8$classId = b;
        this.f$0 = bridgeActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        BridgeActivity bridgeActivity = this.f$0;
        Object[] objArr = 0;
        byte b2 = 1;
        byte b3 = 2;
        switch (b) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = BridgeActivity.$r8$clinit;
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    ThemeKt.ConnectBotTheme(ThemeMode.DARK, Expect_jvmKt.rememberComposableLambda(955041865, new BridgeActivity$$ExternalSyntheticLambda2(bridgeActivity, b2), gapComposer), gapComposer, 438, 0);
                    break;
                }
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = BridgeActivity.$r8$clinit;
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    SurfaceKt.m279SurfaceT9BRK9s(SizeKt.FillWholeMaxSize, null, ColorKt.Color(4278784801L), 0L, 0.0f, 0.0f, null, Expect_jvmKt.rememberComposableLambda(-1448201564, new BridgeActivity$$ExternalSyntheticLambda2(bridgeActivity, b3), gapComposer2), gapComposer2, 12583302, 122);
                    break;
                }
            default:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = bridgeActivity.link$delegate;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i3 = BridgeActivity.$r8$clinit;
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (!gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gapComposer3.skipToGroupEnd();
                    break;
                } else {
                    LazyListState$$ExternalSyntheticLambda1 lazyListState$$ExternalSyntheticLambda1 = OffsetKt.safeDrawingLambda;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM124padding3ABfNKs = OffsetKt.m124padding3ABfNKs(ImageKt.verticalScroll$default(OffsetKt.windowInsetsPadding(OffsetKt.windowInsetsPadding(companion, lazyListState$$ExternalSyntheticLambda1), OffsetKt.imeLambda), ImageKt.rememberScrollState(gapComposer3), false, 14), 28.0f);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement$SpacedAligned(20.0f, new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0((byte) 2)), Alignment.Companion.Start, gapComposer3, 6);
                    int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = KeepScreenOnKt.materializeModifier(gapComposer3, modifierM124padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    gapComposer3.startReusableNode();
                    if (gapComposer3.inserting) {
                        gapComposer3.createNode(LayoutNode.Constructor);
                    } else {
                        gapComposer3.useNode();
                    }
                    Updater.m310setimpl(gapComposer3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Updater.m310setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Updater.m310setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Updater.m309reconcileimpl(gapComposer3);
                    Updater.m310setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    OffsetKt.Spacer(gapComposer3, SizeKt.m131height3ABfNKs(companion, 28.0f));
                    long sp = BundleKt.getSp(54);
                    long jColor = ColorKt.Color(4284605146L);
                    FontWeight fontWeight = FontWeight.Bold;
                    TextKt.m290TextNvy7gAk(">_", null, jColor, sp, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer3, 1597830, 0, 262058);
                    TextKt.m290TextNvy7gAk(androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer3, R.string.bridge_title), null, 0L, BundleKt.getSp(36), fontWeight, null, 0L, null, BundleKt.getSp(42), 0, false, 0, 0, null, gapComposer3, 1597440, 48, 260014);
                    String strStringResource = androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer3, R.string.bridge_brand);
                    long jColor2 = ColorKt.Color(4284605146L);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                    TextKt.m290TextNvy7gAk(strStringResource, null, jColor2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).typography.labelLarge, gapComposer3, 384, 0, 131066);
                    TextKt.m290TextNvy7gAk(androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer3, R.string.bridge_subtitle), null, ColorKt.Color(4290036694L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer3, 384, 0, 262138);
                    CardKt.Card(null, null, CardKt.m249cardColorsro_MJ88(ColorKt.Color(4279575353L), gapComposer3, 24582), null, Expect_jvmKt.rememberComposableLambda(-75839044, new BridgeActivity$$ExternalSyntheticLambda5((Object) bridgeActivity, (byte) (objArr == true ? 1 : 0)), gapComposer3), gapComposer3, 196608, 27);
                    boolean z = !bridgeActivity.getBusy();
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    Modifier modifierM133heightInVpY3zN4$default = SizeKt.m133heightInVpY3zN4$default(fillElement, 52.0f, 0.0f, 2);
                    boolean zChangedInstance = gapComposer3.changedInstance(bridgeActivity);
                    Object objRememberedValue = gapComposer3.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new BridgeActivity$$ExternalSyntheticLambda0(bridgeActivity, (byte) 1);
                        gapComposer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposableSingletons$BridgeActivityKt.INSTANCE.getClass();
                    CardKt.Button((Function0) objRememberedValue, modifierM133heightInVpY3zN4$default, z, null, null, null, null, null, ComposableSingletons$BridgeActivityKt.f18lambda$1523720834, gapComposer3, 805306416, 504);
                    String str = (String) parcelableSnapshotMutableState.getValue();
                    boolean z2 = !bridgeActivity.getBusy();
                    boolean zChangedInstance2 = gapComposer3.changedInstance(bridgeActivity);
                    Object objRememberedValue2 = gapComposer3.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new AbstractMap$$ExternalSyntheticLambda0((Object) bridgeActivity, (byte) 7);
                        gapComposer3.updateRememberedValue(objRememberedValue2);
                    }
                    CardKt.OutlinedTextField(str, (Function1) objRememberedValue2, fillElement, z2, false, null, ComposableSingletons$BridgeActivityKt.lambda$1753951764, null, null, null, null, false, null, null, null, false, 4, 2, null, null, gapComposer3, 1573248, 905969664, 7602096);
                    boolean z3 = (bridgeActivity.getBusy() || StringsKt.isBlank((String) parcelableSnapshotMutableState.getValue())) ? false : true;
                    Modifier modifierM133heightInVpY3zN4$default2 = SizeKt.m133heightInVpY3zN4$default(fillElement, 52.0f, 0.0f, 2);
                    boolean zChangedInstance3 = gapComposer3.changedInstance(bridgeActivity);
                    Object objRememberedValue3 = gapComposer3.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new BridgeActivity$$ExternalSyntheticLambda0(bridgeActivity, (byte) 2);
                        gapComposer3.updateRememberedValue(objRememberedValue3);
                    }
                    CardKt.OutlinedButton((Function0) objRememberedValue3, modifierM133heightInVpY3zN4$default2, z3, null, null, null, null, ComposableSingletons$BridgeActivityKt.lambda$363791804, gapComposer3, 805306416);
                    boolean z4 = !bridgeActivity.getBusy();
                    boolean zChangedInstance4 = gapComposer3.changedInstance(bridgeActivity);
                    Object objRememberedValue4 = gapComposer3.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue4 == neverEqualPolicy) {
                        objRememberedValue4 = new BridgeActivity$$ExternalSyntheticLambda0(bridgeActivity, (byte) 3);
                        gapComposer3.updateRememberedValue(objRememberedValue4);
                    }
                    CardKt.TextButton((Function0) objRememberedValue4, fillElement, z4, null, null, null, ComposableSingletons$BridgeActivityKt.lambda$920496401, gapComposer3, 805306416, 504);
                    TextKt.m290TextNvy7gAk(androidx.compose.ui.geometry.OffsetKt.stringResource(gapComposer3, R.string.bridge_footer), null, ColorKt.Color(4290036694L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).typography.bodySmall, gapComposer3, 384, 0, 131066);
                    gapComposer3.end(true);
                    break;
                }
                break;
        }
        return unit;
    }
}

