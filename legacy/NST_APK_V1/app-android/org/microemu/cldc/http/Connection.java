package org.microemu.cldc.http;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import javax.microedition.io.HttpConnection;
import javax.microedition.shell.NetworkSession;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.socket.proxy.ProxyDialer;
import org.microemu.cldc.socket.proxy.ProxyInfo;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements HttpConnection, ConnectionImplementation, NetworkSession.Resource {
    protected static boolean allowNetworkConnection = true;
    protected URLConnection cn;
    protected URLConnection cnOut;
    protected boolean connected = false;
    private final NetworkSession networkSession;
    private boolean tracked;

    public Connection() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        this.networkSession = slotSessionCurrent != null ? slotSessionCurrent.network() : null;
    }

    private int getImplIndex(int i) {
        return (this.cn.getHeaderFieldKey(0) != null || this.cn.getHeaderField(0) == null) ? i : i + 1;
    }

    public static boolean isAllowNetworkConnection() {
        return allowNetworkConnection;
    }

    public static void setAllowNetworkConnection(boolean z) {
        allowNetworkConnection = z;
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        NetworkSession networkSession;
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null && this.cnOut == null) {
            return;
        }
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
        URLConnection uRLConnection2 = this.cnOut;
        if (uRLConnection2 instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection2).disconnect();
        }
        this.cn = null;
        this.cnOut = null;
        if (!this.tracked || (networkSession = this.networkSession) == null) {
            return;
        }
        this.tracked = false;
        networkSession.untrack(this);
    }

    @Override // javax.microedition.shell.NetworkSession.Resource
    public void closeFromSession() {
        close();
    }

    @Override // javax.microedition.io.HttpConnection
    public long getDate() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getDate();
    }

    @Override // javax.microedition.io.ContentConnection
    public String getEncoding() {
        try {
            return getHeaderField("content-encoding");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public long getExpiration() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getExpiration();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getFile() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return null;
        }
        return uRLConnection.getURL().getFile();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(String str) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getHeaderField(str);
    }

    @Override // javax.microedition.io.HttpConnection
    public long getHeaderFieldDate(String str, long j) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getHeaderFieldDate(str, j);
    }

    @Override // javax.microedition.io.HttpConnection
    public int getHeaderFieldInt(String str, int i) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getHeaderFieldInt(str, i);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderFieldKey(int i) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getHeaderFieldKey(getImplIndex(i));
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHost() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return null;
        }
        return uRLConnection.getURL().getHost();
    }

    @Override // javax.microedition.io.HttpConnection
    public long getLastModified() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        return this.cn.getLastModified();
    }

    @Override // javax.microedition.io.ContentConnection
    public long getLength() {
        try {
            return getHeaderFieldInt("content-length", -1);
        } catch (IOException unused) {
            return -1L;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public int getPort() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return -1;
        }
        int port = uRLConnection.getURL().getPort();
        if (port == -1) {
            return 80;
        }
        return port;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getProtocol() {
        return ProxyInfo.TYPE_HTTP;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getQuery() {
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRef() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return null;
        }
        return uRLConnection.getURL().getRef();
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestMethod() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection != null && (uRLConnection instanceof HttpURLConnection)) {
            return ((HttpURLConnection) uRLConnection).getRequestMethod();
        }
        return null;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getRequestProperty(String str) {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return null;
        }
        return uRLConnection.getRequestProperty(str);
    }

    @Override // javax.microedition.io.HttpConnection
    public int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        URLConnection uRLConnection2 = this.cn;
        if (uRLConnection2 instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection2).getResponseCode();
        }
        return -1;
    }

    @Override // javax.microedition.io.HttpConnection
    public String getResponseMessage() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        if (!this.connected) {
            uRLConnection.connect();
            this.connected = true;
        }
        URLConnection uRLConnection2 = this.cn;
        if (uRLConnection2 instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection2).getResponseMessage();
        }
        return null;
    }

    @Override // javax.microedition.io.ContentConnection
    public String getType() {
        try {
            return getHeaderField("content-type");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public String getURL() {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            return null;
        }
        return uRLConnection.getURL().toString();
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) throws IOException {
        if (!isAllowNetworkConnection()) {
            throw new IOException("No network");
        }
        if (this.networkSession == null && SlotRegistry.isMultiSlot()) {
            throw new IOException("HTTP connection has no owner slot");
        }
        NetworkSession networkSession = this.networkSession;
        if (networkSession != null && networkSession.resolveRoute().proxyRequired) {
            throw new IOException("HTTP/HTTPS proxy per-slot chưa được hỗ trợ; đã chặn kết nối trực tiếp");
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            this.cn = uRLConnectionOpenConnection;
            uRLConnectionOpenConnection.setConnectTimeout(ProxyDialer.CONNECT_TIMEOUT_MS);
            this.cn.setReadTimeout(ProxyDialer.READ_TIMEOUT_MS);
            this.cn.setRequestProperty("Accept-Encoding", "identity");
            URLConnection uRLConnection = this.cn;
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).setInstanceFollowRedirects(false);
            }
            NetworkSession networkSession2 = this.networkSession;
            if (networkSession2 != null) {
                networkSession2.track(this);
                this.tracked = true;
            }
            return this;
        } catch (MalformedURLException e) {
            throw new IOException(e.toString());
        }
    }

    @Override // javax.microedition.io.InputConnection
    public DataInputStream openDataInputStream() {
        return new DataInputStream(openInputStream());
    }

    @Override // javax.microedition.io.OutputConnection
    public DataOutputStream openDataOutputStream() {
        return new DataOutputStream(openOutputStream());
    }

    @Override // javax.microedition.io.InputConnection
    public InputStream openInputStream() throws IOException {
        InputStream errorStream;
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        this.connected = true;
        try {
            return uRLConnection.getInputStream();
        } catch (IOException e) {
            URLConnection uRLConnection2 = this.cn;
            if (!(uRLConnection2 instanceof HttpURLConnection) || (errorStream = ((HttpURLConnection) uRLConnection2).getErrorStream()) == null) {
                throw e;
            }
            return errorStream;
        }
    }

    @Override // javax.microedition.io.OutputConnection
    public OutputStream openOutputStream() throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null) {
            throw new IOException();
        }
        this.connected = true;
        if (!(uRLConnection instanceof HttpURLConnection) || !((HttpURLConnection) uRLConnection).getRequestMethod().equals(HttpConnection.GET)) {
            return this.cn.getOutputStream();
        }
        if (this.cnOut == null) {
            URLConnection uRLConnectionOpenConnection = this.cn.getURL().openConnection();
            this.cnOut = uRLConnectionOpenConnection;
            uRLConnectionOpenConnection.setDoOutput(true);
            ((HttpURLConnection) this.cnOut).setRequestMethod(HttpConnection.POST);
        }
        return this.cnOut.getOutputStream();
    }

    @Override // javax.microedition.io.HttpConnection
    public void setRequestMethod(String str) throws IOException {
        if (this.cn == null) {
            throw new IOException();
        }
        if (str.equals(HttpConnection.POST)) {
            this.cn.setDoOutput(true);
        }
        URLConnection uRLConnection = this.cn;
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        }
    }

    @Override // javax.microedition.io.HttpConnection
    public void setRequestProperty(String str, String str2) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection == null || this.connected) {
            throw new IOException();
        }
        uRLConnection.setRequestProperty(str, str2);
    }

    @Override // javax.microedition.io.HttpConnection
    public String getHeaderField(int i) throws IOException {
        URLConnection uRLConnection = this.cn;
        if (uRLConnection != null) {
            if (!this.connected) {
                uRLConnection.connect();
                this.connected = true;
            }
            return this.cn.getHeaderField(getImplIndex(i));
        }
        throw new IOException();
    }
}
