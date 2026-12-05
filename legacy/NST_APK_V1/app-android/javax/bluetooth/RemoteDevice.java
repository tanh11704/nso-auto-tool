package javax.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import java.io.IOException;
import javax.microedition.io.Connection;
import org.microemu.cldc.btl2cap.L2CAPConnectionImpl;
import org.microemu.cldc.btspp.SPPConnectionImpl;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RemoteDevice {
    BluetoothDevice dev;

    public RemoteDevice(BluetoothDevice bluetoothDevice) {
        this.dev = bluetoothDevice;
    }

    public static RemoteDevice getRemoteDevice(Connection connection) throws IOException {
        if (connection == null) {
            throw new NullPointerException("conn is null");
        }
        boolean z = connection instanceof SPPConnectionImpl;
        if (!z && !(connection instanceof L2CAPConnectionImpl)) {
            throw new IllegalArgumentException("not a RFCOMM connection");
        }
        if (z) {
            BluetoothSocket bluetoothSocket = ((SPPConnectionImpl) connection).socket;
            if (bluetoothSocket != null) {
                return new RemoteDevice(bluetoothSocket.getRemoteDevice());
            }
            throw new IOException("socket is null");
        }
        BluetoothSocket bluetoothSocket2 = ((L2CAPConnectionImpl) connection).socket;
        if (bluetoothSocket2 != null) {
            return new RemoteDevice(bluetoothSocket2.getRemoteDevice());
        }
        throw new IOException("socket is null");
    }

    public static String javaToAndroidAddress(String str) {
        StringBuilder sb = new StringBuilder(str);
        for (int i = 2; i < sb.length(); i += 3) {
            sb.insert(i, ':');
        }
        return sb.toString();
    }

    public boolean authenticate() {
        return false;
    }

    public boolean authorize(Connection connection) {
        return false;
    }

    public boolean encrypt(Connection connection, boolean z) {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RemoteDevice)) {
            return false;
        }
        return this.dev.equals(((RemoteDevice) obj).dev);
    }

    public final String getBluetoothAddress() {
        return this.dev.getAddress().replace(":", "");
    }

    public String getFriendlyName(boolean z) {
        String name = this.dev.getName();
        return name == null ? "" : name;
    }

    public int hashCode() {
        return this.dev.hashCode();
    }

    public boolean isAuthenticated() {
        return false;
    }

    public boolean isAuthorized(Connection connection) {
        return false;
    }

    public boolean isEncrypted() {
        return false;
    }

    public boolean isTrustedDevice() {
        return false;
    }

    public RemoteDevice(String str) {
        if (str != null) {
            this.dev = DiscoveryAgent.adapter.getRemoteDevice(javaToAndroidAddress(str));
            return;
        }
        throw new NullPointerException("address is null");
    }
}
