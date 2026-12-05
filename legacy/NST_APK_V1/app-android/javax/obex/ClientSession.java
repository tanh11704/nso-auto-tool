package javax.obex;

import javax.microedition.io.Connection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ClientSession extends Connection {
    HeaderSet connect(HeaderSet headerSet);

    HeaderSet createHeaderSet();

    HeaderSet delete(HeaderSet headerSet);

    HeaderSet disconnect(HeaderSet headerSet);

    Operation get(HeaderSet headerSet);

    long getConnectionID();

    Operation put(HeaderSet headerSet);

    void setAuthenticator(Authenticator authenticator);

    void setConnectionID(long j);

    HeaderSet setPath(HeaderSet headerSet, boolean z, boolean z2);
}
