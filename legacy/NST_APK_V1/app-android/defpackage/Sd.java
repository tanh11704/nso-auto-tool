package defpackage;

import com.arthenica.mobileffmpeg.Config;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sd extends FilterOutputStream {
    public static final byte[] h = "Exif\u0000\u0000".getBytes(Od.d);
    public final Pd b;
    public final byte[] c;
    public final ByteBuffer d;
    public int e;
    public int f;
    public int g;

    public Sd(ByteArrayOutputStream byteArrayOutputStream, Pd pd) {
        super(new BufferedOutputStream(byteArrayOutputStream, 65536));
        this.c = new byte[1];
        this.d = ByteBuffer.allocate(4);
        this.e = 0;
        this.b = pd;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        Pd pd;
        int[] iArr;
        int[] iArr2;
        int i3 = 1;
        int i4 = i;
        int i5 = i2;
        while (true) {
            int i6 = this.f;
            if ((i6 <= 0 && this.g <= 0 && this.e == 2) || i5 <= 0) {
                break;
            }
            if (i6 > 0) {
                int iMin = Math.min(i5, i6);
                i5 -= iMin;
                this.f -= iMin;
                i4 += iMin;
            }
            int i7 = this.g;
            if (i7 > 0) {
                int iMin2 = Math.min(i5, i7);
                ((FilterOutputStream) this).out.write(bArr, i4, iMin2);
                i5 -= iMin2;
                this.g -= iMin2;
                i4 += iMin2;
            }
            if (i5 == 0) {
                return;
            }
            int i8 = this.e;
            int i9 = 4;
            ByteBuffer byteBuffer = this.d;
            if (i8 == 0) {
                int iMin3 = Math.min(i5, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i4, iMin3);
                i4 += iMin3;
                i5 -= iMin3;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                this.e = i3;
                byteBuffer.rewind();
                C0285g5 c0285g5 = new C0285g5(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                c0285g5.o((short) -31);
                int[] iArr3 = new int[4];
                int[] iArr4 = new int[4];
                Td[] tdArr = Pd.c;
                int i10 = 0;
                while (true) {
                    pd = this.b;
                    if (i10 >= i9) {
                        break;
                    }
                    Td td = tdArr[i10];
                    int i11 = 0;
                    while (true) {
                        Td[] tdArr2 = Pd.c;
                        if (i11 < i9) {
                            pd.a(i11).remove(td.b);
                            i11 += i3;
                            i9 = 4;
                        }
                    }
                    i10 += i3;
                    i9 = 4;
                }
                boolean zIsEmpty = pd.a(i3).isEmpty();
                ByteOrder byteOrder = pd.b;
                if (!zIsEmpty) {
                    pd.a(0).put(Pd.c[i3].b, Od.a(0L, byteOrder));
                }
                if (!pd.a(2).isEmpty()) {
                    pd.a(0).put(Pd.c[2].b, Od.a(0L, byteOrder));
                }
                if (!pd.a(3).isEmpty()) {
                    pd.a(i3).put(Pd.c[3].b, Od.a(0L, byteOrder));
                }
                int i12 = 0;
                while (true) {
                    Td[] tdArr3 = Pd.c;
                    if (i12 >= 4) {
                        break;
                    }
                    Iterator<Map.Entry<String, Od>> it = pd.a(i12).entrySet().iterator();
                    int i13 = 0;
                    while (it.hasNext()) {
                        Od value = it.next().getValue();
                        int i14 = Od.f[value.a] * value.b;
                        if (i14 > 4) {
                            i13 += i14;
                        }
                    }
                    iArr4[i12] = iArr4[i12] + i13;
                    i12 += i3;
                }
                int i15 = 0;
                int size = 8;
                while (true) {
                    Td[] tdArr4 = Pd.c;
                    if (i15 >= 4) {
                        break;
                    }
                    if (!pd.a(i15).isEmpty()) {
                        iArr3[i15] = size;
                        size += (pd.a(i15).size() * 12) + 6 + iArr4[i15];
                    }
                    i15 += i3;
                }
                int i16 = size + 8;
                if (!pd.a(i3).isEmpty()) {
                    pd.a(0).put(Pd.c[i3].b, Od.a(iArr3[i3], byteOrder));
                }
                if (!pd.a(2).isEmpty()) {
                    pd.a(0).put(Pd.c[2].b, Od.a(iArr3[2], byteOrder));
                }
                if (!pd.a(3).isEmpty()) {
                    pd.a(1).put(Pd.c[3].b, Od.a(iArr3[3], byteOrder));
                }
                c0285g5.o((short) i16);
                c0285g5.write(h);
                c0285g5.o(byteOrder == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                c0285g5.c = byteOrder;
                c0285g5.o((short) 42);
                c0285g5.a((int) 8);
                int i17 = 0;
                while (true) {
                    Td[] tdArr5 = Pd.c;
                    if (i17 >= 4) {
                        break;
                    }
                    if (pd.a(i17).isEmpty()) {
                        iArr = iArr3;
                    } else {
                        c0285g5.o((short) pd.a(i17).size());
                        int size2 = (pd.a(i17).size() * 12) + iArr3[i17] + 2 + 4;
                        for (Map.Entry<String, Od> entry : pd.a(i17).entrySet()) {
                            Td td2 = (Td) ((HashMap) Pd.a.f.get(i17)).get(entry.getKey());
                            C0509mf.g("Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.", td2);
                            Od value2 = entry.getValue();
                            int i18 = Od.f[value2.a];
                            int i19 = value2.b;
                            int i20 = i18 * i19;
                            c0285g5.o((short) td2.a);
                            c0285g5.o((short) value2.a);
                            c0285g5.a(i19);
                            if (i20 > 4) {
                                iArr2 = iArr3;
                                c0285g5.a(size2);
                                size2 += i20;
                            } else {
                                iArr2 = iArr3;
                                c0285g5.write(value2.c);
                                if (i20 < 4) {
                                    for (int i21 = 4; i20 < i21; i21 = 4) {
                                        c0285g5.b.write(0);
                                        i20++;
                                    }
                                }
                            }
                            iArr3 = iArr2;
                        }
                        iArr = iArr3;
                        c0285g5.a((int) 0);
                        Iterator<Map.Entry<String, Od>> it2 = pd.a(i17).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = it2.next().getValue().c;
                            if (bArr2.length > 4) {
                                c0285g5.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                    i17++;
                    iArr3 = iArr;
                }
                i3 = 1;
                c0285g5.c = ByteOrder.BIG_ENDIAN;
            } else if (i8 != i3) {
                continue;
            } else {
                int iMin4 = Math.min(i5, 4 - byteBuffer.position());
                byteBuffer.put(bArr, i4, iMin4);
                i4 += iMin4;
                i5 -= iMin4;
                if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                    byteBuffer.rewind();
                }
                if (byteBuffer.position() < 4) {
                    return;
                }
                byteBuffer.rewind();
                short s = byteBuffer.getShort();
                if (s == -31) {
                    this.f = (byteBuffer.getShort() & 65535) - 2;
                    this.e = 2;
                } else if (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.g = (byteBuffer.getShort() & 65535) - 2;
                } else {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.e = 2;
                }
                byteBuffer.rewind();
            }
        }
        if (i5 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i4, i5);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte b = (byte) (i & Config.RETURN_CODE_CANCEL);
        byte[] bArr = this.c;
        bArr[0] = b;
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
