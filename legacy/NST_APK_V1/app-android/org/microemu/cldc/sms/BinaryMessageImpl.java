package org.microemu.cldc.sms;

import javax.wireless.messaging.BinaryMessage;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BinaryMessageImpl extends MessageImpl implements BinaryMessage {
    private byte[] data;

    public BinaryMessageImpl(String str, long j) {
        super(str, j);
    }

    @Override // javax.wireless.messaging.BinaryMessage
    public byte[] getPayloadData() {
        return this.data;
    }

    @Override // javax.wireless.messaging.BinaryMessage
    public void setPayloadData(byte[] bArr) {
        this.data = bArr;
    }
}
