package org.microemu.cldc.sms;

import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.MessageListener;
import org.microemu.microedition.io.ConnectionImplementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Connection implements MessageConnection, ConnectionImplementation {
    private static final int MAX_PORT = 65535;
    private String address;
    private boolean closed;
    private MessageListener listener;
    private String name;
    private boolean noMessages;

    private void validateHost(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((i != 0 || cCharAt != '+') && !Character.isDigit(cCharAt)) {
                throw new IllegalArgumentException("Invalid SMS number");
            }
        }
    }

    private void validatePort(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                throw new IllegalArgumentException("Invalid SMS port");
            }
        }
        int i2 = Integer.parseInt(str);
        if (i2 > 65535 || i2 < 0) {
            throw new IllegalArgumentException("Invalid SMS port");
        }
    }

    @Override // javax.microedition.io.Connection
    public void close() {
        this.closed = true;
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message newMessage(String str) {
        return newMessage(str, this.address);
    }

    @Override // javax.wireless.messaging.MessageConnection
    public int numberOfSegments(Message message) {
        return 1;
    }

    @Override // org.microemu.microedition.io.ConnectionImplementation
    public javax.microedition.io.Connection openConnection(String str, int i, boolean z) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3 = str.substring(6);
        int iLastIndexOf = strSubstring3.lastIndexOf(58);
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring3.substring(iLastIndexOf + 1);
            strSubstring2 = strSubstring3.substring(0, iLastIndexOf);
        } else {
            strSubstring = "";
            strSubstring2 = strSubstring3;
        }
        if (strSubstring2.length() > 0) {
            validateHost(strSubstring2);
        }
        if (strSubstring.length() > 0) {
            validatePort(strSubstring);
        }
        this.name = str;
        this.address = strSubstring3;
        return this;
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message receive() {
        while (this.noMessages && !this.closed) {
            try {
                Thread.sleep(60000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        TextMessageImpl textMessageImpl = new TextMessageImpl(this.address, System.currentTimeMillis());
        textMessageImpl.setPayloadText("sms");
        this.noMessages = true;
        return textMessageImpl;
    }

    @Override // javax.wireless.messaging.MessageConnection
    public void send(Message message) {
        message.getClass();
        if (this.listener != null) {
            this.listener.notifyIncomingMessage((Connection) openConnection(this.name, 0, false));
        }
    }

    @Override // javax.wireless.messaging.MessageConnection
    public void setMessageListener(MessageListener messageListener) {
        this.listener = messageListener;
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message newMessage(String str, String str2) {
        if (str.equals(MessageConnection.TEXT_MESSAGE)) {
            return new TextMessageImpl(str2, 0L);
        }
        if (str.equals(MessageConnection.BINARY_MESSAGE)) {
            return new BinaryMessageImpl(str2, 0L);
        }
        throw new IllegalArgumentException("Message type is invalid: ".concat(str));
    }
}
