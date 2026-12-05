package androidx.preference;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.C0376ip;
import defpackage.C0411jp;
import defpackage.C0447kp;
import defpackage.C0556nq;
import defpackage.ComponentCallbacksC0760tf;

/* JADX INFO: compiled from: PreferenceFragmentCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class b extends ComponentCallbacksC0760tf implements androidx.preference.e.c, androidx.preference.e.a, androidx.preference.e.b, DialogPreference.a {
    public androidx.preference.e Y;
    public RecyclerView Z;
    public boolean a0;
    public boolean b0;
    public final c X = new c();
    public int c0 = 2131493009;
    public final a d0 = new a(Looper.getMainLooper());
    public final RunnableC0034b e0 = new RunnableC0034b();

    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            b bVar = b.this;
            PreferenceScreen preferenceScreen = bVar.Y.g;
            if (preferenceScreen != null) {
                bVar.Z.setAdapter(new androidx.preference.c(preferenceScreen));
                preferenceScreen.j();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public class RunnableC0034b implements Runnable {
        public RunnableC0034b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = b.this.Z;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public class c extends RecyclerView.l {
        public Drawable a;
        public int b;
        public boolean c = true;

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public final void c(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            if (f(view, recyclerView)) {
                rect.bottom = this.b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public final void e(Canvas canvas, RecyclerView recyclerView) {
            if (this.a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (f(childAt, recyclerView)) {
                    int height = childAt.getHeight() + ((int) childAt.getY());
                    this.a.setBounds(0, height, width, this.b + height);
                    this.a.draw(canvas);
                }
            }
        }

        public final boolean f(View view, RecyclerView recyclerView) {
            RecyclerView.A aH = recyclerView.H(view);
            boolean z = false;
            if (!(aH instanceof C0447kp) || !((C0447kp) aH).y) {
                return false;
            }
            boolean z2 = this.c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z2;
            }
            RecyclerView.A aH2 = recyclerView.H(recyclerView.getChildAt(iIndexOfChild + 1));
            if ((aH2 instanceof C0447kp) && ((C0447kp) aH2).x) {
                z = true;
            }
            return z;
        }
    }

    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public interface d {
        boolean a();
    }

    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public interface e {
        boolean a();
    }

    /* JADX INFO: compiled from: PreferenceFragmentCompat.java */
    public interface f {
        boolean a();
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        PreferenceScreen preferenceScreen = this.Y.g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.c(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void H() {
        this.F = true;
        androidx.preference.e eVar = this.Y;
        eVar.h = this;
        eVar.i = this;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void I() {
        this.F = true;
        androidx.preference.e eVar = this.Y;
        eVar.h = null;
        eVar.i = null;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void J(Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.Y.g) != null) {
            preferenceScreen2.b(bundle2);
        }
        if (this.a0 && (preferenceScreen = this.Y.g) != null) {
            this.Z.setAdapter(new androidx.preference.c(preferenceScreen));
            preferenceScreen.j();
        }
        this.b0 = true;
    }

    @Override // androidx.preference.DialogPreference.a
    public final Preference a(String str) {
        PreferenceScreen preferenceScreen;
        androidx.preference.e eVar = this.Y;
        if (eVar == null || (preferenceScreen = eVar.g) == null) {
            return null;
        }
        return preferenceScreen.z(str);
    }

    public final void f0(int i) {
        androidx.preference.e eVar = this.Y;
        if (eVar == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
        Context contextY = Y();
        PreferenceScreen preferenceScreen = this.Y.g;
        eVar.e = true;
        C0376ip c0376ip = new C0376ip(contextY, eVar);
        XmlResourceParser xml = contextY.getResources().getXml(i);
        try {
            PreferenceGroup preferenceGroupC = c0376ip.c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupC;
            preferenceScreen2.k(eVar);
            SharedPreferences.Editor editor = eVar.d;
            if (editor != null) {
                editor.apply();
            }
            eVar.e = false;
            androidx.preference.e eVar2 = this.Y;
            PreferenceScreen preferenceScreen3 = eVar2.g;
            if (preferenceScreen2 != preferenceScreen3) {
                if (preferenceScreen3 != null) {
                    preferenceScreen3.n();
                }
                eVar2.g = preferenceScreen2;
                this.a0 = true;
                if (this.b0) {
                    a aVar = this.d0;
                    if (aVar.hasMessages(1)) {
                        return;
                    }
                    aVar.obtainMessage(1).sendToTarget();
                }
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public abstract void g0();

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        TypedValue typedValue = new TypedValue();
        Y().getTheme().resolveAttribute(2130969511, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = 2131886440;
        }
        Y().getTheme().applyStyle(i, false);
        androidx.preference.e eVar = new androidx.preference.e(Y());
        this.Y = eVar;
        eVar.j = this;
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
        g0();
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = Y().obtainStyledAttributes(null, C0556nq.h, 2130969505, 0);
        this.c0 = typedArrayObtainStyledAttributes.getResourceId(0, this.c0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(Y());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.c0, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!Y().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(2131296749)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(2131493011, viewGroup2, false);
            Y();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            recyclerView.setAccessibilityDelegateCompat(new C0411jp(recyclerView));
        }
        this.Z = recyclerView;
        c cVar = this.X;
        recyclerView.g(cVar);
        if (drawable != null) {
            cVar.getClass();
            cVar.b = drawable.getIntrinsicHeight();
        } else {
            cVar.b = 0;
        }
        cVar.a = drawable;
        b bVar = b.this;
        RecyclerView recyclerView2 = bVar.Z;
        if (recyclerView2.o.size() != 0) {
            RecyclerView.m mVar = recyclerView2.n;
            if (mVar != null) {
                mVar.c("Cannot invalidate item decorations during a scroll or layout");
            }
            recyclerView2.N();
            recyclerView2.requestLayout();
        }
        if (dimensionPixelSize != -1) {
            cVar.b = dimensionPixelSize;
            RecyclerView recyclerView3 = bVar.Z;
            if (recyclerView3.o.size() != 0) {
                RecyclerView.m mVar2 = recyclerView3.n;
                if (mVar2 != null) {
                    mVar2.c("Cannot invalidate item decorations during a scroll or layout");
                }
                recyclerView3.N();
                recyclerView3.requestLayout();
            }
        }
        cVar.c = z;
        if (this.Z.getParent() == null) {
            viewGroup2.addView(this.Z);
        }
        this.d0.post(this.e0);
        return viewInflate;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void z() {
        RunnableC0034b runnableC0034b = this.e0;
        a aVar = this.d0;
        aVar.removeCallbacks(runnableC0034b);
        aVar.removeMessages(1);
        if (this.a0) {
            this.Z.setAdapter(null);
            PreferenceScreen preferenceScreen = this.Y.g;
            if (preferenceScreen != null) {
                preferenceScreen.n();
            }
        }
        this.Z = null;
        this.F = true;
    }
}
