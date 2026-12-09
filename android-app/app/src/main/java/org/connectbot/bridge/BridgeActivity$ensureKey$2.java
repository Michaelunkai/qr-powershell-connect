/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
@DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$ensureKey$2", f = "BridgeActivity.kt", l = {135, 138}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
final class BridgeActivity$ensureKey$2 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public byte label;
    public final /* synthetic */ BridgeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeActivity$ensureKey$2(BridgeActivity bridgeActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bridgeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BridgeActivity$ensureKey$2 bridgeActivity$ensureKey$2 = new BridgeActivity$ensureKey$2(this.this$0, continuation);
        bridgeActivity$ensureKey$2.L$0 = obj;
        return bridgeActivity$ensureKey$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BridgeActivity$ensureKey$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c7, code lost:
    
        if (r0 == r8) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        /*
            r22 = this;
            r0 = r22
            java.lang.Object r1 = r0.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            byte r2 = r0.label
            java.lang.String r3 = "keys"
            org.connectbot.bridge.BridgeActivity r4 = r0.this$0
            r5 = 2
            r6 = 0
            r7 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 == 0) goto L2a
            if (r2 == r7) goto L24
            if (r2 != r5) goto L1e
            kotlin.ResultKt.throwOnFailure(r23)
            r0 = r23
            goto Lca
        L1e:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6(r0)
            return r6
        L24:
            kotlin.ResultKt.throwOnFailure(r23)
            r1 = r23
            goto L41
        L2a:
            kotlin.ResultKt.throwOnFailure(r23)
            org.connectbot.data.PubkeyRepository r2 = r4.keys
            if (r2 == 0) goto Ld2
            r0.L$0 = r1
            r0.label = r7
            org.connectbot.data.dao.PubkeyDao r1 = r2.pubkeyDao
            java.lang.String r2 = "PowerShell phone"
            java.lang.Object r1 = r1.getByNickname(r2, r0)
            if (r1 != r8) goto L41
            goto Lc9
        L41:
            org.connectbot.data.entity.Pubkey r1 = (org.connectbot.data.entity.Pubkey) r1
            if (r1 != 0) goto Ld1
            com.trilead.ssh2.crypto.keys.Ed25519Provider.insertIfNeeded()
            java.lang.String r1 = "Ed25519"
            java.security.KeyPairGenerator r1 = java.security.KeyPairGenerator.getInstance(r1)
            java.security.KeyPair r1 = r1.generateKeyPair()
            org.connectbot.data.PubkeyRepository r2 = r4.keys
            if (r2 == 0) goto Lcd
            org.connectbot.data.entity.Pubkey r9 = new org.connectbot.data.entity.Pubkey
            org.connectbot.bridge.BridgeKeyVault r3 = org.connectbot.bridge.BridgeKeyVault.INSTANCE
            java.security.PrivateKey r4 = r1.getPrivate()
            byte[] r4 = r4.getEncoded()
            r4.getClass()
            r3.getClass()
            java.lang.String r10 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r10 = javax.crypto.Cipher.getInstance(r10)
            javax.crypto.SecretKey r3 = r3.key(r7)
            r10.init(r7, r3)
            byte[] r3 = org.connectbot.bridge.BridgeKeyVault.marker
            byte[] r7 = r10.getIV()
            r7.getClass()
            r3.getClass()
            int r11 = r3.length
            int r12 = r7.length
            int r13 = r11 + r12
            byte[] r3 = java.util.Arrays.copyOf(r3, r13)
            r13 = 0
            java.lang.System.arraycopy(r7, r13, r3, r11, r12)
            byte[] r4 = r10.doFinal(r4)
            r4.getClass()
            int r7 = r3.length
            int r10 = r4.length
            int r11 = r7 + r10
            byte[] r14 = java.util.Arrays.copyOf(r3, r11)
            java.lang.System.arraycopy(r4, r13, r14, r7, r10)
            java.security.PublicKey r1 = r1.getPublic()
            byte[] r15 = r1.getEncoded()
            r15.getClass()
            long r19 = java.lang.System.currentTimeMillis()
            r21 = 2561(0xa01, float:3.589E-42)
            r10 = 0
            java.lang.String r12 = "PowerShell phone"
            java.lang.String r13 = "Ed25519"
            r16 = 0
            r17 = 0
            r18 = 0
            r9.<init>(r10, r12, r13, r14, r15, r16, r17, r18, r19, r21)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r0 = r2.save(r9, r0)
            if (r0 != r8) goto Lca
        Lc9:
            return r8
        Lca:
            org.connectbot.data.entity.Pubkey r0 = (org.connectbot.data.entity.Pubkey) r0
            return r0
        Lcd:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            throw r6
        Ld1:
            return r1
        Ld2:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity$ensureKey$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

