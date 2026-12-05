package org.microemu.microedition.io;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface PushRegistryDelegate {
    String getFilter(String str);

    String getMIDlet(String str);

    String[] listConnections(boolean z);

    long registerAlarm(String str, long j);

    void registerConnection(String str, String str2, String str3);

    boolean unregisterConnection(String str);
}
