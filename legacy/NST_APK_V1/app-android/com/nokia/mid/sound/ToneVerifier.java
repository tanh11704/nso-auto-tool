package com.nokia.mid.sound;

import android.util.Log;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class ToneVerifier {
    private static final String TAG = "ToneVerifier";
    private final byte[] data;
    private int pos;

    private ToneVerifier(byte[] bArr) {
        this.data = bArr;
    }

    public static void fix(byte[] bArr) {
        try {
            new ToneVerifier(bArr).parseTone();
        } catch (Exception e) {
            Log.e(TAG, "Error parsing tone", e);
        }
    }

    private void parseTone() {
        int i;
        skip(8);
        skip(8);
        if (read(7) == 34) {
            read(1);
            skip(7);
            i = 16;
        } else {
            i = 8;
        }
        int i2 = read(3);
        if (i2 == 1) {
            int i3 = read(4);
            for (int i4 = 0; i4 < i3; i4++) {
                skip(i);
            }
        } else if (i2 != 2) {
            Log.e(TAG, "Unsupported ringtone type");
            return;
        }
        for (int i5 = read(8); i5 > 0; i5--) {
            skip(3);
            skip(2);
            skip(4);
            int i6 = this.pos;
            int i7 = read(8);
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = read(3);
                if (i9 == 1) {
                    skip(4);
                    skip(3);
                    skip(2);
                } else if (i9 == 2) {
                    skip(2);
                } else if (i9 == 3) {
                    skip(2);
                } else if (i9 == 4) {
                    skip(5);
                } else {
                    if (i9 != 5) {
                        Log.e(TAG, "Unexpected instruction: " + i9);
                        replace8(this.data, i6, i8);
                        return;
                    }
                    skip(4);
                }
            }
        }
    }

    private int read(int i) {
        int i2 = this.pos;
        int i3 = i2 / 8;
        int i4 = i2 % 8;
        byte[] bArr = this.data;
        int i5 = (bArr[i3] & 255) << 8;
        if (i4 + i > 8) {
            i5 += bArr[i3 + 1] & 255;
        }
        this.pos = i2 + i;
        return ((1 << i) - 1) & (i5 >> ((16 - i4) - i));
    }

    private void replace8(byte[] bArr, int i, int i2) {
        int i3 = i / 8;
        int i4 = i % 8;
        if (i4 == 0) {
            bArr[i3] = (byte) i2;
            return;
        }
        int i5 = 8 - i4;
        bArr[i3] = (byte) (((bArr[i3] >> i5) << i5) | (i2 >> i4));
        int i6 = i3 + 1;
        int i7 = i4 + 24;
        bArr[i6] = (byte) (((i2 << (32 - i4)) >>> 24) | ((bArr[i6] << i7) >>> i7));
    }

    private void skip(int i) {
        this.pos += i;
    }
}
