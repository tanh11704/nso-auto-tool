package defpackage;

import com.arthenica.mobileffmpeg.Config;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteOrderedDataOutputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0285g5 extends FilterOutputStream {
    public final OutputStream b;
    public ByteOrder c;

    public C0285g5(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.b = outputStream;
        this.c = byteOrder;
    }

    public final void a(int i) throws IOException {
        ByteOrder byteOrder = this.c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.b;
        if (byteOrder == byteOrder2) {
            outputStream.write(i & Config.RETURN_CODE_CANCEL);
            outputStream.write((i >>> 8) & Config.RETURN_CODE_CANCEL);
            outputStream.write((i >>> 16) & Config.RETURN_CODE_CANCEL);
            outputStream.write((i >>> 24) & Config.RETURN_CODE_CANCEL);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i >>> 24) & Config.RETURN_CODE_CANCEL);
            outputStream.write((i >>> 16) & Config.RETURN_CODE_CANCEL);
            outputStream.write((i >>> 8) & Config.RETURN_CODE_CANCEL);
            outputStream.write(i & Config.RETURN_CODE_CANCEL);
        }
    }

    public final void o(short s) throws IOException {
        ByteOrder byteOrder = this.c;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.b;
        if (byteOrder == byteOrder2) {
            outputStream.write(s & 255);
            outputStream.write((s >>> 8) & Config.RETURN_CODE_CANCEL);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s >>> 8) & Config.RETURN_CODE_CANCEL);
            outputStream.write(s & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.b.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.b.write(bArr, i, i2);
    }
}
