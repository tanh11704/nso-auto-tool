package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraManagerCompatApi29Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0716s7 extends C0680r7 {
    public C0716s7(Context context) {
        super(context);
    }

    @Override // defpackage.C0680r7, defpackage.C0788u7, defpackage.C0645q7.b
    public final CameraCharacteristics d(String str) throws C0500m6 {
        try {
            return this.a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }

    @Override // defpackage.C0680r7, defpackage.C0788u7, defpackage.C0645q7.b
    public final void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C0500m6 {
        try {
            this.a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw C0500m6.a(e);
        }
    }
}
