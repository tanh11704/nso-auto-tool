package org.microemu.cldc.datagram;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import javax.microedition.io.Datagram;
import javax.microedition.io.DatagramConnection;
import javax.microedition.io.UDPDatagramConnection;
import javax.microedition.shell.NetworkSession;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.socket.proxy.ProxyDialer;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements DatagramConnection, UDPDatagramConnection, ConnectionImplementation, NetworkSession.Resource {
    public static final String PROTOCOL = "datagram://";
    private String address;
    private final NetworkSession networkSession;
    private DatagramSocket socket;
    private boolean tracked;

    public Connection() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.networkSession = slotSessionCurrent != null ? slotSessionCurrent.network() : null;
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        NetworkSession networkSession;
        DatagramSocket datagramSocket = this.socket;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        if (!this.tracked || (networkSession = this.networkSession) == null) {
            return;
        }
        this.tracked = false;
        networkSession.untrack(this);
    }

    @Override // javax.microedition.shell.NetworkSession.Resource
    public void closeFromSession() {
        close();
    }

    @Override // javax.microedition.io.UDPDatagramConnection
    public String getLocalAddress() {
        return (this.socket.getInetAddress() == null ? InetAddress.getLocalHost() : this.socket.getLocalAddress()).getHostAddress();
    }

    @Override // javax.microedition.io.UDPDatagramConnection
    public int getLocalPort() {
        return this.socket.getLocalPort();
    }

    @Override // javax.microedition.io.DatagramConnection
    public int getMaximumLength() {
        return Math.min(this.socket.getReceiveBufferSize(), this.socket.getSendBufferSize());
    }

    @Override // javax.microedition.io.DatagramConnection
    public int getNominalLength() {
        return getMaximumLength();
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(int i) {
        return newDatagram(i, this.address);
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) throws IOException {
        if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException("No network");
        }
        if (!str.startsWith(PROTOCOL)) {
            throw new IOException("Invalid Protocol ".concat(str));
        }
        if (this.networkSession == null && SlotRegistry.isMultiSlot()) {
            throw new IOException("Datagram connection has no owner slot");
        }
        NetworkSession networkSession = this.networkSession;
        if (networkSession != null && networkSession.resolveRoute().proxyRequired) {
            throw new IOException("UDP proxy per-slot chưa được hỗ trợ; đã chặn kết nối trực tiếp");
        }
        String strSubstring = str.substring(11);
        this.address = strSubstring;
        int iIndexOf = strSubstring.indexOf(58);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Port missing");
        }
        String strSubstring2 = this.address.substring(iIndexOf + 1);
        int i2 = strSubstring2.length() > 0 ? Integer.parseInt(strSubstring2) : -1;
        if (iIndexOf == 0) {
            if (i2 == -1) {
                this.socket = new DatagramSocket();
            } else {
                this.socket = new DatagramSocket(i2);
            }
        } else {
            if (i2 == -1) {
                throw new IllegalArgumentException("Port missing");
            }
            String strSubstring3 = this.address.substring(0, iIndexOf);
            DatagramSocket datagramSocket = new DatagramSocket();
            this.socket = datagramSocket;
            datagramSocket.connect(ProxyDialer.resolve(strSubstring3, i2));
        }
        NetworkSession networkSession2 = this.networkSession;
        if (networkSession2 != null) {
            networkSession2.track(this);
            this.tracked = true;
        }
        return this;
    }

    @Override // javax.microedition.io.DatagramConnection
    public void receive(Datagram datagram) throws IOException {
        this.socket.receive(((DatagramImpl) datagram).getDatagramPacket());
    }

    @Override // javax.microedition.io.DatagramConnection
    public void send(Datagram datagram) throws IOException {
        this.socket.send(((DatagramImpl) datagram).getDatagramPacket());
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(int i, String str) {
        if (!str.startsWith(PROTOCOL)) {
            throw new IllegalArgumentException("Invalid Protocol ".concat(str));
        }
        DatagramImpl datagramImpl = new DatagramImpl(i);
        datagramImpl.setAddress(str);
        return datagramImpl;
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(byte[] bArr, int i) {
        return newDatagram(bArr, i, this.address);
    }

    @Override // javax.microedition.io.DatagramConnection
    public Datagram newDatagram(byte[] bArr, int i, String str) {
        if (str.startsWith(PROTOCOL)) {
            DatagramImpl datagramImpl = new DatagramImpl(bArr, i);
            datagramImpl.setAddress(str);
            return datagramImpl;
        }
        throw new IllegalArgumentException("Invalid Protocol ".concat(str));
    }
}
