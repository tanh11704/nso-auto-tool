package com.nokia.mid.ui;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class SoftNotification {
    public static SoftNotification newInstance(int i) {
        return new SoftNotificationImpl(i);
    }

    public abstract int getId();

    public abstract void post();

    public abstract void remove();

    public abstract void setImage(byte[] bArr);

    public abstract void setListener(SoftNotificationListener softNotificationListener);

    public abstract void setSoftkeyLabels(String str, String str2);

    public abstract void setText(String str, String str2);

    public static SoftNotification newInstance() {
        return new SoftNotificationImpl();
    }
}
