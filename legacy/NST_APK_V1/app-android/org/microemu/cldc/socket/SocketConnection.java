package org.microemu.cldc.socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import javax.microedition.shell.NetworkSession;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.socket.proxy.ProxyConfig;
import org.microemu.cldc.socket.proxy.ProxyDialer;
import org.microemu.cldc.socket.proxy.ProxyInfo;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SocketConnection implements javax.microedition.io.SocketConnection, NetworkSession.Resource {
    private final NetworkSession networkSession;
    protected Socket socket;
    private boolean tracked;

    public SocketConnection() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.networkSession = slotSessionCurrent != null ? slotSessionCurrent.network() : null;
    }

    private static Socket openDirect(String str, int i) throws IOException {
        Socket socket = new Socket();
        socket.connect(ProxyDialer.resolve(str, i), ProxyDialer.CONNECT_TIMEOUT_MS);
        return socket;
    }

    public final void attachSocket(Socket socket) throws IOException {
        if (socket == null) {
            throw new IOException("Socket is null");
        }
        this.socket = socket;
        NetworkSession networkSession = this.networkSession;
        if (networkSession != null) {
            try {
                networkSession.track(this);
                this.tracked = true;
            } catch (IOException e) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
                throw e;
            }
        }
    }

    @Override // javax.microedition.io.Connection
    public synchronized void close() {
        NetworkSession networkSession;
        NetworkSession networkSession2;
        try {
            Socket socket = this.socket;
            if (socket != null && !socket.isClosed()) {
                this.socket.close();
            }
            if (this.tracked && (networkSession2 = this.networkSession) != null) {
                this.tracked = false;
                networkSession2.untrack(this);
            }
        } catch (Throwable th) {
            if (this.tracked && (networkSession = this.networkSession) != null) {
                this.tracked = false;
                networkSession.untrack(this);
            }
            throw th;
        }
    }

    @Override // javax.microedition.shell.NetworkSession.Resource
    public void closeFromSession() {
        close();
    }

    @Override // javax.microedition.io.SocketConnection
    public String getAddress() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getInetAddress().toString();
    }

    @Override // javax.microedition.io.SocketConnection
    public String getLocalAddress() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalAddress().toString();
    }

    @Override // javax.microedition.io.SocketConnection
    public int getLocalPort() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getLocalPort();
    }

    @Override // javax.microedition.io.SocketConnection
    public int getPort() throws IOException {
        Socket socket = this.socket;
        if (socket == null || socket.isClosed()) {
            throw new IOException();
        }
        return this.socket.getPort();
    }

    @Override // javax.microedition.io.SocketConnection
    public int getSocketOption(byte b) throws IOException {
        Socket socket = this.socket;
        if (socket != null && socket.isClosed()) {
            throw new IOException();
        }
        if (b == 0) {
            return this.socket.getTcpNoDelay() ? 1 : 0;
        }
        if (b == 1) {
            int soLinger = this.socket.getSoLinger();
            if (soLinger == -1) {
                return 0;
            }
            return soLinger;
        }
        if (b == 2) {
            return this.socket.getKeepAlive() ? 1 : 0;
        }
        if (b == 3) {
            return this.socket.getReceiveBufferSize();
        }
        if (b == 4) {
            return this.socket.getSendBufferSize();
        }
        throw new IllegalArgumentException();
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() {
        return new DataInputStream(openInputStream());
    }

    @Override // javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() {
        return new DataOutputStream(openOutputStream());
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() {
        return this.socket.getInputStream();
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() {
        return this.socket.getOutputStream();
    }

    public final Socket openTransportSocket(String str, int i) throws IOException {
        if (str == null || str.isEmpty() || i < 1 || i > 65535) {
            throw new IOException("Invalid socket destination");
        }
        NetworkSession networkSession = this.networkSession;
        if (networkSession == null) {
            if (SlotRegistry.isMultiSlot()) {
                throw new IOException("Socket has no owner slot");
            }
            return openDirect(str, i);
        }
        ProxyConfig.ProxyRoute proxyRouteResolveRoute = networkSession.resolveRoute();
        if (!proxyRouteResolveRoute.proxyRequired) {
            return openDirect(str, i);
        }
        ProxyInfo proxyInfo = proxyRouteResolveRoute.proxy;
        if (proxyInfo != null) {
            return ProxyDialer.connect(proxyInfo, str, i);
        }
        throw new IOException(proxyRouteResolveRoute.error);
    }

    @Override // javax.microedition.io.SocketConnection
    public void setSocketOption(byte b, int i) throws IOException {
        if (this.socket.isClosed()) {
            throw new IOException();
        }
        if (b == 0) {
            this.socket.setTcpNoDelay(i != 0);
            return;
        }
        if (b == 1) {
            if (i < 0) {
                throw new IllegalArgumentException();
            }
            this.socket.setSoLinger(i != 0, i);
        } else {
            if (b == 2) {
                this.socket.setKeepAlive(i != 0);
                return;
            }
            if (b == 3) {
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setReceiveBufferSize(i);
            } else {
                if (b != 4) {
                    throw new IllegalArgumentException();
                }
                if (i <= 0) {
                    throw new IllegalArgumentException();
                }
                this.socket.setSendBufferSize(i);
            }
        }
    }

    public SocketConnection(String str, int i) throws IOException {
        this();
        attachSocket(openTransportSocket(str, i));
    }

    public SocketConnection(Socket socket) throws IOException {
        this();
        attachSocket(socket);
    }
}
