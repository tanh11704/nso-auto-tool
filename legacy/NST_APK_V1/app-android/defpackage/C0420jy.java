package defpackage;

import android.graphics.PorterDuff;
import android.view.View;

/* JADX INFO: renamed from: jy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0420jy {

    /* JADX INFO: renamed from: jy$a */
    /* JADX INFO: compiled from: ViewUtils.java */
    public interface a {
    }

    /* JADX INFO: renamed from: jy$b */
    /* JADX INFO: compiled from: ViewUtils.java */
    public static class b {
        public final int a;
        public final int b;
        public final int c;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i3;
            this.c = i4;
        }
    }

    public static boolean a(View view) {
        return Fx.k(view) == 1;
    }

    public static PorterDuff.Mode b(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
