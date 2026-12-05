package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.lang.reflect.Method;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sj implements Js {
    public static final Method B;
    public static final Method C;
    public static final Method D;
    public final C0496m2 A;
    public final Context b;
    public ListAdapter c;
    public Ic d;
    public int g;
    public int h;
    public boolean j;
    public boolean k;
    public boolean l;
    public d o;
    public View p;
    public AdapterView.OnItemClickListener q;
    public AdapterView.OnItemSelectedListener r;
    public final Handler w;
    public Rect y;
    public boolean z;
    public final int e = -2;
    public int f = -2;
    public final int i = 1002;
    public int m = 0;
    public final int n = ReverbSourceControl.DISCONNECT;
    public final g s = new g();
    public final f t = new f();
    public final e u = new e();
    public final c v = new c();
    public final Rect x = new Rect();

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public static class a {
        public static int a(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public static class b {
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        public static void b(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ic ic = Sj.this.d;
            if (ic != null) {
                ic.setListSelectionHidden(true);
                ic.requestLayout();
            }
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            Sj sj = Sj.this;
            if (sj.A.isShowing()) {
                sj.show();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            Sj.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            C0496m2 c0496m2;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Sj sj = Sj.this;
            if (action == 0 && (c0496m2 = sj.A) != null && c0496m2.isShowing() && x >= 0 && x < sj.A.getWidth() && y >= 0 && y < sj.A.getHeight()) {
                sj.w.postDelayed(sj.s, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            sj.w.removeCallbacks(sj.s);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Sj sj = Sj.this;
            Ic ic = sj.d;
            if (ic == null || !Fx.s(ic) || sj.d.getCount() <= sj.d.getChildCount() || sj.d.getChildCount() > sj.n) {
                return;
            }
            sj.A.setInputMethodMode(2);
            sj.show();
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                D = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                C = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    public Sj(Context context, AttributeSet attributeSet, int i, int i2) {
        this.b = context;
        this.w = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0664qq.o, i, i2);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0496m2 c0496m2 = new C0496m2(context, attributeSet, i, i2);
        this.A = c0496m2;
        c0496m2.setInputMethodMode(1);
    }

    @Override // defpackage.Js
    public final boolean b() {
        return this.A.isShowing();
    }

    public final int c() {
        return this.g;
    }

    public final Drawable d() {
        return this.A.getBackground();
    }

    @Override // defpackage.Js
    public final void dismiss() {
        C0496m2 c0496m2 = this.A;
        c0496m2.dismiss();
        c0496m2.setContentView(null);
        this.d = null;
        this.w.removeCallbacks(this.s);
    }

    @Override // defpackage.Js
    public final Ic f() {
        return this.d;
    }

    public final void g(Drawable drawable) {
        this.A.setBackgroundDrawable(drawable);
    }

    public final void h(int i) {
        this.h = i;
        this.j = true;
    }

    public final void j(int i) {
        this.g = i;
    }

    public final int l() {
        if (this.j) {
            return this.h;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        d dVar = this.o;
        if (dVar == null) {
            this.o = new d();
        } else {
            ListAdapter listAdapter2 = this.c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dVar);
            }
        }
        this.c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.o);
        }
        Ic ic = this.d;
        if (ic != null) {
            ic.setAdapter(this.c);
        }
    }

    public Ic p(Context context, boolean z) {
        return new Ic(context, z);
    }

    public final void q(int i) {
        Drawable background = this.A.getBackground();
        if (background == null) {
            this.f = i;
            return;
        }
        Rect rect = this.x;
        background.getPadding(rect);
        this.f = rect.left + rect.right + i;
    }

    @Override // defpackage.Js
    public final void show() {
        int i;
        int iA;
        int iMakeMeasureSpec;
        int paddingBottom;
        Ic ic;
        Ic ic2 = this.d;
        C0496m2 c0496m2 = this.A;
        Context context = this.b;
        if (ic2 == null) {
            Ic icP = p(context, !this.z);
            this.d = icP;
            icP.setAdapter(this.c);
            this.d.setOnItemClickListener(this.q);
            this.d.setFocusable(true);
            this.d.setFocusableInTouchMode(true);
            this.d.setOnItemSelectedListener(new Rj(this));
            this.d.setOnScrollListener(this.u);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.r;
            if (onItemSelectedListener != null) {
                this.d.setOnItemSelectedListener(onItemSelectedListener);
            }
            c0496m2.setContentView(this.d);
        }
        Drawable background = c0496m2.getBackground();
        Rect rect = this.x;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.j) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        boolean z = c0496m2.getInputMethodMode() == 2;
        View view = this.p;
        int i3 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = C;
            if (method != null) {
                try {
                    iA = ((Integer) method.invoke(c0496m2, view, Integer.valueOf(i3), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    iA = c0496m2.getMaxAvailableHeight(view, i3);
                }
            } else {
                iA = c0496m2.getMaxAvailableHeight(view, i3);
            }
        } else {
            iA = a.a(c0496m2, view, i3, z);
        }
        int i4 = this.e;
        if (i4 == -1) {
            paddingBottom = iA + i;
        } else {
            int i5 = this.f;
            if (i5 != -2) {
                iMakeMeasureSpec = i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Graphics3D.COMMAND_END);
            }
            int iA2 = this.d.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.d.getPaddingBottom() + this.d.getPaddingTop() + i : 0);
        }
        boolean z2 = this.A.getInputMethodMode() == 2;
        C0305gp.b(c0496m2, this.i);
        if (c0496m2.isShowing()) {
            if (Fx.s(this.p)) {
                int width = this.f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.p.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    if (z2) {
                        c0496m2.setWidth(this.f == -1 ? -1 : 0);
                        c0496m2.setHeight(0);
                    } else {
                        c0496m2.setWidth(this.f == -1 ? -1 : 0);
                        c0496m2.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                c0496m2.setOutsideTouchable(true);
                c0496m2.update(this.p, this.g, this.h, width < 0 ? -1 : width, i4 < 0 ? -1 : i4);
                return;
            }
            return;
        }
        int width2 = this.f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.p.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        c0496m2.setWidth(width2);
        c0496m2.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = B;
            if (method2 != null) {
                try {
                    method2.invoke(c0496m2, Boolean.TRUE);
                } catch (Exception unused2) {
                }
            }
        } else {
            b.b(c0496m2, true);
        }
        c0496m2.setOutsideTouchable(true);
        c0496m2.setTouchInterceptor(this.t);
        if (this.l) {
            C0305gp.a(c0496m2, this.k);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = D;
            if (method3 != null) {
                try {
                    method3.invoke(c0496m2, this.y);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            b.a(c0496m2, this.y);
        }
        View view2 = this.p;
        int width3 = this.g;
        int i6 = this.h;
        int i7 = this.m;
        if (Build.VERSION.SDK_INT >= 19) {
            C0305gp.a.a(c0496m2, view2, width3, i6, i7);
        } else {
            if ((C0941yg.a(i7, Fx.k(view2)) & 7) == 5) {
                width3 -= c0496m2.getWidth() - view2.getWidth();
            }
            c0496m2.showAsDropDown(view2, width3, i6);
        }
        this.d.setSelection(-1);
        if ((!this.z || this.d.isInTouchMode()) && (ic = this.d) != null) {
            ic.setListSelectionHidden(true);
            ic.requestLayout();
        }
        if (this.z) {
            return;
        }
        this.w.post(this.v);
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class e implements AbsListView.OnScrollListener {
        public e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1) {
                Sj sj = Sj.this;
                if (sj.A.getInputMethodMode() == 2 || sj.A.getContentView() == null) {
                    return;
                }
                Handler handler = sj.w;
                g gVar = sj.s;
                handler.removeCallbacks(gVar);
                gVar.run();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }
    }
}
