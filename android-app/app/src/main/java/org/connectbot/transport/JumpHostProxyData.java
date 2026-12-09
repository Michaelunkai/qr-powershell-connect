/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.transport;

import androidx.room.concurrent.FileLock;
import com.trilead.ssh2.Connection;
import com.trilead.ssh2.ProxyData;
import com.trilead.ssh2.channel.ChannelManager;
import java.net.Socket;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class JumpHostProxyData implements ProxyData {
    public final Connection jumpConnection;

    public JumpHostProxyData(Connection connection) {
        this.jumpConnection = connection;
    }

    @Override // com.trilead.ssh2.ProxyData
    public final Socket openConnection(int i, int i2, String str) {
        FileLock fileLock;
        str.getClass();
        Connection connection = this.jumpConnection;
        synchronized (connection) {
            if (connection.tm == null) {
                throw new IllegalStateException("Cannot forward, you need to establish a connection first.");
            }
            if (!connection.authenticated) {
                throw new IllegalStateException("Cannot forward, connection is not authenticated.");
            }
            ChannelManager channelManager = connection.cm;
            fileLock = new FileLock((byte) 18);
            fileLock.lockFilename = channelManager;
            fileLock.lockChannel = channelManager.openDirectTCPIPChannel(str, i, "127.0.0.1", 0);
        }
        return new StreamSocket(fileLock, str, i);
    }
}

