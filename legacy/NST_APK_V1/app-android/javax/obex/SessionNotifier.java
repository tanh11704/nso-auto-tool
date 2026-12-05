package javax.obex;

import javax.microedition.io.Connection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface SessionNotifier extends Connection {
    Connection acceptAndOpen(ServerRequestHandler serverRequestHandler);

    Connection acceptAndOpen(ServerRequestHandler serverRequestHandler, Authenticator authenticator);
}
