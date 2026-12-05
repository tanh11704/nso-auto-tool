package org.microemu.cldc.sms;

import java.util.Date;
import javax.wireless.messaging.Message;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MessageImpl implements Message {
    private String address;
    private final long timestamp;

    public MessageImpl(String str, long j) {
        this.address = str;
        this.timestamp = j;
    }

    @Override // javax.wireless.messaging.Message
    public String getAddress() {
        return this.address;
    }

    @Override // javax.wireless.messaging.Message
    public Date getTimestamp() {
        if (this.timestamp == 0) {
            return null;
        }
        return new Date(this.timestamp);
    }

    @Override // javax.wireless.messaging.Message
    public void setAddress(String str) {
        this.address = str;
    }
}
