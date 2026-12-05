package defpackage;

import android.os.Process;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import javax.microedition.lcdui.event.RunnableEvent;
import javax.microedition.lcdui.graphics.ShaderProgram;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class H3 implements Runnable {
    public final /* synthetic */ int b;

    public /* synthetic */ H3(int i) {
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Process.killProcess(Process.myPid());
                break;
            case 1:
                break;
            case 2:
                Graphics3D.lambda$static$0();
                break;
            case 3:
                Bl.a("slot-closed-debounced", true);
                break;
            case 4:
                RunnableEvent.lambda$enterQueue$0();
                break;
            default:
                ShaderProgram.lambda$new$0();
                break;
        }
    }

    private final void a() {
    }
}
