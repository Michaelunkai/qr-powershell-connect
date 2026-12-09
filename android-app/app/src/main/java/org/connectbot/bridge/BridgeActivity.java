/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResultRegistry$register$2;
import androidx.collection.ObjectListKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.ShortcutInfoCompat$$ExternalSyntheticApiModelOutline1;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.ViewModelKt;
import com.journeyapps.barcodescanner.ScanContract;
import com.trilead.ssh2.crypto.keys.Ed25519PublicKey;
import com.trilead.ssh2.signature.ECDSASHA2Verify;
import com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.security.spec.X509EncodedKeySpec;
import javax.net.ssl.SSLException;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.connectbot.R;
import org.connectbot.data.HostRepository;
import org.connectbot.data.ProfileRepository;
import org.connectbot.data.PubkeyRepository;
import org.connectbot.data.entity.Host;
import org.connectbot.data.entity.Profile;
import org.connectbot.data.entity.Pubkey;
import org.connectbot.di.CoroutineDispatchers;
import org.connectbot.ui.MainActivity;
import org.conscrypt.metrics.ConscryptStatsLog;
import org.json.JSONObject;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BridgeActivity extends Hilt_BridgeActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public CoroutineDispatchers dispatchers;
    public HostRepository hosts;
    public PubkeyRepository keys;
    public final SynchronizedLazyImpl prefs$delegate;
    public ProfileRepository profiles;
    public boolean ready;
    public final ActivityResultRegistry$register$2 scanner;
    public final ParcelableSnapshotMutableState message$delegate = Updater.mutableStateOf$default("");
    public final ParcelableSnapshotMutableState busy$delegate = Updater.mutableStateOf$default(Boolean.TRUE);
    public final ParcelableSnapshotMutableState link$delegate = Updater.mutableStateOf$default("");

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$checkProvisioning$1", f = "BridgeActivity.kt", l = {ConscryptStatsLog.TLS_HANDSHAKE_REPORTED__CIPHER_SUITE__TLS_RSA_WITH_AES_256_GCM_SHA384, 161, 163, 164}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$checkProvisioning$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $file;
        public JSONObject L$0;
        public Host L$2;
        public byte label;

        /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
        @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$checkProvisioning$1$3", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        /* renamed from: org.connectbot.bridge.BridgeActivity$checkProvisioning$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            public final /* synthetic */ File $file;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(File file, Continuation continuation) {
                super(2, continuation);
                this.$file = file;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$file, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(this.$file.delete());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(File file, Continuation continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BridgeActivity.this.new AnonymousClass1(this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:9:0x001b, B:43:0x00cc, B:15:0x0029, B:39:0x00b1, B:18:0x0030, B:34:0x0094, B:36:0x00a6, B:45:0x00d2, B:46:0x00d9, B:19:0x0034, B:27:0x0061, B:29:0x0066, B:31:0x007c, B:22:0x003b, B:24:0x004d, B:47:0x00da, B:48:0x00e1), top: B:51:0x000f }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00d2 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:9:0x001b, B:43:0x00cc, B:15:0x0029, B:39:0x00b1, B:18:0x0030, B:34:0x0094, B:36:0x00a6, B:45:0x00d2, B:46:0x00d9, B:19:0x0034, B:27:0x0061, B:29:0x0066, B:31:0x007c, B:22:0x003b, B:24:0x004d, B:47:0x00da, B:48:0x00e1), top: B:51:0x000f }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity", f = "BridgeActivity.kt", l = {215, 215, 216, 217}, m = "migrateLayout", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$migrateLayout$1, reason: invalid class name and case insensitive filesystem */
    final class C00361 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00361(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            int i = BridgeActivity.$r8$clinit;
            return BridgeActivity.this.migrateLayout(null, this);
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$migrateLayout$2", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$migrateLayout$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BridgeActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            int i = BridgeActivity.$r8$clinit;
            return Boolean.valueOf(BridgeActivity.this.getPrefs().edit().putInt("layoutVersion", 2).commit());
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$onCreate$2", f = "BridgeActivity.kt", l = {111, 112, 117, 118}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$onCreate$2, reason: invalid class name and case insensitive filesystem */
    final class C00372 extends SuspendLambda implements Function2 {
        public long J$0;
        public Host L$1;
        public byte label;

        /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
        @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$onCreate$2$1", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
        /* renamed from: org.connectbot.bridge.BridgeActivity$onCreate$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Pubkey $key;
            public final /* synthetic */ BridgeActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BridgeActivity bridgeActivity, Pubkey pubkey, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bridgeActivity;
                this.$key = pubkey;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$key, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) throws IOException {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                ResultKt.throwOnFailure(obj);
                File file = new File(this.this$0.getExternalFilesDir(null), "device-public-key.txt");
                String strPublicText = BridgeActivity.publicText(this.$key);
                Charset charset = Charsets.UTF_8;
                charset.getClass();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    CharsKt.writeTextImpl(fileOutputStream, strPublicText, charset);
                    fileOutputStream.close();
                    return Unit.INSTANCE;
                } finally {
                }
            }
        }

        public C00372(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BridgeActivity.this.new C00372(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C00372) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:9:0x0017, B:39:0x009c, B:16:0x0027, B:33:0x0086, B:35:0x008c, B:40:0x00a2, B:17:0x002b, B:27:0x0062, B:29:0x0074, B:18:0x002f, B:24:0x004c, B:21:0x0036), top: B:45:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[PHI: r5 r8
  0x008a: PHI (r5v1 org.connectbot.data.entity.Host) = (r5v0 org.connectbot.data.entity.Host), (r5v3 org.connectbot.data.entity.Host) binds: [B:28:0x0072, B:33:0x0086] A[DONT_GENERATE, DONT_INLINE]
  0x008a: PHI (r8v2 long) = (r8v1 long), (r8v3 long) binds: [B:28:0x0072, B:33:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x008c A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:9:0x0017, B:39:0x009c, B:16:0x0027, B:33:0x0086, B:35:0x008c, B:40:0x00a2, B:17:0x002b, B:27:0x0062, B:29:0x0074, B:18:0x002f, B:24:0x004c, B:21:0x0036), top: B:45:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[Catch: Exception -> 0x001c, TRY_LEAVE, TryCatch #0 {Exception -> 0x001c, blocks: (B:9:0x0017, B:39:0x009c, B:16:0x0027, B:33:0x0086, B:35:0x008c, B:40:0x00a2, B:17:0x002b, B:27:0x0062, B:29:0x0074, B:18:0x002f, B:24:0x004c, B:21:0x0036), top: B:45:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                byte r0 = r10.label
                r1 = 4
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                org.connectbot.bridge.BridgeActivity r6 = org.connectbot.bridge.BridgeActivity.this
                kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r0 == 0) goto L33
                if (r0 == r4) goto L2f
                if (r0 == r3) goto L2b
                if (r0 == r2) goto L25
                if (r0 != r1) goto L1f
                org.connectbot.data.entity.Host r10 = r10.L$1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L1c
                goto L9c
            L1c:
                r10 = move-exception
                goto Laf
            L1f:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6(r10)
                return r5
            L25:
                long r2 = r10.J$0
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L1c
                goto L86
            L2b:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L1c
                goto L62
            L2f:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L1c
                goto L4c
            L33:
                kotlin.ResultKt.throwOnFailure(r11)
                r10.label = r4     // Catch: java.lang.Exception -> L1c
                int r11 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L1c
                org.connectbot.di.CoroutineDispatchers r11 = r6.getDispatchers()     // Catch: java.lang.Exception -> L1c
                kotlinx.coroutines.CoroutineDispatcher r11 = r11.io     // Catch: java.lang.Exception -> L1c
                org.connectbot.bridge.BridgeActivity$ensureKey$2 r0 = new org.connectbot.bridge.BridgeActivity$ensureKey$2     // Catch: java.lang.Exception -> L1c
                r0.<init>(r6, r5)     // Catch: java.lang.Exception -> L1c
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.withContext(r11, r0, r10)     // Catch: java.lang.Exception -> L1c
                if (r11 != r7) goto L4c
                goto L9a
            L4c:
                org.connectbot.data.entity.Pubkey r11 = (org.connectbot.data.entity.Pubkey) r11     // Catch: java.lang.Exception -> L1c
                org.connectbot.di.CoroutineDispatchers r0 = r6.getDispatchers()     // Catch: java.lang.Exception -> L1c
                kotlinx.coroutines.CoroutineDispatcher r0 = r0.io     // Catch: java.lang.Exception -> L1c
                org.connectbot.bridge.BridgeActivity$onCreate$2$1 r8 = new org.connectbot.bridge.BridgeActivity$onCreate$2$1     // Catch: java.lang.Exception -> L1c
                r8.<init>(r6, r11, r5)     // Catch: java.lang.Exception -> L1c
                r10.label = r3     // Catch: java.lang.Exception -> L1c
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.withContext(r0, r8, r10)     // Catch: java.lang.Exception -> L1c
                if (r11 != r7) goto L62
                goto L9a
            L62:
                r6.ready = r4     // Catch: java.lang.Exception -> L1c
                android.content.SharedPreferences r11 = r6.getPrefs()     // Catch: java.lang.Exception -> L1c
                java.lang.String r0 = "host"
                r3 = 0
                long r8 = r11.getLong(r0, r3)     // Catch: java.lang.Exception -> L1c
                int r11 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r11 <= 0) goto L8a
                org.connectbot.data.HostRepository r11 = r6.getHosts()     // Catch: java.lang.Exception -> L1c
                r10.J$0 = r8     // Catch: java.lang.Exception -> L1c
                r10.label = r2     // Catch: java.lang.Exception -> L1c
                org.connectbot.data.dao.HostDao r11 = r11.hostDao     // Catch: java.lang.Exception -> L1c
                java.lang.Object r11 = r11.getById(r8, r10)     // Catch: java.lang.Exception -> L1c
                if (r11 != r7) goto L85
                goto L9a
            L85:
                r2 = r8
            L86:
                r5 = r11
                org.connectbot.data.entity.Host r5 = (org.connectbot.data.entity.Host) r5     // Catch: java.lang.Exception -> L1c
                r8 = r2
            L8a:
                if (r5 == 0) goto La2
                r10.L$1 = r5     // Catch: java.lang.Exception -> L1c
                r10.J$0 = r8     // Catch: java.lang.Exception -> L1c
                r10.label = r1     // Catch: java.lang.Exception -> L1c
                int r11 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L1c
                java.lang.Object r10 = r6.migrateLayout(r5, r10)     // Catch: java.lang.Exception -> L1c
                if (r10 != r7) goto L9b
            L9a:
                return r7
            L9b:
                r10 = r5
            L9c:
                int r11 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L1c
                r6.open(r10)     // Catch: java.lang.Exception -> L1c
                goto Lb4
            La2:
                int r10 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L1c
                androidx.compose.runtime.ParcelableSnapshotMutableState r10 = r6.busy$delegate     // Catch: java.lang.Exception -> L1c
                java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L1c
                r10.setValue(r11)     // Catch: java.lang.Exception -> L1c
                r6.checkProvisioning()     // Catch: java.lang.Exception -> L1c
                goto Lb4
            Laf:
                int r11 = org.connectbot.bridge.BridgeActivity.$r8$clinit
                r6.fail(r10)
            Lb4:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity.C00372.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$pair$1", f = "BridgeActivity.kt", l = {177, 178, 180}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$pair$1, reason: invalid class name and case insensitive filesystem */
    final class C00381 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $uri;
        public BridgeTicket L$0;
        public Pubkey L$1;
        public BridgeActivity L$3;
        public byte label;
        public final /* synthetic */ BridgeActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00381(String str, BridgeActivity bridgeActivity, Continuation continuation) {
            super(2, continuation);
            this.$uri = str;
            this.this$0 = bridgeActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C00381(this.$uri, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C00381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                byte r0 = r9.label
                r1 = 3
                r2 = 2
                r3 = 1
                r4 = 0
                org.connectbot.bridge.BridgeActivity r5 = r9.this$0
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r0 == 0) goto L2e
                if (r0 == r3) goto L28
                if (r0 == r2) goto L22
                if (r0 != r1) goto L1c
                org.connectbot.bridge.BridgeActivity r9 = r9.L$3
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L19
                goto L89
            L19:
                r9 = move-exception
                goto L91
            L1c:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6(r9)
                return r4
            L22:
                org.connectbot.data.entity.Pubkey r0 = r9.L$1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L19
                goto L6e
            L28:
                org.connectbot.bridge.BridgeTicket r0 = r9.L$0
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L19
                goto L51
            L2e:
                kotlin.ResultKt.throwOnFailure(r10)
                org.connectbot.bridge.BridgeEnrollment r10 = org.connectbot.bridge.BridgeEnrollment.INSTANCE     // Catch: java.lang.Exception -> L19
                java.lang.String r0 = r9.$uri     // Catch: java.lang.Exception -> L19
                org.connectbot.bridge.BridgeTicket r0 = org.connectbot.bridge.BridgeEnrollment.parse$default(r10, r0)     // Catch: java.lang.Exception -> L19
                r9.L$0 = r0     // Catch: java.lang.Exception -> L19
                r9.label = r3     // Catch: java.lang.Exception -> L19
                int r10 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L19
                org.connectbot.di.CoroutineDispatchers r10 = r5.getDispatchers()     // Catch: java.lang.Exception -> L19
                kotlinx.coroutines.CoroutineDispatcher r10 = r10.io     // Catch: java.lang.Exception -> L19
                org.connectbot.bridge.BridgeActivity$ensureKey$2 r3 = new org.connectbot.bridge.BridgeActivity$ensureKey$2     // Catch: java.lang.Exception -> L19
                r3.<init>(r5, r4)     // Catch: java.lang.Exception -> L19
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.withContext(r10, r3, r9)     // Catch: java.lang.Exception -> L19
                if (r10 != r6) goto L51
                goto L87
            L51:
                org.connectbot.data.entity.Pubkey r10 = (org.connectbot.data.entity.Pubkey) r10     // Catch: java.lang.Exception -> L19
                org.connectbot.di.CoroutineDispatchers r3 = r5.getDispatchers()     // Catch: java.lang.Exception -> L19
                kotlinx.coroutines.CoroutineDispatcher r3 = r3.io     // Catch: java.lang.Exception -> L19
                org.connectbot.bridge.BridgeActivity$pair$1$response$1 r7 = new org.connectbot.bridge.BridgeActivity$pair$1$response$1     // Catch: java.lang.Exception -> L19
                r7.<init>(r0, r5, r10, r4)     // Catch: java.lang.Exception -> L19
                r9.L$0 = r4     // Catch: java.lang.Exception -> L19
                r9.L$1 = r10     // Catch: java.lang.Exception -> L19
                r9.label = r2     // Catch: java.lang.Exception -> L19
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.withContext(r3, r7, r9)     // Catch: java.lang.Exception -> L19
                if (r0 != r6) goto L6b
                goto L87
            L6b:
                r8 = r0
                r0 = r10
                r10 = r8
            L6e:
                org.json.JSONObject r10 = (org.json.JSONObject) r10     // Catch: java.lang.Exception -> L19
                java.lang.String r2 = ""
                int r3 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L19
                androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r5.link$delegate     // Catch: java.lang.Exception -> L19
                r3.setValue(r2)     // Catch: java.lang.Exception -> L19
                r9.L$0 = r4     // Catch: java.lang.Exception -> L19
                r9.L$1 = r4     // Catch: java.lang.Exception -> L19
                r9.L$3 = r5     // Catch: java.lang.Exception -> L19
                r9.label = r1     // Catch: java.lang.Exception -> L19
                java.lang.Object r10 = r5.saveConnection(r10, r0, r9)     // Catch: java.lang.Exception -> L19
                if (r10 != r6) goto L88
            L87:
                return r6
            L88:
                r9 = r5
            L89:
                org.connectbot.data.entity.Host r10 = (org.connectbot.data.entity.Host) r10     // Catch: java.lang.Exception -> L19
                int r0 = org.connectbot.bridge.BridgeActivity.$r8$clinit     // Catch: java.lang.Exception -> L19
                r9.open(r10)     // Catch: java.lang.Exception -> L19
                goto L96
            L91:
                int r10 = org.connectbot.bridge.BridgeActivity.$r8$clinit
                r5.fail(r9)
            L96:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity.C00381.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity", f = "BridgeActivity.kt", l = {195, 196, 198, 199, 202, 203, 204}, m = "saveConnection", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$saveConnection$1, reason: invalid class name and case insensitive filesystem */
    final class C00391 extends ContinuationImpl {
        public int I$0;
        public Pubkey L$1;
        public String L$2;
        public String L$3;
        public byte[] L$5;
        public Profile L$6;
        public Host L$8;
        public int label;
        public /* synthetic */ Object result;

        public C00391(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            int i = BridgeActivity.$r8$clinit;
            return BridgeActivity.this.saveConnection(null, null, this);
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$saveConnection$4", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgeActivity$saveConnection$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Host $host;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Host host, Continuation continuation) {
            super(2, continuation);
            this.$host = host;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BridgeActivity.this.new AnonymousClass4(this.$host, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            int i = BridgeActivity.$r8$clinit;
            if (BridgeActivity.this.getPrefs().edit().putLong("host", this.$host.id).commit()) {
                return Unit.INSTANCE;
            }
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6("Could not save connection");
            return null;
        }
    }

    public BridgeActivity() {
        byte b = 0;
        this.prefs$delegate = new SynchronizedLazyImpl(new BridgeActivity$$ExternalSyntheticLambda0(this, b));
        this.scanner = registerForActivityResult(new OnBackPressedDispatcher$OnBackPressedEventInput$$ExternalSyntheticLambda0(this, (byte) 5), new ScanContract(b));
    }

    public static String publicText(Pubkey pubkey) {
        return ObjectListKt$$ExternalSyntheticOutline0.m("ssh-ed25519 ", Base64.encodeToString(ECDSASHA2Verify.sInstance$1.encodePublicKey(new Ed25519PublicKey(new X509EncodedKeySpec(pubkey.publicKey))), 2));
    }

    public final void checkProvisioning() {
        if (getBusy()) {
            return;
        }
        File file = new File(getExternalFilesDir(null), "connection.json");
        this.busy$delegate.setValue(Boolean.TRUE);
        DelayKt.launch$default(ViewModelKt.getLifecycleScope(this), null, new AnonymousClass1(file, null), 3);
    }

    public final void fail(Exception exc) {
        String string;
        this.busy$delegate.setValue(Boolean.FALSE);
        if ((exc instanceof ConnectException) || (exc instanceof SocketTimeoutException)) {
            string = getString(R.string.bridge_unreachable);
            string.getClass();
        } else if (exc instanceof SSLException) {
            string = getString(R.string.bridge_tls_error);
            string.getClass();
        } else if (exc instanceof IllegalArgumentException) {
            string = exc.getMessage();
            if (string == null) {
                string = getString(R.string.bridge_invalid);
                string.getClass();
            }
        } else {
            string = getString(R.string.bridge_failed);
            string.getClass();
        }
        this.message$delegate.setValue(string);
    }

    public final boolean getBusy() {
        return ((Boolean) this.busy$delegate.getValue()).booleanValue();
    }

    public final CoroutineDispatchers getDispatchers() {
        CoroutineDispatchers coroutineDispatchers = this.dispatchers;
        if (coroutineDispatchers != null) {
            return coroutineDispatchers;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatchers");
        throw null;
    }

    public final HostRepository getHosts() {
        HostRepository hostRepository = this.hosts;
        if (hostRepository != null) {
            return hostRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hosts");
        throw null;
    }

    public final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs$delegate.getValue();
    }

    public final ProfileRepository getProfiles() {
        ProfileRepository profileRepository = this.profiles;
        if (profileRepository != null) {
            return profileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profiles");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r12 == r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        if (r12 == r8) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object migrateLayout(org.connectbot.data.entity.Host r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof org.connectbot.bridge.BridgeActivity.C00361
            if (r0 == 0) goto L13
            r0 = r12
            org.connectbot.bridge.BridgeActivity$migrateLayout$1 r0 = (org.connectbot.bridge.BridgeActivity.C00361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            org.connectbot.bridge.BridgeActivity$migrateLayout$1 r0 = new org.connectbot.bridge.BridgeActivity$migrateLayout$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            int r1 = r0.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            r7 = 0
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r1 == 0) goto L45
            if (r1 == r5) goto L41
            if (r1 == r6) goto L3d
            if (r1 == r4) goto L39
            if (r1 != r3) goto L33
            kotlin.ResultKt.throwOnFailure(r12)
            return r2
        L33:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6(r10)
            return r7
        L39:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L93
        L3d:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7c
        L41:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6b
        L45:
            kotlin.ResultKt.throwOnFailure(r12)
            android.content.SharedPreferences r12 = r10.getPrefs()
            java.lang.String r1 = "layoutVersion"
            r9 = 0
            int r12 = r12.getInt(r1, r9)
            if (r12 < r6) goto L56
            goto La7
        L56:
            java.lang.Long r11 = r11.profileId
            if (r11 == 0) goto L6f
            long r11 = r11.longValue()
            org.connectbot.data.ProfileRepository r1 = r10.getProfiles()
            r0.label = r5
            java.lang.Object r12 = r1.getById(r11, r0)
            if (r12 != r8) goto L6b
            goto La6
        L6b:
            org.connectbot.data.entity.Profile r12 = (org.connectbot.data.entity.Profile) r12
            if (r12 != 0) goto L7e
        L6f:
            org.connectbot.data.ProfileRepository r11 = r10.getProfiles()
            r0.label = r6
            java.lang.Object r12 = r11.getDefault(r0)
            if (r12 != r8) goto L7c
            goto La6
        L7c:
            org.connectbot.data.entity.Profile r12 = (org.connectbot.data.entity.Profile) r12
        L7e:
            org.connectbot.data.ProfileRepository r11 = r10.getProfiles()
            r5 = 0
            r1 = 1759(0x6df, float:2.465E-42)
            org.connectbot.data.entity.Profile r12 = org.connectbot.data.entity.Profile.copy$default(r12, r7, r5, r1)
            r0.label = r4
            java.lang.Object r11 = r11.update(r12, r0)
            if (r11 != r8) goto L93
            goto La6
        L93:
            org.connectbot.di.CoroutineDispatchers r11 = r10.getDispatchers()
            kotlinx.coroutines.CoroutineDispatcher r11 = r11.io
            org.connectbot.bridge.BridgeActivity$migrateLayout$2 r12 = new org.connectbot.bridge.BridgeActivity$migrateLayout$2
            r12.<init>(r7)
            r0.label = r3
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.withContext(r11, r12, r0)
            if (r10 != r8) goto La7
        La6:
            return r8
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity.migrateLayout(org.connectbot.data.entity.Host, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // org.connectbot.bridge.Hilt_BridgeActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this, null, 3);
        TailscaleStartup.INSTANCE.getClass();
        TailscaleStartup.connectIfNeeded(this);
        String string = getString(R.string.bridge_preparing);
        string.getClass();
        this.message$delegate.setValue(string);
        byte b = 0;
        if (!getPrefs().getBoolean("defaults", false)) {
            BundleKt.getDefaultSharedPreferences(this).edit().putBoolean("alwaysvisible", true).putBoolean("imetogglekey", true).putBoolean("connPersist", true).putBoolean("titlebarhide", false).putString("themeMode", "DARK").putString("rotation", "Automatic").apply();
            getPrefs().edit().putBoolean("defaults", true).apply();
        }
        ComponentActivityKt.setContent$default(this, new ComposableLambdaImpl(-1573968120, true, new BridgeActivity$$ExternalSyntheticLambda2(this, b)));
        DelayKt.launch$default(ViewModelKt.getLifecycleScope(this), null, new C00372(null), 3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        if (!this.ready || getBusy()) {
            return;
        }
        checkProvisioning();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (!this.ready || getBusy()) {
            return;
        }
        checkProvisioning();
    }

    public final void open(Host host) {
        startActivity(new Intent(this, (Class<?>) MainActivity.class).setAction("android.intent.action.VIEW").setData(host.getUri()));
        boolean zRequestPinShortcut = false;
        if (!getPrefs().getBoolean("shortcutRequested", false) && BundleKt.isRequestPinShortcutSupported(this)) {
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            shortcutInfoCompat.mContext = this;
            shortcutInfoCompat.mId = "windows-terminal";
            shortcutInfoCompat.mLabel = "PowerShell";
            shortcutInfoCompat.mLongLabel = "Windows PowerShell";
            int i = R.drawable.bridge_icon_foreground;
            PorterDuff.Mode mode = IconCompat.DEFAULT_TINT_MODE;
            shortcutInfoCompat.mIcon = IconCompat.createWithResource(getResources(), getPackageName(), i);
            shortcutInfoCompat.mIntents = new Intent[]{new Intent(this, (Class<?>) BridgeActivity.class).setAction("android.intent.action.MAIN")};
            if (TextUtils.isEmpty(shortcutInfoCompat.mLabel)) {
                HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Shortcut must have a non-empty label");
                return;
            }
            Intent[] intentArr = shortcutInfoCompat.mIntents;
            if (intentArr == null || intentArr.length == 0) {
                HappyEyeballsConnector$$ExternalSyntheticLambda1.m("Shortcut must have an intent");
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                zRequestPinShortcut = ShortcutInfoCompat$$ExternalSyntheticApiModelOutline1.m(getSystemService(ShortcutInfoCompat$$ExternalSyntheticApiModelOutline1.m())).requestPinShortcut(shortcutInfoCompat.toShortcutInfo(), null);
            } else if (BundleKt.isRequestPinShortcutSupported(this)) {
                Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                shortcutInfoCompat.addToIntent(intent);
                sendBroadcast(intent);
                zRequestPinShortcut = true;
            }
            if (zRequestPinShortcut) {
                getPrefs().edit().putBoolean("shortcutRequested", true).apply();
            }
        }
        finish();
    }

    public final void pair(String str) {
        if (getBusy()) {
            return;
        }
        this.busy$delegate.setValue(Boolean.TRUE);
        String string = getString(R.string.bridge_verifying);
        string.getClass();
        this.message$delegate.setValue(string);
        DelayKt.launch$default(ViewModelKt.getLifecycleScope(this), null, new C00381(str, this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[PHI: r1 r3 r4 r5
  0x004d: PHI (r1v19 int) = (r1v17 int), (r1v23 int) binds: [B:61:0x0223, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r3v29 org.connectbot.data.entity.Host) = (r3v27 org.connectbot.data.entity.Host), (r3v31 org.connectbot.data.entity.Host) binds: [B:61:0x0223, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r4v9 byte[]) = (r4v6 byte[]), (r4v11 byte[]) binds: [B:61:0x0223, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:61:0x0223, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveConnection(org.json.JSONObject r41, org.connectbot.data.entity.Pubkey r42, kotlin.coroutines.jvm.internal.ContinuationImpl r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgeActivity.saveConnection(org.json.JSONObject, org.connectbot.data.entity.Pubkey, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

