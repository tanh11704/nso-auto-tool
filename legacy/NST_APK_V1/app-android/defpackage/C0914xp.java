package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: xp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PreviewView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0914xp extends FrameLayout {
    public c b;
    public AbstractC0950yp c;
    public final C0806up d;
    public boolean e;
    public final Em<f> f;
    public final AtomicReference<C0770tp> g;
    public final C0986zp h;
    public InterfaceC0537n7 i;
    public final b j;
    public final ViewOnLayoutChangeListenerC0842vp k;
    public final a l;

    /* JADX INFO: renamed from: xp$a */
    /* JADX INFO: compiled from: PreviewView.java */
    public class a implements C0519mp.c {
        public a() {
        }

        @Override // defpackage.C0519mp.c
        public final void b(final Iu iu) {
            AbstractC0950yp ou;
            if (!Pv.b()) {
                Da.e(C0914xp.this.getContext()).execute(new RunnableC0459l1(this, 17, iu));
                return;
            }
            C0622pk.a("PreviewView");
            final InterfaceC0573o7 interfaceC0573o7 = iu.c;
            C0914xp.this.i = interfaceC0573o7.i();
            iu.b(Da.e(C0914xp.this.getContext()), new Iu.e() { // from class: wp
                @Override // Iu.e
                public final void a(Iu.d dVar) {
                    AbstractC0950yp abstractC0950yp;
                    C0914xp.a aVar = this.b;
                    aVar.getClass();
                    V0.u(dVar);
                    C0622pk.a("PreviewView");
                    boolean z = interfaceC0573o7.i().b() == 0;
                    C0914xp c0914xp = C0914xp.this;
                    C0806up c0806up = c0914xp.d;
                    Size size = iu.b;
                    c0806up.getClass();
                    V0.u(dVar);
                    V0.u(size);
                    C0622pk.a("PreviewTransform");
                    c0806up.b = dVar.a();
                    c0806up.c = dVar.b();
                    c0806up.e = dVar.d();
                    c0806up.a = size;
                    c0806up.f = z;
                    c0806up.g = dVar.e();
                    c0806up.d = dVar.c();
                    if (dVar.d() == -1 || ((abstractC0950yp = c0914xp.c) != null && (abstractC0950yp instanceof Ou))) {
                        c0914xp.e = true;
                    } else {
                        c0914xp.e = false;
                    }
                    c0914xp.a();
                }
            });
            C0914xp c0914xp = C0914xp.this;
            AbstractC0950yp abstractC0950yp = c0914xp.c;
            c cVar = c0914xp.b;
            if (!(abstractC0950yp instanceof Ou) || C0914xp.b(iu, cVar)) {
                C0914xp c0914xp2 = C0914xp.this;
                if (C0914xp.b(iu, c0914xp2.b)) {
                    C0914xp c0914xp3 = C0914xp.this;
                    ou = new Dv(c0914xp3, c0914xp3.d);
                } else {
                    C0914xp c0914xp4 = C0914xp.this;
                    ou = new Ou(c0914xp4, c0914xp4.d);
                }
                c0914xp2.c = ou;
            }
            InterfaceC0537n7 interfaceC0537n7I = interfaceC0573o7.i();
            C0914xp c0914xp5 = C0914xp.this;
            C0770tp c0770tp = new C0770tp(interfaceC0537n7I, c0914xp5.f, c0914xp5.c);
            C0914xp.this.g.set(c0770tp);
            InterfaceC0912xn<InterfaceC0573o7.a> interfaceC0912xnK = interfaceC0573o7.k();
            Executor executorE = Da.e(C0914xp.this.getContext());
            Yj yj = (Yj) interfaceC0912xnK;
            synchronized (yj.b) {
                Yj.a aVar = (Yj.a) yj.b.get(c0770tp);
                if (aVar != null) {
                    aVar.b.set(false);
                }
                Yj.a aVar2 = new Yj.a(executorE, c0770tp);
                yj.b.put(c0770tp, aVar2);
                C0505mb.E().execute(new RunnableC0221ed(yj, aVar, aVar2, 3));
            }
            C0914xp.this.c.f(iu, new C0181d8(this, c0770tp, interfaceC0573o7, 3));
            C0914xp.this.getClass();
        }
    }

    /* JADX INFO: renamed from: xp$c */
    /* JADX INFO: compiled from: PreviewView.java */
    public enum c {
        PERFORMANCE(0),
        /* JADX INFO: Fake field, exist only in values array */
        COMPATIBLE(1);

        public final int b;

        c(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: renamed from: xp$d */
    /* JADX INFO: compiled from: PreviewView.java */
    public class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            C0914xp.this.getClass();
            return true;
        }
    }

    /* JADX INFO: renamed from: xp$e */
    /* JADX INFO: compiled from: PreviewView.java */
    public enum e {
        /* JADX INFO: Fake field, exist only in values array */
        FILL_START(0),
        FILL_CENTER(1),
        /* JADX INFO: Fake field, exist only in values array */
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        public final int b;

        e(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: renamed from: xp$f */
    /* JADX INFO: compiled from: PreviewView.java */
    public enum f {
        IDLE,
        STREAMING
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [vp] */
    public C0914xp(Context context) {
        super(context, null, 0, 0);
        this.b = c.PERFORMANCE;
        C0806up c0806up = new C0806up();
        this.d = c0806up;
        this.e = true;
        this.f = new Em<>(f.IDLE);
        this.g = new AtomicReference<>();
        this.h = new C0986zp(c0806up);
        this.j = new b();
        this.k = new View.OnLayoutChangeListener() { // from class: vp
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C0914xp c0914xp = this.a;
                c0914xp.getClass();
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                c0914xp.a();
                Pv.a();
                c0914xp.getViewPort();
            }
        };
        this.l = new a();
        Pv.a();
        Resources.Theme theme = context.getTheme();
        int[] iArr = C0377iq.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        Fx.F(this, context, iArr, null, typedArrayObtainStyledAttributes, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, c0806up.h.b);
            for (e eVar : e.values()) {
                if (eVar.b == integer) {
                    setScaleType(eVar);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, 0);
                    for (c cVar : c.values()) {
                        if (cVar.b == integer2) {
                            setImplementationMode(cVar);
                            typedArrayObtainStyledAttributes.recycle();
                            new ScaleGestureDetector(context, new d());
                            if (getBackground() == null) {
                                setBackgroundColor(Da.b(getContext(), R.color.black));
                                return;
                            }
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(Iu iu, c cVar) {
        boolean zEquals = iu.c.i().d().equals("androidx.camera.camera2.legacy");
        C0270fq c0270fq = Yb.a;
        boolean z = (c0270fq.b(Qu.class) == null && c0270fq.b(Pu.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT <= 24 || zEquals || z) {
            return true;
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + cVar);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return C0059a0.e(context.getApplicationContext().getSystemService("display"));
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i;
    }

    public final void a() {
        Display display;
        InterfaceC0537n7 interfaceC0537n7;
        Pv.a();
        if (this.c != null) {
            if (this.e && (display = getDisplay()) != null && (interfaceC0537n7 = this.i) != null) {
                int iG = interfaceC0537n7.g(display.getRotation());
                int rotation = display.getRotation();
                C0806up c0806up = this.d;
                if (c0806up.g) {
                    c0806up.c = iG;
                    c0806up.e = rotation;
                }
            }
            this.c.g();
        }
        C0986zp c0986zp = this.h;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        c0986zp.getClass();
        Pv.a();
        synchronized (c0986zp) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0) {
                    c0986zp.a.a(size, layoutDirection);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        Pv.a();
        AbstractC0950yp abstractC0950yp = this.c;
        if (abstractC0950yp == null) {
            return null;
        }
        return abstractC0950yp.a();
    }

    public S6 getController() {
        Pv.a();
        return null;
    }

    public c getImplementationMode() {
        Pv.a();
        return this.b;
    }

    public Pl getMeteringPointFactory() {
        Pv.a();
        return this.h;
    }

    public C0410jo getOutputTransform() {
        Matrix matrixC;
        C0806up c0806up = this.d;
        Pv.a();
        try {
            matrixC = c0806up.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = c0806up.b;
        if (matrixC == null || rect == null) {
            C0622pk.a("PreviewView");
            return null;
        }
        RectF rectF = C0777tw.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(C0777tw.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.c instanceof Dv) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            C0622pk.g("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        new Size(rect.width(), rect.height());
        return new C0410jo();
    }

    public LiveData<f> getPreviewStreamState() {
        return this.f;
    }

    public e getScaleType() {
        Pv.a();
        return this.d.h;
    }

    public Matrix getSensorToViewTransform() {
        Pv.a();
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        C0806up c0806up = this.d;
        if (!c0806up.f()) {
            return null;
        }
        Matrix matrix = new Matrix(c0806up.d);
        matrix.postConcat(c0806up.c(size, layoutDirection));
        return matrix;
    }

    public C0519mp.c getSurfaceProvider() {
        Pv.a();
        return this.l;
    }

    public Yx getViewPort() {
        Pv.a();
        if (getDisplay() == null) {
            return null;
        }
        int rotation = getDisplay().getRotation();
        Pv.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new Yx(getViewPortScaleType(), new Rational(getWidth(), getHeight()), rotation, getLayoutDirection());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.j, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.k);
        AbstractC0950yp abstractC0950yp = this.c;
        if (abstractC0950yp != null) {
            abstractC0950yp.d();
        }
        Pv.a();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.k);
        AbstractC0950yp abstractC0950yp = this.c;
        if (abstractC0950yp != null) {
            abstractC0950yp.e();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.j);
    }

    public void setController(S6 s6) {
        Pv.a();
        Pv.a();
        getViewPort();
    }

    public void setImplementationMode(c cVar) {
        Pv.a();
        this.b = cVar;
    }

    public void setScaleType(e eVar) {
        Pv.a();
        this.d.h = eVar;
        a();
        Pv.a();
        getViewPort();
    }

    /* JADX INFO: renamed from: xp$b */
    /* JADX INFO: compiled from: PreviewView.java */
    public class b implements DisplayManager.DisplayListener {
        public b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            Display display = C0914xp.this.getDisplay();
            if (display == null || display.getDisplayId() != i) {
                return;
            }
            C0914xp.this.a();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }
}
