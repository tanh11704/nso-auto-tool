package defpackage;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.b;
import androidx.camera.core.c;

/* JADX INFO: renamed from: ps, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0630ps extends b {
    public final Object e;
    public final Eh f;
    public final int g;
    public final int h;

    public C0630ps(c cVar, Size size, Eh eh) {
        super(cVar);
        this.e = new Object();
        if (size == null) {
            this.g = this.c.c();
            this.h = this.c.b();
        } else {
            this.g = size.getWidth();
            this.h = size.getHeight();
        }
        this.f = eh;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public final int b() {
        return this.h;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public final int c() {
        return this.g;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public final Eh i() {
        return this.f;
    }

    public final void o(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.g, this.h)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.e) {
        }
    }
}
