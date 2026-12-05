package javax.wireless.messaging;

import javax.microedition.io.Connection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MessageConnection extends Connection {
    public static final String BINARY_MESSAGE = "binary";
    public static final String MULTIPART_MESSAGE = "multipart";
    public static final String TEXT_MESSAGE = "text";

    Message newMessage(String str);

    Message newMessage(String str, String str2);

    int numberOfSegments(Message message);

    Message receive();

    void send(Message message);

    void setMessageListener(MessageListener messageListener);
}
