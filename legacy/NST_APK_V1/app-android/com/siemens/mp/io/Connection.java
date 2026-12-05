package com.siemens.mp.io;

import com.siemens.mp.misc.NativeMem;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection extends NativeMem {
    private static ConnectionListener sListener;
    private final String connectTo;
    private ConnectionListener mListener;

    public Connection(String str) {
        this.connectTo = str;
    }

    public static void setListenerCompat(ConnectionListener connectionListener) {
        sListener = connectionListener;
    }

    public ConnectionListener getListener() {
        return this.mListener;
    }

    public void send(byte[] bArr) {
        ConnectionListener connectionListener = sListener;
        if (connectionListener != null) {
            connectionListener.receiveData(bArr);
        }
        ConnectionListener connectionListener2 = this.mListener;
        if (connectionListener2 != null) {
            connectionListener2.receiveData(bArr);
        }
    }

    public void setListener(ConnectionListener connectionListener) {
        this.mListener = connectionListener;
    }
}
