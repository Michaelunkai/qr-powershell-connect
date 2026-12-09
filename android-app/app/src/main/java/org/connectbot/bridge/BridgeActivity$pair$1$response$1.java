/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.bridge;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import org.connectbot.data.entity.Pubkey;
import org.json.JSONObject;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
@DebugMetadata(c = "org.connectbot.bridge.BridgeActivity$pair$1$response$1", f = "BridgeActivity.kt", l = {}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
final class BridgeActivity$pair$1$response$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Pubkey $key;
    public final /* synthetic */ BridgeTicket $ticket;
    public final /* synthetic */ BridgeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BridgeActivity$pair$1$response$1(BridgeTicket bridgeTicket, BridgeActivity bridgeActivity, Pubkey pubkey, Continuation continuation) {
        super(2, continuation);
        this.$ticket = bridgeTicket;
        this.this$0 = bridgeActivity;
        this.$key = pubkey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BridgeActivity$pair$1$response$1(this.$ticket, this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BridgeActivity$pair$1$response$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        ResultKt.throwOnFailure(obj);
        BridgeEnrollment bridgeEnrollment = BridgeEnrollment.INSTANCE;
        String strPublicText = BridgeActivity.publicText(this.$key);
        bridgeEnrollment.getClass();
        final BridgeTicket bridgeTicket = this.$ticket;
        bridgeTicket.getClass();
        X509TrustManager x509TrustManager = new X509TrustManager() { // from class: org.connectbot.bridge.BridgeEnrollment$enroll$trust$1
            @Override // javax.net.ssl.X509TrustManager
            public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                x509CertificateArr.getClass();
                str.getClass();
                throw new CertificateException("Client certificates unsupported");
            }

            @Override // javax.net.ssl.X509TrustManager
            public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                x509CertificateArr.getClass();
                str.getClass();
                X509Certificate x509Certificate = (X509Certificate) ArraysKt.firstOrNull(x509CertificateArr);
                if (x509Certificate == null) {
                    throw new CertificateException("Missing host certificate");
                }
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(x509Certificate.getEncoded());
                bArrDigest.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                int i = 0;
                for (byte b : bArrDigest) {
                    i++;
                    if (i > 1) {
                        sb.append((CharSequence) "");
                    }
                    sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1)));
                }
                sb.append((CharSequence) "");
                String string = sb.toString();
                Charset charset = Charsets.UTF_8;
                byte[] bytes = string.getBytes(charset);
                bytes.getClass();
                byte[] bytes2 = bridgeTicket.pin.getBytes(charset);
                bytes2.getClass();
                if (!MessageDigest.isEqual(bytes, bytes2)) {
                    throw new CertificateException("Certificate pin mismatch");
                }
            }

            @Override // javax.net.ssl.X509TrustManager
            public final X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{x509TrustManager}, new SecureRandom());
        String str = bridgeTicket.host;
        URLConnection uRLConnectionOpenConnection = new URL("https://" + str + ":" + bridgeTicket.port + "/enroll").openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setInstanceFollowRedirects(false);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
        try {
            String string = new JSONObject().put("token", bridgeTicket.token).put("key", strPublicText).toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            httpsURLConnection.setFixedLengthStreamingMode(bytes.length);
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            try {
                outputStream.write(bytes);
                outputStream.close();
                if (httpsURLConnection.getResponseCode() != 200) {
                    throw new IllegalArgumentException("Pairing rejected. Generate a fresh QR and try again.");
                }
                InputStream inputStream = httpsURLConnection.getInputStream();
                try {
                    inputStream.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                            inputStream.close();
                            JSONObject jSONObject = new JSONObject(new String(byteArray, Charsets.UTF_8));
                            if (Intrinsics.areEqual(jSONObject.getString("host"), str)) {
                                return jSONObject;
                            }
                            throw new IllegalArgumentException("SSH destination changed");
                        }
                        if (byteArrayOutputStream.size() + i > 8192) {
                            throw new IllegalArgumentException("Pairing response too large");
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            httpsURLConnection.disconnect();
        }
    }
}

