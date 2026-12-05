package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* JADX INFO: renamed from: t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraManagerCompatApi30Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0752t7 extends C0716s7 {
    public C0752t7(Context context) {
        super(context);
    }

    @Override // defpackage.C0788u7, defpackage.C0645q7.b
    public final Set<Set<String>> a() throws C0500m6 {
        try {
            return this.a.getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }
}
