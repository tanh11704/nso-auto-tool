package defpackage;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class V6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ U6.b c;
    public final /* synthetic */ CameraDevice d;

    public /* synthetic */ V6(U6.b bVar, CameraDevice cameraDevice, int i) {
        this.b = i;
        this.c = bVar;
        this.d = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.a.onClosed(this.d);
                break;
            default:
                this.c.a.onDisconnected(this.d);
                break;
        }
    }
}
