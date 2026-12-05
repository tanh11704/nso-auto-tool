package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import defpackage.C0941yg;
import defpackage.Fx;
import defpackage.Jl;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class i {
    public final Context a;
    public final f b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public j.a i;
    public Jl j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final a l = new a();

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    public static class b {
        public static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public i(int i, int i2, Context context, View view, f fVar, boolean z) {
        this.a = context;
        this.b = fVar;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final Jl a() {
        Jl lVar;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                b.a(defaultDisplay, point);
            } else {
                defaultDisplay.getSize(point);
            }
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(2131165206)) {
                lVar = new androidx.appcompat.view.menu.b(this.a, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                int i = this.e;
                boolean z = this.c;
                lVar = new l(this.d, i, this.a, view, this.b, z);
            }
            lVar.k(this.b);
            lVar.q(this.l);
            lVar.m(this.f);
            lVar.i(this.i);
            lVar.n(this.h);
            lVar.o(this.g);
            this.j = lVar;
        }
        return this.j;
    }

    public final boolean b() {
        Jl jl = this.j;
        return jl != null && jl.b();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        Jl jlA = a();
        jlA.r(z2);
        if (z) {
            if ((C0941yg.a(this.g, Fx.k(this.f)) & 7) == 5) {
                i -= this.f.getWidth();
            }
            jlA.p(i);
            jlA.s(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            jlA.b = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        jlA.show();
    }
}
