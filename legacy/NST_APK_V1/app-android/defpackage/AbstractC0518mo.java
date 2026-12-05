package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.c;

/* JADX INFO: renamed from: mo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0518mo<T> {
    public static C0106b4 i(Bitmap bitmap, Nd nd, Rect rect, int i, Matrix matrix, InterfaceC0751t6 interfaceC0751t6) {
        return new C0106b4(bitmap, nd, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i, matrix, interfaceC0751t6);
    }

    public static C0106b4 j(c cVar, Nd nd, Rect rect, int i, Matrix matrix, InterfaceC0751t6 interfaceC0751t6) {
        Size size = new Size(cVar.c(), cVar.b());
        if (cVar.getFormat() == 256) {
            C0509mf.g("JPEG image must have Exif.", nd);
        }
        return new C0106b4(cVar, nd, cVar.getFormat(), size, rect, i, matrix, interfaceC0751t6);
    }

    public abstract InterfaceC0751t6 a();

    public abstract Rect b();

    public abstract T c();

    public abstract Nd d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();
}
