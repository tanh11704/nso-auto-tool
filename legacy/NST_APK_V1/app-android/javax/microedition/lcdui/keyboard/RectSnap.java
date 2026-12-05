package javax.microedition.lcdui.keyboard;

import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class RectSnap {
    public static final int ALIGN_BOTTOM = 524288;
    public static final int ALIGN_HCENTER = 4;
    public static final int ALIGN_LEFT = 2;
    public static final int ALIGN_RIGHT = 8;
    public static final int ALIGN_TOP = 131072;
    public static final int ALIGN_VCENTER = 262144;
    public static final int BOTTOM_VCENTER = 16777216;
    public static final int COARSE_HORIZONTAL_MASK = 31;
    public static final int COARSE_MASK = 2031647;
    public static final int COARSE_VERTICAL_MASK = 2031616;
    public static final int EXT_EAST = 262160;
    public static final int EXT_NORTH = 65540;
    public static final int EXT_NORTHEAST = 65552;
    public static final int EXT_NORTHWEST = 65537;
    public static final int EXT_SOUTH = 1048580;
    public static final int EXT_SOUTHEAST = 1048592;
    public static final int EXT_SOUTHWEST = 1048577;
    public static final int EXT_WEST = 262145;
    public static final int FINE_MASK = -1;
    public static final int HORIZONTAL_MASK = 65535;
    public static final int INT_EAST = 262152;
    public static final int INT_NORTH = 131076;
    public static final int INT_NORTHEAST = 131080;
    public static final int INT_NORTHWEST = 131074;
    public static final int INT_SOUTH = 524292;
    public static final int INT_SOUTHEAST = 524296;
    public static final int INT_SOUTHWEST = 524290;
    public static final int INT_WEST = 262146;
    public static final int LEFT_HCENTER = 128;
    public static final int MID_BOTTOM = 4194304;
    public static final int MID_LEFT = 32;
    public static final int MID_RIGHT = 64;
    public static final int MID_TOP = 2097152;
    public static final int NO_SNAP = 0;
    public static final int RIGHT_HCENTER = 256;
    public static final int SNAP_BOTTOM = 1048576;
    public static final int SNAP_LEFT = 1;
    public static final int SNAP_RIGHT = 16;
    public static final int SNAP_TOP = 65536;
    public static final int TOP_VCENTER = 8388608;
    public static final int VERTICAL_MASK = -65536;

    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[PHI: r3
      0x00d7: PHI (r3v17 int) = (r3v16 int), (r3v15 int), (r3v14 int), (r3v13 int), (r3v12 int), (r3v11 int), (r3v10 int), (r3v9 int), (r3v8 int) binds: [B:91:0x0184, B:86:0x016e, B:81:0x0157, B:76:0x0141, B:71:0x012b, B:66:0x0117, B:61:0x0103, B:56:0x00eb, B:51:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    public static int getSnap(RectF rectF, RectF rectF2, float f, int i, boolean z) {
        int i2;
        if ((i & 1) != 0 && Math.abs(rectF2.left - rectF.right) <= f) {
            i2 = 1;
        } else if ((i & 2) != 0 && Math.abs(rectF2.left - rectF.left) <= f) {
            i2 = 2;
        } else if ((i & 4) != 0 && Math.abs(rectF2.centerX() - rectF.centerX()) <= f) {
            i2 = 4;
        } else if ((i & 8) != 0 && Math.abs(rectF2.right - rectF.right) <= f) {
            i2 = 8;
        } else if ((i & 16) != 0 && Math.abs(rectF2.right - rectF.left) <= f) {
            i2 = 16;
        } else if ((i & 32) != 0 && Math.abs(rectF2.left - rectF.centerX()) <= f) {
            i2 = 32;
        } else if ((i & 64) != 0 && Math.abs(rectF2.right - rectF.centerX()) <= f) {
            i2 = 64;
        } else if ((i & 128) == 0 || Math.abs(rectF2.centerX() - rectF.right) > f) {
            i2 = ((i & 256) == 0 || Math.abs(rectF2.centerX() - rectF.left) > f) ? 0 : 256;
        } else {
            i2 = 128;
        }
        int i3 = 65536;
        if ((i & 65536) == 0 || Math.abs(rectF2.top - rectF.bottom) > f) {
            i3 = 131072;
            if ((i & 131072) == 0 || Math.abs(rectF2.top - rectF.top) > f) {
                i3 = 262144;
                if ((i & 262144) == 0 || Math.abs(rectF2.centerY() - rectF.centerY()) > f) {
                    i3 = 524288;
                    if ((i & 524288) == 0 || Math.abs(rectF2.bottom - rectF.bottom) > f) {
                        i3 = 1048576;
                        if ((i & 1048576) == 0 || Math.abs(rectF2.bottom - rectF.top) > f) {
                            i3 = 2097152;
                            if ((i & 2097152) == 0 || Math.abs(rectF2.top - rectF.centerY()) > f) {
                                i3 = 4194304;
                                if ((i & 4194304) == 0 || Math.abs(rectF2.bottom - rectF.centerY()) > f) {
                                    i3 = 8388608;
                                    if ((i & 8388608) == 0 || Math.abs(rectF2.centerY() - rectF.bottom) > f) {
                                        i3 = 16777216;
                                        if ((i & 16777216) != 0 && Math.abs(rectF2.centerY() - rectF.top) <= f) {
                                            i2 |= i3;
                                        }
                                    } else {
                                        i2 |= i3;
                                    }
                                } else {
                                    i2 |= i3;
                                }
                            } else {
                                i2 |= i3;
                            }
                        } else {
                            i2 |= i3;
                        }
                    } else {
                        i2 |= i3;
                    }
                } else {
                    i2 |= i3;
                }
            } else {
                i2 |= i3;
            }
        } else {
            i2 |= i3;
        }
        if (z) {
            if (((65535 & i2) == 0) ^ (((-65536) & i2) == 0)) {
                return 0;
            }
        }
        return i2;
    }

    public static void snap(RectF rectF, RectF rectF2, int i, PointF pointF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        int i2 = 65535 & i;
        if (i2 == 1) {
            float f = rectF2.left;
            rectF.right = f;
            rectF.left = f - fWidth;
        } else if (i2 == 2) {
            float f2 = rectF2.left;
            rectF.left = f2;
            rectF.right = f2 + fWidth;
        } else if (i2 == 4) {
            float fWidth2 = ((rectF2.width() - fWidth) / 2.0f) + rectF2.left;
            rectF.left = fWidth2;
            rectF.right = fWidth2 + fWidth;
        } else if (i2 == 8) {
            float f3 = rectF2.right;
            rectF.right = f3;
            rectF.left = f3 - fWidth;
        } else if (i2 == 16) {
            float f4 = rectF2.right;
            rectF.left = f4;
            rectF.right = f4 + fWidth;
        } else if (i2 == 32) {
            float f5 = rectF2.left - (fWidth / 2.0f);
            rectF.left = f5;
            rectF.right = f5 + fWidth;
        } else if (i2 == 64) {
            float f6 = rectF2.right - (fWidth / 2.0f);
            rectF.left = f6;
            rectF.right = f6 + fWidth;
        } else if (i2 == 128) {
            float fCenterX = rectF2.centerX();
            rectF.right = fCenterX;
            rectF.left = fCenterX - fWidth;
        } else if (i2 == 256) {
            float fCenterX2 = rectF2.centerX();
            rectF.left = fCenterX2;
            rectF.right = fCenterX2 + fWidth;
        }
        int i3 = i & VERTICAL_MASK;
        if (i3 == 65536) {
            float f7 = rectF2.top;
            rectF.bottom = f7;
            rectF.top = f7 - fHeight;
        } else if (i3 == 131072) {
            float f8 = rectF2.top;
            rectF.top = f8;
            rectF.bottom = f8 + fHeight;
        } else if (i3 == 262144) {
            float fHeight2 = ((rectF2.height() - fHeight) / 2.0f) + rectF2.top;
            rectF.top = fHeight2;
            rectF.bottom = fHeight2 + fHeight;
        } else if (i3 == 524288) {
            float f9 = rectF2.bottom;
            rectF.bottom = f9;
            rectF.top = f9 - fHeight;
        } else if (i3 == 1048576) {
            float f10 = rectF2.bottom;
            rectF.top = f10;
            rectF.bottom = f10 + fHeight;
        } else if (i3 == 2097152) {
            float f11 = rectF2.top - (fHeight / 2.0f);
            rectF.top = f11;
            rectF.bottom = f11 + fHeight;
        } else if (i3 == 4194304) {
            float f12 = rectF2.bottom - (fHeight / 2.0f);
            rectF.top = f12;
            rectF.bottom = f12 + fHeight;
        } else if (i3 == 8388608) {
            float fCenterY = rectF2.centerY();
            rectF.bottom = fCenterY;
            rectF.top = fCenterY - fHeight;
        } else if (i3 == 16777216) {
            float fCenterY2 = rectF2.centerY();
            rectF.top = fCenterY2;
            rectF.bottom = fCenterY2 + fHeight;
        }
        if (pointF != null) {
            rectF.offset(pointF.x, pointF.y);
        }
    }

    public static int getSnap(RectF rectF, RectF rectF2, PointF pointF) {
        float f = rectF2.left;
        float f2 = f - rectF.right;
        float f3 = f - rectF.left;
        float fCenterX = rectF2.centerX() - rectF.centerX();
        float f4 = rectF2.right;
        int i = 0;
        float[] fArr = {f2, f3, fCenterX, f4 - rectF.right, f4 - rectF.left, rectF2.left - rectF.centerX(), rectF2.right - rectF.centerX(), rectF2.centerX() - rectF.right, rectF2.centerX() - rectF.left};
        float f5 = rectF2.top;
        float f6 = f5 - rectF.bottom;
        float f7 = f5 - rectF.top;
        float fCenterY = rectF2.centerY() - rectF.centerY();
        float f8 = rectF2.bottom;
        float[] fArr2 = {f6, f7, fCenterY, f8 - rectF.bottom, f8 - rectF.top, rectF2.top - rectF.centerY(), rectF2.bottom - rectF.centerY(), rectF2.centerY() - rectF.bottom, rectF2.centerY() - rectF.top};
        int[] iArr = {1, 2, 4, 8, 16, 32, 64, 128, 256};
        int[] iArr2 = {65536, 131072, 262144, 524288, 1048576, 2097152, 4194304, 8388608, 16777216};
        int i2 = 0;
        for (int i3 = 1; i3 < 9; i3++) {
            if (Math.abs(fArr[i3]) < Math.abs(fArr[i])) {
                i = i3;
            }
            if (Math.abs(fArr2[i3]) < Math.abs(fArr2[i2])) {
                i2 = i3;
            }
        }
        if (pointF != null) {
            pointF.x = -fArr[i];
            pointF.y = -fArr2[i2];
        }
        return iArr[i] | iArr2[i2];
    }
}
