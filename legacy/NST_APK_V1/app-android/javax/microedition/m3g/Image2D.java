package javax.microedition.m3g;

import com.arthenica.mobileffmpeg.Config;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Image2D extends Object3D {
    public static final int ALPHA = 96;
    public static final int LUMINANCE = 97;
    public static final int LUMINANCE_ALPHA = 98;
    public static final int RGB = 99;
    public static final int RGBA = 100;
    static long tempHandle;

    public Image2D(int i, Object obj) {
        super(checkAndCreate(i, obj));
    }

    private static native long _ctorSize(long j, int i, int i2, int i3);

    private static native long _ctorSizePixels(long j, int i, int i2, int i3, byte[] bArr);

    private static native long _ctorSizePixelsPalette(long j, int i, int i2, int i3, byte[] bArr, byte[] bArr2);

    private static native int _getFormat(long j);

    private static native int _getHeight(long j);

    private static native int _getWidth(long j);

    private static native boolean _isMutable(long j);

    private static native void _set(long j, int i, int i2, int i3, int i4, byte[] bArr);

    private static long checkAndCreate(final int i, Object obj) {
        obj.getClass();
        if (!(obj instanceof Image)) {
            throw new IllegalArgumentException();
        }
        Image image = (Image) obj;
        tempHandle = 0L;
        final int width = image.getWidth();
        final int height = image.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        final byte[] bArr = new byte[getBytesPerPixel(i) * i2];
        image.getRGB(iArr, 0, width, 0, 0, width, height);
        int i3 = 0;
        switch (i) {
            case 96:
                if (!image.isMutable()) {
                    int i4 = 0;
                    while (i3 < i2) {
                        bArr[i4] = (byte) ((iArr[i3] >> 24) & Config.RETURN_CODE_CANCEL);
                        i3++;
                        i4++;
                    }
                } else {
                    int i5 = 0;
                    while (i3 < i2) {
                        int i6 = iArr[i3];
                        int i7 = (i6 >> 16) & Config.RETURN_CODE_CANCEL;
                        int i8 = ((i6 >> 8) & Config.RETURN_CODE_CANCEL) * 38545;
                        bArr[i5] = (byte) ((((i6 & Config.RETURN_CODE_CANCEL) * 7486) + (i8 + (i7 * 19634))) >> 16);
                        i3++;
                        i5++;
                    }
                }
                break;
            case 97:
                int i9 = 0;
                while (i3 < i2) {
                    int i10 = iArr[i3];
                    int i11 = (i10 >> 16) & Config.RETURN_CODE_CANCEL;
                    int i12 = ((i10 >> 8) & Config.RETURN_CODE_CANCEL) * 38545;
                    bArr[i9] = (byte) ((((i10 & Config.RETURN_CODE_CANCEL) * 7486) + (i12 + (i11 * 19634))) >> 16);
                    i3++;
                    i9++;
                }
                break;
            case 98:
                int i13 = 0;
                while (i3 < i2) {
                    int i14 = iArr[i3];
                    int i15 = (i14 >> 16) & Config.RETURN_CODE_CANCEL;
                    int i16 = i13 + 1;
                    int i17 = ((i14 >> 8) & Config.RETURN_CODE_CANCEL) * 38545;
                    bArr[i13] = (byte) ((((i14 & Config.RETURN_CODE_CANCEL) * 7486) + (i17 + (i15 * 19634))) >> 16);
                    i13 += 2;
                    bArr[i16] = (byte) ((i14 >> 24) & Config.RETURN_CODE_CANCEL);
                    i3++;
                }
                break;
            case 99:
                int i18 = 0;
                while (i3 < i2) {
                    int i19 = iArr[i3];
                    bArr[i18] = (byte) ((i19 >> 16) & Config.RETURN_CODE_CANCEL);
                    int i20 = i18 + 2;
                    bArr[i18 + 1] = (byte) ((i19 >> 8) & Config.RETURN_CODE_CANCEL);
                    i18 += 3;
                    bArr[i20] = (byte) (i19 & Config.RETURN_CODE_CANCEL);
                    i3++;
                }
                break;
            case 100:
                int i21 = 0;
                while (i3 < i2) {
                    int i22 = iArr[i3];
                    bArr[i21] = (byte) ((i22 >> 16) & Config.RETURN_CODE_CANCEL);
                    bArr[i21 + 1] = (byte) ((i22 >> 8) & Config.RETURN_CODE_CANCEL);
                    int i23 = i21 + 3;
                    bArr[i21 + 2] = (byte) (i22 & Config.RETURN_CODE_CANCEL);
                    i21 += 4;
                    bArr[i23] = (byte) ((i22 >> 24) & Config.RETURN_CODE_CANCEL);
                    i3++;
                }
                break;
        }
        Platform.executeInUIThread(new M3gRunnable() { // from class: javax.microedition.m3g.Image2D.1
            @Override // javax.microedition.m3g.M3gRunnable
            public void doRun() {
                Image2D.tempHandle = Image2D.createHandle(i, width, height, bArr);
            }
        });
        return tempHandle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long createHandle(int i, int i2, int i3, byte[] bArr) {
        Platform.heuristicGC();
        return _ctorSizePixels(Interface.getHandle(), i, i2, i3, bArr);
    }

    private static int getBytesPerPixel(int i) {
        switch (i) {
            case 96:
            case 97:
                return 1;
            case 98:
                return 2;
            case 99:
                return 3;
            case 100:
                return 4;
            default:
                throw new RuntimeException("Invalid format on image");
        }
    }

    public int getFormat() {
        return _getFormat(this.handle);
    }

    public int getHeight() {
        return _getHeight(this.handle);
    }

    public int getWidth() {
        return _getWidth(this.handle);
    }

    public boolean isMutable() {
        return _isMutable(this.handle);
    }

    public void set(int i, int i2, int i3, int i4, byte[] bArr) {
        bArr.getClass();
        _set(this.handle, i, i2, i3, i4, bArr);
    }

    public Image2D(int i, int i2, int i3, byte[] bArr) {
        super(createHandle(i, i2, i3, bArr));
    }

    public Image2D(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        super(createHandle(i, i2, i3, bArr, bArr2));
    }

    private static long createHandle(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        Platform.heuristicGC();
        return _ctorSizePixelsPalette(Interface.getHandle(), i, i2, i3, bArr, bArr2);
    }

    public Image2D(int i, int i2, int i3) {
        super(createHandle(i, i2, i3));
    }

    public Image2D(long j) {
        super(j);
    }

    private static long createHandle(int i, int i2, int i3) {
        Platform.heuristicGC();
        return _ctorSize(Interface.getHandle(), i, i2, i3);
    }
}
