package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;

/* JADX INFO: renamed from: vc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0829vc {
    public static final Size d = new Size(1920, 1080);
    public static final Object e = new Object();
    public static volatile C0829vc f;
    public final DisplayManager a;
    public volatile Size b = null;
    public final C0646q8 c = new C0646q8(6);

    public C0829vc(Context context) {
        this.a = C0059a0.e(context.getSystemService("display"));
    }

    public static C0829vc b(Context context) {
        if (f == null) {
            synchronized (e) {
                try {
                    if (f == null) {
                        f = new C0829vc(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public final Size a() {
        Size sizeA;
        Point point = new Point();
        c().getRealSize(point);
        Size size = point.x > point.y ? new Size(point.x, point.y) : new Size(point.y, point.x);
        int height = size.getHeight() * size.getWidth();
        Size size2 = d;
        if (height > size2.getHeight() * size2.getWidth()) {
            size = size2;
        }
        if (((C0187de) this.c.c) == null || (sizeA = C0187de.a(1)) == null) {
            return size;
        }
        return sizeA.getHeight() * sizeA.getWidth() > size.getHeight() * size.getWidth() ? sizeA : size;
    }

    public final Display c() {
        Display[] displays = this.a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        int i = -1;
        Display display = null;
        Display display2 = null;
        int i2 = -1;
        for (Display display3 : displays) {
            if (display3.getState() != 1) {
                Point point = new Point();
                display3.getRealSize(point);
                int i3 = point.x;
                int i4 = point.y;
                if (i3 * i4 > i2) {
                    i2 = i3 * i4;
                    display2 = display3;
                }
            }
        }
        if (display2 != null) {
            return display2;
        }
        for (Display display4 : displays) {
            Point point2 = new Point();
            display4.getRealSize(point2);
            int i5 = point2.x;
            int i6 = point2.y;
            if (i5 * i6 > i) {
                display = display4;
                i = i5 * i6;
            }
        }
        if (display != null) {
            return display;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public final Size d() {
        if (this.b != null) {
            return this.b;
        }
        this.b = a();
        return this.b;
    }
}
