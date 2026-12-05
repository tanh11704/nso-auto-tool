package defpackage;

import android.graphics.Path;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: to, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PathInterpolatorCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0769to {
    public static PathInterpolator a(float f, float f2) {
        return new PathInterpolator(f, f2);
    }

    public static PathInterpolator b(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }

    public static PathInterpolator c(Path path) {
        return new PathInterpolator(path);
    }
}
