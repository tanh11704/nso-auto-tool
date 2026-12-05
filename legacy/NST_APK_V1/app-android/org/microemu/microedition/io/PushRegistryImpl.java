package org.microemu.microedition.io;

import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.microedition.Implementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PushRegistryImpl implements PushRegistryDelegate, Implementation {
    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String getFilter(String str) {
        return null;
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String getMIDlet(String str) {
        return null;
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public String[] listConnections(boolean z) {
        return new String[0];
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public long registerAlarm(String str, long j) throws ConnectionNotFoundException {
        throw new ConnectionNotFoundException();
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public boolean unregisterConnection(String str) {
        return false;
    }

    @Override // org.microemu.microedition.io.PushRegistryDelegate
    public void registerConnection(String str, String str2, String str3) {
    }
}
