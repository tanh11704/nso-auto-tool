package defpackage;

import android.hardware.camera2.CameraDevice;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.SlotSession;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class W6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ W6(Object obj, Object obj2, int i, int i2) {
        this.b = i2;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((U6.b) this.d).a.onError((CameraDevice) this.e, this.c);
                break;
            case 1:
                ((Form) this.d).lambda$insert$1((Item) this.e, this.c);
                break;
            case 2:
                ((MicroActivity) this.d).lambda$confirmCloseSlot$4(this.c, (SlotSession) this.e);
                break;
            case 3:
                ((MicroActivity) this.d).lambda$awaitBubbleThenHide$19((Tg) this.e, this.c);
                break;
            default:
                ((MicroActivity) this.d).onSlotClosed(this.c, (VirtualKeyboard) this.e);
                break;
        }
    }

    public /* synthetic */ W6(MicroActivity microActivity, int i, Object obj, int i2) {
        this.b = i2;
        this.d = microActivity;
        this.c = i;
        this.e = obj;
    }
}
