package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.SavedStateHandleAttacher;
import androidx.lifecycle.c;
import androidx.lifecycle.i;
import androidx.lifecycle.j;
import defpackage.A0;
import defpackage.Bi;
import defpackage.C0107b5;
import defpackage.C0598ow;
import defpackage.C0634pw;
import defpackage.C0979zi;
import defpackage.Ca;
import defpackage.Cj;
import defpackage.Da;
import defpackage.Dm;
import defpackage.Fl;
import defpackage.Hr;
import defpackage.I;
import defpackage.InterfaceC0863wa;
import defpackage.Ir;
import defpackage.J0;
import defpackage.K0;
import defpackage.K9;
import defpackage.Kn;
import defpackage.Lg;
import defpackage.Ll;
import defpackage.Ln;
import defpackage.Lr;
import defpackage.M9;
import defpackage.Mr;
import defpackage.N0;
import defpackage.Nr;
import defpackage.Q0;
import defpackage.Qx;
import defpackage.Rx;
import defpackage.Tx;
import defpackage.Ux;
import defpackage.Vi;
import defpackage.Ya;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ComponentActivity extends M9 implements Ux, Lg, Nr, Kn, Q0 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final androidx.activity.result.a mActivityResultRegistry;
    private int mContentLayoutId;
    final Ca mContextAwareHelper;
    private Rx.b mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    private final androidx.lifecycle.e mLifecycleRegistry;
    private final Fl mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private final OnBackPressedDispatcher mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC0863wa<Configuration>> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0863wa<Vi>> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0863wa<Intent>> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC0863wa<Vi>> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0863wa<Integer>> mOnTrimMemoryListeners;
    final Mr mSavedStateRegistryController;
    private Tx mViewModelStore;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            }
        }
    }

    public class b extends androidx.activity.result.a {
        public b() {
        }

        @Override // androidx.activity.result.a
        public final void b(int i, K0 k0, Object obj) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            K0.a aVarB = k0.b(componentActivity, obj);
            if (aVarB != null) {
                new Handler(Looper.getMainLooper()).post(new androidx.activity.a(this, i, aVarB));
                return;
            }
            Intent intentA = k0.a(componentActivity, obj);
            if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                bundle = bundleExtra;
            } else {
                bundle = null;
            }
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                A0.f(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                if (Build.VERSION.SDK_INT >= 16) {
                    A0.b.b(componentActivity, intentA, i, bundle);
                    return;
                } else {
                    componentActivity.startActivityForResult(intentA, i);
                    return;
                }
            }
            C0979zi c0979zi = (C0979zi) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                IntentSender intentSender = c0979zi.b;
                Intent intent = c0979zi.c;
                int i2 = c0979zi.d;
                int i3 = c0979zi.e;
                if (Build.VERSION.SDK_INT >= 16) {
                    A0.b.c(componentActivity, intentSender, i, intent, i2, i3, 0, bundle);
                } else {
                    componentActivity.startIntentSenderForResult(intentSender, i, intent, i2, i3, 0);
                }
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new androidx.activity.b(this, i, e));
            }
        }
    }

    public static class c {
        public static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    public static class d {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    public static final class e {
        public Object a;
        public Tx b;
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new Ca();
        this.mMenuHostHelper = new Fl(new I(9, this));
        this.mLifecycleRegistry = new androidx.lifecycle.e(this);
        Mr mr = new Mr(this);
        this.mSavedStateRegistryController = mr;
        this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new a());
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new b();
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            getLifecycle().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.3
                @Override // androidx.lifecycle.d
                public final void d(Cj cj, androidx.lifecycle.c.b bVar) {
                    if (bVar == androidx.lifecycle.c.b.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                        if (viewPeekDecorView != null) {
                            c.a(viewPeekDecorView);
                        }
                    }
                }
            });
        }
        getLifecycle().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.d
            public final void d(Cj cj, androidx.lifecycle.c.b bVar) {
                if (bVar == androidx.lifecycle.c.b.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.b = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().a();
                }
            }
        });
        getLifecycle().a(new androidx.lifecycle.d() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.d
            public final void d(Cj cj, androidx.lifecycle.c.b bVar) {
                ComponentActivity componentActivity = ComponentActivity.this;
                componentActivity.ensureViewModelStore();
                componentActivity.getLifecycle().c(this);
            }
        });
        mr.a();
        androidx.lifecycle.c.EnumC0027c enumC0027cB = getLifecycle().b();
        Bi.d("lifecycle.currentState", enumC0027cB);
        if (enumC0027cB != androidx.lifecycle.c.EnumC0027c.INITIALIZED && enumC0027cB != androidx.lifecycle.c.EnumC0027c.CREATED) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getSavedStateRegistry().b() == null) {
            Ir ir = new Ir(getSavedStateRegistry(), this);
            getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", ir);
            getLifecycle().a(new SavedStateHandleAttacher(ir));
        }
        if (19 <= i && i <= 23) {
            getLifecycle().a(new ImmLeaksCleaner(this));
        }
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new K9(0, this));
        addOnContextAvailableListener(new Ln() { // from class: L9
            @Override // defpackage.Ln
            public final void a(Context context) {
                this.a.lambda$new$1(context);
            }
        });
    }

    private void initViewTreeOwners() {
        getWindow().getDecorView().setTag(2131296932, this);
        getWindow().getDecorView().setTag(2131296935, this);
        View decorView = getWindow().getDecorView();
        Bi.e("<this>", decorView);
        decorView.setTag(2131296934, this);
        View decorView2 = getWindow().getDecorView();
        Bi.e("<this>", decorView2);
        decorView2.setTag(2131296933, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle lambda$new$0() {
        Bundle bundle = new Bundle();
        androidx.activity.result.a aVar = this.mActivityResultRegistry;
        aVar.getClass();
        HashMap map = aVar.c;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(aVar.e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) aVar.h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", aVar.a);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$1(Context context) {
        Bundle bundleA = getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            androidx.activity.result.a aVar = this.mActivityResultRegistry;
            aVar.getClass();
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            aVar.e = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            aVar.a = (Random) bundleA.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = aVar.h;
            bundle2.putAll(bundle);
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                HashMap map = aVar.c;
                boolean zContainsKey = map.containsKey(str);
                HashMap map2 = aVar.b;
                if (zContainsKey) {
                    Integer num = (Integer) map.remove(str);
                    if (!bundle2.containsKey(str)) {
                        map2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.intValue();
                String str2 = stringArrayList.get(i);
                map2.put(num2, str2);
                map.put(str2, num2);
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(Ll ll) {
        Fl fl = this.mMenuHostHelper;
        fl.b.add(ll);
        fl.a.run();
    }

    public final void addOnConfigurationChangedListener(InterfaceC0863wa<Configuration> interfaceC0863wa) {
        this.mOnConfigurationChangedListeners.add(interfaceC0863wa);
    }

    public final void addOnContextAvailableListener(Ln ln) {
        Ca ca = this.mContextAwareHelper;
        if (ca.b != null) {
            ln.a(ca.b);
        }
        ca.a.add(ln);
    }

    public final void addOnMultiWindowModeChangedListener(InterfaceC0863wa<Vi> interfaceC0863wa) {
        this.mOnMultiWindowModeChangedListeners.add(interfaceC0863wa);
    }

    public final void addOnNewIntentListener(InterfaceC0863wa<Intent> interfaceC0863wa) {
        this.mOnNewIntentListeners.add(interfaceC0863wa);
    }

    public final void addOnPictureInPictureModeChangedListener(InterfaceC0863wa<Vi> interfaceC0863wa) {
        this.mOnPictureInPictureModeChangedListeners.add(interfaceC0863wa);
    }

    public final void addOnTrimMemoryListener(InterfaceC0863wa<Integer> interfaceC0863wa) {
        this.mOnTrimMemoryListeners.add(interfaceC0863wa);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.mViewModelStore = eVar.b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new Tx();
            }
        }
    }

    @Override // defpackage.Q0
    public final androidx.activity.result.a getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // defpackage.Lg
    public Ya getDefaultViewModelCreationExtras() {
        Dm dm = new Dm(Ya.a.b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = dm.a;
        if (application != null) {
            linkedHashMap.put(Qx.a, getApplication());
        }
        linkedHashMap.put(Hr.a, this);
        linkedHashMap.put(Hr.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(Hr.c, getIntent().getExtras());
        }
        return dm;
    }

    @Override // defpackage.Lg
    public Rx.b getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new j(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        e eVar = (e) getLastNonConfigurationInstance();
        if (eVar != null) {
            return eVar.a;
        }
        return null;
    }

    @Override // defpackage.M9, defpackage.Cj
    public androidx.lifecycle.c getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // defpackage.Kn
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // defpackage.Nr
    public final Lr getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b;
    }

    @Override // defpackage.Ux
    public Tx getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.mActivityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC0863wa<Configuration>> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // defpackage.M9, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.b(bundle);
        Ca ca = this.mContextAwareHelper;
        ca.b = this;
        Iterator it = ca.a.iterator();
        while (it.hasNext()) {
            ((Ln) it.next()).a(this);
        }
        super.onCreate(bundle);
        i.c(this);
        if (C0107b5.a()) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.mOnBackPressedDispatcher;
            onBackPressedDispatcher.e = d.a(this);
            onBackPressedDispatcher.c();
        }
        int i = this.mContentLayoutId;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        Fl fl = this.mMenuHostHelper;
        getMenuInflater();
        Iterator<Ll> it = fl.b.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator<Ll> it = this.mMenuHostHelper.b.iterator();
        while (it.hasNext()) {
            if (it.next().c()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC0863wa<Vi>> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new Vi());
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC0863wa<Intent>> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator<Ll> it = this.mMenuHostHelper.b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC0863wa<Vi>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new Vi());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator<Ll> it = this.mMenuHostHelper.b.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        return true;
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        Tx tx = this.mViewModelStore;
        if (tx == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            tx = eVar.b;
        }
        if (tx == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.a = objOnRetainCustomNonConfigurationInstance;
        eVar2.b = tx;
        return eVar2;
    }

    @Override // defpackage.M9, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.c lifecycle = getLifecycle();
        if (lifecycle instanceof androidx.lifecycle.e) {
            androidx.lifecycle.e eVar = (androidx.lifecycle.e) lifecycle;
            androidx.lifecycle.c.EnumC0027c enumC0027c = androidx.lifecycle.c.EnumC0027c.CREATED;
            eVar.e("setCurrentState");
            eVar.g(enumC0027c);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<InterfaceC0863wa<Integer>> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.b;
    }

    public final <I, O> N0<I> registerForActivityResult(K0<I, O> k0, androidx.activity.result.a aVar, J0<O> j0) {
        return aVar.c("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, k0, j0);
    }

    public void removeMenuProvider(Ll ll) {
        this.mMenuHostHelper.a(ll);
    }

    public final void removeOnConfigurationChangedListener(InterfaceC0863wa<Configuration> interfaceC0863wa) {
        this.mOnConfigurationChangedListeners.remove(interfaceC0863wa);
    }

    public final void removeOnContextAvailableListener(Ln ln) {
        this.mContextAwareHelper.a.remove(ln);
    }

    public final void removeOnMultiWindowModeChangedListener(InterfaceC0863wa<Vi> interfaceC0863wa) {
        this.mOnMultiWindowModeChangedListeners.remove(interfaceC0863wa);
    }

    public final void removeOnNewIntentListener(InterfaceC0863wa<Intent> interfaceC0863wa) {
        this.mOnNewIntentListeners.remove(interfaceC0863wa);
    }

    public final void removeOnPictureInPictureModeChangedListener(InterfaceC0863wa<Vi> interfaceC0863wa) {
        this.mOnPictureInPictureModeChangedListeners.remove(interfaceC0863wa);
    }

    public final void removeOnTrimMemoryListener(InterfaceC0863wa<Integer> interfaceC0863wa) {
        this.mOnTrimMemoryListeners.remove(interfaceC0863wa);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C0598ow.b() && Build.VERSION.SDK_INT >= 18) {
                C0634pw.a("reportFullyDrawn() for ComponentActivity");
            }
            int i = Build.VERSION.SDK_INT;
            if (i > 19) {
                super.reportFullyDrawn();
            } else if (i == 19 && Da.a(this, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                super.reportFullyDrawn();
            }
        } finally {
            C0598ow.a();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initViewTreeOwners();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        initViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        int i = 0;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC0863wa<Vi>> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new Vi(i));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        int i = 0;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC0863wa<Vi>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new Vi(i));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public final <I, O> N0<I> registerForActivityResult(K0<I, O> k0, J0<O> j0) {
        return registerForActivityResult(k0, this.mActivityResultRegistry, j0);
    }

    public void addMenuProvider(final Ll ll, Cj cj) {
        final Fl fl = this.mMenuHostHelper;
        fl.b.add(ll);
        fl.a.run();
        androidx.lifecycle.c lifecycle = cj.getLifecycle();
        HashMap map = fl.c;
        Fl.a aVar = (Fl.a) map.remove(ll);
        if (aVar != null) {
            aVar.a.c(aVar.b);
            aVar.b = null;
        }
        map.put(ll, new Fl.a(lifecycle, new androidx.lifecycle.d() { // from class: El
            @Override // androidx.lifecycle.d
            public final void d(Cj cj2, c.b bVar) {
                c.b bVar2 = c.b.ON_DESTROY;
                Fl fl2 = fl;
                if (bVar == bVar2) {
                    fl2.a(ll);
                } else {
                    fl2.getClass();
                }
            }
        }));
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.setContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(final Ll ll, Cj cj, final androidx.lifecycle.c.EnumC0027c enumC0027c) {
        final Fl fl = this.mMenuHostHelper;
        fl.getClass();
        androidx.lifecycle.c lifecycle = cj.getLifecycle();
        HashMap map = fl.c;
        Fl.a aVar = (Fl.a) map.remove(ll);
        if (aVar != null) {
            aVar.a.c(aVar.b);
            aVar.b = null;
        }
        map.put(ll, new Fl.a(lifecycle, new androidx.lifecycle.d() { // from class: Dl
            @Override // androidx.lifecycle.d
            public final void d(Cj cj2, c.b bVar) {
                c.b bVar2;
                Fl fl2 = fl;
                fl2.getClass();
                c.EnumC0027c enumC0027c2 = enumC0027c;
                int iOrdinal = enumC0027c2.ordinal();
                c.b bVar3 = null;
                if (iOrdinal == 2) {
                    bVar2 = c.b.ON_CREATE;
                } else if (iOrdinal != 3) {
                    bVar2 = iOrdinal != 4 ? null : c.b.ON_RESUME;
                } else {
                    bVar2 = c.b.ON_START;
                }
                Runnable runnable = fl2.a;
                CopyOnWriteArrayList<Ll> copyOnWriteArrayList = fl2.b;
                Ll ll2 = ll;
                if (bVar == bVar2) {
                    copyOnWriteArrayList.add(ll2);
                    runnable.run();
                    return;
                }
                c.b bVar4 = c.b.ON_DESTROY;
                if (bVar == bVar4) {
                    fl2.a(ll2);
                    return;
                }
                int iOrdinal2 = enumC0027c2.ordinal();
                if (iOrdinal2 == 2) {
                    bVar3 = bVar4;
                } else if (iOrdinal2 == 3) {
                    bVar3 = c.b.ON_STOP;
                } else if (iOrdinal2 == 4) {
                    bVar3 = c.b.ON_PAUSE;
                }
                if (bVar == bVar3) {
                    copyOnWriteArrayList.remove(ll2);
                    runnable.run();
                }
            }
        }));
    }

    public ComponentActivity(int i) {
        this();
        this.mContentLayoutId = i;
    }
}
