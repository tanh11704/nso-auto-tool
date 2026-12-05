package org.microemu.cldc.socket;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import javax.microedition.io.StreamConnection;
import javax.microedition.shell.NetworkSession;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ServerSocketConnection implements javax.microedition.io.ServerSocketConnection, NetworkSession.Resource {
    private final NetworkSession networkSession;
    private ServerSocket serverSocket;
    private boolean tracked;

    public ServerSocketConnection() throws IOException {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.networkSession = slotSessionCurrent != null ? slotSessionCurrent.network() : null;
        this.serverSocket = new ServerSocket();
        track();
    }

    private void track() throws IOException {
        NetworkSession networkSession = this.networkSession;
        if (networkSession != null) {
            networkSession.track(this);
            this.tracked = true;
        } else if (SlotRegistry.isMultiSlot()) {
            this.serverSocket.close();
            throw new IOException("Server socket has no owner slot");
        }
    }

    @Override // javax.microedition.io.StreamConnectionNotifier
    public StreamConnection acceptAndOpen() {
        return new SocketConnection(this.serverSocket.accept());
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        NetworkSession networkSession;
        try {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null && !serverSocket.isClosed()) {
                this.serverSocket.close();
            }
        } finally {
            if (this.tracked && (networkSession = this.networkSession) != null) {
                this.tracked = false;
                networkSession.untrack(this);
            }
        }
    }

    @Override // javax.microedition.shell.NetworkSession.Resource
    public void closeFromSession() {
        close();
    }

    @Override // javax.microedition.io.ServerSocketConnection
    public String getLocalAddress() {
        return InetAddress.getLocalHost().getHostAddress();
    }

    @Override // javax.microedition.io.ServerSocketConnection
    public int getLocalPort() {
        return this.serverSocket.getLocalPort();
    }

    public ServerSocketConnection(int i) throws IOException {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.networkSession = slotSessionCurrent != null ? slotSessionCurrent.network() : null;
        this.serverSocket = new ServerSocket(i);
        track();
    }
}
