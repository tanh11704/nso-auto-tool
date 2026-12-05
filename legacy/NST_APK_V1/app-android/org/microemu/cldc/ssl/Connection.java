package org.microemu.cldc.ssl;

import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.SecureConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.cldc.socket.SocketConnection;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection extends SocketConnection implements SecureConnection, ConnectionImplementation {
    private SecurityInfo securityInfo = null;

    @Override // javax.microedition.io.SecureConnection
    public SecurityInfo getSecurityInfo() throws IOException {
        if (this.securityInfo == null) {
            SSLSession session = ((SSLSocket) this.socket).getSession();
            Certificate[] peerCertificates = session.getPeerCertificates();
            if (peerCertificates.length == 0) {
                throw new IOException();
            }
            this.securityInfo = new SecurityInfoImpl(session.getCipherSuite(), session.getProtocol(), new CertificateImpl((X509Certificate) peerCertificates[0]));
        }
        return this.securityInfo;
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) throws IOException {
        if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
            throw new IOException("No network");
        }
        int iLastIndexOf = str.lastIndexOf(58);
        int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
        String strSubstring = str.substring(6, iLastIndexOf);
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: org.microemu.cldc.ssl.Connection.1
            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return null;
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str2) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str2) {
            }
        }};
        Socket socketOpenTransportSocket = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            socketOpenTransportSocket = openTransportSocket(strSubstring, i2);
            attachSocket(socketFactory.createSocket(socketOpenTransportSocket, strSubstring, i2, true));
            return this;
        } catch (IOException e) {
            if (socketOpenTransportSocket != null && socketOpenTransportSocket != this.socket) {
                try {
                    socketOpenTransportSocket.close();
                } catch (IOException unused) {
                }
            }
            throw e;
        } catch (KeyManagementException e2) {
            if (socketOpenTransportSocket != null) {
                try {
                    socketOpenTransportSocket.close();
                } catch (IOException unused2) {
                }
            }
            throw new IOException(e2.toString());
        } catch (NoSuchAlgorithmException e3) {
            if (socketOpenTransportSocket != null) {
                try {
                    socketOpenTransportSocket.close();
                } catch (IOException unused3) {
                }
            }
            throw new IOException(e3.toString());
        }
    }
}
