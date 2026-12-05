package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: xv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0920xv {
    public float c;
    public final WeakReference<b> e;
    public C0776tv f;
    public final TextPaint a = new TextPaint(1);
    public final a b = new a();
    public boolean d = true;

    /* JADX INFO: renamed from: xv$a */
    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public class a extends AbstractC0713s4 {
        public a() {
        }

        @Override // defpackage.AbstractC0713s4
        public final void g(int i) {
            C0920xv c0920xv = C0920xv.this;
            c0920xv.d = true;
            b bVar = c0920xv.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // defpackage.AbstractC0713s4
        public final void h(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C0920xv c0920xv = C0920xv.this;
            c0920xv.d = true;
            b bVar = c0920xv.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: renamed from: xv$b */
    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C0920xv(b bVar) {
        this.e = new WeakReference<>(null);
        this.e = new WeakReference<>(bVar);
    }
}
