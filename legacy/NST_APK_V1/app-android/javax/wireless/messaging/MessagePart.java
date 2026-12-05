package javax.wireless.messaging;

import defpackage.C0505mb;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MessagePart {
    private final String contentId;
    private final String contentLocation;
    private final byte[] contents;
    private final String enc;
    private final String mimeType;

    public MessagePart(InputStream inputStream, String str, String str2, String str3, String str4) {
        this.contents = C0505mb.M(inputStream);
        this.mimeType = str;
        this.contentId = str2;
        this.contentLocation = str3;
        this.enc = str4;
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public byte[] getContent() {
        return this.contents;
    }

    public InputStream getContentAsStream() {
        return new ByteArrayInputStream(this.contents);
    }

    public String getContentID() {
        return this.contentId;
    }

    public String getContentLocation() {
        return this.contentLocation;
    }

    public String getEncoding() {
        return this.enc;
    }

    public int getLength() {
        return this.contents.length;
    }

    public String getMIMEType() {
        return this.mimeType;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return super.toString();
    }

    public MessagePart(byte[] bArr, String str, String str2, String str3, String str4) {
        if (str != null && str2 != null) {
            this.contents = (byte[]) bArr.clone();
            this.mimeType = str;
            this.contentId = str2;
            this.contentLocation = str3;
            this.enc = str4;
            return;
        }
        throw new IllegalArgumentException();
    }

    public MessagePart(byte[] bArr, int i, int i2, String str, String str2, String str3, String str4) {
        if (str != null && str2 != null && i2 >= 0 && i >= 0 && i + i2 <= bArr.length) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            this.contents = bArr2;
            this.mimeType = str;
            this.contentId = str2;
            this.contentLocation = str3;
            this.enc = str4;
            return;
        }
        throw new IllegalArgumentException();
    }
}
