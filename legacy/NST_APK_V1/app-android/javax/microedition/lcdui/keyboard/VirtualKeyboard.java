package javax.microedition.lcdui.keyboard;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.View;
import com.arthenica.mobileffmpeg.Config;
import defpackage.Jp;
import defpackage.Lp;
import defpackage.Zl;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.graphics.CanvasWrapper;
import javax.microedition.lcdui.overlay.Overlay;
import javax.microedition.pim.RepeatRule;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.BuildConfig;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class VirtualKeyboard implements Overlay, Runnable {
    private static final String ARROW_DOWN = "↓";
    private static final String ARROW_DOWN_LEFT = "↙";
    private static final String ARROW_DOWN_RIGHT = "↘";
    private static final String ARROW_LEFT = "←";
    private static final String ARROW_RIGHT = "→";
    private static final String ARROW_UP = "↑";
    private static final String ARROW_UP_LEFT = "↖";
    private static final String ARROW_UP_RIGHT = "↗";
    private static final int FEEDBACK_DURATION = 50;
    private static final int KEYBOARD_SIZE = 28;
    private static final int KEY_A = 25;
    private static final int KEY_B = 26;
    private static final int KEY_C = 15;
    private static final int KEY_D = 14;
    private static final int KEY_DOWN = 22;
    private static final int KEY_DOWN_LEFT = 21;
    private static final int KEY_DOWN_RIGHT = 23;
    private static final int KEY_FIRE = 24;
    private static final int KEY_LEFT = 19;
    private static final int KEY_MENU = 27;
    private static final int KEY_NUM0 = 9;
    private static final int KEY_NUM1 = 0;
    private static final int KEY_NUM2 = 1;
    private static final int KEY_NUM3 = 2;
    private static final int KEY_NUM4 = 3;
    private static final int KEY_NUM5 = 4;
    private static final int KEY_NUM6 = 5;
    private static final int KEY_NUM7 = 6;
    private static final int KEY_NUM8 = 7;
    private static final int KEY_NUM9 = 8;
    private static final int KEY_POUND = 11;
    private static final int KEY_RIGHT = 20;
    private static final int KEY_SOFT_LEFT = 12;
    private static final int KEY_SOFT_RIGHT = 13;
    private static final int KEY_STAR = 10;
    private static final int KEY_UP = 17;
    private static final int KEY_UP_LEFT = 16;
    private static final int KEY_UP_RIGHT = 18;
    public static final int LAYOUT_COLORS = 2;
    public static final int LAYOUT_EOF = -1;
    public static final int LAYOUT_KEYS = 0;
    public static final int LAYOUT_SCALES = 1;
    private static final int LAYOUT_SIGNATURE = 1447775232;
    public static final int LAYOUT_TYPE = 3;
    private static final int LAYOUT_VERSION = 3;
    private static final int OVAL_SHAPE = 0;
    private static final float PHONE_KEY_ROWS = 5.0f;
    private static final float PHONE_KEY_SCALE_X = 2.0f;
    private static final float PHONE_KEY_SCALE_Y = 0.75f;
    private static final int RECT_SHAPE = 1;
    private static final long[] REPEAT_INTERVALS = {200, 400, 128, 128, 128, 128, 128};
    public static final int ROUND_RECT_SHAPE = 2;
    private static final float SCALE_SNAP_RADIUS = 0.05f;
    private static final int SCREEN = -1;
    private static final String TAG = "VirtualKeyboard";
    private static final int TYPE_ARROWS = 6;
    private static final int TYPE_ARR_NUM = 4;
    public static final int TYPE_CUSTOM = 0;
    private static final int TYPE_NUMBERS = 5;
    private static final int TYPE_NUM_ARR = 3;
    private static final int TYPE_PHONE = 1;
    private static final int TYPE_PHONE_ARROWS = 2;
    private int editedIndex;
    private final Handler handler;
    private final HandlerThread handlerThread;
    private int layoutVariant;
    private boolean obscuresVirtualScreen;
    private float offsetX;
    private float offsetY;
    private View overlayView;
    private float prevScaleX;
    private float prevScaleY;
    private final File saveFile;
    private RectF screen;
    private final Jp settings;
    private float snapRadius;
    private volatile Canvas target;
    private final float[] keyScales = {1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    private final int[][] keyScaleGroups = {new int[]{16, 17, 18, 19, 20, 21, 22, 23}, new int[]{12, 13}, new int[]{25, 26, 15, 14}, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, new int[]{24}, new int[]{27}};
    private final VirtualKey[] keypad = new VirtualKey[28];
    private final VirtualKey[] associatedKeys = new VirtualKey[10];
    private final int[] snapStack = new int[28];
    private final RectF virtualScreen = new RectF();
    private boolean visible = true;
    private int layoutEditMode = -1;
    private float keySize = Math.min(ContextHolder.getDisplayWidth(), ContextHolder.getDisplayHeight()) / 6.0f;

    public class DualKey extends VirtualKey {
        private final int hashCode;
        final int secondKeyCode;

        public DualKey(int i, int i2, String str) {
            super(i, str);
            if (i2 == 0) {
                throw new IllegalArgumentException();
            }
            this.secondKeyCode = i2;
            this.hashCode = ((this.keyCode + 31) * 31) + i2;
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public int hashCode() {
            return this.hashCode;
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public void onDown() {
            Canvas canvas = VirtualKeyboard.this.target;
            if (canvas == null) {
                return;
            }
            super.onDown();
            canvas.postKeyPressed(this.secondKeyCode);
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public void onRepeat() {
            Canvas canvas = VirtualKeyboard.this.target;
            if (canvas == null || !this.selected) {
                return;
            }
            super.onRepeat();
            canvas.postKeyRepeated(this.secondKeyCode);
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public void onUp() {
            boolean z = this.selected;
            Canvas canvas = VirtualKeyboard.this.target;
            super.onUp();
            if (!z || canvas == null) {
                return;
            }
            canvas.postKeyReleased(this.secondKeyCode);
        }
    }

    public class MenuKey extends VirtualKey {
        public MenuKey() {
            super(0, "M");
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public void onDown() {
            this.selected = true;
            VirtualKeyboard.this.handler.postDelayed(this, 500L);
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey
        public void onUp() {
            if (this.selected) {
                this.selected = false;
                VirtualKeyboard.this.handler.removeCallbacks(this);
                MicroActivity activity = ContextHolder.getActivity();
                if (activity != null) {
                    activity.openOptionsMenu();
                }
            }
        }

        @Override // javax.microedition.lcdui.keyboard.VirtualKeyboard.VirtualKey, java.lang.Runnable
        public void run() {
            this.selected = false;
            MicroActivity activity = ContextHolder.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Zl(activity, 1));
            }
        }
    }

    public class VirtualKey implements Runnable {
        int corners;
        private final int hashCode;
        final int keyCode;
        final String label;
        private int repeatCount;
        boolean selected;
        int snapMode;
        int snapOrigin;
        boolean snapValid;
        final RectF rect = new RectF();
        final PointF snapOffset = new PointF();
        boolean visible = true;
        boolean opaque = true;

        public VirtualKey(int i, String str) {
            this.keyCode = i;
            this.label = str;
            this.hashCode = (i + 31) * 31;
        }

        public boolean contains(float f, float f2) {
            return this.visible && this.rect.contains(f, f2);
        }

        public int hashCode() {
            return this.hashCode;
        }

        public void onDown() {
            Canvas canvas = VirtualKeyboard.this.target;
            if (canvas == null) {
                this.selected = false;
                return;
            }
            this.selected = true;
            canvas.postKeyPressed(this.keyCode);
            VirtualKeyboard.this.handler.postDelayed(this, 400L);
        }

        public void onRepeat() {
            long j;
            Canvas canvas = VirtualKeyboard.this.target;
            if (canvas == null || !this.selected) {
                return;
            }
            Handler handler = VirtualKeyboard.this.handler;
            if (this.repeatCount > 6) {
                j = 80;
            } else {
                long[] jArr = VirtualKeyboard.REPEAT_INTERVALS;
                int i = this.repeatCount;
                this.repeatCount = i + 1;
                j = jArr[i];
            }
            handler.postDelayed(this, j);
            canvas.postKeyRepeated(this.keyCode);
        }

        public void onUp() {
            boolean z = this.selected;
            this.selected = false;
            VirtualKeyboard.this.handler.removeCallbacks(this);
            Canvas canvas = VirtualKeyboard.this.target;
            if (!z || canvas == null) {
                return;
            }
            canvas.postKeyReleased(this.keyCode);
        }

        public void paint(CanvasWrapper canvasWrapper) {
            int i;
            int i2;
            if (this.selected) {
                i = VirtualKeyboard.this.settings.J;
                i2 = VirtualKeyboard.this.settings.L;
            } else {
                i = VirtualKeyboard.this.settings.I;
                i2 = VirtualKeyboard.this.settings.K;
            }
            int i3 = ((this.opaque || VirtualKeyboard.this.layoutEditMode != -1) ? Config.RETURN_CODE_CANCEL : VirtualKeyboard.this.settings.E) << 24;
            canvasWrapper.setFillColor(i | i3);
            canvasWrapper.setTextColor(i3 | i2);
            canvasWrapper.setDrawColor(VirtualKeyboard.this.settings.M | i3);
            int i4 = VirtualKeyboard.this.settings.D;
            if (i4 == 0) {
                canvasWrapper.fillArc(this.rect, 0, BuildConfig.GAME_SCREEN_HEIGHT);
                canvasWrapper.drawArc(this.rect, 0, BuildConfig.GAME_SCREEN_HEIGHT);
            } else if (i4 == 1) {
                canvasWrapper.fillRect(this.rect);
                canvasWrapper.drawRect(this.rect);
            } else if (i4 == 2) {
                RectF rectF = this.rect;
                int i5 = this.corners;
                canvasWrapper.fillRoundRect(rectF, i5, i5);
                RectF rectF2 = this.rect;
                int i6 = this.corners;
                canvasWrapper.drawRoundRect(rectF2, i6, i6);
            }
            canvasWrapper.drawString(this.label, this.rect.centerX(), this.rect.centerY());
        }

        public void resize(float f, float f2) {
            RectF rectF = this.rect;
            rectF.right = rectF.left + f;
            rectF.bottom = rectF.top + f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualKeyboard.this.target == null) {
                this.selected = false;
                this.repeatCount = 0;
            } else if (this.selected) {
                onRepeat();
            } else {
                this.repeatCount = 0;
            }
        }

        public String toString() {
            return "[" + this.label + ": " + this.rect.left + ", " + this.rect.top + ", " + this.rect.right + ", " + this.rect.bottom + "]";
        }
    }

    public VirtualKeyboard(Jp jp) {
        this.settings = jp;
        this.saveFile = new File(jp.b + "/VirtualKeyboardLayout");
        int i = 0;
        while (i < 9) {
            int i2 = i + 1;
            this.keypad[i] = new VirtualKey(i + 49, Integer.toString(i2));
            i = i2;
        }
        this.keypad[9] = new VirtualKey(48, "0");
        this.keypad[10] = new VirtualKey(42, "*");
        this.keypad[11] = new VirtualKey(35, "#");
        this.keypad[12] = new VirtualKey(-6, "L");
        this.keypad[13] = new VirtualKey(-7, "R");
        this.keypad[25] = new VirtualKey(-13, "A");
        this.keypad[26] = new VirtualKey(-14, "B");
        this.keypad[15] = new VirtualKey(-11, "C");
        this.keypad[14] = new VirtualKey(-10, "D");
        this.keypad[16] = new DualKey(-1, -3, ARROW_UP_LEFT);
        this.keypad[17] = new VirtualKey(-1, ARROW_UP);
        this.keypad[18] = new DualKey(-1, -4, ARROW_UP_RIGHT);
        this.keypad[19] = new VirtualKey(-3, ARROW_LEFT);
        this.keypad[20] = new VirtualKey(-4, ARROW_RIGHT);
        this.keypad[21] = new DualKey(-2, -3, ARROW_DOWN_LEFT);
        this.keypad[22] = new VirtualKey(-2, ARROW_DOWN);
        this.keypad[23] = new DualKey(-2, -4, ARROW_DOWN_RIGHT);
        this.keypad[24] = new VirtualKey(-5, "F");
        this.keypad[27] = new MenuKey();
        int layoutType = readLayoutType();
        this.layoutVariant = layoutType;
        if (layoutType == -1) {
            int i3 = jp.C;
            this.layoutVariant = i3;
            if (i3 == 0) {
                this.layoutVariant = 3;
            }
        }
        resetLayout(this.layoutVariant);
        if (this.layoutVariant == 0) {
            try {
                readLayout();
            } catch (IOException e) {
                e.printStackTrace();
                resetLayout(3);
                this.layoutVariant = 3;
                saveLayout();
            }
        }
        HandlerThread handlerThread = new HandlerThread("MidletVirtualKeyboard");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper());
    }

    private boolean findSnap(int i, int i2) {
        VirtualKey[] virtualKeyArr = this.keypad;
        VirtualKey virtualKey = virtualKeyArr[i];
        int snap = RectSnap.getSnap(virtualKey.rect, virtualKeyArr[i2].rect, this.snapRadius, RectSnap.COARSE_MASK, true);
        virtualKey.snapMode = snap;
        if (snap != 0) {
            virtualKey.snapOrigin = i2;
            virtualKey.snapOffset.set(0.0f, 0.0f);
            int i3 = 0;
            while (true) {
                VirtualKey[] virtualKeyArr2 = this.keypad;
                if (i3 >= virtualKeyArr2.length) {
                    break;
                }
                i2 = virtualKeyArr2[i2].snapOrigin;
                if (i2 == -1) {
                    return true;
                }
                i3++;
            }
        }
        return false;
    }

    private int getKeyBit(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
                return 4;
            case 2:
                return 8;
            case 3:
                return 16;
            case 4:
                return 32;
            case 5:
                return 64;
            case 6:
                return 128;
            case 7:
                return 256;
            case 8:
                return 512;
            case 9:
                return 1;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 131072;
            case 13:
                return 262144;
            case 14:
            default:
                return 0;
            case 15:
                return 524288;
            case 16:
                return 2097152;
            case 17:
                return 4096;
            case 18:
                return 1048576;
            case 19:
                return 8192;
            case 20:
                return 16384;
            case 21:
                return 8388608;
            case 22:
                return RepeatRule.MONDAY;
            case 23:
                return 4194304;
            case 24:
                return 65536;
        }
    }

    private float getKeySize(float f, float f2) {
        float f3;
        boolean z = f > f2;
        if (f <= f2) {
            f2 = f;
            f = f2;
        }
        boolean z2 = f / f2 < PHONE_KEY_SCALE_X;
        if (isPhone()) {
            f3 = 6.0f;
        } else {
            if (z2 || z) {
                return f / 12.0f;
            }
            f3 = 6.5f;
        }
        return f2 / f3;
    }

    private void highlightGroup(int i) {
        int i2 = 0;
        for (VirtualKey virtualKey : this.keypad) {
            virtualKey.selected = false;
        }
        if (i < 0) {
            return;
        }
        while (true) {
            int[] iArr = this.keyScaleGroups[i];
            if (i2 >= iArr.length) {
                return;
            }
            this.keypad[iArr[i2]].selected = true;
            i2++;
        }
    }

    private void readLayout() throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(this.saveFile));
        try {
            if (dataInputStream.readInt() != LAYOUT_SIGNATURE) {
                throw new IOException("file signature not found");
            }
            int i = dataInputStream.readInt();
            if (i < 1 || i > 3) {
                throw new IOException("incompatible file version");
            }
            while (true) {
                int i2 = dataInputStream.readInt();
                int i3 = dataInputStream.readInt();
                if (i2 == -1) {
                    dataInputStream.close();
                    return;
                }
                if (i2 == 0) {
                    int i4 = dataInputStream.readInt();
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = dataInputStream.readInt();
                        VirtualKey[] virtualKeyArr = this.keypad;
                        int length = virtualKeyArr.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length) {
                                dataInputStream.skipBytes(i >= 2 ? 17 : 16);
                                break;
                            }
                            VirtualKey virtualKey = virtualKeyArr[i7];
                            if (virtualKey.hashCode() == i6) {
                                if (i >= 2) {
                                    virtualKey.visible = dataInputStream.readBoolean();
                                }
                                virtualKey.snapOrigin = dataInputStream.readInt();
                                virtualKey.snapMode = dataInputStream.readInt();
                                virtualKey.snapOffset.x = dataInputStream.readFloat();
                                virtualKey.snapOffset.y = dataInputStream.readFloat();
                                break;
                            }
                            i7++;
                        }
                    }
                } else if (i2 != 1) {
                    dataInputStream.skipBytes(i3);
                } else {
                    int i8 = dataInputStream.readInt();
                    if (i >= 3) {
                        for (int i9 = 0; i9 < i8; i9++) {
                            this.keyScales[i9] = dataInputStream.readFloat();
                        }
                    } else {
                        int i10 = i8 * 2;
                        if (i10 <= this.keyScales.length) {
                            int i11 = 0;
                            while (i11 < i10) {
                                float f = dataInputStream.readFloat();
                                float[] fArr = this.keyScales;
                                int i12 = i11 + 1;
                                fArr[i11] = f;
                                i11 += 2;
                                fArr[i12] = f;
                            }
                        } else {
                            dataInputStream.skipBytes(i8 * 4);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    private int readLayoutType() {
        int i = 0;
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(this.saveFile));
            try {
                if (dataInputStream.readInt() != LAYOUT_SIGNATURE) {
                    throw new IOException("file signature not found");
                }
                int i2 = dataInputStream.readInt();
                if (i2 < 1 || i2 > 3) {
                    throw new IOException("incompatible file version");
                }
                int i3 = 0;
                while (true) {
                    int i4 = dataInputStream.readInt();
                    int i5 = dataInputStream.readInt();
                    if (i4 == -1) {
                        if (i3 != 3) {
                            i = -1;
                        }
                        dataInputStream.close();
                        return i;
                    }
                    if (i4 == 0) {
                        if (i2 >= 2) {
                            i5 = dataInputStream.readInt() * 21;
                        }
                        if (dataInputStream.skipBytes(i5) != i5) {
                            dataInputStream.close();
                            return -1;
                        }
                        i3 |= 1;
                    } else if (i4 != 1) {
                        if (i4 == 3) {
                            int i6 = dataInputStream.read();
                            dataInputStream.close();
                            return i6;
                        }
                        if (dataInputStream.skipBytes(i5) != i5) {
                            dataInputStream.close();
                            return -1;
                        }
                    } else {
                        if (dataInputStream.skipBytes(i5) != i5) {
                            dataInputStream.close();
                            return -1;
                        }
                        i3 |= 2;
                    }
                }
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            Log.w(TAG, "readLayoutType() threw an FileNotFoundException: " + e.getMessage());
            return -1;
        } catch (IOException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    private void resetLayout(int i) {
        if (i == 1) {
            int length = this.keyScales.length;
            int i2 = 0;
            while (i2 < length) {
                float[] fArr = this.keyScales;
                int i3 = i2 + 1;
                fArr[i2] = 2.0f;
                i2 += 2;
                fArr[i3] = 0.75f;
            }
            setSnap(9, -1, RectSnap.INT_SOUTH, true);
            setSnap(10, 9, RectSnap.EXT_WEST, true);
            setSnap(11, 9, RectSnap.EXT_EAST, true);
            setSnap(6, 10, RectSnap.EXT_NORTH, true);
            setSnap(7, 6, RectSnap.EXT_EAST, true);
            setSnap(8, 7, RectSnap.EXT_EAST, true);
            setSnap(3, 6, RectSnap.EXT_NORTH, true);
            setSnap(4, 3, RectSnap.EXT_EAST, true);
            setSnap(5, 4, RectSnap.EXT_EAST, true);
            setSnap(0, 3, RectSnap.EXT_NORTH, true);
            setSnap(1, 0, RectSnap.EXT_EAST, true);
            setSnap(2, 1, RectSnap.EXT_EAST, true);
            setSnap(12, 0, RectSnap.EXT_NORTH, true);
            setSnap(24, 1, RectSnap.EXT_NORTH, true);
            setSnap(13, 2, RectSnap.EXT_NORTH, true);
            setSnap(25, -1, RectSnap.INT_NORTHWEST, false);
            setSnap(26, -1, RectSnap.INT_NORTHEAST, false);
            setSnap(15, 25, RectSnap.EXT_SOUTH, false);
            setSnap(14, 26, RectSnap.EXT_SOUTH, false);
            setSnap(16, 15, RectSnap.EXT_SOUTH, false);
            setSnap(17, 15, RectSnap.EXT_SOUTHEAST, false);
            setSnap(18, 14, RectSnap.EXT_SOUTH, false);
            setSnap(19, 16, RectSnap.EXT_SOUTH, false);
            setSnap(27, 17, RectSnap.EXT_SOUTH, false);
            setSnap(20, 18, RectSnap.EXT_SOUTH, false);
            setSnap(21, 19, RectSnap.EXT_SOUTH, false);
            setSnap(22, 27, RectSnap.EXT_SOUTH, false);
            setSnap(23, 20, RectSnap.EXT_SOUTH, false);
            return;
        }
        if (i == 2) {
            int length2 = this.keyScales.length;
            int i4 = 0;
            while (i4 < length2) {
                float[] fArr2 = this.keyScales;
                int i5 = i4 + 1;
                fArr2[i4] = 2.0f;
                i4 += 2;
                fArr2[i5] = 0.75f;
            }
            setSnap(9, -1, RectSnap.INT_SOUTH, true);
            setSnap(10, 9, RectSnap.EXT_WEST, true);
            setSnap(11, 9, RectSnap.EXT_EAST, true);
            setSnap(6, 10, RectSnap.EXT_NORTH, true);
            setSnap(22, 6, RectSnap.EXT_EAST, true);
            setSnap(8, 22, RectSnap.EXT_EAST, true);
            setSnap(19, 6, RectSnap.EXT_NORTH, true);
            setSnap(24, 19, RectSnap.EXT_EAST, true);
            setSnap(20, 24, RectSnap.EXT_EAST, true);
            setSnap(0, 19, RectSnap.EXT_NORTH, true);
            setSnap(17, 0, RectSnap.EXT_EAST, true);
            setSnap(2, 17, RectSnap.EXT_EAST, true);
            setSnap(12, 0, RectSnap.EXT_NORTH, true);
            setSnap(27, 17, RectSnap.EXT_NORTH, true);
            setSnap(13, 2, RectSnap.EXT_NORTH, true);
            setSnap(25, -1, RectSnap.INT_NORTHWEST, false);
            setSnap(26, -1, RectSnap.INT_NORTHEAST, false);
            setSnap(15, 25, RectSnap.EXT_SOUTH, false);
            setSnap(14, 26, RectSnap.EXT_SOUTH, false);
            setSnap(16, 15, RectSnap.EXT_SOUTH, false);
            setSnap(1, 15, RectSnap.EXT_SOUTHEAST, false);
            setSnap(18, 14, RectSnap.EXT_SOUTH, false);
            setSnap(3, 16, RectSnap.EXT_SOUTH, false);
            setSnap(4, 1, RectSnap.EXT_SOUTH, false);
            setSnap(5, 18, RectSnap.EXT_SOUTH, false);
            setSnap(21, 3, RectSnap.EXT_SOUTH, false);
            setSnap(23, 5, RectSnap.EXT_SOUTH, false);
            setSnap(7, 4, RectSnap.EXT_SOUTH, false);
            return;
        }
        if (i == 4) {
            Arrays.fill(this.keyScales, 1.0f);
            setSnap(21, -1, RectSnap.INT_SOUTHWEST, true);
            setSnap(22, 21, RectSnap.EXT_EAST, true);
            setSnap(23, 22, RectSnap.EXT_EAST, true);
            setSnap(19, 21, RectSnap.EXT_NORTH, true);
            setSnap(20, 23, RectSnap.EXT_NORTH, true);
            setSnap(18, 20, RectSnap.EXT_NORTH, true);
            setSnap(17, 18, RectSnap.EXT_WEST, true);
            setSnap(16, 17, RectSnap.EXT_WEST, true);
            setSnap(24, 23, RectSnap.EXT_NORTHWEST, true);
            setSnap(12, 16, RectSnap.EXT_NORTH, true);
            setSnap(13, 18, RectSnap.EXT_NORTH, true);
            setSnap(11, -1, RectSnap.INT_SOUTHEAST, true);
            setSnap(9, 11, RectSnap.EXT_WEST, true);
            setSnap(10, 9, RectSnap.EXT_WEST, true);
            setSnap(6, 10, RectSnap.EXT_NORTH, true);
            setSnap(7, 6, RectSnap.EXT_EAST, true);
            setSnap(8, 7, RectSnap.EXT_EAST, true);
            setSnap(3, 6, RectSnap.EXT_NORTH, true);
            setSnap(4, 3, RectSnap.EXT_EAST, true);
            setSnap(5, 4, RectSnap.EXT_EAST, true);
            setSnap(0, 3, RectSnap.EXT_NORTH, true);
            setSnap(1, 0, RectSnap.EXT_EAST, true);
            setSnap(2, 1, RectSnap.EXT_EAST, true);
            setSnap(14, 0, RectSnap.EXT_NORTH, false);
            setSnap(15, 2, RectSnap.EXT_NORTH, false);
            setSnap(25, -1, RectSnap.INT_NORTHWEST, false);
            setSnap(26, -1, RectSnap.INT_NORTHEAST, false);
            setSnap(27, 17, RectSnap.EXT_NORTH, false);
            return;
        }
        if (i == 5) {
            Arrays.fill(this.keyScales, 1.0f);
            setSnap(9, -1, RectSnap.INT_SOUTH, true);
            setSnap(10, 9, RectSnap.EXT_WEST, true);
            setSnap(11, 9, RectSnap.EXT_EAST, true);
            setSnap(6, 10, RectSnap.EXT_NORTH, true);
            setSnap(7, 6, RectSnap.EXT_EAST, true);
            setSnap(8, 7, RectSnap.EXT_EAST, true);
            setSnap(3, 6, RectSnap.EXT_NORTH, true);
            setSnap(4, 3, RectSnap.EXT_EAST, true);
            setSnap(5, 4, RectSnap.EXT_EAST, true);
            setSnap(0, 3, RectSnap.EXT_NORTH, true);
            setSnap(1, 0, RectSnap.EXT_EAST, true);
            setSnap(2, 1, RectSnap.EXT_EAST, true);
            setSnap(12, 0, RectSnap.EXT_WEST, true);
            setSnap(13, 2, RectSnap.EXT_EAST, true);
            setSnap(17, -1, RectSnap.INT_NORTH, false);
            setSnap(16, 17, RectSnap.EXT_WEST, false);
            setSnap(18, 17, RectSnap.EXT_EAST, false);
            setSnap(24, 17, RectSnap.EXT_SOUTH, false);
            setSnap(19, 16, RectSnap.EXT_SOUTH, false);
            setSnap(20, 18, RectSnap.EXT_SOUTH, false);
            setSnap(21, 19, RectSnap.EXT_SOUTH, false);
            setSnap(23, 20, RectSnap.EXT_SOUTH, false);
            setSnap(22, 21, RectSnap.EXT_EAST, false);
            setSnap(25, 3, RectSnap.EXT_WEST, false);
            setSnap(26, 5, RectSnap.EXT_EAST, false);
            setSnap(15, 6, RectSnap.EXT_WEST, false);
            setSnap(14, 8, RectSnap.EXT_EAST, false);
            setSnap(27, -1, RectSnap.INT_NORTHEAST, false);
            return;
        }
        if (i != 6) {
            Arrays.fill(this.keyScales, 1.0f);
            setSnap(23, -1, RectSnap.INT_SOUTHEAST, true);
            setSnap(22, 23, RectSnap.EXT_WEST, true);
            setSnap(21, 22, RectSnap.EXT_WEST, true);
            setSnap(19, 21, RectSnap.EXT_NORTH, true);
            setSnap(20, 23, RectSnap.EXT_NORTH, true);
            setSnap(18, 20, RectSnap.EXT_NORTH, true);
            setSnap(17, 18, RectSnap.EXT_WEST, true);
            setSnap(16, 17, RectSnap.EXT_WEST, true);
            setSnap(24, 23, RectSnap.EXT_NORTHWEST, true);
            setSnap(12, 16, RectSnap.EXT_NORTH, true);
            setSnap(13, 18, RectSnap.EXT_NORTH, true);
            setSnap(10, -1, RectSnap.INT_SOUTHWEST, true);
            setSnap(9, 10, RectSnap.EXT_EAST, true);
            setSnap(11, 9, RectSnap.EXT_EAST, true);
            setSnap(6, 10, RectSnap.EXT_NORTH, true);
            setSnap(7, 6, RectSnap.EXT_EAST, true);
            setSnap(8, 7, RectSnap.EXT_EAST, true);
            setSnap(3, 6, RectSnap.EXT_NORTH, true);
            setSnap(4, 3, RectSnap.EXT_EAST, true);
            setSnap(5, 4, RectSnap.EXT_EAST, true);
            setSnap(0, 3, RectSnap.EXT_NORTH, true);
            setSnap(1, 0, RectSnap.EXT_EAST, true);
            setSnap(2, 1, RectSnap.EXT_EAST, true);
            setSnap(14, 0, RectSnap.EXT_NORTH, false);
            setSnap(15, 2, RectSnap.EXT_NORTH, false);
            setSnap(25, -1, RectSnap.INT_NORTHWEST, false);
            setSnap(26, -1, RectSnap.INT_NORTHEAST, false);
            setSnap(27, 17, RectSnap.EXT_NORTH, false);
            return;
        }
        Arrays.fill(this.keyScales, 1.0f);
        setSnap(22, -1, RectSnap.INT_SOUTH, true);
        setSnap(23, 22, RectSnap.EXT_EAST, true);
        setSnap(21, 22, RectSnap.EXT_WEST, true);
        setSnap(19, 21, RectSnap.EXT_NORTH, true);
        setSnap(20, 23, RectSnap.EXT_NORTH, true);
        setSnap(18, 20, RectSnap.EXT_NORTH, true);
        setSnap(17, 18, RectSnap.EXT_WEST, true);
        setSnap(16, 17, RectSnap.EXT_WEST, true);
        setSnap(24, 23, RectSnap.EXT_NORTHWEST, true);
        setSnap(12, 16, RectSnap.EXT_WEST, true);
        setSnap(13, 18, RectSnap.EXT_EAST, true);
        setSnap(0, 1, RectSnap.EXT_WEST, false);
        setSnap(1, -1, RectSnap.INT_NORTH, false);
        setSnap(2, 1, RectSnap.EXT_EAST, false);
        setSnap(3, 0, RectSnap.EXT_SOUTH, false);
        setSnap(4, 1, RectSnap.EXT_SOUTH, false);
        setSnap(5, 2, RectSnap.EXT_SOUTH, false);
        setSnap(6, 3, RectSnap.EXT_SOUTH, false);
        setSnap(7, 4, RectSnap.EXT_SOUTH, false);
        setSnap(8, 5, RectSnap.EXT_SOUTH, false);
        setSnap(10, 6, RectSnap.EXT_SOUTH, false);
        setSnap(9, 7, RectSnap.EXT_SOUTH, false);
        setSnap(11, 8, RectSnap.EXT_SOUTH, false);
        setSnap(25, 19, RectSnap.EXT_WEST, false);
        setSnap(26, 20, RectSnap.EXT_EAST, false);
        setSnap(15, 21, RectSnap.EXT_WEST, false);
        setSnap(14, 23, RectSnap.EXT_EAST, false);
        setSnap(27, -1, RectSnap.INT_NORTHEAST, false);
    }

    private void resizeKey(int i, float f, float f2) {
        VirtualKey virtualKey = this.keypad[i];
        virtualKey.resize(f, f2);
        virtualKey.snapValid = false;
    }

    private void resizeKeyGroup(int i) {
        float f = this.keySize;
        float[] fArr = this.keyScales;
        int i2 = i * 2;
        float f2 = fArr[i2] * f;
        float f3 = f * fArr[i2 + 1];
        int i3 = 0;
        while (true) {
            int[] iArr = this.keyScaleGroups[i];
            if (i3 >= iArr.length) {
                return;
            }
            resizeKey(iArr[i3], f2, f3);
            i3++;
        }
    }

    private void saveLayout() {
        int i;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.saveFile, "rw");
            try {
                int i2 = this.layoutVariant;
                if (i2 != 0 && randomAccessFile.length() > 16) {
                    try {
                        if (randomAccessFile.readInt() != LAYOUT_SIGNATURE) {
                            throw new IOException("file signature not found");
                        }
                        int i3 = randomAccessFile.readInt();
                        if (i3 < 1 || i3 > 3) {
                            throw new IOException("incompatible file version");
                        }
                        do {
                            int i4 = randomAccessFile.readInt();
                            i = randomAccessFile.readInt();
                            if (i4 == -1) {
                                randomAccessFile.seek(randomAccessFile.getFilePointer() - 8);
                                randomAccessFile.writeInt(3);
                                randomAccessFile.writeInt(1);
                                randomAccessFile.write(i2);
                                randomAccessFile.writeInt(-1);
                                randomAccessFile.writeInt(0);
                                randomAccessFile.close();
                                return;
                            }
                            if (i4 != 0) {
                                if (i4 == 3) {
                                    randomAccessFile.write(i2);
                                    randomAccessFile.close();
                                    return;
                                }
                            } else if (i3 >= 2) {
                                i = randomAccessFile.readInt() * 21;
                            }
                        } while (randomAccessFile.skipBytes(i) == i);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(LAYOUT_SIGNATURE);
                randomAccessFile.writeInt(3);
                randomAccessFile.writeInt(3);
                randomAccessFile.writeInt(1);
                randomAccessFile.write(i2);
                if (i2 != 0) {
                    randomAccessFile.writeInt(-1);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    randomAccessFile.close();
                    return;
                }
                randomAccessFile.writeInt(0);
                randomAccessFile.writeInt((this.keypad.length * 21) + 4);
                randomAccessFile.writeInt(this.keypad.length);
                for (VirtualKey virtualKey : this.keypad) {
                    randomAccessFile.writeInt(virtualKey.hashCode());
                    randomAccessFile.writeBoolean(virtualKey.visible);
                    randomAccessFile.writeInt(virtualKey.snapOrigin);
                    randomAccessFile.writeInt(virtualKey.snapMode);
                    PointF pointF = virtualKey.snapOffset;
                    randomAccessFile.writeFloat(pointF.x);
                    randomAccessFile.writeFloat(pointF.y);
                }
                randomAccessFile.writeInt(1);
                randomAccessFile.writeInt((this.keyScales.length * 4) + 4);
                randomAccessFile.writeInt(this.keyScales.length);
                for (float f : this.keyScales) {
                    randomAccessFile.writeFloat(f);
                }
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(0);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void setSnap(int i, int i2, int i3, boolean z) {
        VirtualKey virtualKey = this.keypad[i];
        virtualKey.snapOrigin = i2;
        virtualKey.snapMode = i3;
        virtualKey.snapOffset.set(0.0f, 0.0f);
        virtualKey.snapValid = false;
        virtualKey.visible = z;
    }

    private void snapKey(int i, int i2) {
        int[] iArr = this.snapStack;
        int i3 = 1;
        if (i2 < iArr.length) {
            iArr[i2] = i;
            VirtualKey[] virtualKeyArr = this.keypad;
            VirtualKey virtualKey = virtualKeyArr[i];
            int i4 = virtualKey.snapOrigin;
            if (i4 == -1) {
                RectSnap.snap(virtualKey.rect, this.screen, virtualKey.snapMode, virtualKey.snapOffset);
            } else {
                if (!virtualKeyArr[i4].snapValid) {
                    snapKey(i4, i2 + 1);
                }
                RectSnap.snap(virtualKey.rect, this.keypad[virtualKey.snapOrigin].rect, virtualKey.snapMode, virtualKey.snapOffset);
            }
            virtualKey.snapValid = true;
            return;
        }
        while (true) {
            int[] iArr2 = this.snapStack;
            if (i3 >= iArr2.length) {
                String.valueOf(i);
                return;
            }
            PrintStream printStream = System.out;
            printStream.print(iArr2[i3]);
            printStream.print(", ");
            i3++;
        }
    }

    private void snapKeys() {
        VirtualKey[] virtualKeyArr;
        boolean z;
        this.obscuresVirtualScreen = false;
        boolean zIsPhone = isPhone();
        int i = 0;
        while (true) {
            virtualKeyArr = this.keypad;
            z = true;
            if (i >= virtualKeyArr.length) {
                break;
            }
            snapKey(i, 0);
            VirtualKey virtualKey = this.keypad[i];
            RectF rectF = virtualKey.rect;
            virtualKey.corners = (int) (Math.min(rectF.width(), rectF.height()) * 0.25f);
            if (zIsPhone || !RectF.intersects(rectF, this.virtualScreen)) {
                virtualKey.opaque = true;
            } else {
                this.obscuresVirtualScreen = true;
                virtualKey.opaque = false;
            }
            i++;
        }
        if (this.obscuresVirtualScreen && !this.settings.F) {
            z = false;
        }
        for (VirtualKey virtualKey2 : virtualKeyArr) {
            virtualKey2.opaque &= z;
        }
    }

    private void vibrate() {
        if (this.settings.G) {
            ContextHolder.vibrateKey(50);
        }
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public void cancel() {
        Canvas canvas = this.target;
        for (VirtualKey virtualKey : this.keypad) {
            boolean z = virtualKey.selected;
            virtualKey.selected = false;
            this.handler.removeCallbacks(virtualKey);
            if (z && canvas != null && !(virtualKey instanceof MenuKey)) {
                canvas.postKeyReleased(virtualKey.keyCode);
                if (virtualKey instanceof DualKey) {
                    canvas.postKeyReleased(((DualKey) virtualKey).secondKeyCode);
                }
            }
        }
        Arrays.fill(this.associatedKeys, (Object) null);
    }

    public void clearTarget(Canvas canvas) {
        if (this.target == canvas) {
            setTarget(null);
        }
    }

    public String[] getKeyNames() {
        String[] strArr = new String[28];
        for (int i = 0; i < 28; i++) {
            strArr[i] = this.keypad[i].label;
        }
        return strArr;
    }

    public int getKeyStatesVodafone() {
        int i = 0;
        int keyBit = 0;
        while (true) {
            VirtualKey[] virtualKeyArr = this.keypad;
            if (i >= virtualKeyArr.length) {
                return keyBit;
            }
            if (virtualKeyArr[i].selected) {
                keyBit |= getKeyBit(i);
            }
            i++;
        }
    }

    public boolean[] getKeysVisibility() {
        boolean[] zArr = new boolean[28];
        for (int i = 0; i < 28; i++) {
            zArr[i] = !this.keypad[i].visible;
        }
        return zArr;
    }

    public int getLayout() {
        return this.layoutVariant;
    }

    public int getLayoutEditMode() {
        return this.layoutEditMode;
    }

    public float getPhoneKeyboardHeight(float f, float f2) {
        return getKeySize(f, f2) * PHONE_KEY_ROWS * PHONE_KEY_SCALE_Y;
    }

    public float getReservedBottomHeight() {
        RectF rectF = this.screen;
        if (rectF == null) {
            return 0.0f;
        }
        float fMin = rectF.bottom;
        boolean z = false;
        for (VirtualKey virtualKey : this.keypad) {
            if (virtualKey.visible) {
                fMin = Math.min(fMin, virtualKey.rect.top);
                z = true;
            }
        }
        if (z) {
            return Math.max(0.0f, Math.min(this.screen.height(), this.screen.bottom - fMin));
        }
        return 0.0f;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public void hide() {
        long j = this.settings.H;
        if (j > 0 && this.obscuresVirtualScreen && this.layoutEditMode == -1) {
            this.handler.postDelayed(this, j);
        }
    }

    public boolean isPhone() {
        int i = this.layoutVariant;
        return i == 1 || i == 2;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean keyPressed(int i) {
        int i2 = (i + 31) * 31;
        for (VirtualKey virtualKey : this.keypad) {
            if (virtualKey.hashCode() == i2) {
                virtualKey.selected = true;
                this.overlayView.postInvalidate();
                break;
            }
        }
        return false;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean keyReleased(int i) {
        int i2 = (i + 31) * 31;
        for (VirtualKey virtualKey : this.keypad) {
            if (virtualKey.hashCode() == i2) {
                virtualKey.selected = false;
                this.overlayView.postInvalidate();
                break;
            }
        }
        return false;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean keyRepeated(int i) {
        return false;
    }

    public void onLayoutChanged(int i) {
        if (i == 0 && isPhone()) {
            float fWidth = this.screen.width();
            float fHeight = this.screen.height();
            if (fWidth > fHeight) {
                fHeight = fWidth;
                fWidth = fHeight;
            }
            float f = fWidth / 6.0f;
            float fMin = f / Math.min(f, fHeight / 12.0f);
            int i2 = 0;
            while (true) {
                float[] fArr = this.keyScales;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = fArr[i2] * fMin;
                i2++;
            }
        }
        this.layoutVariant = i;
        saveLayout();
        if (this.target == null || !this.target.isShown()) {
            return;
        }
        this.target.updateSize();
    }

    @Override // javax.microedition.lcdui.overlay.Layer
    public void paint(CanvasWrapper canvasWrapper) {
        if (this.visible) {
            for (VirtualKey virtualKey : this.keypad) {
                if (virtualKey.visible) {
                    virtualKey.paint(canvasWrapper);
                }
            }
        }
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean pointerDragged(int i, float f, float f2) {
        int i2;
        float fMin;
        int i3 = this.layoutEditMode;
        if (i3 != -1) {
            if (i3 == 0) {
                int i4 = this.editedIndex;
                if (i4 >= 0) {
                    VirtualKey virtualKey = this.keypad[i4];
                    RectF rectF = virtualKey.rect;
                    rectF.offsetTo(f - this.offsetX, f2 - this.offsetY);
                    virtualKey.snapMode = 0;
                    for (int i5 = 0; i5 < this.keypad.length && (i5 == (i2 = this.editedIndex) || !findSnap(i2, i5)); i5++) {
                    }
                    if (virtualKey.snapMode == 0) {
                        virtualKey.snapMode = RectSnap.getSnap(rectF, this.screen, virtualKey.snapOffset);
                        virtualKey.snapOrigin = -1;
                        if (Math.abs(virtualKey.snapOffset.x) <= this.snapRadius) {
                            virtualKey.snapOffset.x = 0.0f;
                        }
                        if (Math.abs(virtualKey.snapOffset.y) <= this.snapRadius) {
                            virtualKey.snapOffset.y = 0.0f;
                        }
                    }
                    snapKey(this.editedIndex, 0);
                    this.overlayView.postInvalidate();
                }
            } else if (i3 == 1) {
                float f3 = f - this.offsetX;
                float f4 = this.offsetY - f2;
                int i6 = this.editedIndex * 2;
                if (Math.abs(f3) > Math.abs(f4)) {
                    fMin = (f3 / Math.min(this.screen.centerX(), this.screen.centerY())) + this.prevScaleX;
                } else {
                    fMin = this.prevScaleY + (f4 / Math.min(this.screen.centerX(), this.screen.centerY()));
                    i6++;
                }
                if (Math.abs(1.0f - fMin) > SCALE_SNAP_RADIUS) {
                    int i7 = i6 % 2;
                    while (true) {
                        float[] fArr = this.keyScales;
                        if (i7 >= fArr.length) {
                            break;
                        }
                        if (i7 != i6 && Math.abs(fArr[i7] - fMin) <= SCALE_SNAP_RADIUS) {
                            fMin = this.keyScales[i7];
                            break;
                        }
                        i7 += 2;
                    }
                } else {
                    fMin = 1.0f;
                }
                this.keyScales[i6] = fMin;
                resizeKeyGroup(this.editedIndex);
                snapKeys();
                this.overlayView.postInvalidate();
            }
        } else if (i >= 0) {
            VirtualKey[] virtualKeyArr = this.associatedKeys;
            if (i < virtualKeyArr.length) {
                VirtualKey virtualKey2 = virtualKeyArr[i];
                if (virtualKey2 == null) {
                    pointerPressed(i, f, f2);
                } else if (!virtualKey2.contains(f, f2)) {
                    this.associatedKeys[i] = null;
                    virtualKey2.onUp();
                    this.overlayView.postInvalidate();
                    pointerPressed(i, f, f2);
                }
            }
        }
        return false;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean pointerPressed(int i, float f, float f2) {
        int i2 = this.layoutEditMode;
        int i3 = -1;
        if (i2 == -1) {
            if (i >= 0 && i < this.associatedKeys.length) {
                for (VirtualKey virtualKey : this.keypad) {
                    if (virtualKey.visible && virtualKey.contains(f, f2)) {
                        vibrate();
                        this.associatedKeys[i] = virtualKey;
                        virtualKey.onDown();
                        this.overlayView.postInvalidate();
                        return true;
                    }
                }
            }
            return false;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                return false;
            }
            for (int i4 = 0; i4 < this.keyScaleGroups.length && i3 < 0; i4++) {
                int i5 = 0;
                while (true) {
                    int[] iArr = this.keyScaleGroups[i4];
                    if (i5 >= iArr.length || i3 >= 0) {
                        break;
                    }
                    VirtualKey virtualKey2 = this.keypad[iArr[i5]];
                    if (virtualKey2.visible && virtualKey2.contains(f, f2)) {
                        i3 = i4;
                    }
                    i5++;
                }
            }
            if (i3 < 0) {
                return false;
            }
            this.editedIndex = i3;
            highlightGroup(i3);
            this.overlayView.postInvalidate();
            this.offsetX = f;
            this.offsetY = f2;
            float[] fArr = this.keyScales;
            int i6 = this.editedIndex;
            this.prevScaleX = fArr[i6 * 2];
            this.prevScaleY = fArr[(i6 * 2) + 1];
            return true;
        }
        this.editedIndex = -1;
        int i7 = 0;
        while (true) {
            VirtualKey[] virtualKeyArr = this.keypad;
            if (i7 >= virtualKeyArr.length) {
                return false;
            }
            VirtualKey virtualKey3 = virtualKeyArr[i7];
            if (virtualKey3.visible && virtualKey3.contains(f, f2)) {
                this.editedIndex = i7;
                RectF rectF = this.keypad[i7].rect;
                this.offsetX = f - rectF.left;
                this.offsetY = f2 - rectF.top;
                return true;
            }
            i7++;
        }
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public boolean pointerReleased(int i, float f, float f2) {
        VirtualKey virtualKey;
        int i2 = this.layoutEditMode;
        if (i2 == -1) {
            if (i >= 0) {
                VirtualKey[] virtualKeyArr = this.associatedKeys;
                if (i < virtualKeyArr.length && (virtualKey = virtualKeyArr[i]) != null) {
                    virtualKeyArr[i] = null;
                    virtualKey.onUp();
                    this.overlayView.postInvalidate();
                }
            }
            return false;
        }
        if (i2 == 0) {
            int i3 = 0;
            while (true) {
                VirtualKey[] virtualKeyArr2 = this.keypad;
                if (i3 >= virtualKeyArr2.length) {
                    break;
                }
                VirtualKey virtualKey2 = virtualKeyArr2[i3];
                if (virtualKey2.snapOrigin == this.editedIndex) {
                    virtualKey2.snapMode = 0;
                    for (int i4 = 0; i4 < 28 && (i4 == i3 || !findSnap(i3, i4)); i4++) {
                    }
                    if (virtualKey2.snapMode == 0) {
                        virtualKey2.snapMode = RectSnap.getSnap(virtualKey2.rect, this.screen, virtualKey2.snapOffset);
                        virtualKey2.snapOrigin = -1;
                        if (Math.abs(virtualKey2.snapOffset.x) <= this.snapRadius) {
                            virtualKey2.snapOffset.x = 0.0f;
                        }
                        if (Math.abs(virtualKey2.snapOffset.y) <= this.snapRadius) {
                            virtualKey2.snapOffset.y = 0.0f;
                        }
                    }
                    snapKey(i3, 0);
                }
                i3++;
            }
            snapKeys();
            this.editedIndex = -1;
        }
        return false;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public void resize(RectF rectF, float f, float f2, float f3, float f4) {
        this.screen = rectF;
        this.virtualScreen.set(f, f2, f3, f4);
        this.snapRadius = this.keyScales[0];
        int i = 1;
        while (true) {
            float[] fArr = this.keyScales;
            if (i >= fArr.length) {
                break;
            }
            float f5 = fArr[i];
            if (f5 < this.snapRadius) {
                this.snapRadius = f5;
            }
            i++;
        }
        float keySize = getKeySize(rectF.width(), rectF.height() + Canvas.getTabBarHeight());
        this.snapRadius = (this.snapRadius * keySize) / 4.0f;
        this.keySize = keySize;
        for (int i2 = 0; i2 < this.keyScaleGroups.length; i2++) {
            resizeKeyGroup(i2);
        }
        snapKeys();
        this.overlayView.postInvalidate();
        this.handler.removeCallbacks(this);
        int i3 = this.settings.H;
        if (i3 > 0 && this.obscuresVirtualScreen && this.layoutEditMode == -1) {
            for (VirtualKey virtualKey : this.associatedKeys) {
                if (virtualKey != null) {
                    return;
                }
            }
            this.handler.postDelayed(this, i3);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.visible = false;
        this.overlayView.postInvalidate();
    }

    public void saveScreenParams() {
        float fWidth = this.virtualScreen.width() / this.screen.width();
        this.settings.g = Math.round(fWidth * 100.0f);
        Jp jp = this.settings;
        jp.l = 1;
        Canvas.setScale(1, jp.k, jp.g);
        Lp.d(this.settings);
    }

    public void setKeysVisibility(boolean[] zArr) {
        for (int i = 0; i < 28; i++) {
            this.keypad[i].visible = !zArr[i];
        }
        this.overlayView.postInvalidate();
    }

    public void setLayout(int i) {
        resetLayout(i);
        if (i == 0) {
            try {
                readLayout();
            } catch (IOException e) {
                e.printStackTrace();
                resetLayout(this.layoutVariant);
                return;
            }
        }
        this.layoutVariant = i;
        onLayoutChanged(i);
        for (int i2 = 0; i2 < this.keyScaleGroups.length; i2++) {
            resizeKeyGroup(i2);
        }
        snapKeys();
        this.overlayView.postInvalidate();
        if (this.target == null || !this.target.isShown()) {
            return;
        }
        this.target.updateSize();
    }

    public void setLayoutEditMode(int i) {
        int i2;
        this.layoutEditMode = i;
        if (i == 1) {
            i2 = 0;
            this.editedIndex = 0;
        } else {
            i2 = -1;
        }
        highlightGroup(i2);
        this.handler.removeCallbacks(this);
        this.visible = true;
        this.overlayView.postInvalidate();
        hide();
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public void setTarget(Canvas canvas) {
        if (this.target != canvas) {
            cancel();
            this.target = canvas;
        }
        highlightGroup(-1);
    }

    public void setView(View view) {
        this.overlayView = view;
    }

    @Override // javax.microedition.lcdui.overlay.Overlay
    public void show() {
        if (this.settings.H <= 0 || !this.obscuresVirtualScreen) {
            return;
        }
        this.handler.removeCallbacks(this);
        if (this.visible) {
            return;
        }
        this.visible = true;
        this.overlayView.postInvalidate();
    }

    public void shutdown() {
        cancel();
        this.handler.removeCallbacksAndMessages(null);
        this.target = null;
        this.overlayView = null;
        if (Build.VERSION.SDK_INT >= 18) {
            this.handlerThread.quitSafely();
        } else {
            this.handlerThread.quit();
        }
    }
}
