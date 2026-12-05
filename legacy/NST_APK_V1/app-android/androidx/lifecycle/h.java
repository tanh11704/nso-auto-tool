package androidx.lifecycle;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import defpackage.C0651qd;

/* JADX INFO: compiled from: ProcessLifecycleOwner.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class h extends C0651qd {
    final /* synthetic */ g this$0;

    /* JADX INFO: compiled from: ProcessLifecycleOwner.java */
    public class a extends C0651qd {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            h.this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            g gVar = h.this.this$0;
            int i = gVar.b + 1;
            gVar.b = i;
            if (i == 1 && gVar.e) {
                gVar.g.f(c.b.ON_START);
                gVar.e = false;
            }
        }
    }

    public h(g gVar) {
        this.this$0 = gVar;
    }

    @Override // defpackage.C0651qd, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 29) {
            int i = i.c;
            ((i) activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag")).b = this.this$0.i;
        }
    }

    @Override // defpackage.C0651qd, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        g gVar = this.this$0;
        int i = gVar.c - 1;
        gVar.c = i;
        if (i == 0) {
            gVar.f.postDelayed(gVar.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new a());
    }

    @Override // defpackage.C0651qd, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        g gVar = this.this$0;
        int i = gVar.b - 1;
        gVar.b = i;
        if (i == 0 && gVar.d) {
            gVar.g.f(c.b.ON_STOP);
            gVar.e = true;
        }
    }
}
