/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
@DebugMetadata(c = "org.connectbot.bridge.BridgePortProbe$resolve$3$open$2$1", f = "BridgePortProbe.kt", l = {}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
final class BridgePortProbe$resolve$3$open$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $hostname;
    public final /* synthetic */ int $port;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgePortProbe$resolve$3$open$2$1(int i, String str, Continuation continuation) {
        super(2, continuation);
        this.$hostname = str;
        this.$port = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BridgePortProbe$resolve$3$open$2$1(this.$port, this.$hostname, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BridgePortProbe$resolve$3$open$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        BridgePortProbe.INSTANCE.getClass();
        String str = this.$hostname;
        int i = this.$port;
        if (BridgePortProbe.isSsh(str, i)) {
            return new Integer(i);
        }
        return null;
    }
}

