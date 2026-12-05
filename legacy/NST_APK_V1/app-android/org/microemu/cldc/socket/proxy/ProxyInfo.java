package org.microemu.cldc.socket.proxy;

import defpackage.Wn;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ProxyInfo {
    public static final String TYPE_HTTP = "http";
    public static final String TYPE_SOCKS5 = "socks5";
    public String host;
    public int id;
    public String label;
    public String pass;
    public int port;
    public String type;
    public String user;

    public ProxyInfo() {
        this.type = TYPE_SOCKS5;
        this.host = "";
        this.user = "";
        this.pass = "";
        this.label = "";
    }

    public boolean hasAuth() {
        String str = this.user;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public boolean isHttp() {
        return TYPE_HTTP.equals(this.type);
    }

    public String toString() {
        StringBuilder sbI = Wn.i(isHttp() ? "HTTP" : "SOCKS5", " ");
        sbI.append(this.host);
        sbI.append(":");
        sbI.append(this.port);
        return sbI.toString();
    }

    public ProxyInfo(int i, String str, String str2, int i2, String str3, String str4, String str5) {
        this.type = TYPE_SOCKS5;
        this.host = "";
        this.user = "";
        this.pass = "";
        this.label = "";
        this.id = i;
        this.type = str == null ? TYPE_SOCKS5 : str;
        this.host = str2 == null ? "" : str2;
        this.port = i2;
        this.user = str3 == null ? "" : str3;
        this.pass = str4 == null ? "" : str4;
        this.label = str5 == null ? "" : str5;
    }
}
