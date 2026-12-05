package com.samsung.util;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SM {
    private String callbackAddress;
    private String data;
    private String destAddress;

    public SM() {
    }

    public String getCallbackAddress() {
        return this.callbackAddress;
    }

    public String getData() {
        return this.data;
    }

    public String getDestAddress() {
        return this.destAddress;
    }

    public void setCallbackAddress(String str) {
        this.callbackAddress = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDestAddress(String str) {
        this.destAddress = str;
    }

    public SM(String str, String str2, String str3) {
        setDestAddress(str);
        setCallbackAddress(str2);
        setData(str3);
    }
}
