/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt__SequencesJVMKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
@DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$checkProvisioning$1$data$1", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
final class BridgeActivity$checkProvisioning$1$data$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $file;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeActivity$checkProvisioning$1$data$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BridgeActivity$checkProvisioning$1$data$1(this.$file, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BridgeActivity$checkProvisioning$1$data$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        ResultKt.throwOnFailure(obj);
        File file = this.$file;
        if (!file.exists()) {
            return null;
        }
        if (file.length() > 8192) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Failed requirement.");
            return null;
        }
        Charset charset = Charsets.UTF_8;
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String text = SequencesKt__SequencesJVMKt.readText(inputStreamReader);
            inputStreamReader.close();
            return new JSONObject(text);
        } finally {
        }
    }
}

