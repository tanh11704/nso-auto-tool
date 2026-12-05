package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0570o4 extends AbstractC0525mv {
    public final Executor b;
    public final C0690rh.d c;
    public final Rect d;
    public final Matrix e;
    public final int f;
    public final int g;
    public final int h;
    public final List<AbstractC0572o6> i;

    public C0570o4(ExecutorService executorService, C0690rh.d dVar, Rect rect, Matrix matrix, int i, int i2, int i3, List list) {
        if (executorService == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.b = executorService;
        this.c = dVar;
        this.d = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.e = matrix;
        this.f = i;
        this.g = i2;
        this.h = i3;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.i = list;
    }

    @Override // defpackage.AbstractC0525mv
    public final Executor a() {
        return this.b;
    }

    @Override // defpackage.AbstractC0525mv
    public final int b() {
        return this.h;
    }

    @Override // defpackage.AbstractC0525mv
    public final Rect c() {
        return this.d;
    }

    @Override // defpackage.AbstractC0525mv
    public final C0690rh.d d() {
        return this.c;
    }

    @Override // defpackage.AbstractC0525mv
    public final int e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        C0690rh.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0525mv)) {
            return false;
        }
        AbstractC0525mv abstractC0525mv = (AbstractC0525mv) obj;
        if (this.b.equals(abstractC0525mv.a()) && ((dVar = this.c) != null ? dVar.equals(abstractC0525mv.d()) : abstractC0525mv.d() == null) && abstractC0525mv.f() == null) {
            abstractC0525mv.g();
            if (this.d.equals(abstractC0525mv.c()) && this.e.equals(abstractC0525mv.i()) && this.f == abstractC0525mv.h() && this.g == abstractC0525mv.e() && this.h == abstractC0525mv.b() && this.i.equals(abstractC0525mv.j())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC0525mv
    public final C0690rh.e f() {
        return null;
    }

    @Override // defpackage.AbstractC0525mv
    public final C0690rh.f g() {
        return null;
    }

    @Override // defpackage.AbstractC0525mv
    public final int h() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() ^ 1000003) * 1000003;
        C0690rh.d dVar = this.c;
        return ((((((((((((((((iHashCode ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003) ^ 0) * 1000003) ^ 0) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i.hashCode();
    }

    @Override // defpackage.AbstractC0525mv
    public final Matrix i() {
        return this.e;
    }

    @Override // defpackage.AbstractC0525mv
    public final List<AbstractC0572o6> j() {
        return this.i;
    }

    public final String toString() {
        return "TakePictureRequest{appExecutor=" + this.b + ", inMemoryCallback=" + this.c + ", onDiskCallback=" + ((Object) null) + ", outputFileOptions=" + ((Object) null) + ", cropRect=" + this.d + ", sensorToBufferTransform=" + this.e + ", rotationDegrees=" + this.f + ", jpegQuality=" + this.g + ", captureMode=" + this.h + ", sessionConfigCameraCaptureCallbacks=" + this.i + "}";
    }
}
