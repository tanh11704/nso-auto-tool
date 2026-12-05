package androidx.camera.core;

import android.graphics.Matrix;
import android.media.Image;
import defpackage.C0381iv;
import defpackage.Eh;
import defpackage.W3;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a implements c {
    public final Image b;
    public final C0018a[] c;
    public final W3 d;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    public static final class C0018a implements c.a {
        public final Image.Plane a;

        public C0018a(Image.Plane plane) {
            this.a = plane;
        }

        @Override // androidx.camera.core.c.a
        public final int a() {
            return this.a.getRowStride();
        }

        @Override // androidx.camera.core.c.a
        public final int b() {
            return this.a.getPixelStride();
        }

        @Override // androidx.camera.core.c.a
        public final ByteBuffer c() {
            return this.a.getBuffer();
        }
    }

    public a(Image image) {
        this.b = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.c = new C0018a[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.c[i] = new C0018a(planes[i]);
            }
        } else {
            this.c = new C0018a[0];
        }
        this.d = new W3(C0381iv.b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.c
    public final int b() {
        return this.b.getHeight();
    }

    @Override // androidx.camera.core.c
    public final int c() {
        return this.b.getWidth();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // androidx.camera.core.c
    public final c.a[] f() {
        return this.c;
    }

    @Override // androidx.camera.core.c
    public final int getFormat() {
        return this.b.getFormat();
    }

    @Override // androidx.camera.core.c
    public final Eh i() {
        return this.d;
    }

    @Override // androidx.camera.core.c
    public final Image s() {
        return this.b;
    }
}
