package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class A6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ A6(Object obj, Object obj2, int i, int i2) {
        this.b = i2;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((C0823v6.b) this.d).a.onCaptureSequenceAborted((CameraCaptureSession) this.e, this.c);
                break;
            default:
                ((Form) this.d).lambda$set$2((Item) this.e, this.c);
                break;
        }
    }
}
