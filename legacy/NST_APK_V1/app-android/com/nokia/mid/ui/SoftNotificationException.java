package com.nokia.mid.ui;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SoftNotificationException extends Exception {
    private int errorCode;

    public SoftNotificationException() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (this.errorCode == 0) {
            return super.toString();
        }
        return super.toString() + " Native error: " + this.errorCode;
    }

    public SoftNotificationException(String str) {
        super(str);
    }

    public SoftNotificationException(Throwable th) {
        super(th);
    }

    public SoftNotificationException(String str, int i) {
        super(str);
        this.errorCode = i;
    }
}
