package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.i;
import androidx.fragment.app.j;
import androidx.lifecycle.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: wf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ActivityC0868wf extends ComponentActivity implements A0.e, A0.f {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    final e mFragmentLifecycleRegistry;
    final C0940yf mFragments;
    boolean mResumed;
    boolean mStopped;

    /* JADX INFO: renamed from: wf$a */
    /* JADX INFO: compiled from: FragmentActivity.java */
    public class a implements Lr.b {
        public a() {
        }

        @Override // Lr.b
        public final Bundle a() {
            Bundle bundle = new Bundle();
            ActivityC0868wf activityC0868wf = ActivityC0868wf.this;
            activityC0868wf.markFragmentsCreated();
            activityC0868wf.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_STOP);
            j jVarM = activityC0868wf.mFragments.a.f.M();
            if (jVarM != null) {
                bundle.putParcelable(ActivityC0868wf.FRAGMENTS_TAG, jVarM);
            }
            return bundle;
        }
    }

    /* JADX INFO: renamed from: wf$b */
    /* JADX INFO: compiled from: FragmentActivity.java */
    public class b implements Ln {
        public b() {
        }

        @Override // defpackage.Ln
        public final void a(Context context) {
            ActivityC0868wf activityC0868wf = ActivityC0868wf.this;
            Af<?> af = activityC0868wf.mFragments.a;
            af.f.b(af, af, null);
            Bundle bundleA = activityC0868wf.getSavedStateRegistry().a(ActivityC0868wf.FRAGMENTS_TAG);
            if (bundleA != null) {
                Parcelable parcelable = bundleA.getParcelable(ActivityC0868wf.FRAGMENTS_TAG);
                Af<?> af2 = activityC0868wf.mFragments.a;
                if (!(af2 instanceof Ux)) {
                    throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
                }
                af2.f.L(parcelable);
            }
        }
    }

    /* JADX INFO: renamed from: wf$c */
    /* JADX INFO: compiled from: FragmentActivity.java */
    public class c extends Af<ActivityC0868wf> implements Ux, Kn, Q0, Ff {
        public c() {
            super(ActivityC0868wf.this);
        }

        @Override // defpackage.Ff
        public final void a(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
            ActivityC0868wf.this.onAttachFragment(componentCallbacksC0760tf);
        }

        @Override // defpackage.AbstractC0713s4
        public final View f(int i) {
            return ActivityC0868wf.this.findViewById(i);
        }

        @Override // defpackage.Q0
        public final androidx.activity.result.a getActivityResultRegistry() {
            return ActivityC0868wf.this.getActivityResultRegistry();
        }

        @Override // defpackage.Cj
        public final androidx.lifecycle.c getLifecycle() {
            return ActivityC0868wf.this.mFragmentLifecycleRegistry;
        }

        @Override // defpackage.Kn
        public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return ActivityC0868wf.this.getOnBackPressedDispatcher();
        }

        @Override // defpackage.Ux
        public final Tx getViewModelStore() {
            return ActivityC0868wf.this.getViewModelStore();
        }

        @Override // defpackage.AbstractC0713s4
        public final boolean i() {
            Window window = ActivityC0868wf.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.Af
        public final ActivityC0868wf o() {
            return ActivityC0868wf.this;
        }

        @Override // defpackage.Af
        public final LayoutInflater p() {
            ActivityC0868wf activityC0868wf = ActivityC0868wf.this;
            return activityC0868wf.getLayoutInflater().cloneInContext(activityC0868wf);
        }

        @Override // defpackage.Af
        public final void q() {
            ActivityC0868wf.this.supportInvalidateOptionsMenu();
        }
    }

    public ActivityC0868wf() {
        this.mFragments = new C0940yf(new c());
        this.mFragmentLifecycleRegistry = new e(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().c(FRAGMENTS_TAG, new a());
        addOnContextAvailableListener(new b());
    }

    private static boolean markState(i iVar, androidx.lifecycle.c.EnumC0027c enumC0027c) {
        boolean zMarkState = false;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : iVar.c.f()) {
            if (componentCallbacksC0760tf != null) {
                Af<?> af = componentCallbacksC0760tf.t;
                if ((af == null ? null : af.o()) != null) {
                    zMarkState |= markState(componentCallbacksC0760tf.h(), enumC0027c);
                }
                Hf hf = componentCallbacksC0760tf.Q;
                androidx.lifecycle.c.EnumC0027c enumC0027c2 = androidx.lifecycle.c.EnumC0027c.STARTED;
                if (hf != null) {
                    hf.b();
                    if (hf.e.b.a(enumC0027c2)) {
                        e eVar = componentCallbacksC0760tf.Q.e;
                        eVar.e("setCurrentState");
                        eVar.g(enumC0027c);
                        zMarkState = true;
                    }
                }
                if (componentCallbacksC0760tf.P.b.a(enumC0027c2)) {
                    e eVar2 = componentCallbacksC0760tf.P;
                    eVar2.e("setCurrentState");
                    eVar2.g(enumC0027c);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.a.f.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            AbstractC0122bk.a(this).b(printWriter, str2);
        }
        this.mFragments.a.f.p(str, fileDescriptor, printWriter, strArr);
    }

    public i getSupportFragmentManager() {
        return this.mFragments.a.f;
    }

    @Deprecated
    public AbstractC0122bk getSupportLoaderManager() {
        return AbstractC0122bk.a(this);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), androidx.lifecycle.c.EnumC0027c.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mFragments.a();
        super.onConfigurationChanged(configuration);
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.mFragments.a.f.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.L();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_CREATE);
        Df df = this.mFragments.a.f;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        C0940yf c0940yf = this.mFragments;
        return zOnCreatePanelMenu | c0940yf.a.f.i(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.f.j();
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.mFragments.a.f.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.P();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.mFragments.a.f.k(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.mFragments.a.f.h(menuItem);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.mFragments.a.f.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.Q(z);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.mFragments.a();
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.mFragments.a.f.l();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.f.o(5);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_PAUSE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf : this.mFragments.a.f.c.f()) {
            if (componentCallbacksC0760tf != null) {
                componentCallbacksC0760tf.T(z);
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? onPrepareOptionsPanel(view, menu) | this.mFragments.a.f.n() : super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.f.s(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_RESUME);
        Df df = this.mFragments.a.f;
        df.A = false;
        df.B = false;
        df.H.i = false;
        df.o(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            Df df = this.mFragments.a.f;
            df.A = false;
            df.B = false;
            df.H.i = false;
            df.o(4);
        }
        this.mFragments.a.f.s(true);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_START);
        Df df2 = this.mFragments.a.f;
        df2.A = false;
        df2.B = false;
        df2.H.i = false;
        df2.o(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        Df df = this.mFragments.a.f;
        df.B = true;
        df.H.i = true;
        df.o(4);
        this.mFragmentLifecycleRegistry.f(androidx.lifecycle.c.b.ON_STOP);
    }

    public void setEnterSharedElementCallback(Bs bs) {
        if (Build.VERSION.SDK_INT >= 21) {
            A0.c.c(this, null);
        }
    }

    public void setExitSharedElementCallback(Bs bs) {
        if (Build.VERSION.SDK_INT >= 21) {
            A0.c.d(this, null);
        }
    }

    public void startActivityFromFragment(ComponentCallbacksC0760tf componentCallbacksC0760tf, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            if (Build.VERSION.SDK_INT >= 16) {
                A0.b.b(this, intent, -1, bundle);
                return;
            } else {
                startActivityForResult(intent, -1);
                return;
            }
        }
        if (componentCallbacksC0760tf.t == null) {
            throw new IllegalStateException(P5.k("Fragment ", componentCallbacksC0760tf, " not attached to Activity"));
        }
        i iVarL = componentCallbacksC0760tf.l();
        if (iVarL.v != null) {
            iVarL.y.addLast(new i.k(componentCallbacksC0760tf.f, i));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            iVarL.v.a(intent);
            return;
        }
        Af<?> af = iVarL.p;
        if (i != -1) {
            af.getClass();
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        int i2 = Build.VERSION.SDK_INT;
        Context context = af.d;
        if (i2 >= 16) {
            Da.a.b(context, intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(ComponentCallbacksC0760tf componentCallbacksC0760tf, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        if (i == -1) {
            if (Build.VERSION.SDK_INT >= 16) {
                A0.b.c(this, intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
                return;
            }
        }
        if (componentCallbacksC0760tf.t == null) {
            throw new IllegalStateException(P5.k("Fragment ", componentCallbacksC0760tf, " not attached to Activity"));
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            componentCallbacksC0760tf.toString();
            V0.u(intentSender);
            V0.u(intent);
            V0.u(bundle);
        }
        i iVarL = componentCallbacksC0760tf.l();
        if (iVarL.w == null) {
            Af<?> af = iVarL.p;
            if (i != -1) {
                af.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            Activity activity = af.c;
            if (Build.VERSION.SDK_INT >= 16) {
                A0.b.c(activity, intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                bundle.toString();
                intent2.toString();
                V0.u(componentCallbacksC0760tf);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        C0979zi c0979zi = new C0979zi(intentSender, intent2, i2, i3);
        iVarL.y.addLast(new i.k(componentCallbacksC0760tf.f, i));
        if (Log.isLoggable("FragmentManager", 2)) {
            componentCallbacksC0760tf.toString();
        }
        iVarL.w.a(c0979zi);
    }

    public void supportFinishAfterTransition() {
        if (Build.VERSION.SDK_INT >= 21) {
            A0.c.a(this);
        } else {
            finish();
        }
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        if (Build.VERSION.SDK_INT >= 21) {
            A0.c.b(this);
        }
    }

    public void supportStartPostponedEnterTransition() {
        if (Build.VERSION.SDK_INT >= 21) {
            A0.c.e(this);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public ActivityC0868wf(int i) {
        super(i);
        this.mFragments = new C0940yf(new c());
        this.mFragmentLifecycleRegistry = new e(this);
        this.mStopped = true;
        init();
    }

    public void startActivityFromFragment(ComponentCallbacksC0760tf componentCallbacksC0760tf, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(componentCallbacksC0760tf, intent, i, (Bundle) null);
    }

    @Deprecated
    public void onAttachFragment(ComponentCallbacksC0760tf componentCallbacksC0760tf) {
    }

    @Override // A0.f
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
