/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.simplesocks;

import com.trilead.ssh2.transport.HappyEyeballsConnector$$ExternalSyntheticLambda1;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public class Socks5Server {
    public InetAddress address;
    public Command command;
    public String hostName;
    public final DataInputStream in;
    public final DataOutputStream out;
    public int port = -1;

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    public enum Command {
        CONNECT(1),
        BIND(2);

        Command(int i) {
        }
    }

    /* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
    public enum ResponseCode {
        SUCCESS((byte) 0),
        GENERAL_FAILURE((byte) 1),
        /* JADX INFO: Fake field, exist only in values array */
        RULESET_DENIED((byte) 2),
        /* JADX INFO: Fake field, exist only in values array */
        NETWORK_UNREACHABLE((byte) 3),
        /* JADX INFO: Fake field, exist only in values array */
        HOST_UNREACHABLE((byte) 4),
        /* JADX INFO: Fake field, exist only in values array */
        CONNECTION_REFUSED((byte) 5),
        /* JADX INFO: Fake field, exist only in values array */
        TTL_EXPIRED((byte) 6),
        COMMAND_NOT_SUPPORTED((byte) 7),
        /* JADX INFO: Fake field, exist only in values array */
        ADDRESS_TYPE_NOT_SUPPORTED((byte) 8);

        public final byte code;

        ResponseCode(byte b) {
            this.code = b;
        }
    }

    public Socks5Server(InputStream inputStream, OutputStream outputStream) {
        this.in = new DataInputStream(inputStream);
        this.out = new DataOutputStream(outputStream);
    }

    public final boolean readRequest() throws IOException {
        DataInputStream dataInputStream = this.in;
        boolean z = false;
        if (dataInputStream.read() != 5) {
            HappyEyeballsConnector$$ExternalSyntheticLambda1.m$3("Unsupported protocol");
            return false;
        }
        int i = dataInputStream.read();
        Command command = i == 1 ? Command.CONNECT : i == 2 ? Command.BIND : null;
        this.command = command;
        boolean z2 = command != null;
        if (dataInputStream.read() != 0) {
            z2 = false;
        }
        int i2 = dataInputStream.read();
        if (i2 == 1) {
            byte[] bArr = new byte[4];
            dataInputStream.readFully(bArr);
            this.address = InetAddress.getByAddress(bArr);
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    byte[] bArr2 = new byte[16];
                    dataInputStream.readFully(bArr2);
                    this.address = InetAddress.getByAddress(bArr2);
                }
                this.port = dataInputStream.read() | (dataInputStream.read() << 8);
                return z;
            }
            byte[] bArr3 = new byte[dataInputStream.read()];
            dataInputStream.readFully(bArr3);
            this.hostName = Charset.forName("US-ASCII").newDecoder().decode(ByteBuffer.wrap(bArr3)).toString();
        }
        z = z2;
        this.port = dataInputStream.read() | (dataInputStream.read() << 8);
        return z;
    }

    public final void sendReply(ResponseCode responseCode) throws IOException {
        this.out.write(new byte[]{5, responseCode.code, 0, 1, 0, 0, 0, 0, 0, 0});
    }
}

