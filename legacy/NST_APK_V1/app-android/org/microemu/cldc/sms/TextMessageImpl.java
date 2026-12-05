package org.microemu.cldc.sms;

import javax.wireless.messaging.TextMessage;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TextMessageImpl extends MessageImpl implements TextMessage {
    private String data;

    public TextMessageImpl(String str, long j) {
        super(str, j);
    }

    @Override // javax.wireless.messaging.TextMessage
    public String getPayloadText() {
        return this.data;
    }

    @Override // javax.wireless.messaging.TextMessage
    public void setPayloadText(String str) {
        this.data = str;
    }
}
