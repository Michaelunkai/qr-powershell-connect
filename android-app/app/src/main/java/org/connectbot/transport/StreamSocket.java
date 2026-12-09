/* ==========================================================================
 * RECONSTRUCTED FROM PowerShell-Connect-2.0.11.apk VIA jadx 1.5.3 DECOMPILATION
 * ON 2026-12-09. The original Kotlin source was lost with the E: source clone.
 * This file is decompiled Java output, NOT the original source. See RECOVERY.md.
 * ========================================================================== */
package org.connectbot.transport;

import androidx.room.concurrent.FileLock;
import com.trilead.ssh2.channel.Channel;
import com.trilead.ssh2.channel.ChannelInputStream;
import com.trilead.ssh2.channel.ChannelManager;
import com.trilead.ssh2.channel.ChannelOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;

/* compiled from: r8-map-id-7ce4dc85420a6fe06b393b5a6fff58f0da6c2b3f0dbaaa9a0abac8b60ad07adb */
/* loaded from: classes.dex */
public final class StreamSocket extends Socket {
    public volatile boolean closed;
    public final FileLock forwarder;
    public final ChannelInputStream inputStreamInternal;
    public final ChannelOutputStream outputStreamInternal;
    public final String remoteHost;
    public final int remotePort;

    public StreamSocket(FileLock fileLock, String str, int i) {
        str.getClass();
        this.forwarder = fileLock;
        this.remoteHost = str;
        this.remotePort = i;
        Channel channel = (Channel) fileLock.lockChannel;
        ChannelInputStream channelInputStream = channel.stdoutStream;
        channelInputStream.getClass();
        this.inputStreamInternal = channelInputStream;
        ChannelOutputStream channelOutputStream = channel.stdinStream;
        channelOutputStream.getClass();
        this.outputStreamInternal = channelOutputStream;
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.closed) {
            this.closed = true;
            FileLock fileLock = this.forwarder;
            ((ChannelManager) fileLock.lockFilename).closeChannel((Channel) fileLock.lockChannel, "Closed due to user request.");
        }
    }

    @Override // java.net.Socket
    public final InetAddress getInetAddress() {
        try {
            return InetAddress.getByName(this.remoteHost);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.net.Socket
    public final InputStream getInputStream() throws SocketException {
        if (this.closed) {
            throw new SocketException("Socket is closed");
        }
        return this.inputStreamInternal;
    }

    @Override // java.net.Socket
    public final boolean getKeepAlive() {
        return false;
    }

    @Override // java.net.Socket
    public final InetAddress getLocalAddress() {
        return null;
    }

    @Override // java.net.Socket
    public final int getLocalPort() {
        return 0;
    }

    @Override // java.net.Socket
    public final SocketAddress getLocalSocketAddress() {
        return null;
    }

    @Override // java.net.Socket
    public final OutputStream getOutputStream() throws SocketException {
        if (this.closed) {
            throw new SocketException("Socket is closed");
        }
        return this.outputStreamInternal;
    }

    @Override // java.net.Socket
    public final int getPort() {
        return this.remotePort;
    }

    @Override // java.net.Socket
    public final int getReceiveBufferSize() {
        return 0;
    }

    @Override // java.net.Socket
    public final SocketAddress getRemoteSocketAddress() {
        return null;
    }

    @Override // java.net.Socket
    public final int getSendBufferSize() {
        return 0;
    }

    @Override // java.net.Socket
    public final int getSoTimeout() {
        return 0;
    }

    @Override // java.net.Socket
    public final boolean getTcpNoDelay() {
        return false;
    }

    @Override // java.net.Socket
    public final boolean isClosed() {
        return this.closed;
    }

    @Override // java.net.Socket
    public final boolean isConnected() {
        return !this.closed;
    }

    @Override // java.net.Socket
    public final boolean isInputShutdown() {
        return this.closed;
    }

    @Override // java.net.Socket
    public final boolean isOutputShutdown() {
        return this.closed;
    }

    @Override // java.net.Socket
    public final void setKeepAlive(boolean z) {
    }

    @Override // java.net.Socket
    public final void setReceiveBufferSize(int i) {
    }

    @Override // java.net.Socket
    public final void setSendBufferSize(int i) {
    }

    @Override // java.net.Socket
    public final void setSoTimeout(int i) {
    }

    @Override // java.net.Socket
    public final void setTcpNoDelay(boolean z) {
    }
}

