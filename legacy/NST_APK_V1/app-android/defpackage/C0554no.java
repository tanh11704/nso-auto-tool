package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: renamed from: no, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PaintCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0554no {
    public static final ThreadLocal<C0626po<Rect, Rect>> a = new ThreadLocal<>();

    /* JADX INFO: renamed from: no$a */
    /* JADX INFO: compiled from: PaintCompat.java */
    public static class a {
        public static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }
}
