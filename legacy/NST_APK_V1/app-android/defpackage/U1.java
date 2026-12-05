package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.d.a;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import com.android.dx.cf.code.ByteOps;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.pki.CertificateException;
import javax.microedition.sensor.SensorInfo;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class U1 extends T1 implements androidx.appcompat.view.menu.f.a, LayoutInflater.Factory2 {
    public static final Ms<String, Integer> k0 = new Ms<>();
    public static final boolean l0;
    public static final int[] m0;
    public static final boolean n0;
    public static final boolean o0;
    public static final boolean p0;
    public boolean B;
    public ViewGroup C;
    public TextView D;
    public View E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public p[] N;
    public p O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Configuration T;
    public final int U;
    public int V;
    public int W;
    public boolean X;
    public n Y;
    public l Z;
    public boolean a0;
    public int b0;
    public boolean d0;
    public Rect e0;
    public Rect f0;
    public C2 g0;
    public V1 h0;
    public OnBackInvokedDispatcher i0;
    public OnBackInvokedCallback j0;
    public final Object k;
    public final Context l;
    public Window m;
    public k n;
    public final O1 o;
    public AbstractC0709s0 p;
    public C0310gu q;
    public CharSequence r;
    public InterfaceC0577ob s;
    public e t;
    public q u;
    public AbstractC0889x0 v;
    public ActionBarContextView w;
    public PopupWindow x;
    public Y1 y;
    public C0099ay z = null;
    public final boolean A = true;
    public final b c0 = new b();

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ Thread.UncaughtExceptionHandler b;

        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.b = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            String message;
            boolean z = th instanceof Resources.NotFoundException;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (!z || (message = th.getMessage()) == null || (!message.contains("drawable") && !message.contains("Drawable"))) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            uncaughtExceptionHandler.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            U1 u1 = U1.this;
            if ((u1.b0 & 1) != 0) {
                u1.N(0);
            }
            if ((u1.b0 & 4096) != 0) {
                u1.N(108);
            }
            u1.a0 = false;
            u1.b0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class c implements InterfaceC0781u0 {
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public interface d {
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public final class e implements androidx.appcompat.view.menu.j.a {
        public e() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z) {
            U1.this.J(fVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback = U1.this.m.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class f implements AbstractC0889x0.a {
        public final AbstractC0889x0.a a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        public class a extends C0242ey {
            public a() {
            }

            @Override // defpackage.InterfaceC0206dy
            public final void b(View view) {
                f fVar = f.this;
                U1.this.w.setVisibility(8);
                U1 u1 = U1.this;
                PopupWindow popupWindow = u1.x;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (u1.w.getParent() instanceof View) {
                    Fx.E((View) u1.w.getParent());
                }
                u1.w.h();
                u1.z.d(null);
                u1.z = null;
                Fx.E(u1.C);
            }
        }

        public f(AbstractC0889x0.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean a(AbstractC0889x0 abstractC0889x0, MenuItem menuItem) {
            return this.a.a(abstractC0889x0, menuItem);
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean b(AbstractC0889x0 abstractC0889x0, Menu menu) {
            Fx.E(U1.this.C);
            return this.a.b(abstractC0889x0, menu);
        }

        @Override // defpackage.AbstractC0889x0.a
        public final void c(AbstractC0889x0 abstractC0889x0) {
            this.a.c(abstractC0889x0);
            U1 u1 = U1.this;
            if (u1.x != null) {
                u1.m.getDecorView().removeCallbacks(u1.y);
            }
            if (u1.w != null) {
                C0099ay c0099ay = u1.z;
                if (c0099ay != null) {
                    c0099ay.b();
                }
                C0099ay c0099ayA = Fx.a(u1.w);
                c0099ayA.a(0.0f);
                u1.z = c0099ayA;
                c0099ayA.d(new a());
            }
            O1 o1 = u1.o;
            if (o1 != null) {
                o1.onSupportActionModeFinished(u1.v);
            }
            u1.v = null;
            Fx.E(u1.C);
            u1.b0();
        }

        @Override // defpackage.AbstractC0889x0.a
        public final boolean d(AbstractC0889x0 abstractC0889x0, androidx.appcompat.view.menu.f fVar) {
            return this.a.d(abstractC0889x0, fVar);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class g {
        public static void a(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        public static void b(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class h {
        public static String a(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class i {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static C0228ek b(Configuration configuration) {
            return C0228ek.c(configuration.getLocales().toLanguageTags());
        }

        public static void c(C0228ek c0228ek) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c0228ek.a.a()));
        }

        public static void d(Configuration configuration, C0228ek c0228ek) {
            configuration.setLocales(LocaleList.forLanguageTags(c0228ek.a.a()));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static class j {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.window.OnBackInvokedCallback, b2] */
        public static OnBackInvokedCallback b(Object obj, final U1 u1) {
            u1.getClass();
            ?? r0 = new OnBackInvokedCallback() { // from class: b2
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    u1.V();
                }
            };
            C0280g0.f(obj).registerOnBackInvokedCallback(1000000, r0);
            return r0;
        }

        public static void c(Object obj, Object obj2) {
            C0280g0.f(obj).unregisterOnBackInvokedCallback(X.b(obj2));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class l extends m {
        public final PowerManager c;

        public l(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // U1.m
        public final IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // U1.m
        public final int c() {
            return (Build.VERSION.SDK_INT < 21 || !this.c.isPowerSaveMode()) ? 1 : 2;
        }

        @Override // U1.m
        public final void d() throws IllegalAccessException {
            U1.this.F(true, true);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public abstract class m {
        public a a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                m.this.d();
            }
        }

        public m() {
        }

        public final void a() {
            a aVar = this.a;
            if (aVar != null) {
                try {
                    U1.this.l.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            U1.this.l.registerReceiver(this.a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class n extends m {
        public final Jw c;

        public n(Jw jw) {
            super();
            this.c = jw;
        }

        @Override // U1.m
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0030  */
        @Override // U1.m
        public final int c() {
            Location lastKnownLocation;
            boolean z;
            long j;
            Jw jw = this.c;
            Jw.a aVar = jw.c;
            if (aVar.b > System.currentTimeMillis()) {
                z = aVar.a;
            } else {
                Context context = jw.a;
                int iH = C0509mf.h(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation2 = null;
                LocationManager locationManager = jw.b;
                if (iH == 0) {
                    try {
                        if (locationManager.isProviderEnabled("network")) {
                            lastKnownLocation = locationManager.getLastKnownLocation("network");
                        } else {
                            lastKnownLocation = null;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    lastKnownLocation = null;
                }
                if (C0509mf.h(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (lastKnownLocation2 == null || lastKnownLocation == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > lastKnownLocation.getTime()) {
                    lastKnownLocation = lastKnownLocation2;
                }
                z = false;
                if (lastKnownLocation != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (Iw.d == null) {
                        Iw.d = new Iw();
                    }
                    Iw iw = Iw.d;
                    iw.a(jCurrentTimeMillis - 86400000, lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude());
                    iw.a(jCurrentTimeMillis, lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude());
                    z = iw.c == 1;
                    long j2 = iw.b;
                    long j3 = iw.a;
                    iw.a(jCurrentTimeMillis + 86400000, lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude());
                    long j4 = iw.b;
                    if (j2 == -1 || j3 == -1) {
                        j = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis <= j3) {
                            j4 = jCurrentTimeMillis > j2 ? j3 : j2;
                        }
                        j = j4 + 60000;
                    }
                    aVar.a = z;
                    aVar.b = j;
                } else {
                    int i = Calendar.getInstance().get(11);
                    if (i < 6 || i >= 22) {
                        z = true;
                    }
                }
            }
            return z ? 2 : 1;
        }

        @Override // U1.m
        public final void d() throws IllegalAccessException {
            U1.this.F(true, true);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class o extends ContentFrameLayout {
        public o(Ea ea) {
            super(ea, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return U1.this.M(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                    U1 u1 = U1.this;
                    u1.K(u1.S(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i) {
            setBackgroundDrawable(C0548ni.s(getContext(), i));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public static final class p {
        public final int a;
        public int b;
        public int c;
        public int d;
        public o e;
        public View f;
        public View g;
        public androidx.appcompat.view.menu.f h;
        public androidx.appcompat.view.menu.d i;
        public Ea j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n = false;
        public boolean o;
        public Bundle p;

        public p(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public final class q implements androidx.appcompat.view.menu.j.a {
        public q() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z) {
            p pVar;
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            int i = 0;
            boolean z2 = fVarK != fVar;
            if (z2) {
                fVar = fVarK;
            }
            U1 u1 = U1.this;
            p[] pVarArr = u1.N;
            int length = pVarArr != null ? pVarArr.length : 0;
            while (true) {
                if (i < length) {
                    pVar = pVarArr[i];
                    if (pVar != null && pVar.h == fVar) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    pVar = null;
                    break;
                }
            }
            if (pVar != null) {
                if (!z2) {
                    u1.K(pVar, z);
                } else {
                    u1.I(pVar.a, pVar, fVarK);
                    u1.K(pVar, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            Window.Callback callback;
            if (fVar != fVar.k()) {
                return true;
            }
            U1 u1 = U1.this;
            if (!u1.H || (callback = u1.m.getCallback()) == null || u1.S) {
                return true;
            }
            callback.onMenuOpened(108, fVar);
            return true;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        boolean z = i2 < 21;
        l0 = z;
        m0 = new int[]{R.attr.windowBackground};
        n0 = !"robolectric".equals(Build.FINGERPRINT);
        o0 = i2 >= 17;
        if (!z || p0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        p0 = true;
    }

    public U1(Context context, Window window, O1 o1, Object obj) {
        Ms<String, Integer> ms;
        Integer orDefault;
        androidx.appcompat.app.e eVar;
        this.U = -100;
        this.l = context;
        this.o = o1;
        this.k = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof androidx.appcompat.app.e) {
                        eVar = (androidx.appcompat.app.e) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                eVar = null;
                break;
            }
            if (eVar != null) {
                this.U = eVar.getDelegate().i();
            }
        }
        if (this.U == -100 && (orDefault = (ms = k0).getOrDefault(this.k.getClass().getName(), null)) != null) {
            this.U = orDefault.intValue();
            ms.remove(this.k.getClass().getName());
        }
        if (window != null) {
            G(window);
        }
        C0210e2.d();
    }

    public static C0228ek H(Context context) {
        C0228ek c0228ek;
        C0228ek c0228ekC;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 || (c0228ek = T1.d) == null) {
            return null;
        }
        C0228ek c0228ekR = R(context.getApplicationContext().getResources().getConfiguration());
        int i3 = 0;
        InterfaceC0300gk interfaceC0300gk = c0228ek.a;
        if (i2 < 24) {
            c0228ekC = interfaceC0300gk.isEmpty() ? C0228ek.b : C0228ek.c(interfaceC0300gk.get(0).toString());
        } else if (interfaceC0300gk.isEmpty()) {
            c0228ekC = C0228ek.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (i3 < c0228ekR.a.size() + interfaceC0300gk.size()) {
                Locale locale = i3 < interfaceC0300gk.size() ? interfaceC0300gk.get(i3) : c0228ekR.a.get(i3 - interfaceC0300gk.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i3++;
            }
            c0228ekC = C0228ek.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
        }
        return c0228ekC.a.isEmpty() ? c0228ekR : c0228ekC;
    }

    public static Configuration L(Context context, int i2, C0228ek c0228ek, Configuration configuration, boolean z) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 != 2) {
            i3 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i3 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (c0228ek != null) {
            Z(configuration2, c0228ek);
        }
        return configuration2;
    }

    public static C0228ek R(Configuration configuration) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            return i.b(configuration);
        }
        return i2 >= 21 ? C0228ek.c(h.a(configuration.locale)) : C0228ek.a(configuration.locale);
    }

    public static void Z(Configuration configuration, C0228ek c0228ek) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            i.d(configuration, c0228ek);
        } else if (i2 < 17) {
            configuration.locale = c0228ek.a.get(0);
        } else {
            g.b(configuration, c0228ek.a.get(0));
            g.a(configuration, c0228ek.a.get(0));
        }
    }

    @Override // defpackage.T1
    public final void B(Toolbar toolbar) {
        Object obj = this.k;
        if (obj instanceof Activity) {
            T();
            AbstractC0709s0 abstractC0709s0 = this.p;
            if (abstractC0709s0 instanceof Oy) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.q = null;
            if (abstractC0709s0 != null) {
                abstractC0709s0.i();
            }
            this.p = null;
            if (toolbar != null) {
                C0276fw c0276fw = new C0276fw(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.r, this.n);
                this.p = c0276fw;
                this.n.c = c0276fw.c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.n.c = null;
            }
            m();
        }
    }

    @Override // defpackage.T1
    public final void C(int i2) {
        this.V = i2;
    }

    @Override // defpackage.T1
    public final void D(CharSequence charSequence) {
        this.r = charSequence;
        InterfaceC0577ob interfaceC0577ob = this.s;
        if (interfaceC0577ob != null) {
            interfaceC0577ob.setWindowTitle(charSequence);
            return;
        }
        AbstractC0709s0 abstractC0709s0 = this.p;
        if (abstractC0709s0 != null) {
            abstractC0709s0.s(charSequence);
            return;
        }
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // defpackage.T1
    public final AbstractC0889x0 E(AbstractC0889x0.a aVar) {
        AbstractC0889x0 abstractC0889x0OnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC0889x0 abstractC0889x0 = this.v;
        if (abstractC0889x0 != null) {
            abstractC0889x0.c();
        }
        f fVar = new f(aVar);
        T();
        AbstractC0709s0 abstractC0709s0 = this.p;
        O1 o1 = this.o;
        if (abstractC0709s0 != null) {
            AbstractC0889x0 abstractC0889x0T = abstractC0709s0.t(fVar);
            this.v = abstractC0889x0T;
            if (abstractC0889x0T != null && o1 != null) {
                o1.onSupportActionModeStarted(abstractC0889x0T);
            }
        }
        if (this.v == null) {
            C0099ay c0099ay = this.z;
            if (c0099ay != null) {
                c0099ay.b();
            }
            AbstractC0889x0 abstractC0889x1 = this.v;
            if (abstractC0889x1 != null) {
                abstractC0889x1.c();
            }
            if (o1 == null || this.S) {
                abstractC0889x0OnWindowStartingSupportActionMode = null;
            } else {
                try {
                    abstractC0889x0OnWindowStartingSupportActionMode = o1.onWindowStartingSupportActionMode(fVar);
                } catch (AbstractMethodError unused) {
                    abstractC0889x0OnWindowStartingSupportActionMode = null;
                }
            }
            if (abstractC0889x0OnWindowStartingSupportActionMode != null) {
                this.v = abstractC0889x0OnWindowStartingSupportActionMode;
            } else {
                if (this.w == null) {
                    boolean z = this.K;
                    Context context = this.l;
                    if (z) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(2130968587, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            Ea ea = new Ea(context, 0);
                            ea.getTheme().setTo(themeNewTheme);
                            context = ea;
                        }
                        this.w = new ActionBarContextView(context, null);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, 2130968602);
                        this.x = popupWindow;
                        C0305gp.b(popupWindow, 2);
                        this.x.setContentView(this.w);
                        this.x.setWidth(-1);
                        context.getTheme().resolveAttribute(2130968581, typedValue, true);
                        this.w.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.x.setHeight(-2);
                        this.y = new Y1(this);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.C.findViewById(2131296354);
                        if (viewStubCompat != null) {
                            T();
                            AbstractC0709s0 abstractC0709s1 = this.p;
                            Context contextE = abstractC0709s1 != null ? abstractC0709s1.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.w = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.w != null) {
                    C0099ay c0099ay2 = this.z;
                    if (c0099ay2 != null) {
                        c0099ay2.b();
                    }
                    this.w.h();
                    C0774tt c0774tt = new C0774tt(this.w.getContext(), this.w, fVar);
                    if (fVar.a.d(c0774tt, c0774tt.i)) {
                        c0774tt.i();
                        this.w.f(c0774tt);
                        this.v = c0774tt;
                        if (this.B && (viewGroup = this.C) != null && Fx.t(viewGroup)) {
                            this.w.setAlpha(0.0f);
                            C0099ay c0099ayA = Fx.a(this.w);
                            c0099ayA.a(1.0f);
                            this.z = c0099ayA;
                            c0099ayA.d(new Z1(this));
                        } else {
                            this.w.setAlpha(1.0f);
                            this.w.setVisibility(0);
                            if (this.w.getParent() instanceof View) {
                                Fx.E((View) this.w.getParent());
                            }
                        }
                        if (this.x != null) {
                            this.m.getDecorView().post(this.y);
                        }
                    } else {
                        this.v = null;
                    }
                }
            }
            AbstractC0889x0 abstractC0889x2 = this.v;
            if (abstractC0889x2 != null && o1 != null) {
                o1.onSupportActionModeStarted(abstractC0889x2);
            }
            b0();
            this.v = this.v;
        }
        b0();
        return this.v;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x021e  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F(boolean z, boolean z2) throws IllegalAccessException {
        int i2;
        boolean z3;
        int i3;
        C0228ek c0228ek;
        boolean z4;
        boolean z5;
        Map map;
        boolean z6;
        Object obj;
        Object obj2;
        Object obj3;
        int i4;
        if (this.S) {
            return false;
        }
        int i5 = this.U;
        if (i5 == -100) {
            i5 = T1.c;
        }
        int i6 = i5;
        Context context = this.l;
        int iU = U(context, i6);
        int i7 = Build.VERSION.SDK_INT;
        C0228ek c0228ekH = i7 < 33 ? H(context) : null;
        if (!z2 && c0228ekH != null) {
            c0228ekH = R(context.getResources().getConfiguration());
        }
        Configuration configurationL = L(context, iU, c0228ekH, null, false);
        boolean z7 = this.X;
        Object obj4 = this.k;
        if (z7 || !(obj4 instanceof Activity)) {
            this.X = true;
            i2 = this.W;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
            } else {
                if (i7 >= 29) {
                    i4 = 269221888;
                } else {
                    i4 = i7 >= 24 ? 786432 : 0;
                }
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i4);
                    if (activityInfo != null) {
                        this.W = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.W = 0;
                }
                this.X = true;
                i2 = this.W;
            }
        }
        Configuration configuration = this.T;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i8 = configuration.uiMode & 48;
        int i9 = configurationL.uiMode & 48;
        C0228ek c0228ekR = R(configuration);
        C0228ek c0228ekR2 = c0228ekH == null ? null : R(configurationL);
        int i10 = i8 != i9 ? 512 : 0;
        if (c0228ekR2 != null && !c0228ekR.equals(c0228ekR2)) {
            i10 = Build.VERSION.SDK_INT >= 17 ? i10 | 8196 : i10 | 4;
        }
        if (((i2 ^ (-1)) & i10) != 0 && z && this.Q && ((n0 || this.R) && (obj4 instanceof Activity))) {
            Activity activity = (Activity) obj4;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new RunnableC0961z0(activity, 0));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i10 == 0) {
            i3 = i6;
            c0228ek = c0228ekR2;
            z4 = z3;
        } else {
            boolean z8 = (i2 & i10) == i10;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i9;
            if (c0228ekR2 != null) {
                Z(configuration2, c0228ekR2);
            }
            resources.updateConfiguration(configuration2, null);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 26 || i11 >= 28) {
                i3 = i6;
                c0228ek = c0228ekR2;
            } else if (i11 >= 24) {
                if (!Zq.h) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        Zq.g = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e2) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
                    }
                    Zq.h = true;
                }
                Field field = Zq.g;
                if (field != null) {
                    try {
                        obj2 = field.get(resources);
                    } catch (IllegalAccessException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        if (!Zq.b) {
                            try {
                                Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                Zq.a = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e4) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
                            }
                            Zq.b = true;
                        }
                        Field field2 = Zq.a;
                        if (field2 != null) {
                            try {
                                obj3 = field2.get(obj2);
                            } catch (IllegalAccessException e5) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                                obj3 = null;
                            }
                        } else {
                            obj3 = null;
                        }
                        if (obj3 != null) {
                            Zq.a(obj3);
                        }
                    }
                }
                i3 = i6;
                c0228ek = c0228ekR2;
            } else {
                i3 = i6;
                c0228ek = c0228ekR2;
                if (i11 >= 23) {
                    if (!Zq.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            Zq.a = declaredField3;
                            z6 = true;
                            try {
                                declaredField3.setAccessible(true);
                            } catch (NoSuchFieldException e6) {
                                e = e6;
                                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
                            }
                        } catch (NoSuchFieldException e7) {
                            e = e7;
                            z6 = true;
                        }
                        Zq.b = z6;
                    }
                    Field field3 = Zq.a;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e8) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e8);
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        Zq.a(obj);
                    }
                } else if (i11 >= 21) {
                    if (!Zq.b) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            Zq.a = declaredField4;
                            z5 = true;
                            try {
                                declaredField4.setAccessible(true);
                            } catch (NoSuchFieldException e9) {
                                e = e9;
                                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e);
                            }
                        } catch (NoSuchFieldException e10) {
                            e = e10;
                            z5 = true;
                        }
                        Zq.b = z5;
                    }
                    Field field4 = Zq.a;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
                            map = null;
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i12 = this.V;
            if (i12 != 0) {
                context.setTheme(i12);
                if (Build.VERSION.SDK_INT >= 23) {
                    context.getTheme().applyStyle(this.V, true);
                }
            }
            if (z8 && (obj4 instanceof Activity)) {
                Activity activity2 = (Activity) obj4;
                if (activity2 instanceof Cj) {
                    if (((Cj) activity2).getLifecycle().b().a(androidx.lifecycle.c.EnumC0027c.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.R && !this.S) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
            z4 = true;
        }
        if (z4 && (obj4 instanceof androidx.appcompat.app.e)) {
            if ((i10 & 512) != 0) {
                ((androidx.appcompat.app.e) obj4).onNightModeChanged(iU);
            }
            if ((i10 & 4) != 0) {
                ((androidx.appcompat.app.e) obj4).onLocalesChanged(c0228ekH);
            }
        }
        if (z4 && c0228ek != null) {
            C0228ek c0228ekR3 = R(context.getResources().getConfiguration());
            if (Build.VERSION.SDK_INT >= 24) {
                i.c(c0228ekR3);
            } else {
                Locale.setDefault(c0228ekR3.a.get(0));
            }
        }
        if (i3 == 0) {
            Q(context).e();
        } else {
            n nVar = this.Y;
            if (nVar != null) {
                nVar.a();
            }
        }
        if (i3 == 3) {
            if (this.Z == null) {
                this.Z = new l(context);
            }
            this.Z.e();
        } else {
            l lVar = this.Z;
            if (lVar != null) {
                lVar.a();
            }
        }
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    public final void G(Window window) {
        Drawable drawableG;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.m != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof k) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        k kVar = new k(callback);
        this.n = kVar;
        window.setCallback(kVar);
        Context context = this.l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, m0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableG = null;
        } else {
            C0210e2 c0210e2A = C0210e2.a();
            synchronized (c0210e2A) {
                drawableG = c0210e2A.a.g(context, resourceId, true);
            }
        }
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.m = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.i0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.j0) != null) {
            j.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.j0 = null;
        }
        Object obj = this.k;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.i0 = j.a(activity);
            } else {
                this.i0 = null;
            }
        } else {
            this.i0 = null;
        }
        b0();
    }

    public final void I(int i2, p pVar, androidx.appcompat.view.menu.f fVar) {
        if (fVar == null) {
            if (pVar == null && i2 >= 0) {
                p[] pVarArr = this.N;
                if (i2 < pVarArr.length) {
                    pVar = pVarArr[i2];
                }
            }
            if (pVar != null) {
                fVar = pVar.h;
            }
        }
        if ((pVar == null || pVar.m) && !this.S) {
            k kVar = this.n;
            Window.Callback callback = this.m.getCallback();
            kVar.getClass();
            try {
                kVar.f = true;
                callback.onPanelClosed(i2, fVar);
            } finally {
                kVar.f = false;
            }
        }
    }

    public final void J(androidx.appcompat.view.menu.f fVar) {
        if (this.M) {
            return;
        }
        this.M = true;
        this.s.k();
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !this.S) {
            callback.onPanelClosed(108, fVar);
        }
        this.M = false;
    }

    public final void K(p pVar, boolean z) {
        o oVar;
        InterfaceC0577ob interfaceC0577ob;
        if (z && pVar.a == 0 && (interfaceC0577ob = this.s) != null && interfaceC0577ob.b()) {
            J(pVar.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.l.getSystemService("window");
        if (windowManager != null && pVar.m && (oVar = pVar.e) != null) {
            windowManager.removeView(oVar);
            if (z) {
                I(pVar.a, pVar, null);
            }
        }
        pVar.k = false;
        pVar.l = false;
        pVar.m = false;
        pVar.f = null;
        pVar.n = true;
        if (this.O == pVar) {
            this.O = null;
        }
        if (pVar.a == 0) {
            b0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    public final boolean M(KeyEvent keyEvent) {
        View decorView;
        boolean zF;
        boolean zY;
        Object obj = this.k;
        if (((obj instanceof C0585oj.a) || (obj instanceof DialogC0175d2)) && (decorView = this.m.getDecorView()) != null && C0585oj.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            k kVar = this.n;
            Window.Callback callback = this.m.getCallback();
            kVar.getClass();
            try {
                kVar.e = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                kVar.e = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                kVar.e = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.P = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                p pVarS = S(0);
                if (pVarS.m) {
                    return true;
                }
                Y(pVarS, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.v != null) {
                    return true;
                }
                p pVarS2 = S(0);
                InterfaceC0577ob interfaceC0577ob = this.s;
                Context context = this.l;
                if (interfaceC0577ob == null || !interfaceC0577ob.h() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    boolean z = pVarS2.m;
                    if (z || pVarS2.l) {
                        K(pVarS2, true);
                        zF = z;
                    } else if (pVarS2.k) {
                        if (pVarS2.o) {
                            pVarS2.k = false;
                            zY = Y(pVarS2, keyEvent);
                        } else {
                            zY = true;
                        }
                        if (zY) {
                            W(pVarS2, keyEvent);
                            zF = true;
                        } else {
                            zF = false;
                        }
                    } else {
                        zF = false;
                    }
                } else if (this.s.b()) {
                    zF = this.s.f();
                } else if (this.S || !Y(pVarS2, keyEvent)) {
                    zF = false;
                } else {
                    zF = this.s.g();
                }
                if (!zF) {
                    return true;
                }
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager != null) {
                    audioManager.playSoundEffect(0);
                    return true;
                }
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                return true;
            }
        } else if (V()) {
            return true;
        }
        return false;
    }

    public final void N(int i2) {
        p pVarS = S(i2);
        if (pVarS.h != null) {
            Bundle bundle = new Bundle();
            pVarS.h.t(bundle);
            if (bundle.size() > 0) {
                pVarS.p = bundle;
            }
            pVarS.h.x();
            pVarS.h.clear();
        }
        pVarS.o = true;
        pVarS.n = true;
        if ((i2 == 108 || i2 == 0) && this.s != null) {
            p pVarS2 = S(0);
            pVarS2.k = false;
            Y(pVarS2, null);
        }
    }

    public final void O() {
        ViewGroup viewGroup;
        int i2 = 0;
        if (this.B) {
            return;
        }
        int[] iArr = C0664qq.j;
        Context context = this.l;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            w(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            w(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            w(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            w(10);
        }
        this.K = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        P();
        this.m.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.L) {
            viewGroup = this.J ? (ViewGroup) layoutInflaterFrom.inflate(2131492886, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(2131492885, (ViewGroup) null);
        } else if (this.K) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(2131492876, (ViewGroup) null);
            this.I = false;
            this.H = false;
        } else if (this.H) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(2130968587, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new Ea(context, typedValue.resourceId) : context).inflate(2131492887, (ViewGroup) null);
            InterfaceC0577ob interfaceC0577ob = (InterfaceC0577ob) viewGroup.findViewById(2131296474);
            this.s = interfaceC0577ob;
            interfaceC0577ob.setWindowCallback(this.m.getCallback());
            if (this.I) {
                this.s.j(109);
            }
            if (this.F) {
                this.s.j(2);
            }
            if (this.G) {
                this.s.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H + ", windowActionBarOverlay: " + this.I + ", android:windowIsFloating: " + this.K + ", windowActionModeOverlay: " + this.J + ", windowNoTitle: " + this.L + " }");
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            Fx.M(viewGroup, new V1(i2, this));
        } else if (viewGroup instanceof androidx.appcompat.widget.b) {
            ((androidx.appcompat.widget.b) viewGroup).setOnFitSystemWindowsListener(new W1(this));
        }
        if (this.s == null) {
            this.D = (TextView) viewGroup.findViewById(2131296901);
        }
        Method method = C0456ky.a;
        if (i3 >= 16) {
            try {
                Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                if (!method2.isAccessible()) {
                    method2.setAccessible(true);
                }
                method2.invoke(viewGroup, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(2131296311);
        ViewGroup viewGroup2 = (ViewGroup) this.m.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.m.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new X1(this));
        this.C = viewGroup;
        Object obj = this.k;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.r;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0577ob interfaceC0577ob2 = this.s;
            if (interfaceC0577ob2 != null) {
                interfaceC0577ob2.setWindowTitle(title);
            } else {
                AbstractC0709s0 abstractC0709s0 = this.p;
                if (abstractC0709s0 != null) {
                    abstractC0709s0.s(title);
                } else {
                    TextView textView = this.D;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.C.findViewById(R.id.content);
        View decorView = this.m.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (Fx.t(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(ByteOps.ISHR)) {
            typedArrayObtainStyledAttributes2.getValue(ByteOps.ISHR, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(ByteOps.LSHL)) {
            typedArrayObtainStyledAttributes2.getValue(ByteOps.LSHL, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.B = true;
        p pVarS = S(0);
        if (this.S || pVarS.h != null) {
            return;
        }
        this.b0 |= 4096;
        if (this.a0) {
            return;
        }
        Fx.z(this.m.getDecorView(), this.c0);
        this.a0 = true;
    }

    public final void P() {
        if (this.m == null) {
            Object obj = this.k;
            if (obj instanceof Activity) {
                G(((Activity) obj).getWindow());
            }
        }
        if (this.m == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final m Q(Context context) {
        if (this.Y == null) {
            if (Jw.d == null) {
                Context applicationContext = context.getApplicationContext();
                Jw.d = new Jw(applicationContext, (LocationManager) applicationContext.getSystemService(SensorInfo.PROP_LOCATION));
            }
            this.Y = new n(Jw.d);
        }
        return this.Y;
    }

    public final p S(int i2) {
        p[] pVarArr = this.N;
        if (pVarArr == null || pVarArr.length <= i2) {
            p[] pVarArr2 = new p[i2 + 1];
            if (pVarArr != null) {
                System.arraycopy(pVarArr, 0, pVarArr2, 0, pVarArr.length);
            }
            this.N = pVarArr2;
            pVarArr = pVarArr2;
        }
        p pVar = pVarArr[i2];
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(i2);
        pVarArr[i2] = pVar2;
        return pVar2;
    }

    public final void T() {
        O();
        if (this.H && this.p == null) {
            Object obj = this.k;
            if (obj instanceof Activity) {
                this.p = new Oy((Activity) obj, this.I);
            } else if (obj instanceof Dialog) {
                this.p = new Oy((Dialog) obj);
            }
            AbstractC0709s0 abstractC0709s0 = this.p;
            if (abstractC0709s0 != null) {
                abstractC0709s0.m(this.d0);
            }
        }
    }

    public final int U(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return Q(context).c();
                }
                return -1;
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.Z == null) {
                    this.Z = new l(context);
                }
                return this.Z.c();
            }
        }
        return i2;
    }

    public final boolean V() {
        boolean z = this.P;
        this.P = false;
        p pVarS = S(0);
        if (pVarS.m) {
            if (!z) {
                K(pVarS, true);
            }
            return true;
        }
        AbstractC0889x0 abstractC0889x0 = this.v;
        if (abstractC0889x0 != null) {
            abstractC0889x0.c();
            return true;
        }
        T();
        AbstractC0709s0 abstractC0709s0 = this.p;
        return abstractC0709s0 != null && abstractC0709s0.b();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        if (r3.g.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(p pVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (pVar.m || this.S) {
            return;
        }
        int i3 = pVar.a;
        Context context = this.l;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, pVar.h)) {
            K(pVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && Y(pVar, keyEvent)) {
            o oVar = pVar.e;
            if (oVar != null && !pVar.n) {
                View view = pVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                pVar.l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = pVar.c;
                layoutParams2.windowAnimations = pVar.d;
                windowManager.addView(pVar.e, layoutParams2);
                pVar.m = true;
                if (i3 == 0) {
                    b0();
                }
            }
            if (oVar == null) {
                T();
                AbstractC0709s0 abstractC0709s0 = this.p;
                Context contextE = abstractC0709s0 != null ? abstractC0709s0.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(2130968580, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                }
                themeNewTheme.resolveAttribute(2130969475, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    themeNewTheme.applyStyle(i5, true);
                } else {
                    themeNewTheme.applyStyle(2131886647, true);
                }
                Ea ea = new Ea(context, 0);
                ea.getTheme().setTo(themeNewTheme);
                pVar.j = ea;
                TypedArray typedArrayObtainStyledAttributes = ea.obtainStyledAttributes(C0664qq.j);
                pVar.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                pVar.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                pVar.e = new o(pVar.j);
                pVar.c = 81;
            } else if (pVar.n && oVar.getChildCount() > 0) {
                pVar.e.removeAllViews();
            }
            View view2 = pVar.g;
            if (view2 == null) {
                if (pVar.h != null) {
                    if (this.u == null) {
                        this.u = new q();
                    }
                    q qVar = this.u;
                    if (pVar.i == null) {
                        androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(pVar.j);
                        pVar.i = dVar;
                        dVar.f = qVar;
                        androidx.appcompat.view.menu.f fVar = pVar.h;
                        fVar.b(dVar, fVar.a);
                    }
                    androidx.appcompat.view.menu.d dVar2 = pVar.i;
                    o oVar2 = pVar.e;
                    if (dVar2.e == null) {
                        dVar2.e = (ExpandedMenuView) dVar2.c.inflate(2131492877, (ViewGroup) oVar2, false);
                        if (dVar2.g == null) {
                            dVar2.g = dVar2.new a();
                        }
                        dVar2.e.setAdapter((ListAdapter) dVar2.g);
                        dVar2.e.setOnItemClickListener(dVar2);
                    }
                    ExpandedMenuView expandedMenuView = dVar2.e;
                    pVar.f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                }
                pVar.n = true;
                return;
            }
            pVar.f = view2;
            if (pVar.f != null) {
                if (pVar.g == null) {
                    androidx.appcompat.view.menu.d dVar3 = pVar.i;
                    if (dVar3.g == null) {
                        dVar3.g = dVar3.new a();
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = pVar.f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                pVar.e.setBackgroundResource(pVar.b);
                ViewParent parent = pVar.f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(pVar.f);
                }
                pVar.e.addView(pVar.f, layoutParams3);
                if (!pVar.f.hasFocus()) {
                    pVar.f.requestFocus();
                }
            }
            pVar.n = true;
            return;
            i2 = -2;
            pVar.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = pVar.c;
            layoutParams4.windowAnimations = pVar.d;
            windowManager.addView(pVar.e, layoutParams4);
            pVar.m = true;
            if (i3 == 0) {
                b0();
            }
        }
    }

    public final boolean X(p pVar, int i2, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((pVar.k || Y(pVar, keyEvent)) && (fVar = pVar.h) != null) {
            return fVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    public final boolean Y(p pVar, KeyEvent keyEvent) {
        InterfaceC0577ob interfaceC0577ob;
        InterfaceC0577ob interfaceC0577ob2;
        Resources.Theme themeNewTheme;
        InterfaceC0577ob interfaceC0577ob3;
        InterfaceC0577ob interfaceC0577ob4;
        if (this.S) {
            return false;
        }
        if (pVar.k) {
            return true;
        }
        p pVar2 = this.O;
        if (pVar2 != null && pVar2 != pVar) {
            K(pVar2, false);
        }
        Window.Callback callback = this.m.getCallback();
        int i2 = pVar.a;
        if (callback != null) {
            pVar.g = callback.onCreatePanelView(i2);
        }
        boolean z = i2 == 0 || i2 == 108;
        if (z && (interfaceC0577ob4 = this.s) != null) {
            interfaceC0577ob4.d();
        }
        if (pVar.g == null && (!z || !(this.p instanceof C0276fw))) {
            androidx.appcompat.view.menu.f fVar = pVar.h;
            if (fVar == null || pVar.o) {
                if (fVar == null) {
                    Context context = this.l;
                    if ((i2 == 0 || i2 == 108) && this.s != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(2130968587, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(2130968588, typedValue, true);
                        } else {
                            theme.resolveAttribute(2130968588, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            Ea ea = new Ea(context, 0);
                            ea.getTheme().setTo(themeNewTheme);
                            context = ea;
                        }
                    }
                    androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(context);
                    fVar2.e = this;
                    androidx.appcompat.view.menu.f fVar3 = pVar.h;
                    if (fVar2 != fVar3) {
                        if (fVar3 != null) {
                            fVar3.r(pVar.i);
                        }
                        pVar.h = fVar2;
                        androidx.appcompat.view.menu.d dVar = pVar.i;
                        if (dVar != null) {
                            fVar2.b(dVar, fVar2.a);
                        }
                    }
                    if (pVar.h == null) {
                        return false;
                    }
                }
                if (z && (interfaceC0577ob2 = this.s) != null) {
                    if (this.t == null) {
                        this.t = new e();
                    }
                    interfaceC0577ob2.a(pVar.h, this.t);
                }
                pVar.h.x();
                if (!callback.onCreatePanelMenu(i2, pVar.h)) {
                    androidx.appcompat.view.menu.f fVar4 = pVar.h;
                    if (fVar4 != null) {
                        if (fVar4 != null) {
                            fVar4.r(pVar.i);
                        }
                        pVar.h = null;
                    }
                    if (z && (interfaceC0577ob = this.s) != null) {
                        interfaceC0577ob.a(null, this.t);
                    }
                    return false;
                }
                pVar.o = false;
            }
            pVar.h.x();
            Bundle bundle = pVar.p;
            if (bundle != null) {
                pVar.h.s(bundle);
                pVar.p = null;
            }
            if (!callback.onPreparePanel(0, pVar.g, pVar.h)) {
                if (z && (interfaceC0577ob3 = this.s) != null) {
                    interfaceC0577ob3.a(null, this.t);
                }
                pVar.h.w();
                return false;
            }
            pVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            pVar.h.w();
        }
        pVar.k = true;
        pVar.l = false;
        this.O = pVar;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
        p pVar;
        Window.Callback callback = this.m.getCallback();
        if (callback != null && !this.S) {
            androidx.appcompat.view.menu.f fVarK = fVar.k();
            p[] pVarArr = this.N;
            int length = pVarArr != null ? pVarArr.length : 0;
            for (int i2 = 0; i2 < length; i2++) {
                pVar = pVarArr[i2];
                if (pVar != null && pVar.h == fVarK) {
                    if (pVar != null) {
                        return callback.onMenuItemSelected(pVar.a, menuItem);
                    }
                }
            }
            pVar = null;
            if (pVar != null) {
                return callback.onMenuItemSelected(pVar.a, menuItem);
            }
        }
        return false;
    }

    public final void a0() {
        if (this.B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f fVar) {
        InterfaceC0577ob interfaceC0577ob = this.s;
        if (interfaceC0577ob == null || !interfaceC0577ob.h() || (ViewConfiguration.get(this.l).hasPermanentMenuKey() && !this.s.e())) {
            p pVarS = S(0);
            pVarS.n = true;
            K(pVarS, false);
            W(pVarS, null);
            return;
        }
        Window.Callback callback = this.m.getCallback();
        if (this.s.b()) {
            this.s.f();
            if (this.S) {
                return;
            }
            callback.onPanelClosed(108, S(0).h);
            return;
        }
        if (callback == null || this.S) {
            return;
        }
        if (this.a0 && (1 & this.b0) != 0) {
            View decorView = this.m.getDecorView();
            b bVar = this.c0;
            decorView.removeCallbacks(bVar);
            bVar.run();
        }
        p pVarS2 = S(0);
        androidx.appcompat.view.menu.f fVar2 = pVarS2.h;
        if (fVar2 == null || pVarS2.o || !callback.onPreparePanel(0, pVarS2.g, fVar2)) {
            return;
        }
        callback.onMenuOpened(108, pVarS2.h);
        this.s.g();
    }

    public final void b0() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.i0 != null && (S(0).m || this.v != null)) {
                z = true;
            }
            if (z && this.j0 == null) {
                this.j0 = j.b(this.i0, this);
            } else {
                if (z || (onBackInvokedCallback = this.j0) == null) {
                    return;
                }
                j.c(this.i0, onBackInvokedCallback);
            }
        }
    }

    @Override // defpackage.T1
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        O();
        ((ViewGroup) this.C.findViewById(R.id.content)).addView(view, layoutParams);
        this.n.a(this.m.getCallback());
    }

    public final int c0(Ty ty, Rect rect) {
        int iD;
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (ty != null) {
            iD = ty.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.w;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.w.getLayoutParams();
            if (this.w.isShown()) {
                if (this.e0 == null) {
                    this.e0 = new Rect();
                    this.f0 = new Rect();
                }
                Rect rect2 = this.e0;
                Rect rect3 = this.f0;
                if (ty == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(ty.b(), ty.d(), ty.c(), ty.a());
                }
                ViewGroup viewGroup = this.C;
                Method method = C0456ky.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect2, rect3);
                    } catch (Exception unused) {
                    }
                }
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                Ty tyQ = Fx.q(this.C);
                int iB = tyQ == null ? 0 : tyQ.b();
                int iC = tyQ == null ? 0 : tyQ.c();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                Context context = this.l;
                if (i2 <= 0 || this.E != null) {
                    View view = this.E;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.E.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.E = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.C.addView(this.E, -1, layoutParams);
                }
                View view3 = this.E;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    View view4 = this.E;
                    view4.setBackgroundColor(((Build.VERSION.SDK_INT >= 16 ? Fx.d.g(view4) : 0) & 8192) != 0 ? Da.b(context, 2131099654) : Da.b(context, 2131099653));
                }
                if (!this.J && z3) {
                    iD = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.w.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.E;
        if (view5 != null) {
            view5.setVisibility(z ? 0 : 8);
        }
        return iD;
    }

    @Override // defpackage.T1
    public final boolean d() {
        return F(true, true);
    }

    @Override // defpackage.T1
    public final Context e(Context context) {
        this.Q = true;
        int i2 = this.U;
        if (i2 == -100) {
            i2 = T1.c;
        }
        int iU = U(context, i2);
        if (T1.n(context) && T1.n(context)) {
            if (!C0107b5.a()) {
                synchronized (T1.j) {
                    try {
                        C0228ek c0228ek = T1.d;
                        if (c0228ek == null) {
                            if (T1.e == null) {
                                T1.e = C0228ek.c(O2.b(context));
                            }
                            if (!T1.e.a.isEmpty()) {
                                T1.d = T1.e;
                            }
                        } else if (!c0228ek.equals(T1.e)) {
                            C0228ek c0228ek2 = T1.d;
                            T1.e = c0228ek2;
                            O2.a(context, c0228ek2.a.a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!T1.g) {
                T1.b.execute(new S1(context, 0));
            }
        }
        C0228ek c0228ekH = H(context);
        Configuration configuration = null;
        if (o0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(L(context, iU, c0228ekH, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof Ea) {
            try {
                ((Ea) context).a(L(context, iU, c0228ekH, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!n0) {
            return context;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 17) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (!configuration3.equals(configuration4)) {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f2 = configuration3.fontScale;
                    float f3 = configuration4.fontScale;
                    if (f2 != f3) {
                        configuration.fontScale = f3;
                    }
                    int i4 = configuration3.mcc;
                    int i5 = configuration4.mcc;
                    if (i4 != i5) {
                        configuration.mcc = i5;
                    }
                    int i6 = configuration3.mnc;
                    int i7 = configuration4.mnc;
                    if (i6 != i7) {
                        configuration.mnc = i7;
                    }
                    if (i3 >= 24) {
                        i.a(configuration3, configuration4, configuration);
                    } else if (!C0876wn.a(configuration3.locale, configuration4.locale)) {
                        configuration.locale = configuration4.locale;
                    }
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & 768;
                    int i27 = configuration4.screenLayout & 768;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    if (i3 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode |= configuration4.colorMode & 3;
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode |= configuration4.colorMode & 12;
                        }
                    }
                    int i28 = configuration3.uiMode & 15;
                    int i29 = configuration4.uiMode & 15;
                    if (i28 != i29) {
                        configuration.uiMode |= i29;
                    }
                    int i30 = configuration3.uiMode & 48;
                    int i31 = configuration4.uiMode & 48;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configuration3.screenWidthDp;
                    int i33 = configuration4.screenWidthDp;
                    if (i32 != i33) {
                        configuration.screenWidthDp = i33;
                    }
                    int i34 = configuration3.screenHeightDp;
                    int i35 = configuration4.screenHeightDp;
                    if (i34 != i35) {
                        configuration.screenHeightDp = i35;
                    }
                    int i36 = configuration3.smallestScreenWidthDp;
                    int i37 = configuration4.smallestScreenWidthDp;
                    if (i36 != i37) {
                        configuration.smallestScreenWidthDp = i37;
                    }
                    if (i3 >= 17 && configuration3.densityDpi != configuration4.densityDpi) {
                        configuration.densityDpi = configuration4.densityDpi;
                    }
                }
            }
        }
        Configuration configurationL = L(context, iU, c0228ekH, configuration, true);
        Ea ea = new Ea(context, 2131886659);
        ea.a(configurationL);
        try {
            if (context.getTheme() != null) {
                Yq.g.a(ea.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return ea;
    }

    @Override // defpackage.T1
    public final <T extends View> T f(int i2) {
        O();
        return (T) this.m.findViewById(i2);
    }

    @Override // defpackage.T1
    public final Context g() {
        return this.l;
    }

    @Override // defpackage.T1
    public final c h() {
        return new c();
    }

    @Override // defpackage.T1
    public final int i() {
        return this.U;
    }

    @Override // defpackage.T1
    public final MenuInflater j() {
        if (this.q == null) {
            T();
            AbstractC0709s0 abstractC0709s0 = this.p;
            this.q = new C0310gu(abstractC0709s0 != null ? abstractC0709s0.e() : this.l);
        }
        return this.q;
    }

    @Override // defpackage.T1
    public final AbstractC0709s0 k() {
        T();
        return this.p;
    }

    @Override // defpackage.T1
    public final void l() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.l);
        if (layoutInflaterFrom.getFactory() != null) {
            boolean z = layoutInflaterFrom.getFactory2() instanceof U1;
            return;
        }
        layoutInflaterFrom.setFactory2(this);
        if (Build.VERSION.SDK_INT < 21) {
            LayoutInflater.Factory factory = layoutInflaterFrom.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                C0836vj.a(layoutInflaterFrom, (LayoutInflater.Factory2) factory);
            } else {
                C0836vj.a(layoutInflaterFrom, this);
            }
        }
    }

    @Override // defpackage.T1
    public final void m() {
        if (this.p != null) {
            T();
            if (this.p.g()) {
                return;
            }
            this.b0 |= 1;
            if (this.a0) {
                return;
            }
            Fx.z(this.m.getDecorView(), this.c0);
            this.a0 = true;
        }
    }

    @Override // defpackage.T1
    public final void o(Configuration configuration) throws IllegalAccessException {
        if (this.H && this.B) {
            T();
            AbstractC0709s0 abstractC0709s0 = this.p;
            if (abstractC0709s0 != null) {
                abstractC0709s0.h();
            }
        }
        C0210e2 c0210e2A = C0210e2.a();
        Context context = this.l;
        synchronized (c0210e2A) {
            c0210e2A.a.l(context);
        }
        this.T = new Configuration(this.l.getResources().getConfiguration());
        F(false, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:191:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        View c0604p2;
        String string;
        boolean z2;
        XmlPullParser xmlPullParser;
        boolean zEquals;
        String attributeValue = str;
        byte b2 = 4;
        View view2 = null;
        if (this.g0 == null) {
            int[] iArr = C0664qq.j;
            Context context2 = this.l;
            String string2 = context2.obtainStyledAttributes(iArr).getString(116);
            if (string2 == null) {
                this.g0 = new C2();
            } else {
                try {
                    this.g0 = (C2) context2.getClassLoader().loadClass(string2).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.g0 = new C2();
                }
            }
        }
        boolean z3 = l0;
        if (z3) {
            if (this.h0 == null) {
                this.h0 = new V1(8);
            }
            V1 v1 = this.h0;
            v1.getClass();
            boolean z4 = attributeSet instanceof XmlPullParser;
            if (z4) {
                XmlPullParser xmlPullParser2 = (XmlPullParser) attributeSet;
                if (xmlPullParser2.getDepth() == 1) {
                    ArrayDeque arrayDeque = (ArrayDeque) v1.c;
                    while (true) {
                        if (arrayDeque.isEmpty()) {
                            xmlPullParser = null;
                            break;
                        }
                        xmlPullParser = (XmlPullParser) ((WeakReference) arrayDeque.peek()).get();
                        if (xmlPullParser != null) {
                            try {
                                if (xmlPullParser.getEventType() != 3 && xmlPullParser.getEventType() != 1) {
                                    break;
                                }
                            } catch (XmlPullParserException unused2) {
                                continue;
                            }
                        }
                        arrayDeque.pop();
                    }
                    arrayDeque.push(new WeakReference(xmlPullParser2));
                    if (xmlPullParser == null || xmlPullParser2 == xmlPullParser) {
                        zEquals = false;
                    } else {
                        try {
                            if (xmlPullParser.getEventType() == 2) {
                                zEquals = "include".equals(xmlPullParser.getName());
                            } else {
                                zEquals = false;
                            }
                        } catch (XmlPullParserException unused3) {
                        }
                    }
                    if (zEquals) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                if (!z4) {
                    ViewParent parent = (ViewParent) view;
                    if (parent != null) {
                        View decorView = this.m.getDecorView();
                        while (true) {
                            if (parent != null) {
                                if (parent != decorView && (parent instanceof View) && !Fx.s((View) parent)) {
                                    parent = parent.getParent();
                                }
                            }
                        }
                    }
                    z = false;
                } else if (((XmlPullParser) attributeSet).getDepth() <= 1) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        C2 c2 = this.g0;
        boolean zB = C0814ux.b();
        c2.getClass();
        Context context3 = (!z || view == 0) ? context : view.getContext();
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, C0664qq.z, 0, 0);
        int resourceId = z3 ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0 && (!(context3 instanceof Ea) || ((Ea) context3).a != resourceId)) {
            context3 = new Ea(context3, resourceId);
        }
        if (zB) {
            context3 = Tv.a(context3);
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (!attributeValue.equals("RatingBar")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case -1455429095:
                if (!attributeValue.equals("CheckedTextView")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case -1346021293:
                if (!attributeValue.equals("MultiAutoCompleteTextView")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            case -938935918:
                if (!attributeValue.equals("TextView")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case -937446323:
                if (!attributeValue.equals("ImageButton")) {
                    b2 = -1;
                }
                break;
            case -658531749:
                if (!attributeValue.equals("SeekBar")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            case -339785223:
                if (!attributeValue.equals("Spinner")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 776382189:
                if (!attributeValue.equals("RadioButton")) {
                    b2 = -1;
                } else {
                    b2 = 7;
                }
                break;
            case 799298502:
                if (!attributeValue.equals("ToggleButton")) {
                    b2 = -1;
                } else {
                    b2 = 8;
                }
                break;
            case 1125864064:
                if (!attributeValue.equals("ImageView")) {
                    b2 = -1;
                } else {
                    b2 = 9;
                }
                break;
            case 1413872058:
                if (!attributeValue.equals("AutoCompleteTextView")) {
                    b2 = -1;
                } else {
                    b2 = 10;
                }
                break;
            case 1601505219:
                if (!attributeValue.equals("CheckBox")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.BROKEN_CHAIN;
                }
                break;
            case 1666676343:
                if (!attributeValue.equals("EditText")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.ROOT_CA_EXPIRED;
                }
                break;
            case 2001146706:
                if (!attributeValue.equals("Button")) {
                    b2 = -1;
                } else {
                    b2 = CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                c0604p2 = new C0604p2(context3, attributeSet);
                break;
            case 1:
                c0604p2 = new P1(context3, attributeSet);
                break;
            case 2:
                c0604p2 = new C0460l2(context3, attributeSet);
                break;
            case 3:
                c0604p2 = c2.e(context3, attributeSet);
                break;
            case 4:
                c0604p2 = new C0354i2(context3, attributeSet);
                break;
            case 5:
                c0604p2 = new C0675r2(context3, attributeSet);
                break;
            case 6:
                c0604p2 = new C0783u2(context3, attributeSet);
                break;
            case 7:
                c0604p2 = c2.d(context3, attributeSet);
                break;
            case 8:
                c0604p2 = new B2(context3, attributeSet);
                break;
            case 9:
                c0604p2 = new C0424k2(context3, attributeSet, 0);
                break;
            case 10:
                c0604p2 = c2.a(context3, attributeSet);
                break;
            case 11:
                c0604p2 = c2.c(context3, attributeSet);
                break;
            case 12:
                c0604p2 = new C0246f2(context3, attributeSet);
                break;
            case 13:
                c0604p2 = c2.b(context3, attributeSet);
                break;
            default:
                c0604p2 = null;
                break;
        }
        if (c0604p2 == null && context != context3) {
            Object[] objArr = c2.a;
            if (attributeValue.equals("view")) {
                attributeValue = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = context3;
                objArr[1] = attributeSet;
                if (-1 == attributeValue.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = C2.g;
                        if (i2 < 3) {
                            View viewF = c2.f(context3, attributeValue, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = c2.f(context3, attributeValue, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused4) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th) {
                objArr[0] = null;
                objArr[1] = null;
                throw th;
            }
            c0604p2 = view2;
        }
        if (c0604p2 != null) {
            Context context4 = c0604p2.getContext();
            if (context4 instanceof ContextWrapper) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 15) {
                    AtomicInteger atomicInteger = Fx.a;
                    if (i3 >= 15 ? Fx.c.a(c0604p2) : false) {
                        TypedArray typedArrayObtainStyledAttributes2 = context4.obtainStyledAttributes(attributeSet, C2.c);
                        string = typedArrayObtainStyledAttributes2.getString(0);
                        if (string != null) {
                            c0604p2.setOnClickListener(new C2.a(c0604p2, string));
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                    }
                } else {
                    TypedArray typedArrayObtainStyledAttributes3 = context4.obtainStyledAttributes(attributeSet, C2.c);
                    string = typedArrayObtainStyledAttributes3.getString(0);
                    if (string != null) {
                        c0604p2.setOnClickListener(new C2.a(c0604p2, string));
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                }
            }
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 19 && i4 <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = context3.obtainStyledAttributes(attributeSet, C2.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z5 = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    AtomicInteger atomicInteger2 = Fx.a;
                    new Ex().d(c0604p2, Boolean.valueOf(z5));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = context3.obtainStyledAttributes(attributeSet, C2.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    Fx.I(c0604p2, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = context3.obtainStyledAttributes(attributeSet, C2.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z6 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    AtomicInteger atomicInteger3 = Fx.a;
                    new Bx().d(c0604p2, Boolean.valueOf(z6));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return c0604p2;
    }

    @Override // defpackage.T1
    public final void p() throws IllegalAccessException {
        String strC;
        this.Q = true;
        F(false, true);
        P();
        Object obj = this.k;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = Mm.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC0709s0 abstractC0709s0 = this.p;
                if (abstractC0709s0 == null) {
                    this.d0 = true;
                } else {
                    abstractC0709s0.m(true);
                }
            }
            synchronized (T1.i) {
                T1.v(this);
                T1.h.add(new WeakReference<>(this));
            }
        }
        this.T = new Configuration(this.l.getResources().getConfiguration());
        this.R = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.T1
    public final void q() {
        if (this.k instanceof Activity) {
            synchronized (T1.i) {
                T1.v(this);
            }
        }
        if (this.a0) {
            this.m.getDecorView().removeCallbacks(this.c0);
        }
        this.S = true;
        if (this.U != -100) {
            Object obj = this.k;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                k0.put(this.k.getClass().getName(), Integer.valueOf(this.U));
            } else {
                k0.remove(this.k.getClass().getName());
            }
        } else {
            k0.remove(this.k.getClass().getName());
        }
        AbstractC0709s0 abstractC0709s0 = this.p;
        if (abstractC0709s0 != null) {
            abstractC0709s0.i();
        }
        n nVar = this.Y;
        if (nVar != null) {
            nVar.a();
        }
        l lVar = this.Z;
        if (lVar != null) {
            lVar.a();
        }
    }

    @Override // defpackage.T1
    public final void r() {
        O();
    }

    @Override // defpackage.T1
    public final void s() {
        T();
        AbstractC0709s0 abstractC0709s0 = this.p;
        if (abstractC0709s0 != null) {
            abstractC0709s0.p(true);
        }
    }

    @Override // defpackage.T1
    public final void t() throws IllegalAccessException {
        F(true, false);
    }

    @Override // defpackage.T1
    public final void u() {
        T();
        AbstractC0709s0 abstractC0709s0 = this.p;
        if (abstractC0709s0 != null) {
            abstractC0709s0.p(false);
        }
    }

    @Override // defpackage.T1
    public final boolean w(int i2) {
        if (i2 == 8) {
            i2 = 108;
        } else if (i2 == 9) {
            i2 = 109;
        }
        if (this.L && i2 == 108) {
            return false;
        }
        if (this.H && i2 == 1) {
            this.H = false;
        }
        if (i2 == 1) {
            a0();
            this.L = true;
            return true;
        }
        if (i2 == 2) {
            a0();
            this.F = true;
            return true;
        }
        if (i2 == 5) {
            a0();
            this.G = true;
            return true;
        }
        if (i2 == 10) {
            a0();
            this.J = true;
            return true;
        }
        if (i2 == 108) {
            a0();
            this.H = true;
            return true;
        }
        if (i2 != 109) {
            return this.m.requestFeature(i2);
        }
        a0();
        this.I = true;
        return true;
    }

    @Override // defpackage.T1
    public final void x(int i2) {
        O();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.l).inflate(i2, viewGroup);
        this.n.a(this.m.getCallback());
    }

    @Override // defpackage.T1
    public final void y(View view) {
        O();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.n.a(this.m.getCallback());
    }

    @Override // defpackage.T1
    public final void z(View view, ViewGroup.LayoutParams layoutParams) {
        O();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.n.a(this.m.getCallback());
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class k extends Ly {
        public d c;
        public boolean d;
        public boolean e;
        public boolean f;

        public k(Window.Callback callback) {
            super(callback);
        }

        public final void a(Window.Callback callback) {
            try {
                this.d = true;
                callback.onContentChanged();
            } finally {
                this.d = false;
            }
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean z = this.e;
            Window.Callback callback = this.b;
            if (z) {
                return callback.dispatchKeyEvent(keyEvent);
            }
            return U1.this.M(keyEvent) || callback.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            if (this.b.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            U1 u1 = U1.this;
            u1.T();
            AbstractC0709s0 abstractC0709s0 = u1.p;
            if (abstractC0709s0 != null && abstractC0709s0.j(keyCode, keyEvent)) {
                return true;
            }
            p pVar = u1.O;
            if (pVar != null && u1.X(pVar, keyEvent.getKeyCode(), keyEvent)) {
                p pVar2 = u1.O;
                if (pVar2 == null) {
                    return true;
                }
                pVar2.l = true;
                return true;
            }
            if (u1.O == null) {
                p pVarS = u1.S(0);
                u1.Y(pVarS, keyEvent);
                boolean zX = u1.X(pVarS, keyEvent.getKeyCode(), keyEvent);
                pVarS.k = false;
                if (zX) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
            if (this.d) {
                this.b.onContentChanged();
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return this.b.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public final View onCreatePanelView(int i) {
            d dVar = this.c;
            if (dVar != null) {
                View view = i == 0 ? new View(C0276fw.this.a.a.getContext()) : null;
                if (view != null) {
                    return view;
                }
            }
            return this.b.onCreatePanelView(i);
        }

        @Override // defpackage.Ly, android.view.Window.Callback
        public final boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            U1 u1 = U1.this;
            if (i == 108) {
                u1.T();
                AbstractC0709s0 abstractC0709s0 = u1.p;
                if (abstractC0709s0 != null) {
                    abstractC0709s0.c(true);
                }
            } else {
                u1.getClass();
            }
            return true;
        }

        @Override // defpackage.Ly, android.view.Window.Callback
        public final void onPanelClosed(int i, Menu menu) {
            if (this.f) {
                this.b.onPanelClosed(i, menu);
                return;
            }
            super.onPanelClosed(i, menu);
            U1 u1 = U1.this;
            if (i == 108) {
                u1.T();
                AbstractC0709s0 abstractC0709s0 = u1.p;
                if (abstractC0709s0 != null) {
                    abstractC0709s0.c(false);
                    return;
                }
                return;
            }
            if (i != 0) {
                u1.getClass();
                return;
            }
            p pVarS = u1.S(i);
            if (pVarS.m) {
                u1.K(pVarS, false);
            }
        }

        @Override // android.view.Window.Callback
        public final boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i == 0 && fVar == null) {
                return false;
            }
            if (fVar != null) {
                fVar.x = true;
            }
            d dVar = this.c;
            if (dVar != null) {
                C0276fw.e eVar = (C0276fw.e) dVar;
                if (i == 0) {
                    C0276fw c0276fw = C0276fw.this;
                    if (!c0276fw.d) {
                        c0276fw.a.m = true;
                        c0276fw.d = true;
                    }
                }
            }
            boolean zOnPreparePanel = this.b.onPreparePanel(i, view, menu);
            if (fVar != null) {
                fVar.x = false;
            }
            return zOnPreparePanel;
        }

        @Override // defpackage.Ly, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            androidx.appcompat.view.menu.f fVar = U1.this.S(0).h;
            if (fVar != null) {
                super.onProvideKeyboardShortcuts(list, fVar, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            U1 u1 = U1.this;
            if (!u1.A || i != 0) {
                return Ly.a.b(this.b, callback, i);
            }
            C0238eu.a aVar = new C0238eu.a(u1.l, callback);
            AbstractC0889x0 abstractC0889x0E = u1.E(aVar);
            if (abstractC0889x0E != null) {
                return aVar.e(abstractC0889x0E);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            U1 u1 = U1.this;
            if (u1.A) {
                C0238eu.a aVar = new C0238eu.a(u1.l, callback);
                AbstractC0889x0 abstractC0889x0E = u1.E(aVar);
                if (abstractC0889x0E != null) {
                    return aVar.e(abstractC0889x0E);
                }
                return null;
            }
            return this.b.onWindowStartingActionMode(callback);
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
