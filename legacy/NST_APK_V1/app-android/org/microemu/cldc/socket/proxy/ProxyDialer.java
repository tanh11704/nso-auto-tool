package org.microemu.cldc.socket.proxy;

import android.util.Base64;
import defpackage.P5;
import defpackage.V0;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.microemu.cldc.socket.proxy.ProxyDialer;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ProxyDialer {
    public static final int CONNECT_TIMEOUT_MS = 12000;
    private static final ExecutorService DNS_POOL = Executors.newCachedThreadPool(new ThreadFactory() { // from class: Rp
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return ProxyDialer.lambda$static$0(runnable);
        }
    });
    public static final int DNS_RESOLVE_TIMEOUT_MS = 10000;
    private static final int HANDSHAKE_TIMEOUT_MS = 12000;
    private static final int MAX_HTTP_HEADER_BYTES = 8192;
    public static final int READ_TIMEOUT_MS = 30000;

    private ProxyDialer() {
    }

    public static Socket connect(ProxyInfo proxyInfo, String str, int i) throws IOException {
        String str2;
        int i2;
        if (proxyInfo == null || (str2 = proxyInfo.host) == null || str2.trim().isEmpty() || (i2 = proxyInfo.port) < 1 || i2 > 65535) {
            throw new IOException("Proxy rỗng");
        }
        if (str == null || str.isEmpty() || str.indexOf(13) >= 0 || str.indexOf(10) >= 0 || i < 1 || i > 65535) {
            throw new IOException("Đích proxy không hợp lệ");
        }
        return proxyInfo.isHttp() ? connectViaHttp(proxyInfo, str, i) : connectViaSocks5(proxyInfo, str, i);
    }

    private static Socket connectViaHttp(ProxyInfo proxyInfo, String str, int i) throws IOException {
        Socket socket = new Socket();
        socket.connect(resolve(proxyInfo.host, proxyInfo.port), 12000);
        socket.setSoTimeout(12000);
        try {
            StringBuilder sb = new StringBuilder("CONNECT ");
            sb.append(str);
            sb.append(':');
            sb.append(i);
            sb.append(" HTTP/1.1\r\nHost: ");
            sb.append(str);
            sb.append(':');
            sb.append(i);
            sb.append("\r\n");
            if (proxyInfo.hasAuth()) {
                String strEncodeToString = Base64.encodeToString((proxyInfo.user + ":" + proxyInfo.pass).getBytes("UTF-8"), 2);
                sb.append("Proxy-Authorization: Basic ");
                sb.append(strEncodeToString);
                sb.append("\r\n");
            }
            sb.append("Proxy-Connection: keep-alive\r\n\r\n");
            socket.getOutputStream().write(sb.toString().getBytes("UTF-8"));
            socket.getOutputStream().flush();
            String httpResponseHead = readHttpResponseHead(socket);
            if (parseStatusCode(httpResponseHead) == 200) {
                socket.setTcpNoDelay(true);
                socket.setSoTimeout(0);
                return socket;
            }
            StringBuilder sb2 = new StringBuilder("HTTP proxy ");
            sb2.append(proxyInfo.label);
            sb2.append(" CONNECT lỗi: ");
            if (httpResponseHead.isEmpty()) {
                httpResponseHead = "no response";
            }
            sb2.append(httpResponseHead);
            throw new IOException(sb2.toString());
        } catch (IOException e) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
            throw e;
        }
    }

    private static Socket connectViaSocks5(ProxyInfo proxyInfo, String str, int i) throws IOException {
        Socket socket = new Socket();
        socket.connect(resolve(proxyInfo.host, proxyInfo.port), 12000);
        socket.setSoTimeout(12000);
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            boolean zHasAuth = proxyInfo.hasAuth();
            if (zHasAuth) {
                dataOutputStream.write(new byte[]{5, 2, 0, 2});
            } else {
                dataOutputStream.write(new byte[]{5, 1, 0});
            }
            dataOutputStream.flush();
            int unsignedByte = dataInputStream.readUnsignedByte();
            int unsignedByte2 = dataInputStream.readUnsignedByte();
            if (unsignedByte != 5) {
                throw new IOException("SOCKS5: sai version " + unsignedByte + " (proxy " + proxyInfo.label + ")");
            }
            if (unsignedByte2 == 2) {
                if (!zHasAuth) {
                    throw new IOException("SOCKS5: proxy " + proxyInfo.label + " yêu cầu auth nhưng chưa nhập user/pass");
                }
                byte[] bytes = proxyInfo.user.getBytes("UTF-8");
                byte[] bytes2 = proxyInfo.pass.getBytes("UTF-8");
                if (bytes.length == 0 || bytes.length > 255 || bytes2.length > 255) {
                    throw new IOException("SOCKS5: user/pass phải dài 1..255 byte");
                }
                dataOutputStream.write(1);
                dataOutputStream.write(bytes.length);
                dataOutputStream.write(bytes);
                dataOutputStream.write(bytes2.length);
                dataOutputStream.write(bytes2);
                dataOutputStream.flush();
                int unsignedByte3 = dataInputStream.readUnsignedByte();
                int unsignedByte4 = dataInputStream.readUnsignedByte();
                if (unsignedByte3 != 1 || unsignedByte4 != 0) {
                    throw new IOException("SOCKS5: auth thất bại (proxy " + proxyInfo.label + ", status=" + unsignedByte4 + ")");
                }
            } else if (unsignedByte2 != 0) {
                throw new IOException("SOCKS5: proxy chọn method không hỗ trợ " + unsignedByte2);
            }
            byte[] bytes3 = str.getBytes("UTF-8");
            if (bytes3.length == 0 || bytes3.length > 255) {
                throw new IOException("SOCKS5: hostname quá dài");
            }
            dataOutputStream.write(new byte[]{5, 1, 0, 3});
            dataOutputStream.write(bytes3.length);
            dataOutputStream.write(bytes3);
            dataOutputStream.writeShort(i);
            dataOutputStream.flush();
            int unsignedByte5 = dataInputStream.readUnsignedByte();
            int unsignedByte6 = dataInputStream.readUnsignedByte();
            int unsignedByte7 = dataInputStream.readUnsignedByte();
            int unsignedByte8 = dataInputStream.readUnsignedByte();
            if (unsignedByte5 != 5 || unsignedByte7 != 0) {
                throw new IOException("SOCKS5: reply không hợp lệ");
            }
            if (unsignedByte8 == 1) {
                dataInputStream.readFully(new byte[4]);
            } else if (unsignedByte8 == 3) {
                dataInputStream.readFully(new byte[dataInputStream.readUnsignedByte()]);
            } else {
                if (unsignedByte8 != 4) {
                    throw new IOException("SOCKS5: address type không hợp lệ " + unsignedByte8);
                }
                dataInputStream.readFully(new byte[16]);
            }
            dataInputStream.readUnsignedShort();
            if (unsignedByte6 == 0) {
                socket.setTcpNoDelay(true);
                socket.setSoTimeout(0);
                return socket;
            }
            throw new IOException("SOCKS5: CONNECT " + str + ":" + i + " qua " + proxyInfo.label + " lỗi: " + socksReason(unsignedByte6));
        } catch (IOException e) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "NstDnsResolve");
        thread.setDaemon(true);
        return thread;
    }

    private static int parseStatusCode(String str) {
        try {
            return Integer.parseInt(str.split(" ")[1]);
        } catch (Exception unused) {
            return -1;
        }
    }

    private static String readHttpResponseHead(Socket socket) throws IOException {
        InputStream inputStream = socket.getInputStream();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read();
            if (i3 == -1) {
                break;
            }
            sb.append((char) i3);
            if (((i == 0 || i == 2) && i3 == 13) || ((i == 1 || i == 3) && i3 == 10)) {
                i++;
            } else {
                i = i3 == 13 ? 1 : 0;
            }
            if (i == 4) {
                break;
            }
            i2++;
            if (i2 > 8192) {
                throw new IOException("HTTP proxy response header quá lớn");
            }
        }
        if (i != 4) {
            throw new IOException("HTTP proxy đóng trước khi hết header");
        }
        String string = sb.toString();
        int iIndexOf = string.indexOf("\r\n");
        return iIndexOf >= 0 ? string.substring(0, iIndexOf) : string;
    }

    public static InetSocketAddress resolve(final String str, int i) throws IOException {
        Future futureSubmit = DNS_POOL.submit(new Callable() { // from class: Sp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return InetAddress.getByName(str);
            }
        });
        try {
            return new InetSocketAddress((InetAddress) futureSubmit.get(10000L, TimeUnit.MILLISECONDS), i);
        } catch (TimeoutException unused) {
            futureSubmit.cancel(true);
            throw new IOException(P5.l("DNS quá hạn: ", str));
        } catch (Exception e) {
            futureSubmit.cancel(true);
            throw new IOException(P5.l("Không phân giải được: ", str), e);
        }
    }

    private static String socksReason(int i) {
        switch (i) {
            case 1:
                return "general failure";
            case 2:
                return "connection not allowed";
            case 3:
                return "network unreachable";
            case 4:
                return "host unreachable";
            case 5:
                return "connection refused";
            case 6:
                return "TTL expired";
            case 7:
                return "command not supported";
            case 8:
                return "address type not supported";
            default:
                return V0.p("unknown(", i, ")");
        }
    }

    public static String test(ProxyInfo proxyInfo, String str, int i) {
        try {
            Socket socketConnect = connect(proxyInfo, str, i);
            if (socketConnect == null) {
                return null;
            }
            try {
                socketConnect.close();
                return null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Throwable th) {
            return th.getMessage() != null ? th.getMessage() : th.toString();
        }
    }
}
