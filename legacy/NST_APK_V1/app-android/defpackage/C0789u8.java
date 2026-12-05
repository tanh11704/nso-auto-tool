package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: renamed from: u8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0789u8 extends AbstractC0921xw {
    public static final d A;
    public static final e B;
    public static final f C;
    public static final String[] x = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final b y;
    public static final c z;

    /* JADX INFO: renamed from: u8$a */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class a extends Property<Drawable, PointF> {
        public final Rect a;

        public a() {
            super(PointF.class, "boundsOrigin");
            this.a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            Rect rect = this.a;
            drawable.copyBounds(rect);
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* JADX INFO: renamed from: u8$b */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class b extends Property<i, PointF> {
        public b() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.b = iRound;
            int i = iVar2.f + 1;
            iVar2.f = i;
            if (i == iVar2.g) {
                C0384iy.a(iVar2.e, iVar2.a, iRound, iVar2.c, iVar2.d);
                iVar2.f = 0;
                iVar2.g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: u8$c */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class c extends Property<i, PointF> {
        public c() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.d = iRound;
            int i = iVar2.g + 1;
            iVar2.g = i;
            if (iVar2.f == i) {
                C0384iy.a(iVar2.e, iVar2.a, iVar2.b, iVar2.c, iRound);
                iVar2.f = 0;
                iVar2.g = 0;
            }
        }
    }

    /* JADX INFO: renamed from: u8$d */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class d extends Property<View, PointF> {
        public d() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            C0384iy.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    /* JADX INFO: renamed from: u8$e */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class e extends Property<View, PointF> {
        public e() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            C0384iy.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    /* JADX INFO: renamed from: u8$f */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class f extends Property<View, PointF> {
        public f() {
            super(PointF.class, "position");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            C0384iy.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: u8$g */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: u8$h */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public class h extends Aw {
        public boolean a = false;
        public final /* synthetic */ ViewGroup b;

        public h(ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
        public final void b() {
            Lx.b(this.b, false);
        }

        @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
        public final void c() {
            Lx.b(this.b, true);
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void d(AbstractC0921xw abstractC0921xw) {
            if (!this.a) {
                Lx.b(this.b, false);
            }
            abstractC0921xw.u(this);
        }

        @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
        public final void e() {
            Lx.b(this.b, false);
            this.a = true;
        }
    }

    /* JADX INFO: renamed from: u8$i */
    /* JADX INFO: compiled from: ChangeBounds.java */
    public static class i {
        public int a;
        public int b;
        public int c;
        public int d;
        public final View e;
        public int f;
        public int g;

        public i(View view) {
            this.e = view;
        }
    }

    static {
        new a();
        y = new b();
        z = new c();
        A = new d();
        B = new e();
        C = new f();
    }

    public static void F(Ew ew) {
        View view = ew.b;
        if (!Fx.t(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = ew.a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", ew.b.getParent());
    }

    @Override // defpackage.AbstractC0921xw
    public final void d(Ew ew) {
        F(ew);
    }

    @Override // defpackage.AbstractC0921xw
    public final void g(Ew ew) {
        F(ew);
    }

    @Override // defpackage.AbstractC0921xw
    public final Animator k(ViewGroup viewGroup, Ew ew, Ew ew2) {
        int i2;
        C0789u8 c0789u8;
        Animator animatorA;
        if (ew == null || ew2 == null) {
            return null;
        }
        HashMap map = ew.a;
        HashMap map2 = ew2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i2 = 0;
        } else {
            i2 = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i2++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        View view = ew2.b;
        C0384iy.a(view, i3, i5, i7, i9);
        if (i2 != 2) {
            c0789u8 = this;
            animatorA = (i3 == i4 && i5 == i6) ? C0768tn.a(view, A, c0789u8.t.d(i7, i9, i8, i10)) : C0768tn.a(view, B, c0789u8.t.d(i3, i5, i4, i6));
        } else if (i11 == i13 && i12 == i14) {
            c0789u8 = this;
            animatorA = C0768tn.a(view, C, c0789u8.t.d(i3, i5, i4, i6));
        } else {
            c0789u8 = this;
            i iVar = new i(view);
            ObjectAnimator objectAnimatorA = C0768tn.a(iVar, y, c0789u8.t.d(i3, i5, i4, i6));
            ObjectAnimator objectAnimatorA2 = C0768tn.a(iVar, z, c0789u8.t.d(i7, i9, i8, i10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
            animatorSet.addListener(new g(iVar));
            animatorA = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            Lx.b(viewGroup4, true);
            c0789u8.a(new h(viewGroup4));
        }
        return animatorA;
    }

    @Override // defpackage.AbstractC0921xw
    public final String[] p() {
        return x;
    }
}
