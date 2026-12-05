package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: FragmentHostCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Af<E> extends AbstractC0713s4 {
    public final Activity c;
    public final Context d;
    public final Handler e;
    public final Df f;

    public Af(ActivityC0868wf activityC0868wf) {
        Handler handler = new Handler();
        this.f = new Df();
        this.c = activityC0868wf;
        C0509mf.g("context == null", activityC0868wf);
        this.d = activityC0868wf;
        this.e = handler;
    }

    public abstract ActivityC0868wf o();

    public abstract LayoutInflater p();

    public abstract void q();
}
