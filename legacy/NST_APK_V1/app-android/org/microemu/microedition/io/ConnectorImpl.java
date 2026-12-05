package org.microemu.microedition.io;

import android.util.Log;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ConnectorImpl extends ConnectorAdapter {
    private final String TAG = ConnectorImpl.class.getName();

    private Connection openSecure(String str, int i, boolean z) throws ConnectionNotFoundException {
        String str2 = null;
        try {
            try {
                String strSubstring = str.substring(0, str.indexOf(58));
                try {
                    Object objNewInstance = Class.forName("org.microemu.cldc." + strSubstring + ".Connection").newInstance();
                    if (objNewInstance instanceof ConnectionImplementation) {
                        return ((ConnectionImplementation) objNewInstance).openConnection(str, i, z);
                    }
                    throw new ClassNotFoundException();
                } catch (ClassNotFoundException unused) {
                    str2 = strSubstring;
                    try {
                        throw new ConnectionNotFoundException("connection [" + str2 + "] class not found");
                    } catch (IllegalAccessException e) {
                        str2 = null;
                        e = e;
                        Log.e(this.TAG, "Unable to create" + str2, e);
                        throw new ConnectionNotFoundException();
                    } catch (InstantiationException e2) {
                        str2 = str2;
                        e = e2;
                        Log.e(this.TAG, "Unable to create" + str2, e);
                        throw new ConnectionNotFoundException();
                    }
                }
            } catch (ClassNotFoundException unused2) {
            }
        } catch (IllegalAccessException e3) {
            e = e3;
            Log.e(this.TAG, "Unable to create" + str2, e);
            throw new ConnectionNotFoundException();
        } catch (InstantiationException e4) {
            e = e4;
            Log.e(this.TAG, "Unable to create" + str2, e);
            throw new ConnectionNotFoundException();
        }
    }

    @Override // org.microemu.microedition.io.ConnectorAdapter, org.microemu.microedition.io.ConnectorDelegate
    public Connection open(String str, int i, boolean z) {
        return openSecure(str, i, z);
    }
}
