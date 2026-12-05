package com.android.dex;

import com.android.dex.util.ByteArrayByteInput;
import com.android.dex.util.ByteInput;
import defpackage.P5;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class EncodedValue implements Comparable<EncodedValue> {
    private final byte[] data;

    public EncodedValue(byte[] bArr) {
        this.data = bArr;
    }

    public ByteInput asByteInput() {
        return new ByteArrayByteInput(this.data);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(this.data[0] & 255));
        sb.append("...(");
        return P5.m(sb, this.data.length, ")");
    }

    public void writeTo(Dex.Section section) {
        section.write(this.data);
    }

    @Override // java.lang.Comparable
    public int compareTo(EncodedValue encodedValue) {
        int iMin = Math.min(this.data.length, encodedValue.data.length);
        for (int i = 0; i < iMin; i++) {
            byte b = this.data[i];
            byte b2 = encodedValue.data[i];
            if (b != b2) {
                return (b & 255) - (b2 & 255);
            }
        }
        return this.data.length - encodedValue.data.length;
    }
}
