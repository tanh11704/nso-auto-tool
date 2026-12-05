package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: tj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LastActivityManager.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0764tj {
    public final Hy<Activity> a;
    public final ReentrantLock b;
    public final Condition c;

    /* JADX INFO: renamed from: tj$a */
    /* JADX INFO: compiled from: LastActivityManager.kt */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
            C0764tj.this.a.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
            C0764tj c0764tj = C0764tj.this;
            ReentrantLock reentrantLock = c0764tj.b;
            reentrantLock.lock();
            try {
                c0764tj.a.remove(activity);
                c0764tj.c.signalAll();
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Bi.e("activity", activity);
            Bi.e("outState", bundle);
            C0101b c0101b = C0101b.a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Bi.e("activity", activity);
            C0101b c0101b = C0101b.a;
        }
    }

    public C0764tj(Application application) {
        Bi.e("application", application);
        this.a = new Hy<>();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
        application.registerActivityLifecycleCallbacks(new a());
    }
}
