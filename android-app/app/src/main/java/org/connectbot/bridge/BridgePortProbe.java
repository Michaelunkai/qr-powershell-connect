/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import _COROUTINE.ArtificialStackFramesUnsafe;
import com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.AwaitAll;
import kotlinx.coroutines.AwaitAll.AwaitAllNode;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.NotCompleted;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class BridgePortProbe {
    public static final BridgePortProbe INSTANCE = new BridgePortProbe();
    public static final IntRange RANGE = new IntRange(2222, 2241, 1);

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgePortProbe", f = "BridgePortProbe.kt", l = {27, 28}, m = "resolve", v = 2)
    /* renamed from: org.connectbot.bridge.BridgePortProbe$resolve$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public String L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BridgePortProbe.this.resolve(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgePortProbe$resolve$2", f = "BridgePortProbe.kt", l = {}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgePortProbe$resolve$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $hostname;
        public final /* synthetic */ int $preferred;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, String str, Continuation continuation) {
            super(2, continuation);
            this.$hostname = str;
            this.$preferred = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$preferred, this.$hostname, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            BridgePortProbe.INSTANCE.getClass();
            return Boolean.valueOf(BridgePortProbe.isSsh(this.$hostname, this.$preferred));
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    @DebugMetadata(c = "org.connectbot.bridge.BridgePortProbe$resolve$3", f = "BridgePortProbe.kt", l = {31}, m = "invokeSuspend", v = 2)
    /* renamed from: org.connectbot.bridge.BridgePortProbe$resolve$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $hostname;
        public final /* synthetic */ int $preferred;
        public /* synthetic */ Object L$0;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, String str, Continuation continuation) {
            super(2, continuation);
            this.$preferred = i;
            this.$hostname = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$preferred, this.$hostname, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object result;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            boolean z = this.label;
            int i = this.$preferred;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                BridgePortProbe.INSTANCE.getClass();
                IntRange intRange = BridgePortProbe.RANGE;
                ArrayList arrayList = new ArrayList();
                Iterator it = intRange.iterator();
                while (((IntProgressionIterator) it).hasNext) {
                    Object next = ((IntIterator) it).next();
                    if (((Number) next).intValue() != i) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    int iIntValue = ((Number) obj2).intValue();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    BridgePortProbe$resolve$3$open$2$1 bridgePortProbe$resolve$3$open$2$1 = new BridgePortProbe$resolve$3$open$2$1(iIntValue, this.$hostname, null);
                    AbstractCoroutine deferredCoroutine = new DeferredCoroutine(DelayKt.newCoroutineContext(coroutineScope, defaultIoScheduler), true);
                    deferredCoroutine.start(CoroutineStart.DEFAULT, deferredCoroutine, bridgePortProbe$resolve$3$open$2$1);
                    arrayList2.add(deferredCoroutine);
                }
                this.L$0 = null;
                this.label = true;
                if (arrayList2.isEmpty()) {
                    result = EmptyList.INSTANCE;
                } else {
                    Deferred[] deferredArr = (Deferred[]) arrayList2.toArray(new Deferred[0]);
                    AwaitAll awaitAll = new AwaitAll(deferredArr);
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ResultKt.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    int length = deferredArr.length;
                    AwaitAll.AwaitAllNode[] awaitAllNodeArr = new AwaitAll.AwaitAllNode[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        NonCancellable nonCancellable = deferredArr[i3];
                        ((JobSupport) nonCancellable).start();
                        AwaitAll.AwaitAllNode awaitAllNode = awaitAll.new AwaitAllNode(cancellableContinuationImpl);
                        awaitAllNode.handle = DelayKt.invokeOnCompletion(nonCancellable, true, awaitAllNode);
                        awaitAllNodeArr[i3] = awaitAllNode;
                    }
                    AwaitAll.DisposeHandlersOnCancel disposeHandlersOnCancel = new AwaitAll.DisposeHandlersOnCancel(awaitAllNodeArr);
                    for (int i4 = 0; i4 < length; i4++) {
                        AwaitAll.AwaitAllNode awaitAllNode2 = awaitAllNodeArr[i4];
                        awaitAllNode2.getClass();
                        ArtificialStackFramesUnsafe.unsafe.putObjectVolatile(awaitAllNode2, AwaitAll.AwaitAllNode._disposer$volatile$FU$offset, disposeHandlersOnCancel);
                    }
                    if (cancellableContinuationImpl.getState$kotlinx_coroutines_core() instanceof NotCompleted) {
                        cancellableContinuationImpl.invokeOnCancellationImpl(disposeHandlersOnCancel);
                    } else {
                        disposeHandlersOnCancel.disposeAll();
                    }
                    result = cancellableContinuationImpl.getResult();
                }
                obj = result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (!z) {
                    HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Iterable iterable = (Iterable) obj;
            iterable.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : iterable) {
                if (obj3 != null) {
                    arrayList3.add(obj3);
                }
            }
            BridgePortProbe.INSTANCE.getClass();
            return arrayList3.contains(Integer.valueOf(i)) ? Integer.valueOf(i) : (Integer) CollectionsKt.minOrNull(arrayList3);
        }
    }

    private BridgePortProbe() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSsh(java.lang.String r5, int r6) throws java.io.IOException {
        /*
            r0 = 0
            java.net.Socket r1 = new java.net.Socket     // Catch: java.lang.Exception -> L47
            r1.<init>()     // Catch: java.lang.Exception -> L47
            java.net.InetSocketAddress r2 = new java.net.InetSocketAddress     // Catch: java.lang.Throwable -> L27
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L27
            r5 = 3000(0xbb8, float:4.204E-42)
            r1.connect(r2, r5)     // Catch: java.lang.Throwable -> L27
            r1.setSoTimeout(r5)     // Catch: java.lang.Throwable -> L27
            r5 = 4
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> L27
            java.io.InputStream r2 = r1.getInputStream()     // Catch: java.lang.Throwable -> L27
            r3 = r0
        L1b:
            if (r3 >= r5) goto L29
            int r4 = 4 - r3
            int r4 = r2.read(r6, r3, r4)     // Catch: java.lang.Throwable -> L27
            if (r4 < 0) goto L29
            int r3 = r3 + r4
            goto L1b
        L27:
            r5 = move-exception
            goto L41
        L29:
            if (r3 != r5) goto L3c
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L27
            java.nio.charset.Charset r2 = kotlin.text.Charsets.US_ASCII     // Catch: java.lang.Throwable -> L27
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> L27
            java.lang.String r6 = "SSH-"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L27
            if (r5 == 0) goto L3c
            r5 = 1
            goto L3d
        L3c:
            r5 = r0
        L3d:
            r1.close()     // Catch: java.lang.Exception -> L47
            return r5
        L41:
            throw r5     // Catch: java.lang.Throwable -> L42
        L42:
            r6 = move-exception
            kotlin.ResultKt.closeFinally(r1, r5)     // Catch: java.lang.Exception -> L47
            throw r6     // Catch: java.lang.Exception -> L47
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgePortProbe.isSsh(java.lang.String, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolve(java.lang.String r6, int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof org.connectbot.bridge.BridgePortProbe.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            org.connectbot.bridge.BridgePortProbe$resolve$1 r0 = (org.connectbot.bridge.BridgePortProbe.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            org.connectbot.bridge.BridgePortProbe$resolve$1 r0 = new org.connectbot.bridge.BridgePortProbe$resolve$1
            r0.<init>(r8)
        L18:
            java.lang.Object r5 = r0.result
            int r8 = r0.label
            r1 = 2
            r2 = 1
            r3 = 0
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 == 0) goto L39
            if (r8 == r2) goto L31
            if (r8 != r1) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)
            return r5
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1.m$6(r5)
            return r3
        L31:
            int r7 = r0.I$0
            java.lang.String r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L52
        L39:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.scheduling.DefaultScheduler r5 = kotlinx.coroutines.Dispatchers.Default
            kotlinx.coroutines.scheduling.DefaultIoScheduler r5 = kotlinx.coroutines.scheduling.DefaultIoScheduler.INSTANCE
            org.connectbot.bridge.BridgePortProbe$resolve$2 r8 = new org.connectbot.bridge.BridgePortProbe$resolve$2
            r8.<init>(r7, r6, r3)
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r2
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.withContext(r5, r8, r0)
            if (r5 != r4) goto L52
            goto L71
        L52:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L60
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r7)
            return r5
        L60:
            org.connectbot.bridge.BridgePortProbe$resolve$3 r5 = new org.connectbot.bridge.BridgePortProbe$resolve$3
            r5.<init>(r7, r6, r3)
            r0.L$0 = r3
            r0.I$0 = r7
            r0.label = r1
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.coroutineScope(r5, r0)
            if (r5 != r4) goto L72
        L71:
            return r4
        L72:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.connectbot.bridge.BridgePortProbe.resolve(java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

