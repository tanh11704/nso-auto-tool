package defpackage;

import android.view.View;
import android.view.Window;
import com.mascotcapsule.micro3d.v3.Graphics3D;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vy extends Uy {
    public Vy(Window window) {
        super(window);
    }

    @Override // defpackage.C0509mf
    public final void B(boolean z) {
        Window window = this.m;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Graphics3D.COMMAND_END);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
