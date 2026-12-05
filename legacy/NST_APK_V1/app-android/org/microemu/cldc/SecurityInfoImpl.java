package org.microemu.cldc;

import javax.microedition.io.SecurityInfo;
import javax.microedition.pki.Certificate;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SecurityInfoImpl implements SecurityInfo {
    private Certificate certificate;
    private String cipherSuite;
    private String protocolName;

    public SecurityInfoImpl(String str, String str2, Certificate certificate) {
        this.cipherSuite = str;
        this.protocolName = str2;
        this.certificate = certificate;
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getCipherSuite() {
        return this.cipherSuite;
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getProtocolName() {
        if (this.protocolName.startsWith("TLS")) {
            return "TLS";
        }
        if (this.protocolName.startsWith("SSL")) {
            return "SSL";
        }
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override // javax.microedition.io.SecurityInfo
    public String getProtocolVersion() {
        if (this.protocolName.startsWith("TLS")) {
            return "3.1";
        }
        if (getProtocolName().equals("SSL")) {
            return "3.0";
        }
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override // javax.microedition.io.SecurityInfo
    public Certificate getServerCertificate() {
        return this.certificate;
    }
}
