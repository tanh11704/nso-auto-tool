package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.AbstractC0719sa;
import defpackage.AbstractC0887wy;
import defpackage.Bg;
import defpackage.C0412jq;
import defpackage.C0540na;
import defpackage.C0548ni;
import defpackage.C0606p4;
import defpackage.C0612pa;
import defpackage.C0648qa;
import defpackage.C0683ra;
import defpackage.C0717s8;
import defpackage.C0923xy;
import defpackage.C0958yx;
import defpackage.C0965z4;
import defpackage.Cg;
import defpackage.Ds;
import defpackage.Gj;
import defpackage.Iy;
import defpackage.Ky;
import defpackage.P5;
import defpackage.Rb;
import defpackage.Sg;
import defpackage.Vg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.lcdui.keyboard.RectSnap;
import javax.microedition.m3g.AnimationTrack;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ConstraintLayout extends ViewGroup {
    public static Ds s;
    public final SparseArray<View> b;
    public final ArrayList<androidx.constraintlayout.widget.a> c;
    public final C0683ra d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public androidx.constraintlayout.widget.b k;
    public C0612pa l;
    public int m;
    public HashMap<String, Integer> n;
    public final SparseArray<C0648qa> o;
    public final b p;
    public int q;
    public int r;

    public class b implements C0965z4.b {
        public final ConstraintLayout a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public b(ConstraintLayout constraintLayout) {
            this.a = constraintLayout;
        }

        public static boolean a(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        @SuppressLint({"WrongCall"})
        public final void b(C0648qa c0648qa, C0965z4.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int iMax;
            int i;
            int iMakeMeasureSpec3;
            boolean z;
            int measuredWidth;
            int baseline;
            int i2;
            if (c0648qa == null) {
                return;
            }
            if (c0648qa.i0 == 8 && !c0648qa.G) {
                aVar.e = 0;
                aVar.f = 0;
                aVar.g = 0;
                return;
            }
            if (c0648qa.V == null) {
                return;
            }
            int i3 = aVar.a;
            int i4 = aVar.b;
            int i5 = aVar.c;
            int i6 = aVar.d;
            int i7 = this.b + this.c;
            int i8 = this.d;
            View view = (View) c0648qa.h0;
            int iS = P5.s(i3);
            C0540na c0540na = c0648qa.M;
            C0540na c0540na2 = c0648qa.K;
            if (iS == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            } else if (iS == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i8, -2);
            } else if (iS == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i8, -2);
                boolean z2 = c0648qa.s == 1;
                int i9 = aVar.j;
                if (i9 == 1 || i9 == 2) {
                    boolean z3 = view.getMeasuredHeight() == c0648qa.k();
                    if (aVar.j == 2 || !z2 || ((z2 && z3) || (view instanceof e) || c0648qa.A())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c0648qa.q(), 1073741824);
                    }
                }
            } else if (iS != 3) {
                iMakeMeasureSpec = 0;
            } else {
                int i10 = this.f;
                int i11 = c0540na2 != null ? c0540na2.g : 0;
                if (c0540na != null) {
                    i11 += c0540na.g;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i8 + i11, -1);
            }
            int iS2 = P5.s(i4);
            if (iS2 == 0) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
            } else if (iS2 == 1) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i7, -2);
            } else if (iS2 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i7, -2);
                boolean z4 = c0648qa.t == 1;
                int i12 = aVar.j;
                if (i12 == 1 || i12 == 2) {
                    boolean z5 = view.getMeasuredWidth() == c0648qa.q();
                    if (aVar.j == 2 || !z4 || ((z4 && z5) || (view instanceof e) || c0648qa.B())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c0648qa.k(), 1073741824);
                    }
                }
            } else if (iS2 != 3) {
                iMakeMeasureSpec2 = 0;
            } else {
                int i13 = this.g;
                int i14 = c0540na2 != null ? c0648qa.L.g : 0;
                if (c0540na != null) {
                    i14 += c0648qa.N.g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i13, i7 + i14, -1);
            }
            C0683ra c0683ra = (C0683ra) c0648qa.V;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (c0683ra != null && C0548ni.o(constraintLayout.j, 256) && view.getMeasuredWidth() == c0648qa.q() && view.getMeasuredWidth() < c0683ra.q() && view.getMeasuredHeight() == c0648qa.k() && view.getMeasuredHeight() < c0683ra.k() && view.getBaseline() == c0648qa.c0 && !c0648qa.z() && a(c0648qa.I, iMakeMeasureSpec, c0648qa.q()) && a(c0648qa.J, iMakeMeasureSpec2, c0648qa.k())) {
                aVar.e = c0648qa.q();
                aVar.f = c0648qa.k();
                aVar.g = c0648qa.c0;
                return;
            }
            boolean z6 = i3 == 3;
            boolean z7 = i4 == 3;
            boolean z8 = i4 == 4 || i4 == 1;
            boolean z9 = i3 == 4 || i3 == 1;
            boolean z10 = z6 && c0648qa.Y > 0.0f;
            boolean z11 = z7 && c0648qa.Y > 0.0f;
            if (view == null) {
                return;
            }
            a aVar2 = (a) view.getLayoutParams();
            int i15 = aVar.j;
            if (i15 != 1 && i15 != 2 && z6 && c0648qa.s == 0 && z7 && c0648qa.t == 0) {
                z = false;
                measuredWidth = 0;
                i2 = -1;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof AbstractC0887wy) && (c0648qa instanceof C0923xy)) {
                    ((AbstractC0887wy) view).l((C0923xy) c0648qa, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c0648qa.I = iMakeMeasureSpec;
                c0648qa.J = iMakeMeasureSpec2;
                c0648qa.g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i16 = c0648qa.v;
                int iMax2 = i16 > 0 ? Math.max(i16, measuredWidth2) : measuredWidth2;
                int i17 = c0648qa.w;
                if (i17 > 0) {
                    iMax2 = Math.min(i17, iMax2);
                }
                int i18 = c0648qa.y;
                iMax = i18 > 0 ? Math.max(i18, measuredHeight) : measuredHeight;
                int i19 = iMakeMeasureSpec;
                int i20 = c0648qa.z;
                if (i20 > 0) {
                    iMax = Math.min(i20, iMax);
                }
                if (!C0548ni.o(constraintLayout.j, 1)) {
                    if (z10 && z8) {
                        iMax2 = (int) ((iMax * c0648qa.Y) + 0.5f);
                    } else if (z11 && z9) {
                        iMax = (int) ((iMax2 / c0648qa.Y) + 0.5f);
                    }
                }
                if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                    baseline = baseline2;
                    measuredWidth = iMax2;
                    z = false;
                } else {
                    if (measuredWidth2 != iMax2) {
                        i = 1073741824;
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    } else {
                        i = 1073741824;
                        iMakeMeasureSpec3 = i19;
                    }
                    if (measuredHeight != iMax) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax, i);
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    c0648qa.I = iMakeMeasureSpec3;
                    c0648qa.J = iMakeMeasureSpec2;
                    z = false;
                    c0648qa.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    iMax = measuredHeight2;
                }
                i2 = -1;
            }
            boolean z12 = baseline != i2;
            if (measuredWidth != aVar.c || iMax != aVar.d) {
                z = true;
            }
            aVar.i = z;
            boolean z13 = aVar2.c0 ? true : z12;
            if (z13 && baseline != -1 && c0648qa.c0 != baseline) {
                aVar.i = true;
            }
            aVar.e = measuredWidth;
            aVar.f = iMax;
            aVar.h = z13;
            aVar.g = baseline;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new SparseArray<>();
        this.c = new ArrayList<>(4);
        this.d = new C0683ra();
        this.e = 0;
        this.f = 0;
        this.g = ReverbSourceControl.DISCONNECT;
        this.h = ReverbSourceControl.DISCONNECT;
        this.i = true;
        this.j = AnimationTrack.AMBIENT_COLOR;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap<>();
        this.o = new SparseArray<>();
        this.p = new b(this);
        this.q = 0;
        this.r = 0;
        d(attributeSet, 0);
    }

    private int getPaddingWidth() {
        int iMax = 0;
        int iMax2 = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        if (Build.VERSION.SDK_INT >= 17) {
            iMax = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return iMax > 0 ? iMax : iMax2;
    }

    public static Ds getSharedValues() {
        if (s == null) {
            s = new Ds();
        }
        return s;
    }

    public final C0648qa b(View view) {
        if (view == this) {
            return this.d;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).q0;
        }
        view.setLayoutParams(new a(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof a) {
            return ((a) view.getLayoutParams()).q0;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d(AttributeSet attributeSet, int i) {
        C0683ra c0683ra = this.d;
        c0683ra.h0 = this;
        b bVar = this.p;
        c0683ra.w0 = bVar;
        c0683ra.u0.f = bVar;
        this.b.put(getId(), this);
        this.k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0412jq.b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == 17) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 14) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 15) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.h);
                } else if (index == 113) {
                    this.j = typedArrayObtainStyledAttributes.getInt(index, this.j);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            f(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.l = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.k = bVar2;
                        bVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.k = null;
                    }
                    this.m = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c0683ra.F0 = this.j;
        Gj.p = c0683ra.W(512);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                arrayList.get(i).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(RectSnap.VERTICAL_MASK);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public final boolean e() {
        return Build.VERSION.SDK_INT >= 17 && (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void f(int i) {
        this.l = new C0612pa(getContext(), this, i);
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.i = true;
        super.forceLayout();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:102:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01df  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:118:0x01fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:163:0x0305  */
    /* JADX WARN: Code duplicated, block: B:165:0x0308  */
    /* JADX WARN: Code duplicated, block: B:170:0x032a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0347  */
    /* JADX WARN: Code duplicated, block: B:201:0x0383  */
    /* JADX WARN: Code duplicated, block: B:203:0x0393  */
    /* JADX WARN: Code duplicated, block: B:206:0x039f A[LOOP:11: B:204:0x0399->B:206:0x039f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:211:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:212:0x0405  */
    /* JADX WARN: Code duplicated, block: B:214:0x0409  */
    /* JADX WARN: Code duplicated, block: B:216:0x0413 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0415  */
    /* JADX WARN: Code duplicated, block: B:218:0x0417  */
    /* JADX WARN: Code duplicated, block: B:220:0x041a  */
    /* JADX WARN: Code duplicated, block: B:221:0x041c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0421  */
    /* JADX WARN: Code duplicated, block: B:225:0x042d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0436  */
    /* JADX WARN: Code duplicated, block: B:231:0x0447  */
    /* JADX WARN: Code duplicated, block: B:233:0x0453  */
    /* JADX WARN: Code duplicated, block: B:234:0x0457  */
    /* JADX WARN: Code duplicated, block: B:252:0x0485  */
    /* JADX WARN: Code duplicated, block: B:258:0x0491  */
    /* JADX WARN: Code duplicated, block: B:260:0x0494  */
    /* JADX WARN: Code duplicated, block: B:286:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:289:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:298:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x0510  */
    /* JADX WARN: Code duplicated, block: B:303:0x051f  */
    /* JADX WARN: Code duplicated, block: B:308:0x0537  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x053a A[LOOP:5: B:309:0x0538->B:310:0x053a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:313:0x0553  */
    /* JADX WARN: Code duplicated, block: B:314:0x055a  */
    /* JADX WARN: Code duplicated, block: B:316:0x055f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0566  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:320:0x0569  */
    /* JADX WARN: Code duplicated, block: B:323:0x056f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0571  */
    /* JADX WARN: Code duplicated, block: B:327:0x058c  */
    /* JADX WARN: Code duplicated, block: B:329:0x0598  */
    /* JADX WARN: Code duplicated, block: B:330:0x059e  */
    /* JADX WARN: Code duplicated, block: B:332:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:334:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:339:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:341:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x0625  */
    /* JADX WARN: Code duplicated, block: B:352:0x0628  */
    /* JADX WARN: Code duplicated, block: B:354:0x0632  */
    /* JADX WARN: Code duplicated, block: B:358:0x063a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:364:0x0646 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:372:0x065d  */
    /* JADX WARN: Code duplicated, block: B:375:0x0678  */
    /* JADX WARN: Code duplicated, block: B:378:0x068a  */
    /* JADX WARN: Code duplicated, block: B:380:0x068f  */
    /* JADX WARN: Code duplicated, block: B:383:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:385:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:387:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:389:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:392:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:394:0x06db  */
    /* JADX WARN: Code duplicated, block: B:397:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:404:0x06fc A[LOOP:7: B:348:0x0622->B:404:0x06fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:408:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:420:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x070d A[EDGE_INSN: B:445:0x070d->B:405:0x070d BREAK  A[LOOP:7: B:348:0x0622->B:404:0x06fc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0199  */
    public final void g(C0683ra c0683ra, int i, int i2, int i3) {
        int iMax;
        int iMin;
        int iMax2;
        int i4;
        int iMin2;
        int iMax3;
        int i5;
        int iQ;
        Rb rb;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        C0965z4 c0965z4;
        C0965z4.b bVar;
        int size;
        int iQ2;
        int iK;
        boolean zO;
        boolean z;
        int i9;
        boolean z2;
        boolean z3;
        C0965z4.b bVar2;
        int i10;
        int i11;
        boolean zU;
        int i12;
        ArrayList<C0648qa> arrayList;
        int size2;
        int i13;
        int i14;
        char c;
        int[] iArr2;
        boolean z4;
        boolean z5;
        int iMax4;
        int iMax5;
        int i15;
        boolean z6;
        C0965z4.b bVar3;
        int i16;
        int i17;
        C0965z4.b bVar4;
        ArrayList<C0648qa> arrayList2;
        int i18;
        C0648qa c0648qa;
        int iQ3;
        int iK2;
        ArrayList<C0648qa> arrayList3;
        int i19;
        boolean zA;
        int iQ4;
        C0965z4.b bVar5;
        int iK3;
        C0648qa c0648qa2;
        int iQ5;
        int iK4;
        C0965z4.b bVar6;
        int iQ6;
        boolean z7;
        int iK5;
        int size3;
        C0965z4.b bVar7;
        int i20;
        ConstraintLayout constraintLayout;
        int childCount;
        int i21;
        ArrayList<androidx.constraintlayout.widget.a> arrayList4;
        int size4;
        int i22;
        View childAt;
        e eVar;
        a aVar;
        C0648qa c0648qa3;
        C0648qa c0648qa4;
        C0648qa c0648qa5;
        C0648qa c0648qa6;
        int iJ;
        boolean z8;
        Vg vg;
        C0958yx c0958yx;
        int iMin3;
        int iMin4;
        boolean z9;
        C0683ra c0683ra2;
        int i23;
        int i24;
        boolean z10;
        boolean z11;
        int i25;
        int i26;
        int[] iArr3;
        int i27;
        int i28;
        boolean z12;
        Iterator<Ky> it;
        boolean z13;
        Ky next;
        int i29;
        C0648qa c0648qa7;
        int[] iArr4;
        boolean z14;
        boolean z15;
        boolean z16;
        C0683ra c0683ra3 = c0683ra;
        int mode = View.MeasureSpec.getMode(i2);
        int size5 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size6 = View.MeasureSpec.getSize(i3);
        int iMax6 = Math.max(0, getPaddingTop());
        int iMax7 = Math.max(0, getPaddingBottom());
        int i30 = iMax6 + iMax7;
        int paddingWidth = getPaddingWidth();
        b bVar8 = this.p;
        bVar8.b = iMax6;
        bVar8.c = iMax7;
        bVar8.d = paddingWidth;
        bVar8.e = i30;
        bVar8.f = i2;
        bVar8.g = i3;
        if (Build.VERSION.SDK_INT >= 17) {
            iMax = Math.max(0, getPaddingStart());
            int iMax8 = Math.max(0, getPaddingEnd());
            if (iMax <= 0 && iMax8 <= 0) {
                iMax = Math.max(0, getPaddingLeft());
            } else if (e()) {
                iMax = iMax8;
            }
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i31 = size5 - paddingWidth;
        int i32 = size6 - i30;
        int i33 = bVar8.e;
        int i34 = bVar8.d;
        int childCount2 = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount2 == 0) {
                iMax2 = Math.max(0, this.e);
            } else {
                iMin = i31;
            }
            i4 = 2;
            if (mode2 != Integer.MIN_VALUE) {
                if (childCount2 == 0) {
                    iMax3 = Math.max(0, this.f);
                } else {
                    iMin2 = i32;
                }
                i5 = 2;
                iQ = c0683ra.q();
                rb = c0683ra3.u0;
                i6 = iMin;
                if (i6 == iQ) {
                    rb.c = true;
                } else {
                    rb.c = true;
                }
                c0683ra3.a0 = 0;
                c0683ra3.b0 = 0;
                int i35 = this.g - i34;
                iArr = c0683ra3.D;
                iArr[0] = i35;
                iArr[1] = this.h - i33;
                c0683ra3.d0 = 0;
                c0683ra3.e0 = 0;
                c0683ra3.M(i4);
                c0683ra3.O(i6);
                c0683ra3.N(i5);
                c0683ra3.L(iMin2);
                i7 = this.e - i34;
                if (i7 < 0) {
                    c0683ra3.d0 = 0;
                } else {
                    c0683ra3.d0 = i7;
                }
                i8 = this.f - i33;
                if (i8 < 0) {
                    c0683ra3.e0 = 0;
                } else {
                    c0683ra3.e0 = i8;
                }
                c0683ra3.z0 = iMax;
                c0683ra3.A0 = iMax6;
                c0965z4 = c0683ra3.t0;
                c0965z4.getClass();
                bVar = c0683ra3.w0;
                size = c0683ra3.s0.size();
                iQ2 = c0683ra.q();
                iK = c0683ra.k();
                zO = C0548ni.o(i, 128);
                if (zO) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i29 = 0;
                    while (true) {
                        if (i29 < size) {
                            c0648qa7 = c0683ra3.s0.get(i29);
                            iArr4 = c0648qa7.r0;
                            if (iArr4[0] == 3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (iArr4[1] == 3) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!c0648qa7.x()) {
                            }
                            i9 = 1073741824;
                            z = false;
                        } else {
                            i9 = 1073741824;
                        }
                    }
                } else {
                    i9 = 1073741824;
                }
                z2 = ((mode != i9 && mode2 == i9) || zO) & z;
                if (z2) {
                    iMin3 = Math.min(iArr[0], i31);
                    iMin4 = Math.min(iArr[1], i32);
                    if (mode == 1073741824) {
                        c0683ra3.O(iMin3);
                        c0683ra3.u0.b = true;
                    }
                    if (mode2 == 1073741824) {
                        c0683ra3.L(iMin4);
                        c0683ra3.u0.b = true;
                    }
                    if (mode == 1073741824) {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            for (C0648qa c0648qa8 : c0683ra2.s0) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg2 = c0648qa8.d;
                                vg2.e.j = false;
                                vg2.g = false;
                                vg2.n();
                                C0958yx c0958yx2 = c0648qa8.e;
                                c0958yx2.e.j = false;
                                c0958yx2.g = false;
                                c0958yx2.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg3 = c0683ra2.d;
                            vg3.e.j = false;
                            vg3.g = false;
                            vg3.n();
                            C0958yx c0958yx3 = c0683ra2.e;
                            c0958yx3.e.j = false;
                            c0958yx3.g = false;
                            c0958yx3.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    } else {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg4 = c0648qa8.d;
                                vg4.e.j = false;
                                vg4.g = false;
                                vg4.n();
                                C0958yx c0958yx4 = c0648qa8.e;
                                c0958yx4.e.j = false;
                                c0958yx4.g = false;
                                c0958yx4.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg5 = c0683ra2.d;
                            vg5.e.j = false;
                            vg5.g = false;
                            vg5.n();
                            C0958yx c0958yx5 = c0683ra2.e;
                            c0958yx5.e.j = false;
                            c0958yx5.g = false;
                            c0958yx5.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    }
                    if (zU) {
                        if (mode == i24) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (mode2 == i24) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0683ra3.P(z10, z11);
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    i11 = 0;
                    zU = false;
                }
                if (zU) {
                }
                i12 = c0683ra3.F0;
                if (size > 0) {
                    size3 = c0683ra3.s0.size();
                    boolean zW = c0683ra3.W(64);
                    bVar7 = c0683ra3.w0;
                    for (i20 = 0; i20 < size3; i20++) {
                        c0648qa6 = c0683ra3.s0.get(i20);
                        if (!(c0648qa6 instanceof Bg)) {
                            iJ = c0648qa6.j(0);
                            int iJ2 = c0648qa6.j(1);
                            if (iJ == 3) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                            }
                            if (!z8) {
                                c0965z4.a(0, bVar7, c0648qa6);
                            }
                        }
                    }
                    constraintLayout = ((b) bVar7).a;
                    childCount = constraintLayout.getChildCount();
                    for (i21 = 0; i21 < childCount; i21++) {
                        childAt = constraintLayout.getChildAt(i21);
                        if (childAt instanceof e) {
                            eVar = (e) childAt;
                            if (eVar.c == null) {
                                a aVar2 = (a) eVar.getLayoutParams();
                                aVar = (a) eVar.c.getLayoutParams();
                                c0648qa3 = aVar.q0;
                                c0648qa3.i0 = 0;
                                c0648qa4 = aVar2.q0;
                                if (c0648qa4.r0[0] != 1) {
                                    c0648qa4.O(c0648qa3.q());
                                }
                                c0648qa5 = aVar2.q0;
                                if (c0648qa5.r0[1] != 1) {
                                    c0648qa5.L(aVar.q0.k());
                                }
                                aVar.q0.i0 = 8;
                            }
                        }
                    }
                    arrayList4 = constraintLayout.c;
                    size4 = arrayList4.size();
                    if (size4 > 0) {
                        for (i22 = 0; i22 < size4; i22++) {
                            arrayList4.get(i22).getClass();
                        }
                    }
                }
                c0965z4.c(c0683ra3);
                arrayList = c0965z4.a;
                size2 = arrayList.size();
                i13 = iQ2;
                if (size > 0) {
                    i14 = i10;
                    c = 0;
                    c0965z4.b(c0683ra3, 0, i13, i14);
                } else {
                    i14 = i10;
                    c = 0;
                }
                if (size2 > 0) {
                    iArr2 = c0683ra3.r0;
                    if (iArr2[c] == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (iArr2[1] == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int iQ7 = c0683ra.q();
                    C0683ra c0683ra4 = c0965z4.c;
                    iMax4 = Math.max(iQ7, c0683ra4.d0);
                    iMax5 = Math.max(c0683ra.k(), c0683ra4.e0);
                    i15 = 0;
                    z6 = false;
                    while (i15 < size2) {
                        c0648qa2 = arrayList.get(i15);
                        if (c0648qa2 instanceof C0923xy) {
                            iQ5 = c0648qa2.q();
                            iK4 = c0648qa2.k();
                            bVar6 = bVar2;
                            boolean zA2 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                            iQ6 = c0648qa2.q();
                            z7 = zA2;
                            iK5 = c0648qa2.k();
                            if (iQ6 != iQ5) {
                                c0648qa2.O(iQ6);
                                if (z4) {
                                    iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                                }
                                z7 = true;
                            }
                            if (iK5 != iK4) {
                                c0648qa2.L(iK5);
                                if (z5) {
                                    iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                                }
                                z7 = true;
                            }
                            z6 = z7 | ((C0923xy) c0648qa2).A0;
                        } else {
                            bVar6 = bVar2;
                        }
                        i15++;
                        bVar2 = bVar6;
                        i12 = i12;
                    }
                    int i36 = i12;
                    bVar3 = bVar2;
                    i16 = 0;
                    while (i16 < 2) {
                        i17 = 0;
                        while (i17 < size2) {
                            c0648qa = arrayList.get(i17);
                            if (c0648qa instanceof Sg) {
                                if (c0648qa.i0 == 8) {
                                    bVar5 = bVar3;
                                    arrayList3 = arrayList;
                                    i19 = size2;
                                } else {
                                    iQ3 = c0648qa.q();
                                    iK2 = c0648qa.k();
                                    arrayList3 = arrayList;
                                    int i37 = c0648qa.c0;
                                    i19 = size2;
                                    zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                    iQ4 = c0648qa.q();
                                    bVar5 = bVar3;
                                    iK3 = c0648qa.k();
                                    if (iQ4 != iQ3) {
                                        c0648qa.O(iQ4);
                                        if (!z4) {
                                        }
                                        zA = true;
                                    }
                                    if (iK3 != iK2) {
                                        c0648qa.L(iK3);
                                        if (!z5) {
                                        }
                                        zA = true;
                                    }
                                    if (c0648qa.F) {
                                        z6 = zA;
                                    } else {
                                        z6 = zA;
                                    }
                                }
                            } else if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i38 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                            i17++;
                            arrayList = arrayList3;
                            size2 = i19;
                            bVar3 = bVar5;
                        }
                        bVar4 = bVar3;
                        arrayList2 = arrayList;
                        i18 = size2;
                        if (z6) {
                            break;
                            break;
                        }
                        i16++;
                        c0965z4.b(c0683ra, i16, i13, i14);
                        bVar3 = bVar4;
                        arrayList = arrayList2;
                        size2 = i18;
                        z6 = false;
                    }
                    c0683ra3 = c0683ra;
                    i12 = i36;
                }
                c0683ra3.F0 = i12;
                Gj.p = c0683ra3.W(512);
            }
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    i5 = 1;
                } else {
                    iMin2 = Math.min(this.h - i33, i32);
                    i5 = 1;
                }
                iQ = c0683ra.q();
                rb = c0683ra3.u0;
                i6 = iMin;
                if (i6 == iQ) {
                    rb.c = true;
                } else {
                    rb.c = true;
                }
                c0683ra3.a0 = 0;
                c0683ra3.b0 = 0;
                int i39 = this.g - i34;
                iArr = c0683ra3.D;
                iArr[0] = i39;
                iArr[1] = this.h - i33;
                c0683ra3.d0 = 0;
                c0683ra3.e0 = 0;
                c0683ra3.M(i4);
                c0683ra3.O(i6);
                c0683ra3.N(i5);
                c0683ra3.L(iMin2);
                i7 = this.e - i34;
                if (i7 < 0) {
                    c0683ra3.d0 = 0;
                } else {
                    c0683ra3.d0 = i7;
                }
                i8 = this.f - i33;
                if (i8 < 0) {
                    c0683ra3.e0 = 0;
                } else {
                    c0683ra3.e0 = i8;
                }
                c0683ra3.z0 = iMax;
                c0683ra3.A0 = iMax6;
                c0965z4 = c0683ra3.t0;
                c0965z4.getClass();
                bVar = c0683ra3.w0;
                size = c0683ra3.s0.size();
                iQ2 = c0683ra.q();
                iK = c0683ra.k();
                zO = C0548ni.o(i, 128);
                if (zO) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i29 = 0;
                    while (true) {
                        if (i29 < size) {
                            c0648qa7 = c0683ra3.s0.get(i29);
                            iArr4 = c0648qa7.r0;
                            if (iArr4[0] == 3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (iArr4[1] == 3) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!c0648qa7.x()) {
                            }
                            i9 = 1073741824;
                            z = false;
                        } else {
                            i9 = 1073741824;
                        }
                    }
                } else {
                    i9 = 1073741824;
                }
                z2 = ((mode != i9 && mode2 == i9) || zO) & z;
                if (z2) {
                    iMin3 = Math.min(iArr[0], i31);
                    iMin4 = Math.min(iArr[1], i32);
                    if (mode == 1073741824) {
                        c0683ra3.O(iMin3);
                        c0683ra3.u0.b = true;
                    }
                    if (mode2 == 1073741824) {
                        c0683ra3.L(iMin4);
                        c0683ra3.u0.b = true;
                    }
                    if (mode == 1073741824) {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg6 = c0648qa8.d;
                                vg6.e.j = false;
                                vg6.g = false;
                                vg6.n();
                                C0958yx c0958yx6 = c0648qa8.e;
                                c0958yx6.e.j = false;
                                c0958yx6.g = false;
                                c0958yx6.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg7 = c0683ra2.d;
                            vg7.e.j = false;
                            vg7.g = false;
                            vg7.n();
                            C0958yx c0958yx7 = c0683ra2.e;
                            c0958yx7.e.j = false;
                            c0958yx7.g = false;
                            c0958yx7.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    } else {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg8 = c0648qa8.d;
                                vg8.e.j = false;
                                vg8.g = false;
                                vg8.n();
                                C0958yx c0958yx8 = c0648qa8.e;
                                c0958yx8.e.j = false;
                                c0958yx8.g = false;
                                c0958yx8.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg9 = c0683ra2.d;
                            vg9.e.j = false;
                            vg9.g = false;
                            vg9.n();
                            C0958yx c0958yx9 = c0683ra2.e;
                            c0958yx9.e.j = false;
                            c0958yx9.g = false;
                            c0958yx9.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    }
                    if (zU) {
                        if (mode == i24) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (mode2 == i24) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0683ra3.P(z10, z11);
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    i11 = 0;
                    zU = false;
                }
                if (zU) {
                }
                i12 = c0683ra3.F0;
                if (size > 0) {
                    size3 = c0683ra3.s0.size();
                    boolean zW2 = c0683ra3.W(64);
                    bVar7 = c0683ra3.w0;
                    while (i20 < size3) {
                        c0648qa6 = c0683ra3.s0.get(i20);
                        if (!(c0648qa6 instanceof Bg)) {
                            iJ = c0648qa6.j(0);
                            int iJ3 = c0648qa6.j(1);
                            if (iJ == 3) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                            }
                            if (!z8) {
                                c0965z4.a(0, bVar7, c0648qa6);
                            }
                        }
                    }
                    constraintLayout = ((b) bVar7).a;
                    childCount = constraintLayout.getChildCount();
                    while (i21 < childCount) {
                        childAt = constraintLayout.getChildAt(i21);
                        if (childAt instanceof e) {
                            eVar = (e) childAt;
                            if (eVar.c == null) {
                                a aVar3 = (a) eVar.getLayoutParams();
                                aVar = (a) eVar.c.getLayoutParams();
                                c0648qa3 = aVar.q0;
                                c0648qa3.i0 = 0;
                                c0648qa4 = aVar3.q0;
                                if (c0648qa4.r0[0] != 1) {
                                    c0648qa4.O(c0648qa3.q());
                                }
                                c0648qa5 = aVar3.q0;
                                if (c0648qa5.r0[1] != 1) {
                                    c0648qa5.L(aVar.q0.k());
                                }
                                aVar.q0.i0 = 8;
                            }
                        }
                    }
                    arrayList4 = constraintLayout.c;
                    size4 = arrayList4.size();
                    if (size4 > 0) {
                        while (i22 < size4) {
                            arrayList4.get(i22).getClass();
                        }
                    }
                }
                c0965z4.c(c0683ra3);
                arrayList = c0965z4.a;
                size2 = arrayList.size();
                i13 = iQ2;
                if (size > 0) {
                    i14 = i10;
                    c = 0;
                    c0965z4.b(c0683ra3, 0, i13, i14);
                } else {
                    i14 = i10;
                    c = 0;
                }
                if (size2 > 0) {
                    iArr2 = c0683ra3.r0;
                    if (iArr2[c] == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (iArr2[1] == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int iQ8 = c0683ra.q();
                    C0683ra c0683ra5 = c0965z4.c;
                    iMax4 = Math.max(iQ8, c0683ra5.d0);
                    iMax5 = Math.max(c0683ra.k(), c0683ra5.e0);
                    i15 = 0;
                    z6 = false;
                    while (i15 < size2) {
                        c0648qa2 = arrayList.get(i15);
                        if (c0648qa2 instanceof C0923xy) {
                            bVar6 = bVar2;
                        } else {
                            iQ5 = c0648qa2.q();
                            iK4 = c0648qa2.k();
                            bVar6 = bVar2;
                            boolean zA3 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                            iQ6 = c0648qa2.q();
                            z7 = zA3;
                            iK5 = c0648qa2.k();
                            if (iQ6 != iQ5) {
                                c0648qa2.O(iQ6);
                                if (z4) {
                                    iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                                }
                                z7 = true;
                            }
                            if (iK5 != iK4) {
                                c0648qa2.L(iK5);
                                if (z5) {
                                    iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                                }
                                z7 = true;
                            }
                            z6 = z7 | ((C0923xy) c0648qa2).A0;
                        }
                        i15++;
                        bVar2 = bVar6;
                        i12 = i12;
                    }
                    int i310 = i12;
                    bVar3 = bVar2;
                    i16 = 0;
                    while (i16 < 2) {
                        i17 = 0;
                        while (i17 < size2) {
                            c0648qa = arrayList.get(i17);
                            if (c0648qa instanceof Sg) {
                                if (c0648qa.i0 == 8) {
                                    bVar5 = bVar3;
                                    arrayList3 = arrayList;
                                    i19 = size2;
                                } else {
                                    iQ3 = c0648qa.q();
                                    iK2 = c0648qa.k();
                                    arrayList3 = arrayList;
                                    int i311 = c0648qa.c0;
                                    i19 = size2;
                                    zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                    iQ4 = c0648qa.q();
                                    bVar5 = bVar3;
                                    iK3 = c0648qa.k();
                                    if (iQ4 != iQ3) {
                                        c0648qa.O(iQ4);
                                        if (!z4) {
                                        }
                                        zA = true;
                                    }
                                    if (iK3 != iK2) {
                                        c0648qa.L(iK3);
                                        if (!z5) {
                                        }
                                        zA = true;
                                    }
                                    if (c0648qa.F) {
                                        z6 = zA;
                                    } else {
                                        z6 = zA;
                                    }
                                }
                            } else if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i312 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                            i17++;
                            arrayList = arrayList3;
                            size2 = i19;
                            bVar3 = bVar5;
                        }
                        bVar4 = bVar3;
                        arrayList2 = arrayList;
                        i18 = size2;
                        if (z6) {
                            break;
                            break;
                        }
                        i16++;
                        c0965z4.b(c0683ra, i16, i13, i14);
                        bVar3 = bVar4;
                        arrayList = arrayList2;
                        size2 = i18;
                        z6 = false;
                    }
                    c0683ra3 = c0683ra;
                    i12 = i310;
                }
                c0683ra3.F0 = i12;
                Gj.p = c0683ra3.W(512);
            }
            if (childCount2 == 0) {
                iMax3 = Math.max(0, this.f);
            } else {
                i5 = 2;
            }
            iMin2 = 0;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i313 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i313;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg10 = c0648qa8.d;
                            vg10.e.j = false;
                            vg10.g = false;
                            vg10.n();
                            C0958yx c0958yx10 = c0648qa8.e;
                            c0958yx10.e.j = false;
                            c0958yx10.g = false;
                            c0958yx10.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg11 = c0683ra2.d;
                        vg11.e.j = false;
                        vg11.g = false;
                        vg11.n();
                        C0958yx c0958yx11 = c0683ra2.e;
                        c0958yx11.e.j = false;
                        c0958yx11.g = false;
                        c0958yx11.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg12 = c0648qa8.d;
                            vg12.e.j = false;
                            vg12.g = false;
                            vg12.n();
                            C0958yx c0958yx12 = c0648qa8.e;
                            c0958yx12.e.j = false;
                            c0958yx12.g = false;
                            c0958yx12.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg13 = c0683ra2.d;
                        vg13.e.j = false;
                        vg13.g = false;
                        vg13.n();
                        C0958yx c0958yx13 = c0683ra2.e;
                        c0958yx13.e.j = false;
                        c0958yx13.g = false;
                        c0958yx13.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW3 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ4 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar4 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar4.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar4.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ9 = c0683ra.q();
                C0683ra c0683ra6 = c0965z4.c;
                iMax4 = Math.max(iQ9, c0683ra6.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra6.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA4 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA4;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i314 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i315 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i316 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i314;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
            iMin2 = iMax3;
            i5 = 2;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i317 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i317;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg14 = c0648qa8.d;
                            vg14.e.j = false;
                            vg14.g = false;
                            vg14.n();
                            C0958yx c0958yx14 = c0648qa8.e;
                            c0958yx14.e.j = false;
                            c0958yx14.g = false;
                            c0958yx14.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg15 = c0683ra2.d;
                        vg15.e.j = false;
                        vg15.g = false;
                        vg15.n();
                        C0958yx c0958yx15 = c0683ra2.e;
                        c0958yx15.e.j = false;
                        c0958yx15.g = false;
                        c0958yx15.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg16 = c0648qa8.d;
                            vg16.e.j = false;
                            vg16.g = false;
                            vg16.n();
                            C0958yx c0958yx16 = c0648qa8.e;
                            c0958yx16.e.j = false;
                            c0958yx16.g = false;
                            c0958yx16.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg17 = c0683ra2.d;
                        vg17.e.j = false;
                        vg17.g = false;
                        vg17.n();
                        C0958yx c0958yx17 = c0683ra2.e;
                        c0958yx17.e.j = false;
                        c0958yx17.g = false;
                        c0958yx17.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW4 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ5 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar5 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar5.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar5.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ10 = c0683ra.q();
                C0683ra c0683ra7 = c0965z4.c;
                iMax4 = Math.max(iQ10, c0683ra7.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra7.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA5 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA5;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i318 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i319 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i3110 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i318;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (mode != 0) {
            if (mode != 1073741824) {
                i4 = 1;
            } else {
                iMin = Math.min(this.g - i34, i31);
                i4 = 1;
            }
            if (mode2 != Integer.MIN_VALUE) {
                if (childCount2 == 0) {
                    iMax3 = Math.max(0, this.f);
                } else {
                    iMin2 = i32;
                }
                i5 = 2;
                iQ = c0683ra.q();
                rb = c0683ra3.u0;
                i6 = iMin;
                if (i6 == iQ) {
                    rb.c = true;
                } else {
                    rb.c = true;
                }
                c0683ra3.a0 = 0;
                c0683ra3.b0 = 0;
                int i3111 = this.g - i34;
                iArr = c0683ra3.D;
                iArr[0] = i3111;
                iArr[1] = this.h - i33;
                c0683ra3.d0 = 0;
                c0683ra3.e0 = 0;
                c0683ra3.M(i4);
                c0683ra3.O(i6);
                c0683ra3.N(i5);
                c0683ra3.L(iMin2);
                i7 = this.e - i34;
                if (i7 < 0) {
                    c0683ra3.d0 = 0;
                } else {
                    c0683ra3.d0 = i7;
                }
                i8 = this.f - i33;
                if (i8 < 0) {
                    c0683ra3.e0 = 0;
                } else {
                    c0683ra3.e0 = i8;
                }
                c0683ra3.z0 = iMax;
                c0683ra3.A0 = iMax6;
                c0965z4 = c0683ra3.t0;
                c0965z4.getClass();
                bVar = c0683ra3.w0;
                size = c0683ra3.s0.size();
                iQ2 = c0683ra.q();
                iK = c0683ra.k();
                zO = C0548ni.o(i, 128);
                if (zO) {
                    z = true;
                } else {
                    z = true;
                }
                if (z) {
                    i29 = 0;
                    while (true) {
                        if (i29 < size) {
                            c0648qa7 = c0683ra3.s0.get(i29);
                            iArr4 = c0648qa7.r0;
                            if (iArr4[0] == 3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (iArr4[1] == 3) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (!c0648qa7.x()) {
                            }
                            i9 = 1073741824;
                            z = false;
                        } else {
                            i9 = 1073741824;
                        }
                    }
                } else {
                    i9 = 1073741824;
                }
                z2 = ((mode != i9 && mode2 == i9) || zO) & z;
                if (z2) {
                    iMin3 = Math.min(iArr[0], i31);
                    iMin4 = Math.min(iArr[1], i32);
                    if (mode == 1073741824) {
                        c0683ra3.O(iMin3);
                        c0683ra3.u0.b = true;
                    }
                    if (mode2 == 1073741824) {
                        c0683ra3.L(iMin4);
                        c0683ra3.u0.b = true;
                    }
                    if (mode == 1073741824) {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg18 = c0648qa8.d;
                                vg18.e.j = false;
                                vg18.g = false;
                                vg18.n();
                                C0958yx c0958yx18 = c0648qa8.e;
                                c0958yx18.e.j = false;
                                c0958yx18.g = false;
                                c0958yx18.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg19 = c0683ra2.d;
                            vg19.e.j = false;
                            vg19.g = false;
                            vg19.n();
                            C0958yx c0958yx19 = c0683ra2.e;
                            c0958yx19.e.j = false;
                            c0958yx19.g = false;
                            c0958yx19.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    } else {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg110 = c0648qa8.d;
                                vg110.e.j = false;
                                vg110.g = false;
                                vg110.n();
                                C0958yx c0958yx110 = c0648qa8.e;
                                c0958yx110.e.j = false;
                                c0958yx110.g = false;
                                c0958yx110.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg111 = c0683ra2.d;
                            vg111.e.j = false;
                            vg111.g = false;
                            vg111.n();
                            C0958yx c0958yx111 = c0683ra2.e;
                            c0958yx111.e.j = false;
                            c0958yx111.g = false;
                            c0958yx111.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    }
                    if (zU) {
                        if (mode == i24) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (mode2 == i24) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0683ra3.P(z10, z11);
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    i11 = 0;
                    zU = false;
                }
                if (zU) {
                }
                i12 = c0683ra3.F0;
                if (size > 0) {
                    size3 = c0683ra3.s0.size();
                    boolean zW5 = c0683ra3.W(64);
                    bVar7 = c0683ra3.w0;
                    while (i20 < size3) {
                        c0648qa6 = c0683ra3.s0.get(i20);
                        if (!(c0648qa6 instanceof Bg)) {
                            iJ = c0648qa6.j(0);
                            int iJ6 = c0648qa6.j(1);
                            if (iJ == 3) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                            }
                            if (!z8) {
                                c0965z4.a(0, bVar7, c0648qa6);
                            }
                        }
                    }
                    constraintLayout = ((b) bVar7).a;
                    childCount = constraintLayout.getChildCount();
                    while (i21 < childCount) {
                        childAt = constraintLayout.getChildAt(i21);
                        if (childAt instanceof e) {
                            eVar = (e) childAt;
                            if (eVar.c == null) {
                                a aVar6 = (a) eVar.getLayoutParams();
                                aVar = (a) eVar.c.getLayoutParams();
                                c0648qa3 = aVar.q0;
                                c0648qa3.i0 = 0;
                                c0648qa4 = aVar6.q0;
                                if (c0648qa4.r0[0] != 1) {
                                    c0648qa4.O(c0648qa3.q());
                                }
                                c0648qa5 = aVar6.q0;
                                if (c0648qa5.r0[1] != 1) {
                                    c0648qa5.L(aVar.q0.k());
                                }
                                aVar.q0.i0 = 8;
                            }
                        }
                    }
                    arrayList4 = constraintLayout.c;
                    size4 = arrayList4.size();
                    if (size4 > 0) {
                        while (i22 < size4) {
                            arrayList4.get(i22).getClass();
                        }
                    }
                }
                c0965z4.c(c0683ra3);
                arrayList = c0965z4.a;
                size2 = arrayList.size();
                i13 = iQ2;
                if (size > 0) {
                    i14 = i10;
                    c = 0;
                    c0965z4.b(c0683ra3, 0, i13, i14);
                } else {
                    i14 = i10;
                    c = 0;
                }
                if (size2 > 0) {
                    iArr2 = c0683ra3.r0;
                    if (iArr2[c] == 2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (iArr2[1] == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int iQ11 = c0683ra.q();
                    C0683ra c0683ra8 = c0965z4.c;
                    iMax4 = Math.max(iQ11, c0683ra8.d0);
                    iMax5 = Math.max(c0683ra.k(), c0683ra8.e0);
                    i15 = 0;
                    z6 = false;
                    while (i15 < size2) {
                        c0648qa2 = arrayList.get(i15);
                        if (c0648qa2 instanceof C0923xy) {
                            bVar6 = bVar2;
                        } else {
                            iQ5 = c0648qa2.q();
                            iK4 = c0648qa2.k();
                            bVar6 = bVar2;
                            boolean zA6 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                            iQ6 = c0648qa2.q();
                            z7 = zA6;
                            iK5 = c0648qa2.k();
                            if (iQ6 != iQ5) {
                                c0648qa2.O(iQ6);
                                if (z4) {
                                    iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                                }
                                z7 = true;
                            }
                            if (iK5 != iK4) {
                                c0648qa2.L(iK5);
                                if (z5) {
                                    iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                                }
                                z7 = true;
                            }
                            z6 = z7 | ((C0923xy) c0648qa2).A0;
                        }
                        i15++;
                        bVar2 = bVar6;
                        i12 = i12;
                    }
                    int i3112 = i12;
                    bVar3 = bVar2;
                    i16 = 0;
                    while (i16 < 2) {
                        i17 = 0;
                        while (i17 < size2) {
                            c0648qa = arrayList.get(i17);
                            if (c0648qa instanceof Sg) {
                                if (c0648qa.i0 == 8) {
                                    bVar5 = bVar3;
                                    arrayList3 = arrayList;
                                    i19 = size2;
                                } else {
                                    iQ3 = c0648qa.q();
                                    iK2 = c0648qa.k();
                                    arrayList3 = arrayList;
                                    int i3113 = c0648qa.c0;
                                    i19 = size2;
                                    zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                    iQ4 = c0648qa.q();
                                    bVar5 = bVar3;
                                    iK3 = c0648qa.k();
                                    if (iQ4 != iQ3) {
                                        c0648qa.O(iQ4);
                                        if (!z4) {
                                        }
                                        zA = true;
                                    }
                                    if (iK3 != iK2) {
                                        c0648qa.L(iK3);
                                        if (!z5) {
                                        }
                                        zA = true;
                                    }
                                    if (c0648qa.F) {
                                        z6 = zA;
                                    } else {
                                        z6 = zA;
                                    }
                                }
                            } else if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i3114 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                            i17++;
                            arrayList = arrayList3;
                            size2 = i19;
                            bVar3 = bVar5;
                        }
                        bVar4 = bVar3;
                        arrayList2 = arrayList;
                        i18 = size2;
                        if (z6) {
                            break;
                            break;
                        }
                        i16++;
                        c0965z4.b(c0683ra, i16, i13, i14);
                        bVar3 = bVar4;
                        arrayList = arrayList2;
                        size2 = i18;
                        z6 = false;
                    }
                    c0683ra3 = c0683ra;
                    i12 = i3112;
                }
                c0683ra3.F0 = i12;
                Gj.p = c0683ra3.W(512);
            }
            if (mode2 != 0) {
                if (mode2 != 1073741824) {
                    i5 = 1;
                } else {
                    iMin2 = Math.min(this.h - i33, i32);
                    i5 = 1;
                }
                iQ = c0683ra.q();
                rb = c0683ra3.u0;
                i6 = iMin;
                if (i6 == iQ || iMin2 != c0683ra.k()) {
                    rb.c = true;
                }
                c0683ra3.a0 = 0;
                c0683ra3.b0 = 0;
                int i3115 = this.g - i34;
                iArr = c0683ra3.D;
                iArr[0] = i3115;
                iArr[1] = this.h - i33;
                c0683ra3.d0 = 0;
                c0683ra3.e0 = 0;
                c0683ra3.M(i4);
                c0683ra3.O(i6);
                c0683ra3.N(i5);
                c0683ra3.L(iMin2);
                i7 = this.e - i34;
                if (i7 < 0) {
                    c0683ra3.d0 = 0;
                } else {
                    c0683ra3.d0 = i7;
                }
                i8 = this.f - i33;
                if (i8 < 0) {
                    c0683ra3.e0 = 0;
                } else {
                    c0683ra3.e0 = i8;
                }
                c0683ra3.z0 = iMax;
                c0683ra3.A0 = iMax6;
                c0965z4 = c0683ra3.t0;
                c0965z4.getClass();
                bVar = c0683ra3.w0;
                size = c0683ra3.s0.size();
                iQ2 = c0683ra.q();
                iK = c0683ra.k();
                zO = C0548ni.o(i, 128);
                if (zO || C0548ni.o(i, 64)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i29 = 0;
                    while (true) {
                        if (i29 < size) {
                            c0648qa7 = c0683ra3.s0.get(i29);
                            iArr4 = c0648qa7.r0;
                            if (iArr4[0] == 3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (iArr4[1] == 3) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14 || !z15 || c0648qa7.Y <= 0.0f) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if ((!c0648qa7.x() && z16) || ((c0648qa7.y() && z16) || (c0648qa7 instanceof C0923xy) || c0648qa7.x() || c0648qa7.y())) {
                                i9 = 1073741824;
                                z = false;
                            }
                        } else {
                            i9 = 1073741824;
                        }
                    }
                } else {
                    i9 = 1073741824;
                }
                z2 = ((mode != i9 && mode2 == i9) || zO) & z;
                if (z2) {
                    iMin3 = Math.min(iArr[0], i31);
                    iMin4 = Math.min(iArr[1], i32);
                    if (mode == 1073741824 && c0683ra.q() != iMin3) {
                        c0683ra3.O(iMin3);
                        c0683ra3.u0.b = true;
                    }
                    if (mode2 == 1073741824 && c0683ra.k() != iMin4) {
                        c0683ra3.L(iMin4);
                        c0683ra3.u0.b = true;
                    }
                    if (mode == 1073741824 || mode2 != 1073741824) {
                        z3 = z2;
                        bVar2 = bVar;
                        iQ2 = iQ2;
                        i10 = iK;
                        z9 = rb.b;
                        c0683ra2 = rb.a;
                        if (z9) {
                            while (r0.hasNext()) {
                                c0648qa8.h();
                                c0648qa8.a = false;
                                Vg vg112 = c0648qa8.d;
                                vg112.e.j = false;
                                vg112.g = false;
                                vg112.n();
                                C0958yx c0958yx112 = c0648qa8.e;
                                c0958yx112.e.j = false;
                                c0958yx112.g = false;
                                c0958yx112.m();
                            }
                            i23 = 0;
                            c0683ra2.h();
                            c0683ra2.a = false;
                            Vg vg113 = c0683ra2.d;
                            vg113.e.j = false;
                            vg113.g = false;
                            vg113.n();
                            C0958yx c0958yx113 = c0683ra2.e;
                            c0958yx113.e.j = false;
                            c0958yx113.g = false;
                            c0958yx113.m();
                            rb.c();
                        } else {
                            i23 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra2.a0 = i23;
                        c0683ra2.b0 = i23;
                        c0683ra2.d.h.d(i23);
                        c0683ra2.e.h.d(i23);
                        i24 = 1073741824;
                        if (mode == 1073741824) {
                            zU = c0683ra3.U(i23, zO);
                            i11 = 1;
                        } else {
                            i11 = 0;
                            zU = true;
                        }
                        if (mode2 == 1073741824) {
                            zU &= c0683ra3.U(1, zO);
                            i11++;
                        }
                    } else {
                        boolean z17 = rb.b;
                        C0683ra c0683ra9 = rb.a;
                        if (z17 || rb.c) {
                            for (C0648qa c0648qa9 : c0683ra9.s0) {
                                c0648qa9.h();
                                c0648qa9.a = false;
                                c0648qa9.d.n();
                                c0648qa9.e.m();
                            }
                            i25 = 0;
                            c0683ra9.h();
                            c0683ra9.a = false;
                            c0683ra9.d.n();
                            c0683ra9.e.m();
                            rb.c = false;
                        } else {
                            i25 = 0;
                        }
                        rb.b(rb.d);
                        c0683ra9.a0 = i25;
                        c0683ra9.b0 = i25;
                        int iJ7 = c0683ra9.j(i25);
                        int iJ8 = c0683ra9.j(1);
                        if (rb.b) {
                            rb.c();
                        }
                        int iR = c0683ra9.r();
                        int iS = c0683ra9.s();
                        z3 = z2;
                        c0683ra9.d.h.d(iR);
                        c0683ra9.e.h.d(iS);
                        rb.g();
                        ArrayList<Ky> arrayList5 = rb.e;
                        bVar2 = bVar;
                        if (iJ7 == 2 || iJ8 == 2) {
                            if (zO) {
                                Iterator<Ky> it2 = arrayList5.iterator();
                                while (it2.hasNext()) {
                                    if (!it2.next().k()) {
                                        zO = false;
                                        break;
                                    }
                                }
                            }
                            if (zO && iJ7 == 2) {
                                c0683ra9.M(1);
                                c0683ra9.O(rb.d(c0683ra9, 0));
                                c0683ra9.d.e.d(c0683ra9.q());
                            }
                            if (zO && iJ8 == 2) {
                                i26 = 1;
                                c0683ra9.N(1);
                                c0683ra9.L(rb.d(c0683ra9, 1));
                                c0683ra9.e.e.d(c0683ra9.k());
                            }
                            iArr3 = c0683ra9.r0;
                            i10 = iK;
                            i27 = iArr3[0];
                            if (i27 != i26 || i27 == 4) {
                                int iQ12 = c0683ra9.q() + iR;
                                c0683ra9.d.i.d(iQ12);
                                c0683ra9.d.e.d(iQ12 - iR);
                                rb.g();
                                i28 = iArr3[1];
                                if (i28 != 1 || i28 == 4) {
                                    int iK6 = c0683ra9.k() + iS;
                                    c0683ra9.e.i.d(iK6);
                                    c0683ra9.e.e.d(iK6 - iS);
                                }
                                rb.g();
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            for (Ky ky : arrayList5) {
                                if (ky.b == c0683ra9 || ky.g) {
                                    ky.e();
                                }
                            }
                            it = arrayList5.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z13 = true;
                                    break;
                                }
                                next = it.next();
                                if (!z12 || next.b != c0683ra9) {
                                    if (next.h.j || ((!next.i.j && !(next instanceof Cg)) || (!next.e.j && !(next instanceof C0717s8) && !(next instanceof Cg)))) {
                                        z13 = false;
                                        break;
                                    }
                                }
                            }
                            c0683ra9.M(iJ7);
                            c0683ra9.N(iJ8);
                            zU = z13;
                            i24 = 1073741824;
                            i11 = 2;
                        } else {
                            iQ2 = iQ2;
                        }
                        i26 = 1;
                        iArr3 = c0683ra9.r0;
                        i10 = iK;
                        i27 = iArr3[0];
                        if (i27 != i26) {
                            int iQ13 = c0683ra9.q() + iR;
                            c0683ra9.d.i.d(iQ13);
                            c0683ra9.d.e.d(iQ13 - iR);
                            rb.g();
                            i28 = iArr3[1];
                            if (i28 != 1) {
                                int iK7 = c0683ra9.k() + iS;
                                c0683ra9.e.i.d(iK7);
                                c0683ra9.e.e.d(iK7 - iS);
                            } else {
                                int iK8 = c0683ra9.k() + iS;
                                c0683ra9.e.i.d(iK8);
                                c0683ra9.e.e.d(iK8 - iS);
                            }
                            rb.g();
                            z12 = true;
                        } else {
                            int iQ14 = c0683ra9.q() + iR;
                            c0683ra9.d.i.d(iQ14);
                            c0683ra9.d.e.d(iQ14 - iR);
                            rb.g();
                            i28 = iArr3[1];
                            if (i28 != 1) {
                                int iK9 = c0683ra9.k() + iS;
                                c0683ra9.e.i.d(iK9);
                                c0683ra9.e.e.d(iK9 - iS);
                            } else {
                                int iK10 = c0683ra9.k() + iS;
                                c0683ra9.e.i.d(iK10);
                                c0683ra9.e.e.d(iK10 - iS);
                            }
                            rb.g();
                            z12 = true;
                        }
                        while (r8.hasNext()) {
                            if (ky.b == c0683ra9) {
                            }
                            ky.e();
                        }
                        it = arrayList5.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z13 = true;
                                break;
                            }
                            next = it.next();
                            if (!z12) {
                            }
                            if (next.h.j) {
                            }
                            z13 = false;
                            break;
                        }
                        c0683ra9.M(iJ7);
                        c0683ra9.N(iJ8);
                        zU = z13;
                        i24 = 1073741824;
                        i11 = 2;
                    }
                    if (zU) {
                        if (mode == i24) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (mode2 == i24) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0683ra3.P(z10, z11);
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    i11 = 0;
                    zU = false;
                }
                if (zU || i11 != 2) {
                    i12 = c0683ra3.F0;
                    if (size > 0) {
                        size3 = c0683ra3.s0.size();
                        boolean zW6 = c0683ra3.W(64);
                        bVar7 = c0683ra3.w0;
                        while (i20 < size3) {
                            c0648qa6 = c0683ra3.s0.get(i20);
                            if (!(c0648qa6 instanceof Bg) && !(c0648qa6 instanceof C0606p4) && !c0648qa6.H && (!zW6 || (vg = c0648qa6.d) == null || (c0958yx = c0648qa6.e) == null || !vg.e.j || !c0958yx.e.j)) {
                                iJ = c0648qa6.j(0);
                                int iJ9 = c0648qa6.j(1);
                                if (iJ == 3 || c0648qa6.s == 1 || iJ9 != 3 || c0648qa6.t == 1) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                if (z8 && c0683ra3.W(1) && !(c0648qa6 instanceof C0923xy)) {
                                    if (iJ == 3 && c0648qa6.s == 0 && iJ9 != 3 && !c0648qa6.x()) {
                                        z8 = true;
                                    }
                                    if (iJ9 == 3 && c0648qa6.t == 0 && iJ != 3 && !c0648qa6.x()) {
                                        z8 = true;
                                    }
                                    if (iJ == 3 || iJ9 == 3) {
                                        if (c0648qa6.Y > 0.0f) {
                                            z8 = true;
                                        }
                                    }
                                    if (!z8) {
                                        c0965z4.a(0, bVar7, c0648qa6);
                                    }
                                }
                                if (!z8) {
                                    c0965z4.a(0, bVar7, c0648qa6);
                                }
                            }
                        }
                        constraintLayout = ((b) bVar7).a;
                        childCount = constraintLayout.getChildCount();
                        while (i21 < childCount) {
                            childAt = constraintLayout.getChildAt(i21);
                            if (childAt instanceof e) {
                                eVar = (e) childAt;
                                if (eVar.c == null) {
                                    a aVar7 = (a) eVar.getLayoutParams();
                                    aVar = (a) eVar.c.getLayoutParams();
                                    c0648qa3 = aVar.q0;
                                    c0648qa3.i0 = 0;
                                    c0648qa4 = aVar7.q0;
                                    if (c0648qa4.r0[0] != 1) {
                                        c0648qa4.O(c0648qa3.q());
                                    }
                                    c0648qa5 = aVar7.q0;
                                    if (c0648qa5.r0[1] != 1) {
                                        c0648qa5.L(aVar.q0.k());
                                    }
                                    aVar.q0.i0 = 8;
                                }
                            }
                        }
                        arrayList4 = constraintLayout.c;
                        size4 = arrayList4.size();
                        if (size4 > 0) {
                            while (i22 < size4) {
                                arrayList4.get(i22).getClass();
                            }
                        }
                    }
                    c0965z4.c(c0683ra3);
                    arrayList = c0965z4.a;
                    size2 = arrayList.size();
                    i13 = iQ2;
                    if (size > 0) {
                        i14 = i10;
                        c = 0;
                        c0965z4.b(c0683ra3, 0, i13, i14);
                    } else {
                        i14 = i10;
                        c = 0;
                    }
                    if (size2 > 0) {
                        iArr2 = c0683ra3.r0;
                        if (iArr2[c] == 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (iArr2[1] == 2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        int iQ15 = c0683ra.q();
                        C0683ra c0683ra10 = c0965z4.c;
                        iMax4 = Math.max(iQ15, c0683ra10.d0);
                        iMax5 = Math.max(c0683ra.k(), c0683ra10.e0);
                        i15 = 0;
                        z6 = false;
                        while (i15 < size2) {
                            c0648qa2 = arrayList.get(i15);
                            if (c0648qa2 instanceof C0923xy) {
                                bVar6 = bVar2;
                            } else {
                                iQ5 = c0648qa2.q();
                                iK4 = c0648qa2.k();
                                bVar6 = bVar2;
                                boolean zA7 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                                iQ6 = c0648qa2.q();
                                z7 = zA7;
                                iK5 = c0648qa2.k();
                                if (iQ6 != iQ5) {
                                    c0648qa2.O(iQ6);
                                    if (z4 && c0648qa2.r() + c0648qa2.W > iMax4) {
                                        iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                                    }
                                    z7 = true;
                                }
                                if (iK5 != iK4) {
                                    c0648qa2.L(iK5);
                                    if (z5 && c0648qa2.s() + c0648qa2.X > iMax5) {
                                        iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                                    }
                                    z7 = true;
                                }
                                z6 = z7 | ((C0923xy) c0648qa2).A0;
                            }
                            i15++;
                            bVar2 = bVar6;
                            i12 = i12;
                        }
                        int i3116 = i12;
                        bVar3 = bVar2;
                        i16 = 0;
                        while (i16 < 2) {
                            i17 = 0;
                            while (i17 < size2) {
                                c0648qa = arrayList.get(i17);
                                if (((c0648qa instanceof Sg) || (c0648qa instanceof C0923xy)) && !(c0648qa instanceof Bg)) {
                                    if (c0648qa.i0 == 8 && ((!z3 || !c0648qa.d.e.j || !c0648qa.e.e.j) && !(c0648qa instanceof C0923xy))) {
                                        iQ3 = c0648qa.q();
                                        iK2 = c0648qa.k();
                                        arrayList3 = arrayList;
                                        int i3117 = c0648qa.c0;
                                        i19 = size2;
                                        zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                        iQ4 = c0648qa.q();
                                        bVar5 = bVar3;
                                        iK3 = c0648qa.k();
                                        if (iQ4 != iQ3) {
                                            c0648qa.O(iQ4);
                                            if (!z4 && c0648qa.r() + c0648qa.W > iMax4) {
                                                iMax4 = Math.max(iMax4, c0648qa.i(4).e() + c0648qa.r() + c0648qa.W);
                                            }
                                            zA = true;
                                        }
                                        if (iK3 != iK2) {
                                            c0648qa.L(iK3);
                                            if (!z5 && c0648qa.s() + c0648qa.X > iMax5) {
                                                iMax5 = Math.max(iMax5, c0648qa.i(5).e() + c0648qa.s() + c0648qa.X);
                                            }
                                            zA = true;
                                        }
                                        if (c0648qa.F || i3117 == c0648qa.c0) {
                                            z6 = zA;
                                        } else {
                                            z6 = true;
                                        }
                                    }
                                    i17++;
                                    arrayList = arrayList3;
                                    size2 = i19;
                                    bVar3 = bVar5;
                                }
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                                i17++;
                                arrayList = arrayList3;
                                size2 = i19;
                                bVar3 = bVar5;
                            }
                            bVar4 = bVar3;
                            arrayList2 = arrayList;
                            i18 = size2;
                            if (z6) {
                                break;
                            }
                            i16++;
                            c0965z4.b(c0683ra, i16, i13, i14);
                            bVar3 = bVar4;
                            arrayList = arrayList2;
                            size2 = i18;
                            z6 = false;
                        }
                        c0683ra3 = c0683ra;
                        i12 = i3116;
                    }
                    c0683ra3.F0 = i12;
                    Gj.p = c0683ra3.W(512);
                }
                return;
            }
            if (childCount2 == 0) {
                iMax3 = Math.max(0, this.f);
            } else {
                i5 = 2;
            }
            iMin2 = 0;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i3118 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i3118;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        i29 = !c0648qa7.x() ? i29 + 1 : i29 + 1;
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg114 = c0648qa8.d;
                            vg114.e.j = false;
                            vg114.g = false;
                            vg114.n();
                            C0958yx c0958yx114 = c0648qa8.e;
                            c0958yx114.e.j = false;
                            c0958yx114.g = false;
                            c0958yx114.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg115 = c0683ra2.d;
                        vg115.e.j = false;
                        vg115.g = false;
                        vg115.n();
                        C0958yx c0958yx115 = c0683ra2.e;
                        c0958yx115.e.j = false;
                        c0958yx115.g = false;
                        c0958yx115.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg116 = c0648qa8.d;
                            vg116.e.j = false;
                            vg116.g = false;
                            vg116.n();
                            C0958yx c0958yx116 = c0648qa8.e;
                            c0958yx116.e.j = false;
                            c0958yx116.g = false;
                            c0958yx116.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg117 = c0683ra2.d;
                        vg117.e.j = false;
                        vg117.g = false;
                        vg117.n();
                        C0958yx c0958yx117 = c0683ra2.e;
                        c0958yx117.e.j = false;
                        c0958yx117.g = false;
                        c0958yx117.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW7 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ10 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar8 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar8.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar8.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ16 = c0683ra.q();
                C0683ra c0683ra11 = c0965z4.c;
                iMax4 = Math.max(iQ16, c0683ra11.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra11.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA8 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA8;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i3119 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i31110 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i31111 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i3119;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
            iMin2 = iMax3;
            i5 = 2;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i31112 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i31112;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg118 = c0648qa8.d;
                            vg118.e.j = false;
                            vg118.g = false;
                            vg118.n();
                            C0958yx c0958yx118 = c0648qa8.e;
                            c0958yx118.e.j = false;
                            c0958yx118.g = false;
                            c0958yx118.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg119 = c0683ra2.d;
                        vg119.e.j = false;
                        vg119.g = false;
                        vg119.n();
                        C0958yx c0958yx119 = c0683ra2.e;
                        c0958yx119.e.j = false;
                        c0958yx119.g = false;
                        c0958yx119.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg1110 = c0648qa8.d;
                            vg1110.e.j = false;
                            vg1110.g = false;
                            vg1110.n();
                            C0958yx c0958yx1110 = c0648qa8.e;
                            c0958yx1110.e.j = false;
                            c0958yx1110.g = false;
                            c0958yx1110.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg1111 = c0683ra2.d;
                        vg1111.e.j = false;
                        vg1111.g = false;
                        vg1111.n();
                        C0958yx c0958yx1111 = c0683ra2.e;
                        c0958yx1111.e.j = false;
                        c0958yx1111.g = false;
                        c0958yx1111.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW8 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ11 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar9 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar9.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar9.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ17 = c0683ra.q();
                C0683ra c0683ra12 = c0965z4.c;
                iMax4 = Math.max(iQ17, c0683ra12.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra12.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA9 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA9;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i31113 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i31114 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i31115 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i31113;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (childCount2 == 0) {
            iMax2 = Math.max(0, this.e);
        } else {
            i4 = 2;
        }
        iMin = 0;
        if (mode2 != Integer.MIN_VALUE) {
            if (childCount2 == 0) {
                iMax3 = Math.max(0, this.f);
            } else {
                iMin2 = i32;
            }
            i5 = 2;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i31116 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i31116;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg1112 = c0648qa8.d;
                            vg1112.e.j = false;
                            vg1112.g = false;
                            vg1112.n();
                            C0958yx c0958yx1112 = c0648qa8.e;
                            c0958yx1112.e.j = false;
                            c0958yx1112.g = false;
                            c0958yx1112.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg1113 = c0683ra2.d;
                        vg1113.e.j = false;
                        vg1113.g = false;
                        vg1113.n();
                        C0958yx c0958yx1113 = c0683ra2.e;
                        c0958yx1113.e.j = false;
                        c0958yx1113.g = false;
                        c0958yx1113.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg1114 = c0648qa8.d;
                            vg1114.e.j = false;
                            vg1114.g = false;
                            vg1114.n();
                            C0958yx c0958yx1114 = c0648qa8.e;
                            c0958yx1114.e.j = false;
                            c0958yx1114.g = false;
                            c0958yx1114.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg1115 = c0683ra2.d;
                        vg1115.e.j = false;
                        vg1115.g = false;
                        vg1115.n();
                        C0958yx c0958yx1115 = c0683ra2.e;
                        c0958yx1115.e.j = false;
                        c0958yx1115.g = false;
                        c0958yx1115.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW9 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ12 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar10 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar10.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar10.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ18 = c0683ra.q();
                C0683ra c0683ra13 = c0965z4.c;
                iMax4 = Math.max(iQ18, c0683ra13.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra13.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA10 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA10;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i31117 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i31118 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i31119 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i31117;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (mode2 != 0) {
            if (mode2 != 1073741824) {
                i5 = 1;
            } else {
                iMin2 = Math.min(this.h - i33, i32);
                i5 = 1;
            }
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i311110 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i311110;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg1116 = c0648qa8.d;
                            vg1116.e.j = false;
                            vg1116.g = false;
                            vg1116.n();
                            C0958yx c0958yx1116 = c0648qa8.e;
                            c0958yx1116.e.j = false;
                            c0958yx1116.g = false;
                            c0958yx1116.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg1117 = c0683ra2.d;
                        vg1117.e.j = false;
                        vg1117.g = false;
                        vg1117.n();
                        C0958yx c0958yx1117 = c0683ra2.e;
                        c0958yx1117.e.j = false;
                        c0958yx1117.g = false;
                        c0958yx1117.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg1118 = c0648qa8.d;
                            vg1118.e.j = false;
                            vg1118.g = false;
                            vg1118.n();
                            C0958yx c0958yx1118 = c0648qa8.e;
                            c0958yx1118.e.j = false;
                            c0958yx1118.g = false;
                            c0958yx1118.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg1119 = c0683ra2.d;
                        vg1119.e.j = false;
                        vg1119.g = false;
                        vg1119.n();
                        C0958yx c0958yx1119 = c0683ra2.e;
                        c0958yx1119.e.j = false;
                        c0958yx1119.g = false;
                        c0958yx1119.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW10 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ13 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar11 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar11.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar11.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ19 = c0683ra.q();
                C0683ra c0683ra14 = c0965z4.c;
                iMax4 = Math.max(iQ19, c0683ra14.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra14.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA11 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA11;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i311111 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i311112 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i311113 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i311111;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (childCount2 == 0) {
            iMax3 = Math.max(0, this.f);
        } else {
            i5 = 2;
        }
        iMin2 = 0;
        iQ = c0683ra.q();
        rb = c0683ra3.u0;
        i6 = iMin;
        if (i6 == iQ) {
            rb.c = true;
        } else {
            rb.c = true;
        }
        c0683ra3.a0 = 0;
        c0683ra3.b0 = 0;
        int i311114 = this.g - i34;
        iArr = c0683ra3.D;
        iArr[0] = i311114;
        iArr[1] = this.h - i33;
        c0683ra3.d0 = 0;
        c0683ra3.e0 = 0;
        c0683ra3.M(i4);
        c0683ra3.O(i6);
        c0683ra3.N(i5);
        c0683ra3.L(iMin2);
        i7 = this.e - i34;
        if (i7 < 0) {
            c0683ra3.d0 = 0;
        } else {
            c0683ra3.d0 = i7;
        }
        i8 = this.f - i33;
        if (i8 < 0) {
            c0683ra3.e0 = 0;
        } else {
            c0683ra3.e0 = i8;
        }
        c0683ra3.z0 = iMax;
        c0683ra3.A0 = iMax6;
        c0965z4 = c0683ra3.t0;
        c0965z4.getClass();
        bVar = c0683ra3.w0;
        size = c0683ra3.s0.size();
        iQ2 = c0683ra.q();
        iK = c0683ra.k();
        zO = C0548ni.o(i, 128);
        if (zO) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i29 = 0;
            while (true) {
                if (i29 < size) {
                    c0648qa7 = c0683ra3.s0.get(i29);
                    iArr4 = c0648qa7.r0;
                    if (iArr4[0] == 3) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (iArr4[1] == 3) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!c0648qa7.x()) {
                    }
                    i9 = 1073741824;
                    z = false;
                } else {
                    i9 = 1073741824;
                }
            }
        } else {
            i9 = 1073741824;
        }
        z2 = ((mode != i9 && mode2 == i9) || zO) & z;
        if (z2) {
            iMin3 = Math.min(iArr[0], i31);
            iMin4 = Math.min(iArr[1], i32);
            if (mode == 1073741824) {
                c0683ra3.O(iMin3);
                c0683ra3.u0.b = true;
            }
            if (mode2 == 1073741824) {
                c0683ra3.L(iMin4);
                c0683ra3.u0.b = true;
            }
            if (mode == 1073741824) {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg11110 = c0648qa8.d;
                        vg11110.e.j = false;
                        vg11110.g = false;
                        vg11110.n();
                        C0958yx c0958yx11110 = c0648qa8.e;
                        c0958yx11110.e.j = false;
                        c0958yx11110.g = false;
                        c0958yx11110.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg11111 = c0683ra2.d;
                    vg11111.e.j = false;
                    vg11111.g = false;
                    vg11111.n();
                    C0958yx c0958yx11111 = c0683ra2.e;
                    c0958yx11111.e.j = false;
                    c0958yx11111.g = false;
                    c0958yx11111.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg11112 = c0648qa8.d;
                        vg11112.e.j = false;
                        vg11112.g = false;
                        vg11112.n();
                        C0958yx c0958yx11112 = c0648qa8.e;
                        c0958yx11112.e.j = false;
                        c0958yx11112.g = false;
                        c0958yx11112.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg11113 = c0683ra2.d;
                    vg11113.e.j = false;
                    vg11113.g = false;
                    vg11113.n();
                    C0958yx c0958yx11113 = c0683ra2.e;
                    c0958yx11113.e.j = false;
                    c0958yx11113.g = false;
                    c0958yx11113.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            }
            if (zU) {
                if (mode == i24) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mode2 == i24) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c0683ra3.P(z10, z11);
            }
        } else {
            z3 = z2;
            bVar2 = bVar;
            iQ2 = iQ2;
            i10 = iK;
            i11 = 0;
            zU = false;
        }
        if (zU) {
        }
        i12 = c0683ra3.F0;
        if (size > 0) {
            size3 = c0683ra3.s0.size();
            boolean zW11 = c0683ra3.W(64);
            bVar7 = c0683ra3.w0;
            while (i20 < size3) {
                c0648qa6 = c0683ra3.s0.get(i20);
                if (!(c0648qa6 instanceof Bg)) {
                    iJ = c0648qa6.j(0);
                    int iJ14 = c0648qa6.j(1);
                    if (iJ == 3) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                    }
                    if (!z8) {
                        c0965z4.a(0, bVar7, c0648qa6);
                    }
                }
            }
            constraintLayout = ((b) bVar7).a;
            childCount = constraintLayout.getChildCount();
            while (i21 < childCount) {
                childAt = constraintLayout.getChildAt(i21);
                if (childAt instanceof e) {
                    eVar = (e) childAt;
                    if (eVar.c == null) {
                        a aVar12 = (a) eVar.getLayoutParams();
                        aVar = (a) eVar.c.getLayoutParams();
                        c0648qa3 = aVar.q0;
                        c0648qa3.i0 = 0;
                        c0648qa4 = aVar12.q0;
                        if (c0648qa4.r0[0] != 1) {
                            c0648qa4.O(c0648qa3.q());
                        }
                        c0648qa5 = aVar12.q0;
                        if (c0648qa5.r0[1] != 1) {
                            c0648qa5.L(aVar.q0.k());
                        }
                        aVar.q0.i0 = 8;
                    }
                }
            }
            arrayList4 = constraintLayout.c;
            size4 = arrayList4.size();
            if (size4 > 0) {
                while (i22 < size4) {
                    arrayList4.get(i22).getClass();
                }
            }
        }
        c0965z4.c(c0683ra3);
        arrayList = c0965z4.a;
        size2 = arrayList.size();
        i13 = iQ2;
        if (size > 0) {
            i14 = i10;
            c = 0;
            c0965z4.b(c0683ra3, 0, i13, i14);
        } else {
            i14 = i10;
            c = 0;
        }
        if (size2 > 0) {
            iArr2 = c0683ra3.r0;
            if (iArr2[c] == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iArr2[1] == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iQ110 = c0683ra.q();
            C0683ra c0683ra15 = c0965z4.c;
            iMax4 = Math.max(iQ110, c0683ra15.d0);
            iMax5 = Math.max(c0683ra.k(), c0683ra15.e0);
            i15 = 0;
            z6 = false;
            while (i15 < size2) {
                c0648qa2 = arrayList.get(i15);
                if (c0648qa2 instanceof C0923xy) {
                    bVar6 = bVar2;
                } else {
                    iQ5 = c0648qa2.q();
                    iK4 = c0648qa2.k();
                    bVar6 = bVar2;
                    boolean zA12 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                    iQ6 = c0648qa2.q();
                    z7 = zA12;
                    iK5 = c0648qa2.k();
                    if (iQ6 != iQ5) {
                        c0648qa2.O(iQ6);
                        if (z4) {
                            iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                        }
                        z7 = true;
                    }
                    if (iK5 != iK4) {
                        c0648qa2.L(iK5);
                        if (z5) {
                            iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                        }
                        z7 = true;
                    }
                    z6 = z7 | ((C0923xy) c0648qa2).A0;
                }
                i15++;
                bVar2 = bVar6;
                i12 = i12;
            }
            int i311115 = i12;
            bVar3 = bVar2;
            i16 = 0;
            while (i16 < 2) {
                i17 = 0;
                while (i17 < size2) {
                    c0648qa = arrayList.get(i17);
                    if (c0648qa instanceof Sg) {
                        if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i311116 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                    } else if (c0648qa.i0 == 8) {
                        bVar5 = bVar3;
                        arrayList3 = arrayList;
                        i19 = size2;
                    } else {
                        iQ3 = c0648qa.q();
                        iK2 = c0648qa.k();
                        arrayList3 = arrayList;
                        int i311117 = c0648qa.c0;
                        i19 = size2;
                        zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                        iQ4 = c0648qa.q();
                        bVar5 = bVar3;
                        iK3 = c0648qa.k();
                        if (iQ4 != iQ3) {
                            c0648qa.O(iQ4);
                            if (!z4) {
                            }
                            zA = true;
                        }
                        if (iK3 != iK2) {
                            c0648qa.L(iK3);
                            if (!z5) {
                            }
                            zA = true;
                        }
                        if (c0648qa.F) {
                            z6 = zA;
                        } else {
                            z6 = zA;
                        }
                    }
                    i17++;
                    arrayList = arrayList3;
                    size2 = i19;
                    bVar3 = bVar5;
                }
                bVar4 = bVar3;
                arrayList2 = arrayList;
                i18 = size2;
                if (z6) {
                    break;
                    break;
                }
                i16++;
                c0965z4.b(c0683ra, i16, i13, i14);
                bVar3 = bVar4;
                arrayList = arrayList2;
                size2 = i18;
                z6 = false;
            }
            c0683ra3 = c0683ra;
            i12 = i311115;
        }
        c0683ra3.F0 = i12;
        Gj.p = c0683ra3.W(512);
        iMin2 = iMax3;
        i5 = 2;
        iQ = c0683ra.q();
        rb = c0683ra3.u0;
        i6 = iMin;
        if (i6 == iQ) {
            rb.c = true;
        } else {
            rb.c = true;
        }
        c0683ra3.a0 = 0;
        c0683ra3.b0 = 0;
        int i311118 = this.g - i34;
        iArr = c0683ra3.D;
        iArr[0] = i311118;
        iArr[1] = this.h - i33;
        c0683ra3.d0 = 0;
        c0683ra3.e0 = 0;
        c0683ra3.M(i4);
        c0683ra3.O(i6);
        c0683ra3.N(i5);
        c0683ra3.L(iMin2);
        i7 = this.e - i34;
        if (i7 < 0) {
            c0683ra3.d0 = 0;
        } else {
            c0683ra3.d0 = i7;
        }
        i8 = this.f - i33;
        if (i8 < 0) {
            c0683ra3.e0 = 0;
        } else {
            c0683ra3.e0 = i8;
        }
        c0683ra3.z0 = iMax;
        c0683ra3.A0 = iMax6;
        c0965z4 = c0683ra3.t0;
        c0965z4.getClass();
        bVar = c0683ra3.w0;
        size = c0683ra3.s0.size();
        iQ2 = c0683ra.q();
        iK = c0683ra.k();
        zO = C0548ni.o(i, 128);
        if (zO) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i29 = 0;
            while (true) {
                if (i29 < size) {
                    c0648qa7 = c0683ra3.s0.get(i29);
                    iArr4 = c0648qa7.r0;
                    if (iArr4[0] == 3) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (iArr4[1] == 3) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!c0648qa7.x()) {
                    }
                    i9 = 1073741824;
                    z = false;
                } else {
                    i9 = 1073741824;
                }
            }
        } else {
            i9 = 1073741824;
        }
        z2 = ((mode != i9 && mode2 == i9) || zO) & z;
        if (z2) {
            iMin3 = Math.min(iArr[0], i31);
            iMin4 = Math.min(iArr[1], i32);
            if (mode == 1073741824) {
                c0683ra3.O(iMin3);
                c0683ra3.u0.b = true;
            }
            if (mode2 == 1073741824) {
                c0683ra3.L(iMin4);
                c0683ra3.u0.b = true;
            }
            if (mode == 1073741824) {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg11114 = c0648qa8.d;
                        vg11114.e.j = false;
                        vg11114.g = false;
                        vg11114.n();
                        C0958yx c0958yx11114 = c0648qa8.e;
                        c0958yx11114.e.j = false;
                        c0958yx11114.g = false;
                        c0958yx11114.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg11115 = c0683ra2.d;
                    vg11115.e.j = false;
                    vg11115.g = false;
                    vg11115.n();
                    C0958yx c0958yx11115 = c0683ra2.e;
                    c0958yx11115.e.j = false;
                    c0958yx11115.g = false;
                    c0958yx11115.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg11116 = c0648qa8.d;
                        vg11116.e.j = false;
                        vg11116.g = false;
                        vg11116.n();
                        C0958yx c0958yx11116 = c0648qa8.e;
                        c0958yx11116.e.j = false;
                        c0958yx11116.g = false;
                        c0958yx11116.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg11117 = c0683ra2.d;
                    vg11117.e.j = false;
                    vg11117.g = false;
                    vg11117.n();
                    C0958yx c0958yx11117 = c0683ra2.e;
                    c0958yx11117.e.j = false;
                    c0958yx11117.g = false;
                    c0958yx11117.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            }
            if (zU) {
                if (mode == i24) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mode2 == i24) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c0683ra3.P(z10, z11);
            }
        } else {
            z3 = z2;
            bVar2 = bVar;
            iQ2 = iQ2;
            i10 = iK;
            i11 = 0;
            zU = false;
        }
        if (zU) {
        }
        i12 = c0683ra3.F0;
        if (size > 0) {
            size3 = c0683ra3.s0.size();
            boolean zW12 = c0683ra3.W(64);
            bVar7 = c0683ra3.w0;
            while (i20 < size3) {
                c0648qa6 = c0683ra3.s0.get(i20);
                if (!(c0648qa6 instanceof Bg)) {
                    iJ = c0648qa6.j(0);
                    int iJ15 = c0648qa6.j(1);
                    if (iJ == 3) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                    }
                    if (!z8) {
                        c0965z4.a(0, bVar7, c0648qa6);
                    }
                }
            }
            constraintLayout = ((b) bVar7).a;
            childCount = constraintLayout.getChildCount();
            while (i21 < childCount) {
                childAt = constraintLayout.getChildAt(i21);
                if (childAt instanceof e) {
                    eVar = (e) childAt;
                    if (eVar.c == null) {
                        a aVar13 = (a) eVar.getLayoutParams();
                        aVar = (a) eVar.c.getLayoutParams();
                        c0648qa3 = aVar.q0;
                        c0648qa3.i0 = 0;
                        c0648qa4 = aVar13.q0;
                        if (c0648qa4.r0[0] != 1) {
                            c0648qa4.O(c0648qa3.q());
                        }
                        c0648qa5 = aVar13.q0;
                        if (c0648qa5.r0[1] != 1) {
                            c0648qa5.L(aVar.q0.k());
                        }
                        aVar.q0.i0 = 8;
                    }
                }
            }
            arrayList4 = constraintLayout.c;
            size4 = arrayList4.size();
            if (size4 > 0) {
                while (i22 < size4) {
                    arrayList4.get(i22).getClass();
                }
            }
        }
        c0965z4.c(c0683ra3);
        arrayList = c0965z4.a;
        size2 = arrayList.size();
        i13 = iQ2;
        if (size > 0) {
            i14 = i10;
            c = 0;
            c0965z4.b(c0683ra3, 0, i13, i14);
        } else {
            i14 = i10;
            c = 0;
        }
        if (size2 > 0) {
            iArr2 = c0683ra3.r0;
            if (iArr2[c] == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iArr2[1] == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iQ111 = c0683ra.q();
            C0683ra c0683ra16 = c0965z4.c;
            iMax4 = Math.max(iQ111, c0683ra16.d0);
            iMax5 = Math.max(c0683ra.k(), c0683ra16.e0);
            i15 = 0;
            z6 = false;
            while (i15 < size2) {
                c0648qa2 = arrayList.get(i15);
                if (c0648qa2 instanceof C0923xy) {
                    bVar6 = bVar2;
                } else {
                    iQ5 = c0648qa2.q();
                    iK4 = c0648qa2.k();
                    bVar6 = bVar2;
                    boolean zA13 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                    iQ6 = c0648qa2.q();
                    z7 = zA13;
                    iK5 = c0648qa2.k();
                    if (iQ6 != iQ5) {
                        c0648qa2.O(iQ6);
                        if (z4) {
                            iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                        }
                        z7 = true;
                    }
                    if (iK5 != iK4) {
                        c0648qa2.L(iK5);
                        if (z5) {
                            iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                        }
                        z7 = true;
                    }
                    z6 = z7 | ((C0923xy) c0648qa2).A0;
                }
                i15++;
                bVar2 = bVar6;
                i12 = i12;
            }
            int i311119 = i12;
            bVar3 = bVar2;
            i16 = 0;
            while (i16 < 2) {
                i17 = 0;
                while (i17 < size2) {
                    c0648qa = arrayList.get(i17);
                    if (c0648qa instanceof Sg) {
                        if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i3111110 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                    } else if (c0648qa.i0 == 8) {
                        bVar5 = bVar3;
                        arrayList3 = arrayList;
                        i19 = size2;
                    } else {
                        iQ3 = c0648qa.q();
                        iK2 = c0648qa.k();
                        arrayList3 = arrayList;
                        int i3111111 = c0648qa.c0;
                        i19 = size2;
                        zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                        iQ4 = c0648qa.q();
                        bVar5 = bVar3;
                        iK3 = c0648qa.k();
                        if (iQ4 != iQ3) {
                            c0648qa.O(iQ4);
                            if (!z4) {
                            }
                            zA = true;
                        }
                        if (iK3 != iK2) {
                            c0648qa.L(iK3);
                            if (!z5) {
                            }
                            zA = true;
                        }
                        if (c0648qa.F) {
                            z6 = zA;
                        } else {
                            z6 = zA;
                        }
                    }
                    i17++;
                    arrayList = arrayList3;
                    size2 = i19;
                    bVar3 = bVar5;
                }
                bVar4 = bVar3;
                arrayList2 = arrayList;
                i18 = size2;
                if (z6) {
                    break;
                    break;
                }
                i16++;
                c0965z4.b(c0683ra, i16, i13, i14);
                bVar3 = bVar4;
                arrayList = arrayList2;
                size2 = i18;
                z6 = false;
            }
            c0683ra3 = c0683ra;
            i12 = i311119;
        }
        c0683ra3.F0 = i12;
        Gj.p = c0683ra3.W(512);
        iMin = iMax2;
        i4 = 2;
        if (mode2 != Integer.MIN_VALUE) {
            if (childCount2 == 0) {
                iMax3 = Math.max(0, this.f);
            } else {
                iMin2 = i32;
            }
            i5 = 2;
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i3111112 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i3111112;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg11118 = c0648qa8.d;
                            vg11118.e.j = false;
                            vg11118.g = false;
                            vg11118.n();
                            C0958yx c0958yx11118 = c0648qa8.e;
                            c0958yx11118.e.j = false;
                            c0958yx11118.g = false;
                            c0958yx11118.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg11119 = c0683ra2.d;
                        vg11119.e.j = false;
                        vg11119.g = false;
                        vg11119.n();
                        C0958yx c0958yx11119 = c0683ra2.e;
                        c0958yx11119.e.j = false;
                        c0958yx11119.g = false;
                        c0958yx11119.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg111110 = c0648qa8.d;
                            vg111110.e.j = false;
                            vg111110.g = false;
                            vg111110.n();
                            C0958yx c0958yx111110 = c0648qa8.e;
                            c0958yx111110.e.j = false;
                            c0958yx111110.g = false;
                            c0958yx111110.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg111111 = c0683ra2.d;
                        vg111111.e.j = false;
                        vg111111.g = false;
                        vg111111.n();
                        C0958yx c0958yx111111 = c0683ra2.e;
                        c0958yx111111.e.j = false;
                        c0958yx111111.g = false;
                        c0958yx111111.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW13 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ16 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar14 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar14.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar14.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ112 = c0683ra.q();
                C0683ra c0683ra17 = c0965z4.c;
                iMax4 = Math.max(iQ112, c0683ra17.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra17.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA14 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA14;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i3111113 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i3111114 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i3111115 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i3111113;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (mode2 != 0) {
            if (mode2 != 1073741824) {
                i5 = 1;
            } else {
                iMin2 = Math.min(this.h - i33, i32);
                i5 = 1;
            }
            iQ = c0683ra.q();
            rb = c0683ra3.u0;
            i6 = iMin;
            if (i6 == iQ) {
                rb.c = true;
            } else {
                rb.c = true;
            }
            c0683ra3.a0 = 0;
            c0683ra3.b0 = 0;
            int i3111116 = this.g - i34;
            iArr = c0683ra3.D;
            iArr[0] = i3111116;
            iArr[1] = this.h - i33;
            c0683ra3.d0 = 0;
            c0683ra3.e0 = 0;
            c0683ra3.M(i4);
            c0683ra3.O(i6);
            c0683ra3.N(i5);
            c0683ra3.L(iMin2);
            i7 = this.e - i34;
            if (i7 < 0) {
                c0683ra3.d0 = 0;
            } else {
                c0683ra3.d0 = i7;
            }
            i8 = this.f - i33;
            if (i8 < 0) {
                c0683ra3.e0 = 0;
            } else {
                c0683ra3.e0 = i8;
            }
            c0683ra3.z0 = iMax;
            c0683ra3.A0 = iMax6;
            c0965z4 = c0683ra3.t0;
            c0965z4.getClass();
            bVar = c0683ra3.w0;
            size = c0683ra3.s0.size();
            iQ2 = c0683ra.q();
            iK = c0683ra.k();
            zO = C0548ni.o(i, 128);
            if (zO) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                i29 = 0;
                while (true) {
                    if (i29 < size) {
                        c0648qa7 = c0683ra3.s0.get(i29);
                        iArr4 = c0648qa7.r0;
                        if (iArr4[0] == 3) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (iArr4[1] == 3) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (!c0648qa7.x()) {
                        }
                        i9 = 1073741824;
                        z = false;
                    } else {
                        i9 = 1073741824;
                    }
                }
            } else {
                i9 = 1073741824;
            }
            z2 = ((mode != i9 && mode2 == i9) || zO) & z;
            if (z2) {
                iMin3 = Math.min(iArr[0], i31);
                iMin4 = Math.min(iArr[1], i32);
                if (mode == 1073741824) {
                    c0683ra3.O(iMin3);
                    c0683ra3.u0.b = true;
                }
                if (mode2 == 1073741824) {
                    c0683ra3.L(iMin4);
                    c0683ra3.u0.b = true;
                }
                if (mode == 1073741824) {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg111112 = c0648qa8.d;
                            vg111112.e.j = false;
                            vg111112.g = false;
                            vg111112.n();
                            C0958yx c0958yx111112 = c0648qa8.e;
                            c0958yx111112.e.j = false;
                            c0958yx111112.g = false;
                            c0958yx111112.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg111113 = c0683ra2.d;
                        vg111113.e.j = false;
                        vg111113.g = false;
                        vg111113.n();
                        C0958yx c0958yx111113 = c0683ra2.e;
                        c0958yx111113.e.j = false;
                        c0958yx111113.g = false;
                        c0958yx111113.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                } else {
                    z3 = z2;
                    bVar2 = bVar;
                    iQ2 = iQ2;
                    i10 = iK;
                    z9 = rb.b;
                    c0683ra2 = rb.a;
                    if (z9) {
                        while (r0.hasNext()) {
                            c0648qa8.h();
                            c0648qa8.a = false;
                            Vg vg111114 = c0648qa8.d;
                            vg111114.e.j = false;
                            vg111114.g = false;
                            vg111114.n();
                            C0958yx c0958yx111114 = c0648qa8.e;
                            c0958yx111114.e.j = false;
                            c0958yx111114.g = false;
                            c0958yx111114.m();
                        }
                        i23 = 0;
                        c0683ra2.h();
                        c0683ra2.a = false;
                        Vg vg111115 = c0683ra2.d;
                        vg111115.e.j = false;
                        vg111115.g = false;
                        vg111115.n();
                        C0958yx c0958yx111115 = c0683ra2.e;
                        c0958yx111115.e.j = false;
                        c0958yx111115.g = false;
                        c0958yx111115.m();
                        rb.c();
                    } else {
                        i23 = 0;
                    }
                    rb.b(rb.d);
                    c0683ra2.a0 = i23;
                    c0683ra2.b0 = i23;
                    c0683ra2.d.h.d(i23);
                    c0683ra2.e.h.d(i23);
                    i24 = 1073741824;
                    if (mode == 1073741824) {
                        zU = c0683ra3.U(i23, zO);
                        i11 = 1;
                    } else {
                        i11 = 0;
                        zU = true;
                    }
                    if (mode2 == 1073741824) {
                        zU &= c0683ra3.U(1, zO);
                        i11++;
                    }
                }
                if (zU) {
                    if (mode == i24) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mode2 == i24) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    c0683ra3.P(z10, z11);
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                i11 = 0;
                zU = false;
            }
            if (zU) {
            }
            i12 = c0683ra3.F0;
            if (size > 0) {
                size3 = c0683ra3.s0.size();
                boolean zW14 = c0683ra3.W(64);
                bVar7 = c0683ra3.w0;
                while (i20 < size3) {
                    c0648qa6 = c0683ra3.s0.get(i20);
                    if (!(c0648qa6 instanceof Bg)) {
                        iJ = c0648qa6.j(0);
                        int iJ17 = c0648qa6.j(1);
                        if (iJ == 3) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                        }
                        if (!z8) {
                            c0965z4.a(0, bVar7, c0648qa6);
                        }
                    }
                }
                constraintLayout = ((b) bVar7).a;
                childCount = constraintLayout.getChildCount();
                while (i21 < childCount) {
                    childAt = constraintLayout.getChildAt(i21);
                    if (childAt instanceof e) {
                        eVar = (e) childAt;
                        if (eVar.c == null) {
                            a aVar15 = (a) eVar.getLayoutParams();
                            aVar = (a) eVar.c.getLayoutParams();
                            c0648qa3 = aVar.q0;
                            c0648qa3.i0 = 0;
                            c0648qa4 = aVar15.q0;
                            if (c0648qa4.r0[0] != 1) {
                                c0648qa4.O(c0648qa3.q());
                            }
                            c0648qa5 = aVar15.q0;
                            if (c0648qa5.r0[1] != 1) {
                                c0648qa5.L(aVar.q0.k());
                            }
                            aVar.q0.i0 = 8;
                        }
                    }
                }
                arrayList4 = constraintLayout.c;
                size4 = arrayList4.size();
                if (size4 > 0) {
                    while (i22 < size4) {
                        arrayList4.get(i22).getClass();
                    }
                }
            }
            c0965z4.c(c0683ra3);
            arrayList = c0965z4.a;
            size2 = arrayList.size();
            i13 = iQ2;
            if (size > 0) {
                i14 = i10;
                c = 0;
                c0965z4.b(c0683ra3, 0, i13, i14);
            } else {
                i14 = i10;
                c = 0;
            }
            if (size2 > 0) {
                iArr2 = c0683ra3.r0;
                if (iArr2[c] == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (iArr2[1] == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int iQ113 = c0683ra.q();
                C0683ra c0683ra18 = c0965z4.c;
                iMax4 = Math.max(iQ113, c0683ra18.d0);
                iMax5 = Math.max(c0683ra.k(), c0683ra18.e0);
                i15 = 0;
                z6 = false;
                while (i15 < size2) {
                    c0648qa2 = arrayList.get(i15);
                    if (c0648qa2 instanceof C0923xy) {
                        bVar6 = bVar2;
                    } else {
                        iQ5 = c0648qa2.q();
                        iK4 = c0648qa2.k();
                        bVar6 = bVar2;
                        boolean zA15 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                        iQ6 = c0648qa2.q();
                        z7 = zA15;
                        iK5 = c0648qa2.k();
                        if (iQ6 != iQ5) {
                            c0648qa2.O(iQ6);
                            if (z4) {
                                iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                            }
                            z7 = true;
                        }
                        if (iK5 != iK4) {
                            c0648qa2.L(iK5);
                            if (z5) {
                                iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                            }
                            z7 = true;
                        }
                        z6 = z7 | ((C0923xy) c0648qa2).A0;
                    }
                    i15++;
                    bVar2 = bVar6;
                    i12 = i12;
                }
                int i3111117 = i12;
                bVar3 = bVar2;
                i16 = 0;
                while (i16 < 2) {
                    i17 = 0;
                    while (i17 < size2) {
                        c0648qa = arrayList.get(i17);
                        if (c0648qa instanceof Sg) {
                            if (c0648qa.i0 == 8) {
                                bVar5 = bVar3;
                                arrayList3 = arrayList;
                                i19 = size2;
                            } else {
                                iQ3 = c0648qa.q();
                                iK2 = c0648qa.k();
                                arrayList3 = arrayList;
                                int i3111118 = c0648qa.c0;
                                i19 = size2;
                                zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                                iQ4 = c0648qa.q();
                                bVar5 = bVar3;
                                iK3 = c0648qa.k();
                                if (iQ4 != iQ3) {
                                    c0648qa.O(iQ4);
                                    if (!z4) {
                                    }
                                    zA = true;
                                }
                                if (iK3 != iK2) {
                                    c0648qa.L(iK3);
                                    if (!z5) {
                                    }
                                    zA = true;
                                }
                                if (c0648qa.F) {
                                    z6 = zA;
                                } else {
                                    z6 = zA;
                                }
                            }
                        } else if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i3111119 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                        i17++;
                        arrayList = arrayList3;
                        size2 = i19;
                        bVar3 = bVar5;
                    }
                    bVar4 = bVar3;
                    arrayList2 = arrayList;
                    i18 = size2;
                    if (z6) {
                        break;
                        break;
                    }
                    i16++;
                    c0965z4.b(c0683ra, i16, i13, i14);
                    bVar3 = bVar4;
                    arrayList = arrayList2;
                    size2 = i18;
                    z6 = false;
                }
                c0683ra3 = c0683ra;
                i12 = i3111117;
            }
            c0683ra3.F0 = i12;
            Gj.p = c0683ra3.W(512);
        }
        if (childCount2 == 0) {
            iMax3 = Math.max(0, this.f);
        } else {
            i5 = 2;
        }
        iMin2 = 0;
        iQ = c0683ra.q();
        rb = c0683ra3.u0;
        i6 = iMin;
        if (i6 == iQ) {
            rb.c = true;
        } else {
            rb.c = true;
        }
        c0683ra3.a0 = 0;
        c0683ra3.b0 = 0;
        int i31111110 = this.g - i34;
        iArr = c0683ra3.D;
        iArr[0] = i31111110;
        iArr[1] = this.h - i33;
        c0683ra3.d0 = 0;
        c0683ra3.e0 = 0;
        c0683ra3.M(i4);
        c0683ra3.O(i6);
        c0683ra3.N(i5);
        c0683ra3.L(iMin2);
        i7 = this.e - i34;
        if (i7 < 0) {
            c0683ra3.d0 = 0;
        } else {
            c0683ra3.d0 = i7;
        }
        i8 = this.f - i33;
        if (i8 < 0) {
            c0683ra3.e0 = 0;
        } else {
            c0683ra3.e0 = i8;
        }
        c0683ra3.z0 = iMax;
        c0683ra3.A0 = iMax6;
        c0965z4 = c0683ra3.t0;
        c0965z4.getClass();
        bVar = c0683ra3.w0;
        size = c0683ra3.s0.size();
        iQ2 = c0683ra.q();
        iK = c0683ra.k();
        zO = C0548ni.o(i, 128);
        if (zO) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i29 = 0;
            while (true) {
                if (i29 < size) {
                    c0648qa7 = c0683ra3.s0.get(i29);
                    iArr4 = c0648qa7.r0;
                    if (iArr4[0] == 3) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (iArr4[1] == 3) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!c0648qa7.x()) {
                    }
                    i9 = 1073741824;
                    z = false;
                } else {
                    i9 = 1073741824;
                }
            }
        } else {
            i9 = 1073741824;
        }
        z2 = ((mode != i9 && mode2 == i9) || zO) & z;
        if (z2) {
            iMin3 = Math.min(iArr[0], i31);
            iMin4 = Math.min(iArr[1], i32);
            if (mode == 1073741824) {
                c0683ra3.O(iMin3);
                c0683ra3.u0.b = true;
            }
            if (mode2 == 1073741824) {
                c0683ra3.L(iMin4);
                c0683ra3.u0.b = true;
            }
            if (mode == 1073741824) {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg111116 = c0648qa8.d;
                        vg111116.e.j = false;
                        vg111116.g = false;
                        vg111116.n();
                        C0958yx c0958yx111116 = c0648qa8.e;
                        c0958yx111116.e.j = false;
                        c0958yx111116.g = false;
                        c0958yx111116.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg111117 = c0683ra2.d;
                    vg111117.e.j = false;
                    vg111117.g = false;
                    vg111117.n();
                    C0958yx c0958yx111117 = c0683ra2.e;
                    c0958yx111117.e.j = false;
                    c0958yx111117.g = false;
                    c0958yx111117.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg111118 = c0648qa8.d;
                        vg111118.e.j = false;
                        vg111118.g = false;
                        vg111118.n();
                        C0958yx c0958yx111118 = c0648qa8.e;
                        c0958yx111118.e.j = false;
                        c0958yx111118.g = false;
                        c0958yx111118.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg111119 = c0683ra2.d;
                    vg111119.e.j = false;
                    vg111119.g = false;
                    vg111119.n();
                    C0958yx c0958yx111119 = c0683ra2.e;
                    c0958yx111119.e.j = false;
                    c0958yx111119.g = false;
                    c0958yx111119.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            }
            if (zU) {
                if (mode == i24) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mode2 == i24) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c0683ra3.P(z10, z11);
            }
        } else {
            z3 = z2;
            bVar2 = bVar;
            iQ2 = iQ2;
            i10 = iK;
            i11 = 0;
            zU = false;
        }
        if (zU) {
        }
        i12 = c0683ra3.F0;
        if (size > 0) {
            size3 = c0683ra3.s0.size();
            boolean zW15 = c0683ra3.W(64);
            bVar7 = c0683ra3.w0;
            while (i20 < size3) {
                c0648qa6 = c0683ra3.s0.get(i20);
                if (!(c0648qa6 instanceof Bg)) {
                    iJ = c0648qa6.j(0);
                    int iJ18 = c0648qa6.j(1);
                    if (iJ == 3) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                    }
                    if (!z8) {
                        c0965z4.a(0, bVar7, c0648qa6);
                    }
                }
            }
            constraintLayout = ((b) bVar7).a;
            childCount = constraintLayout.getChildCount();
            while (i21 < childCount) {
                childAt = constraintLayout.getChildAt(i21);
                if (childAt instanceof e) {
                    eVar = (e) childAt;
                    if (eVar.c == null) {
                        a aVar16 = (a) eVar.getLayoutParams();
                        aVar = (a) eVar.c.getLayoutParams();
                        c0648qa3 = aVar.q0;
                        c0648qa3.i0 = 0;
                        c0648qa4 = aVar16.q0;
                        if (c0648qa4.r0[0] != 1) {
                            c0648qa4.O(c0648qa3.q());
                        }
                        c0648qa5 = aVar16.q0;
                        if (c0648qa5.r0[1] != 1) {
                            c0648qa5.L(aVar.q0.k());
                        }
                        aVar.q0.i0 = 8;
                    }
                }
            }
            arrayList4 = constraintLayout.c;
            size4 = arrayList4.size();
            if (size4 > 0) {
                while (i22 < size4) {
                    arrayList4.get(i22).getClass();
                }
            }
        }
        c0965z4.c(c0683ra3);
        arrayList = c0965z4.a;
        size2 = arrayList.size();
        i13 = iQ2;
        if (size > 0) {
            i14 = i10;
            c = 0;
            c0965z4.b(c0683ra3, 0, i13, i14);
        } else {
            i14 = i10;
            c = 0;
        }
        if (size2 > 0) {
            iArr2 = c0683ra3.r0;
            if (iArr2[c] == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iArr2[1] == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iQ114 = c0683ra.q();
            C0683ra c0683ra19 = c0965z4.c;
            iMax4 = Math.max(iQ114, c0683ra19.d0);
            iMax5 = Math.max(c0683ra.k(), c0683ra19.e0);
            i15 = 0;
            z6 = false;
            while (i15 < size2) {
                c0648qa2 = arrayList.get(i15);
                if (c0648qa2 instanceof C0923xy) {
                    bVar6 = bVar2;
                } else {
                    iQ5 = c0648qa2.q();
                    iK4 = c0648qa2.k();
                    bVar6 = bVar2;
                    boolean zA16 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                    iQ6 = c0648qa2.q();
                    z7 = zA16;
                    iK5 = c0648qa2.k();
                    if (iQ6 != iQ5) {
                        c0648qa2.O(iQ6);
                        if (z4) {
                            iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                        }
                        z7 = true;
                    }
                    if (iK5 != iK4) {
                        c0648qa2.L(iK5);
                        if (z5) {
                            iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                        }
                        z7 = true;
                    }
                    z6 = z7 | ((C0923xy) c0648qa2).A0;
                }
                i15++;
                bVar2 = bVar6;
                i12 = i12;
            }
            int i31111111 = i12;
            bVar3 = bVar2;
            i16 = 0;
            while (i16 < 2) {
                i17 = 0;
                while (i17 < size2) {
                    c0648qa = arrayList.get(i17);
                    if (c0648qa instanceof Sg) {
                        if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i31111112 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                    } else if (c0648qa.i0 == 8) {
                        bVar5 = bVar3;
                        arrayList3 = arrayList;
                        i19 = size2;
                    } else {
                        iQ3 = c0648qa.q();
                        iK2 = c0648qa.k();
                        arrayList3 = arrayList;
                        int i31111113 = c0648qa.c0;
                        i19 = size2;
                        zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                        iQ4 = c0648qa.q();
                        bVar5 = bVar3;
                        iK3 = c0648qa.k();
                        if (iQ4 != iQ3) {
                            c0648qa.O(iQ4);
                            if (!z4) {
                            }
                            zA = true;
                        }
                        if (iK3 != iK2) {
                            c0648qa.L(iK3);
                            if (!z5) {
                            }
                            zA = true;
                        }
                        if (c0648qa.F) {
                            z6 = zA;
                        } else {
                            z6 = zA;
                        }
                    }
                    i17++;
                    arrayList = arrayList3;
                    size2 = i19;
                    bVar3 = bVar5;
                }
                bVar4 = bVar3;
                arrayList2 = arrayList;
                i18 = size2;
                if (z6) {
                    break;
                    break;
                }
                i16++;
                c0965z4.b(c0683ra, i16, i13, i14);
                bVar3 = bVar4;
                arrayList = arrayList2;
                size2 = i18;
                z6 = false;
            }
            c0683ra3 = c0683ra;
            i12 = i31111111;
        }
        c0683ra3.F0 = i12;
        Gj.p = c0683ra3.W(512);
        iMin2 = iMax3;
        i5 = 2;
        iQ = c0683ra.q();
        rb = c0683ra3.u0;
        i6 = iMin;
        if (i6 == iQ) {
            rb.c = true;
        } else {
            rb.c = true;
        }
        c0683ra3.a0 = 0;
        c0683ra3.b0 = 0;
        int i31111114 = this.g - i34;
        iArr = c0683ra3.D;
        iArr[0] = i31111114;
        iArr[1] = this.h - i33;
        c0683ra3.d0 = 0;
        c0683ra3.e0 = 0;
        c0683ra3.M(i4);
        c0683ra3.O(i6);
        c0683ra3.N(i5);
        c0683ra3.L(iMin2);
        i7 = this.e - i34;
        if (i7 < 0) {
            c0683ra3.d0 = 0;
        } else {
            c0683ra3.d0 = i7;
        }
        i8 = this.f - i33;
        if (i8 < 0) {
            c0683ra3.e0 = 0;
        } else {
            c0683ra3.e0 = i8;
        }
        c0683ra3.z0 = iMax;
        c0683ra3.A0 = iMax6;
        c0965z4 = c0683ra3.t0;
        c0965z4.getClass();
        bVar = c0683ra3.w0;
        size = c0683ra3.s0.size();
        iQ2 = c0683ra.q();
        iK = c0683ra.k();
        zO = C0548ni.o(i, 128);
        if (zO) {
            z = true;
        } else {
            z = true;
        }
        if (z) {
            i29 = 0;
            while (true) {
                if (i29 < size) {
                    c0648qa7 = c0683ra3.s0.get(i29);
                    iArr4 = c0648qa7.r0;
                    if (iArr4[0] == 3) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (iArr4[1] == 3) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z14) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (!c0648qa7.x()) {
                    }
                    i9 = 1073741824;
                    z = false;
                } else {
                    i9 = 1073741824;
                }
            }
        } else {
            i9 = 1073741824;
        }
        z2 = ((mode != i9 && mode2 == i9) || zO) & z;
        if (z2) {
            iMin3 = Math.min(iArr[0], i31);
            iMin4 = Math.min(iArr[1], i32);
            if (mode == 1073741824) {
                c0683ra3.O(iMin3);
                c0683ra3.u0.b = true;
            }
            if (mode2 == 1073741824) {
                c0683ra3.L(iMin4);
                c0683ra3.u0.b = true;
            }
            if (mode == 1073741824) {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg1111110 = c0648qa8.d;
                        vg1111110.e.j = false;
                        vg1111110.g = false;
                        vg1111110.n();
                        C0958yx c0958yx1111110 = c0648qa8.e;
                        c0958yx1111110.e.j = false;
                        c0958yx1111110.g = false;
                        c0958yx1111110.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg1111111 = c0683ra2.d;
                    vg1111111.e.j = false;
                    vg1111111.g = false;
                    vg1111111.n();
                    C0958yx c0958yx1111111 = c0683ra2.e;
                    c0958yx1111111.e.j = false;
                    c0958yx1111111.g = false;
                    c0958yx1111111.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            } else {
                z3 = z2;
                bVar2 = bVar;
                iQ2 = iQ2;
                i10 = iK;
                z9 = rb.b;
                c0683ra2 = rb.a;
                if (z9) {
                    while (r0.hasNext()) {
                        c0648qa8.h();
                        c0648qa8.a = false;
                        Vg vg1111112 = c0648qa8.d;
                        vg1111112.e.j = false;
                        vg1111112.g = false;
                        vg1111112.n();
                        C0958yx c0958yx1111112 = c0648qa8.e;
                        c0958yx1111112.e.j = false;
                        c0958yx1111112.g = false;
                        c0958yx1111112.m();
                    }
                    i23 = 0;
                    c0683ra2.h();
                    c0683ra2.a = false;
                    Vg vg1111113 = c0683ra2.d;
                    vg1111113.e.j = false;
                    vg1111113.g = false;
                    vg1111113.n();
                    C0958yx c0958yx1111113 = c0683ra2.e;
                    c0958yx1111113.e.j = false;
                    c0958yx1111113.g = false;
                    c0958yx1111113.m();
                    rb.c();
                } else {
                    i23 = 0;
                }
                rb.b(rb.d);
                c0683ra2.a0 = i23;
                c0683ra2.b0 = i23;
                c0683ra2.d.h.d(i23);
                c0683ra2.e.h.d(i23);
                i24 = 1073741824;
                if (mode == 1073741824) {
                    zU = c0683ra3.U(i23, zO);
                    i11 = 1;
                } else {
                    i11 = 0;
                    zU = true;
                }
                if (mode2 == 1073741824) {
                    zU &= c0683ra3.U(1, zO);
                    i11++;
                }
            }
            if (zU) {
                if (mode == i24) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mode2 == i24) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c0683ra3.P(z10, z11);
            }
        } else {
            z3 = z2;
            bVar2 = bVar;
            iQ2 = iQ2;
            i10 = iK;
            i11 = 0;
            zU = false;
        }
        if (zU) {
        }
        i12 = c0683ra3.F0;
        if (size > 0) {
            size3 = c0683ra3.s0.size();
            boolean zW16 = c0683ra3.W(64);
            bVar7 = c0683ra3.w0;
            while (i20 < size3) {
                c0648qa6 = c0683ra3.s0.get(i20);
                if (!(c0648qa6 instanceof Bg)) {
                    iJ = c0648qa6.j(0);
                    int iJ19 = c0648qa6.j(1);
                    if (iJ == 3) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                    }
                    if (!z8) {
                        c0965z4.a(0, bVar7, c0648qa6);
                    }
                }
            }
            constraintLayout = ((b) bVar7).a;
            childCount = constraintLayout.getChildCount();
            while (i21 < childCount) {
                childAt = constraintLayout.getChildAt(i21);
                if (childAt instanceof e) {
                    eVar = (e) childAt;
                    if (eVar.c == null) {
                        a aVar17 = (a) eVar.getLayoutParams();
                        aVar = (a) eVar.c.getLayoutParams();
                        c0648qa3 = aVar.q0;
                        c0648qa3.i0 = 0;
                        c0648qa4 = aVar17.q0;
                        if (c0648qa4.r0[0] != 1) {
                            c0648qa4.O(c0648qa3.q());
                        }
                        c0648qa5 = aVar17.q0;
                        if (c0648qa5.r0[1] != 1) {
                            c0648qa5.L(aVar.q0.k());
                        }
                        aVar.q0.i0 = 8;
                    }
                }
            }
            arrayList4 = constraintLayout.c;
            size4 = arrayList4.size();
            if (size4 > 0) {
                while (i22 < size4) {
                    arrayList4.get(i22).getClass();
                }
            }
        }
        c0965z4.c(c0683ra3);
        arrayList = c0965z4.a;
        size2 = arrayList.size();
        i13 = iQ2;
        if (size > 0) {
            i14 = i10;
            c = 0;
            c0965z4.b(c0683ra3, 0, i13, i14);
        } else {
            i14 = i10;
            c = 0;
        }
        if (size2 > 0) {
            iArr2 = c0683ra3.r0;
            if (iArr2[c] == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (iArr2[1] == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int iQ115 = c0683ra.q();
            C0683ra c0683ra110 = c0965z4.c;
            iMax4 = Math.max(iQ115, c0683ra110.d0);
            iMax5 = Math.max(c0683ra.k(), c0683ra110.e0);
            i15 = 0;
            z6 = false;
            while (i15 < size2) {
                c0648qa2 = arrayList.get(i15);
                if (c0648qa2 instanceof C0923xy) {
                    bVar6 = bVar2;
                } else {
                    iQ5 = c0648qa2.q();
                    iK4 = c0648qa2.k();
                    bVar6 = bVar2;
                    boolean zA17 = z6 | c0965z4.a(1, bVar6, c0648qa2);
                    iQ6 = c0648qa2.q();
                    z7 = zA17;
                    iK5 = c0648qa2.k();
                    if (iQ6 != iQ5) {
                        c0648qa2.O(iQ6);
                        if (z4) {
                            iMax4 = Math.max(iMax4, c0648qa2.i(4).e() + c0648qa2.r() + c0648qa2.W);
                        }
                        z7 = true;
                    }
                    if (iK5 != iK4) {
                        c0648qa2.L(iK5);
                        if (z5) {
                            iMax5 = Math.max(iMax5, c0648qa2.i(5).e() + c0648qa2.s() + c0648qa2.X);
                        }
                        z7 = true;
                    }
                    z6 = z7 | ((C0923xy) c0648qa2).A0;
                }
                i15++;
                bVar2 = bVar6;
                i12 = i12;
            }
            int i31111115 = i12;
            bVar3 = bVar2;
            i16 = 0;
            while (i16 < 2) {
                i17 = 0;
                while (i17 < size2) {
                    c0648qa = arrayList.get(i17);
                    if (c0648qa instanceof Sg) {
                        if (c0648qa.i0 == 8) {
                            bVar5 = bVar3;
                            arrayList3 = arrayList;
                            i19 = size2;
                        } else {
                            iQ3 = c0648qa.q();
                            iK2 = c0648qa.k();
                            arrayList3 = arrayList;
                            int i31111116 = c0648qa.c0;
                            i19 = size2;
                            zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                            iQ4 = c0648qa.q();
                            bVar5 = bVar3;
                            iK3 = c0648qa.k();
                            if (iQ4 != iQ3) {
                                c0648qa.O(iQ4);
                                if (!z4) {
                                }
                                zA = true;
                            }
                            if (iK3 != iK2) {
                                c0648qa.L(iK3);
                                if (!z5) {
                                }
                                zA = true;
                            }
                            if (c0648qa.F) {
                                z6 = zA;
                            } else {
                                z6 = zA;
                            }
                        }
                    } else if (c0648qa.i0 == 8) {
                        bVar5 = bVar3;
                        arrayList3 = arrayList;
                        i19 = size2;
                    } else {
                        iQ3 = c0648qa.q();
                        iK2 = c0648qa.k();
                        arrayList3 = arrayList;
                        int i31111117 = c0648qa.c0;
                        i19 = size2;
                        zA = c0965z4.a(i16 == 1 ? 2 : 1, bVar3, c0648qa) | z6;
                        iQ4 = c0648qa.q();
                        bVar5 = bVar3;
                        iK3 = c0648qa.k();
                        if (iQ4 != iQ3) {
                            c0648qa.O(iQ4);
                            if (!z4) {
                            }
                            zA = true;
                        }
                        if (iK3 != iK2) {
                            c0648qa.L(iK3);
                            if (!z5) {
                            }
                            zA = true;
                        }
                        if (c0648qa.F) {
                            z6 = zA;
                        } else {
                            z6 = zA;
                        }
                    }
                    i17++;
                    arrayList = arrayList3;
                    size2 = i19;
                    bVar3 = bVar5;
                }
                bVar4 = bVar3;
                arrayList2 = arrayList;
                i18 = size2;
                if (z6) {
                    break;
                    break;
                }
                i16++;
                c0965z4.b(c0683ra, i16, i13, i14);
                bVar3 = bVar4;
                arrayList = arrayList2;
                size2 = i18;
                z6 = false;
            }
            c0683ra3 = c0683ra;
            i12 = i31111115;
        }
        c0683ra3.F0 = i12;
        Gj.p = c0683ra3.W(512);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.g;
    }

    public int getMinHeight() {
        return this.f;
    }

    public int getMinWidth() {
        return this.e;
    }

    public int getOptimizationLevel() {
        return this.d.F0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C0683ra c0683ra = this.d;
        if (c0683ra.k == null) {
            int id2 = getId();
            if (id2 != -1) {
                c0683ra.k = getContext().getResources().getResourceEntryName(id2);
            } else {
                c0683ra.k = "parent";
            }
        }
        if (c0683ra.j0 == null) {
            c0683ra.j0 = c0683ra.k;
        }
        for (C0648qa c0648qa : c0683ra.s0) {
            View view = (View) c0648qa.h0;
            if (view != null) {
                if (c0648qa.k == null && (id = view.getId()) != -1) {
                    c0648qa.k = getContext().getResources().getResourceEntryName(id);
                }
                if (c0648qa.j0 == null) {
                    c0648qa.j0 = c0648qa.k;
                }
            }
        }
        c0683ra.n(sb);
        return sb.toString();
    }

    /* JADX WARN: Incorrect types in method signature: (Lqa;Landroidx/constraintlayout/widget/ConstraintLayout$a;Landroid/util/SparseArray<Lqa;>;ILjava/lang/Object;)V */
    public final void h(C0648qa c0648qa, a aVar, SparseArray sparseArray, int i, int i2) {
        View view = this.b.get(i);
        C0648qa c0648qa2 = (C0648qa) sparseArray.get(i);
        if (c0648qa2 == null || view == null || !(view.getLayoutParams() instanceof a)) {
            return;
        }
        aVar.c0 = true;
        if (i2 == 6) {
            a aVar2 = (a) view.getLayoutParams();
            aVar2.c0 = true;
            aVar2.q0.F = true;
        }
        c0648qa.i(6).b(c0648qa2.i(i2), aVar.D, aVar.C, true);
        c0648qa.F = true;
        c0648qa.i(3).j();
        c0648qa.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            C0648qa c0648qa = aVar.q0;
            if ((childAt.getVisibility() != 8 || aVar.d0 || aVar.e0 || zIsInEditMode) && !aVar.f0) {
                int iR = c0648qa.r();
                int iS = c0648qa.s();
                int iQ = c0648qa.q() + iR;
                int iK = c0648qa.k() + iS;
                childAt.layout(iR, iS, iQ, iK);
                if ((childAt instanceof e) && (content = ((e) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iR, iS, iQ, iK);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.c;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.get(i6).j();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01be  */
    /* JADX WARN: Code duplicated, block: B:122:0x0211  */
    /* JADX WARN: Code duplicated, block: B:182:0x033b  */
    /* JADX WARN: Code duplicated, block: B:202:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:213:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:214:0x0404  */
    /* JADX WARN: Code duplicated, block: B:221:0x042b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0435  */
    /* JADX WARN: Code duplicated, block: B:224:0x0449  */
    /* JADX WARN: Code duplicated, block: B:231:0x046f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0482  */
    /* JADX WARN: Code duplicated, block: B:235:0x048a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0498  */
    /* JADX WARN: Code duplicated, block: B:238:0x049d  */
    /* JADX WARN: Code duplicated, block: B:241:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:244:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:320:0x05e3  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        C0648qa c0648qa;
        int i9;
        int i10;
        C0648qa c0648qa2;
        int i11;
        int i12;
        C0648qa c0648qa3;
        int i13;
        a aVar;
        float f2;
        int i14;
        int i15;
        float f3;
        float f4;
        C0648qa c0648qa4;
        C0648qa c0648qa5;
        C0648qa c0648qa6;
        int i16;
        int i17;
        float fAbs;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        ArrayList<androidx.constraintlayout.widget.a> arrayList;
        C0648qa c0648qa7;
        if (this.q == i) {
            int i23 = this.r;
        }
        int i24 = 0;
        if (!this.i) {
            int childCount = getChildCount();
            for (int i25 = 0; i25 < childCount; i25++) {
                if (getChildAt(i25).isLayoutRequested()) {
                    this.i = true;
                    break;
                }
            }
        }
        this.q = i;
        this.r = i2;
        boolean zE = e();
        C0683ra c0683ra = this.d;
        c0683ra.x0 = zE;
        if (this.i) {
            this.i = false;
            int childCount2 = getChildCount();
            int i26 = 0;
            while (true) {
                if (i26 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (getChildAt(i26).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i26++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i27 = 0; i27 < childCount3; i27++) {
                    C0648qa c0648qaB = b(getChildAt(i27));
                    if (c0648qaB != null) {
                        c0648qaB.C();
                    }
                }
                Object obj = null;
                if (zIsInEditMode) {
                    for (int i28 = 0; i28 < childCount3; i28++) {
                        View childAt = getChildAt(i28);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName instanceof String) {
                                if (this.n == null) {
                                    this.n = new HashMap<>();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                this.n.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = this.b.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                c0648qa7 = viewFindViewById == this ? c0683ra : viewFindViewById == null ? null : ((a) viewFindViewById.getLayoutParams()).q0;
                            }
                            c0648qa7.j0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.m != -1) {
                    for (int i29 = 0; i29 < childCount3; i29++) {
                        View childAt2 = getChildAt(i29);
                        if (childAt2.getId() == this.m && (childAt2 instanceof c)) {
                            this.k = ((c) childAt2).getConstraintSet();
                        }
                    }
                }
                androidx.constraintlayout.widget.b bVar = this.k;
                if (bVar != null) {
                    bVar.a(this);
                }
                c0683ra.s0.clear();
                ArrayList<androidx.constraintlayout.widget.a> arrayList2 = this.c;
                int size = arrayList2.size();
                if (size > 0) {
                    int i30 = 0;
                    while (i30 < size) {
                        androidx.constraintlayout.widget.a aVar2 = arrayList2.get(i30);
                        if (aVar2.isInEditMode()) {
                            aVar2.setIds(aVar2.f);
                        }
                        Sg sg = aVar2.e;
                        if (sg == null) {
                            arrayList = arrayList2;
                        } else {
                            sg.t0 = i24;
                            Arrays.fill(sg.s0, obj);
                            int i31 = 0;
                            while (i31 < aVar2.c) {
                                int i32 = aVar2.b[i31];
                                View view = this.b.get(i32);
                                if (view == null) {
                                    Integer numValueOf2 = Integer.valueOf(i32);
                                    HashMap<Integer, String> map = aVar2.i;
                                    String str = map.get(numValueOf2);
                                    int iG = aVar2.g(this, str);
                                    if (iG != 0) {
                                        aVar2.b[i31] = iG;
                                        map.put(Integer.valueOf(iG), str);
                                        view = this.b.get(iG);
                                    }
                                }
                                if (view != null) {
                                    Sg sg2 = aVar2.e;
                                    C0648qa c0648qaB2 = b(view);
                                    sg2.getClass();
                                    if (c0648qaB2 != sg2 && c0648qaB2 != null) {
                                        int i33 = sg2.t0 + 1;
                                        C0648qa[] c0648qaArr = sg2.s0;
                                        if (i33 > c0648qaArr.length) {
                                            sg2.s0 = (C0648qa[]) Arrays.copyOf(c0648qaArr, c0648qaArr.length * 2);
                                        }
                                        C0648qa[] c0648qaArr2 = sg2.s0;
                                        int i34 = sg2.t0;
                                        c0648qaArr2[i34] = c0648qaB2;
                                        sg2.t0 = i34 + 1;
                                    }
                                }
                                i31++;
                                arrayList2 = arrayList2;
                            }
                            arrayList = arrayList2;
                            aVar2.e.S();
                        }
                        i30++;
                        arrayList2 = arrayList;
                        obj = null;
                        i24 = 0;
                    }
                }
                for (int i35 = 0; i35 < childCount3; i35++) {
                    View childAt3 = getChildAt(i35);
                    if (childAt3 instanceof e) {
                        e eVar = (e) childAt3;
                        if (eVar.b == -1 && !eVar.isInEditMode()) {
                            eVar.setVisibility(eVar.d);
                        }
                        View viewFindViewById2 = findViewById(eVar.b);
                        eVar.c = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((a) viewFindViewById2.getLayoutParams()).f0 = true;
                            eVar.c.setVisibility(0);
                            eVar.setVisibility(0);
                        }
                    }
                }
                SparseArray<C0648qa> sparseArray = this.o;
                sparseArray.clear();
                sparseArray.put(0, c0683ra);
                sparseArray.put(getId(), c0683ra);
                for (int i36 = 0; i36 < childCount3; i36++) {
                    View childAt4 = getChildAt(i36);
                    sparseArray.put(childAt4.getId(), b(childAt4));
                }
                int i37 = 0;
                while (i37 < childCount3) {
                    View childAt5 = getChildAt(i37);
                    C0648qa c0648qaB3 = b(childAt5);
                    if (c0648qaB3 == null) {
                        i7 = childCount3;
                    } else {
                        a aVar3 = (a) childAt5.getLayoutParams();
                        c0683ra.s0.add(c0648qaB3);
                        C0648qa c0648qa8 = c0648qaB3.V;
                        if (c0648qa8 != null) {
                            ((Iy) c0648qa8).s0.remove(c0648qaB3);
                            c0648qaB3.C();
                        }
                        c0648qaB3.V = c0683ra;
                        aVar3.a();
                        c0648qaB3.i0 = childAt5.getVisibility();
                        if (aVar3.f0) {
                            c0648qaB3.G = true;
                            c0648qaB3.i0 = 8;
                        }
                        c0648qaB3.h0 = childAt5;
                        if (childAt5 instanceof androidx.constraintlayout.widget.a) {
                            ((androidx.constraintlayout.widget.a) childAt5).i(c0648qaB3, c0683ra.x0);
                        }
                        if (aVar3.d0) {
                            Bg bg = (Bg) c0648qaB3;
                            int i38 = aVar3.n0;
                            int i39 = aVar3.o0;
                            float f5 = aVar3.p0;
                            if (Build.VERSION.SDK_INT < 17) {
                                i38 = aVar3.a;
                                i39 = aVar3.b;
                                f5 = aVar3.c;
                            }
                            if (f5 != -1.0f) {
                                if (f5 > -1.0f) {
                                    bg.s0 = f5;
                                    bg.t0 = -1;
                                    bg.u0 = -1;
                                }
                            } else if (i38 != -1) {
                                if (i38 > -1) {
                                    bg.s0 = -1.0f;
                                    bg.t0 = i38;
                                    bg.u0 = -1;
                                }
                            } else if (i39 != -1 && i39 > -1) {
                                bg.s0 = -1.0f;
                                bg.t0 = -1;
                                bg.u0 = i39;
                            }
                            i7 = childCount3;
                        } else {
                            int i40 = aVar3.g0;
                            int i41 = aVar3.h0;
                            int i42 = aVar3.i0;
                            int i43 = aVar3.j0;
                            int i44 = aVar3.k0;
                            int i45 = aVar3.l0;
                            float f6 = aVar3.m0;
                            if (Build.VERSION.SDK_INT < 17) {
                                int i46 = aVar3.e;
                                int i47 = aVar3.f;
                                i42 = aVar3.g;
                                int i48 = aVar3.h;
                                float f7 = aVar3.E;
                                if (i46 == -1 && i47 == -1) {
                                    i19 = i46;
                                    int i49 = aVar3.t;
                                    if (i49 != -1) {
                                        i20 = i49;
                                    } else {
                                        int i50 = aVar3.s;
                                        if (i50 != -1) {
                                            i47 = i50;
                                        }
                                    }
                                    int i51 = aVar3.w;
                                    i21 = aVar3.y;
                                    if (i42 == -1 || i48 != -1) {
                                        i22 = i21;
                                    } else {
                                        i22 = i21;
                                        int i52 = aVar3.u;
                                        if (i52 != -1) {
                                            i42 = i52;
                                        } else {
                                            int i53 = aVar3.v;
                                            if (i53 != -1) {
                                                i41 = i47;
                                                f = f7;
                                                i6 = i51;
                                                i5 = i22;
                                                i3 = i53;
                                                i4 = i20;
                                            }
                                        }
                                    }
                                    i41 = i47;
                                    i3 = i48;
                                    f = f7;
                                    i4 = i20;
                                    i6 = i51;
                                    i5 = i22;
                                } else {
                                    i19 = i46;
                                }
                                i20 = i19;
                                int i54 = aVar3.w;
                                i21 = aVar3.y;
                                if (i42 == -1) {
                                    i22 = i21;
                                    i41 = i47;
                                    i3 = i48;
                                    f = f7;
                                    i4 = i20;
                                    i6 = i54;
                                    i5 = i22;
                                } else {
                                    i22 = i21;
                                    i41 = i47;
                                    i3 = i48;
                                    f = f7;
                                    i4 = i20;
                                    i6 = i54;
                                    i5 = i22;
                                }
                            } else {
                                i3 = i43;
                                i4 = i40;
                                i5 = i45;
                                f = f6;
                                i6 = i44;
                            }
                            int i55 = aVar3.p;
                            i7 = childCount3;
                            if (i55 != -1) {
                                C0648qa c0648qa9 = sparseArray.get(i55);
                                if (c0648qa9 != null) {
                                    float f8 = aVar3.r;
                                    c0648qaB3.v(7, 7, aVar3.q, 0, c0648qa9);
                                    c0648qaB3.E = f8;
                                }
                                aVar = aVar3;
                            } else {
                                if (i4 != -1) {
                                    C0648qa c0648qa10 = sparseArray.get(i4);
                                    if (c0648qa10 != null) {
                                        c0648qaB3.v(2, 2, ((ViewGroup.MarginLayoutParams) aVar3).leftMargin, i6, c0648qa10);
                                    }
                                } else {
                                    i8 = -1;
                                    if (i41 == -1) {
                                        if (i42 != i8) {
                                            c0648qa6 = sparseArray.get(i42);
                                            if (c0648qa6 != null) {
                                                c0648qaB3.v(4, 2, ((ViewGroup.MarginLayoutParams) aVar3).rightMargin, i5, c0648qa6);
                                            }
                                        } else if (i3 != i8 && (c0648qa = sparseArray.get(i3)) != null) {
                                            c0648qaB3.v(4, 4, ((ViewGroup.MarginLayoutParams) aVar3).rightMargin, i5, c0648qa);
                                        }
                                        i9 = aVar3.i;
                                        if (i9 != -1) {
                                            c0648qa5 = sparseArray.get(i9);
                                            if (c0648qa5 != null) {
                                                c0648qaB3.v(3, 3, ((ViewGroup.MarginLayoutParams) aVar3).topMargin, aVar3.x, c0648qa5);
                                            }
                                        } else {
                                            i10 = aVar3.j;
                                            if (i10 != -1 && (c0648qa2 = sparseArray.get(i10)) != null) {
                                                c0648qaB3.v(3, 5, ((ViewGroup.MarginLayoutParams) aVar3).topMargin, aVar3.x, c0648qa2);
                                            }
                                        }
                                        i11 = aVar3.k;
                                        if (i11 != -1) {
                                            c0648qa4 = sparseArray.get(i11);
                                            if (c0648qa4 != null) {
                                                c0648qaB3.v(5, 3, ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, aVar3.z, c0648qa4);
                                            }
                                        } else {
                                            i12 = aVar3.l;
                                            if (i12 != -1 && (c0648qa3 = sparseArray.get(i12)) != null) {
                                                c0648qaB3.v(5, 5, ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, aVar3.z, c0648qa3);
                                            }
                                        }
                                        i13 = aVar3.m;
                                        if (i13 != -1) {
                                            f2 = f;
                                            aVar = aVar3;
                                            h(c0648qaB3, aVar3, sparseArray, i13, 6);
                                        } else {
                                            aVar = aVar3;
                                            f2 = f;
                                            i14 = aVar.n;
                                            if (i14 != -1) {
                                                h(c0648qaB3, aVar, sparseArray, i14, 3);
                                            } else {
                                                i15 = aVar.o;
                                                if (i15 != -1) {
                                                    h(c0648qaB3, aVar, sparseArray, i15, 5);
                                                }
                                            }
                                        }
                                        f3 = f2;
                                        if (f3 >= 0.0f) {
                                            c0648qaB3.f0 = f3;
                                        }
                                        f4 = aVar.F;
                                        if (f4 >= 0.0f) {
                                            c0648qaB3.g0 = f4;
                                        }
                                    } else {
                                        C0648qa c0648qa11 = sparseArray.get(i41);
                                        if (c0648qa11 != null) {
                                            c0648qaB3.v(2, 4, ((ViewGroup.MarginLayoutParams) aVar3).leftMargin, i6, c0648qa11);
                                        }
                                    }
                                }
                                i8 = -1;
                                if (i42 != i8) {
                                    c0648qa6 = sparseArray.get(i42);
                                    if (c0648qa6 != null) {
                                        c0648qaB3.v(4, 2, ((ViewGroup.MarginLayoutParams) aVar3).rightMargin, i5, c0648qa6);
                                    }
                                } else if (i3 != i8) {
                                    c0648qaB3.v(4, 4, ((ViewGroup.MarginLayoutParams) aVar3).rightMargin, i5, c0648qa);
                                }
                                i9 = aVar3.i;
                                if (i9 != -1) {
                                    c0648qa5 = sparseArray.get(i9);
                                    if (c0648qa5 != null) {
                                        c0648qaB3.v(3, 3, ((ViewGroup.MarginLayoutParams) aVar3).topMargin, aVar3.x, c0648qa5);
                                    }
                                } else {
                                    i10 = aVar3.j;
                                    if (i10 != -1) {
                                        c0648qaB3.v(3, 5, ((ViewGroup.MarginLayoutParams) aVar3).topMargin, aVar3.x, c0648qa2);
                                    }
                                }
                                i11 = aVar3.k;
                                if (i11 != -1) {
                                    c0648qa4 = sparseArray.get(i11);
                                    if (c0648qa4 != null) {
                                        c0648qaB3.v(5, 3, ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, aVar3.z, c0648qa4);
                                    }
                                } else {
                                    i12 = aVar3.l;
                                    if (i12 != -1) {
                                        c0648qaB3.v(5, 5, ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, aVar3.z, c0648qa3);
                                    }
                                }
                                i13 = aVar3.m;
                                if (i13 != -1) {
                                    f2 = f;
                                    aVar = aVar3;
                                    h(c0648qaB3, aVar3, sparseArray, i13, 6);
                                } else {
                                    aVar = aVar3;
                                    f2 = f;
                                    i14 = aVar.n;
                                    if (i14 != -1) {
                                        h(c0648qaB3, aVar, sparseArray, i14, 3);
                                    } else {
                                        i15 = aVar.o;
                                        if (i15 != -1) {
                                            h(c0648qaB3, aVar, sparseArray, i15, 5);
                                        }
                                    }
                                }
                                f3 = f2;
                                if (f3 >= 0.0f) {
                                    c0648qaB3.f0 = f3;
                                }
                                f4 = aVar.F;
                                if (f4 >= 0.0f) {
                                    c0648qaB3.g0 = f4;
                                }
                            }
                            if (zIsInEditMode && ((i18 = aVar.T) != -1 || aVar.U != -1)) {
                                int i56 = aVar.U;
                                c0648qaB3.a0 = i18;
                                c0648qaB3.b0 = i56;
                            }
                            if (aVar.a0) {
                                c0648qaB3.M(1);
                                c0648qaB3.O(((ViewGroup.MarginLayoutParams) aVar).width);
                                if (((ViewGroup.MarginLayoutParams) aVar).width == -2) {
                                    c0648qaB3.M(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                                if (aVar.W) {
                                    c0648qaB3.M(3);
                                } else {
                                    c0648qaB3.M(4);
                                }
                                c0648qaB3.i(2).g = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                                c0648qaB3.i(4).g = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            } else {
                                c0648qaB3.M(3);
                                c0648qaB3.O(0);
                            }
                            if (aVar.b0) {
                                c0648qaB3.N(1);
                                c0648qaB3.L(((ViewGroup.MarginLayoutParams) aVar).height);
                                if (((ViewGroup.MarginLayoutParams) aVar).height == -2) {
                                    c0648qaB3.N(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                                if (aVar.X) {
                                    c0648qaB3.N(3);
                                } else {
                                    c0648qaB3.N(4);
                                }
                                c0648qaB3.i(3).g = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                                c0648qaB3.i(5).g = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            } else {
                                c0648qaB3.N(3);
                                c0648qaB3.L(0);
                            }
                            String str2 = aVar.G;
                            if (str2 == null || str2.length() == 0) {
                                c0648qaB3.Y = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i16 = -1;
                                    i17 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    int i57 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                                    i17 = iIndexOf3 + 1;
                                    i16 = i57;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str2.substring(i17);
                                    if (strSubstring2.length() > 0) {
                                        try {
                                            fAbs = Float.parseFloat(strSubstring2);
                                        } catch (NumberFormatException unused2) {
                                            fAbs = 0.0f;
                                        }
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i17, iIndexOf4);
                                    String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f9 = Float.parseFloat(strSubstring3);
                                            float f10 = Float.parseFloat(strSubstring4);
                                            if (f9 <= 0.0f || f10 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i16 == 1 ? Math.abs(f10 / f9) : Math.abs(f9 / f10);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    c0648qaB3.Y = fAbs;
                                    c0648qaB3.Z = i16;
                                }
                            }
                            float f11 = aVar.H;
                            float[] fArr = c0648qaB3.m0;
                            fArr[0] = f11;
                            fArr[1] = aVar.I;
                            c0648qaB3.k0 = aVar.J;
                            c0648qaB3.l0 = aVar.K;
                            int i58 = aVar.Z;
                            if (i58 >= 0 && i58 <= 3) {
                                c0648qaB3.r = i58;
                            }
                            int i59 = aVar.L;
                            int i60 = aVar.N;
                            int i61 = aVar.P;
                            float f12 = aVar.R;
                            c0648qaB3.s = i59;
                            c0648qaB3.v = i60;
                            if (i61 == Integer.MAX_VALUE) {
                                i61 = 0;
                            }
                            c0648qaB3.w = i61;
                            c0648qaB3.x = f12;
                            if (f12 > 0.0f && f12 < 1.0f && i59 == 0) {
                                c0648qaB3.s = 2;
                            }
                            int i62 = aVar.M;
                            int i63 = aVar.O;
                            int i64 = aVar.Q;
                            float f13 = aVar.S;
                            c0648qaB3.t = i62;
                            c0648qaB3.y = i63;
                            if (i64 == Integer.MAX_VALUE) {
                                i64 = 0;
                            }
                            c0648qaB3.z = i64;
                            c0648qaB3.A = f13;
                            if (f13 > 0.0f && f13 < 1.0f && i62 == 0) {
                                c0648qaB3.t = 2;
                            }
                        }
                    }
                    i37++;
                    childCount3 = i7;
                }
            }
            if (z) {
                c0683ra.t0.c(c0683ra);
            }
        }
        g(c0683ra, this.j, i, i2);
        int iQ = c0683ra.q();
        int iK = c0683ra.k();
        boolean z2 = c0683ra.G0;
        boolean z3 = c0683ra.H0;
        b bVar2 = this.p;
        int i65 = bVar2.e;
        int iResolveSizeAndState = View.resolveSizeAndState(iQ + bVar2.d, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iK + i65, i2, 0) & 16777215;
        int iMin = Math.min(this.g, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.h, iResolveSizeAndState2);
        if (z2) {
            iMin |= 16777216;
        }
        if (z3) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C0648qa c0648qaB = b(view);
        if ((view instanceof d) && !(c0648qaB instanceof Bg)) {
            a aVar = (a) view.getLayoutParams();
            Bg bg = new Bg();
            aVar.q0 = bg;
            aVar.d0 = true;
            bg.S(aVar.V);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.k();
            ((a) view.getLayoutParams()).e0 = true;
            ArrayList<androidx.constraintlayout.widget.a> arrayList = this.c;
            if (!arrayList.contains(aVar2)) {
                arrayList.add(aVar2);
            }
        }
        this.b.put(view.getId(), view);
        this.i = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.b.remove(view.getId());
        C0648qa c0648qaB = b(view);
        this.d.s0.remove(c0648qaB);
        c0648qaB.C();
        this.c.remove(view);
        this.i = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.i = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.k = bVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray<View> sparseArray = this.b;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0719sa abstractC0719sa) {
        C0612pa c0612pa = this.l;
        if (c0612pa != null) {
            c0612pa.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.j = i;
        C0683ra c0683ra = this.d;
        c0683ra.F0 = i;
        Gj.p = c0683ra.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new SparseArray<>();
        this.c = new ArrayList<>(4);
        this.d = new C0683ra();
        this.e = 0;
        this.f = 0;
        this.g = ReverbSourceControl.DISCONNECT;
        this.h = ReverbSourceControl.DISCONNECT;
        this.i = true;
        this.j = AnimationTrack.AMBIENT_COLOR;
        this.k = null;
        this.l = null;
        this.m = -1;
        this.n = new HashMap<>();
        this.o = new SparseArray<>();
        this.p = new b(this);
        this.q = 0;
        this.r = 0;
        d(attributeSet, i);
    }

    public static class a extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public final int C;
        public final int D;
        public float E;
        public float F;
        public String G;
        public float H;
        public float I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public float R;
        public float S;
        public int T;
        public int U;
        public int V;
        public boolean W;
        public boolean X;
        public String Y;
        public int Z;
        public int a;
        public boolean a0;
        public int b;
        public boolean b0;
        public float c;
        public boolean c0;
        public final boolean d;
        public boolean d0;
        public int e;
        public boolean e0;
        public int f;
        public boolean f0;
        public int g;
        public int g0;
        public int h;
        public int h0;
        public int i;
        public int i0;
        public int j;
        public int j0;
        public int k;
        public int k0;
        public int l;
        public int l0;
        public int m;
        public float m0;
        public int n;
        public int n0;
        public int o;
        public int o0;
        public int p;
        public float p0;
        public int q;
        public C0648qa q0;
        public float r;
        public int s;
        public int t;
        public int u;
        public int v;
        public final int w;
        public int x;
        public final int y;
        public int z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0019a {
            public static final SparseIntArray a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                a = sparseIntArray;
                sparseIntArray.append(98, 64);
                sparseIntArray.append(75, 65);
                sparseIntArray.append(84, 8);
                sparseIntArray.append(85, 9);
                sparseIntArray.append(87, 10);
                sparseIntArray.append(88, 11);
                sparseIntArray.append(94, 12);
                sparseIntArray.append(93, 13);
                sparseIntArray.append(65, 14);
                sparseIntArray.append(64, 15);
                sparseIntArray.append(60, 16);
                sparseIntArray.append(62, 52);
                sparseIntArray.append(61, 53);
                sparseIntArray.append(66, 2);
                sparseIntArray.append(68, 3);
                sparseIntArray.append(67, 4);
                sparseIntArray.append(103, 49);
                sparseIntArray.append(104, 50);
                sparseIntArray.append(72, 5);
                sparseIntArray.append(73, 6);
                sparseIntArray.append(74, 7);
                sparseIntArray.append(55, 67);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(89, 17);
                sparseIntArray.append(90, 18);
                sparseIntArray.append(71, 19);
                sparseIntArray.append(70, 20);
                sparseIntArray.append(108, 21);
                sparseIntArray.append(111, 22);
                sparseIntArray.append(109, 23);
                sparseIntArray.append(106, 24);
                sparseIntArray.append(110, 25);
                sparseIntArray.append(107, 26);
                sparseIntArray.append(105, 55);
                sparseIntArray.append(112, 54);
                sparseIntArray.append(80, 29);
                sparseIntArray.append(95, 30);
                sparseIntArray.append(69, 44);
                sparseIntArray.append(82, 45);
                sparseIntArray.append(97, 46);
                sparseIntArray.append(81, 47);
                sparseIntArray.append(96, 48);
                sparseIntArray.append(58, 27);
                sparseIntArray.append(57, 28);
                sparseIntArray.append(99, 31);
                sparseIntArray.append(76, 32);
                sparseIntArray.append(101, 33);
                sparseIntArray.append(100, 34);
                sparseIntArray.append(102, 35);
                sparseIntArray.append(78, 36);
                sparseIntArray.append(77, 37);
                sparseIntArray.append(79, 38);
                sparseIntArray.append(83, 39);
                sparseIntArray.append(92, 40);
                sparseIntArray.append(86, 41);
                sparseIntArray.append(63, 42);
                sparseIntArray.append(59, 43);
                sparseIntArray.append(91, 51);
                sparseIntArray.append(114, 66);
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Graphics3D.COMMAND_END;
            this.x = Graphics3D.COMMAND_END;
            this.y = Graphics3D.COMMAND_END;
            this.z = Graphics3D.COMMAND_END;
            this.A = Graphics3D.COMMAND_END;
            this.B = Graphics3D.COMMAND_END;
            this.C = Graphics3D.COMMAND_END;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.a0 = true;
            this.b0 = true;
            this.c0 = false;
            this.d0 = false;
            this.e0 = false;
            this.f0 = false;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = -1;
            this.k0 = Graphics3D.COMMAND_END;
            this.l0 = Graphics3D.COMMAND_END;
            this.m0 = 0.5f;
            this.q0 = new C0648qa();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412jq.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = C0019a.a.get(index);
                switch (i2) {
                    case 1:
                        this.V = typedArrayObtainStyledAttributes.getInt(index, this.V);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                        this.p = resourceId;
                        if (resourceId == -1) {
                            this.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.q);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.r) % 360.0f;
                        this.r = f;
                        if (f < 0.0f) {
                            this.r = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.a);
                        break;
                    case 6:
                        this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.b);
                        break;
                    case 7:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.e);
                        this.e = resourceId2;
                        if (resourceId2 == -1) {
                            this.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                        this.f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId4;
                        if (resourceId4 == -1) {
                            this.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId5;
                        if (resourceId5 == -1) {
                            this.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.i);
                        this.i = resourceId6;
                        if (resourceId6 == -1) {
                            this.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                        this.j = resourceId7;
                        if (resourceId7 == -1) {
                            this.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                        this.k = resourceId8;
                        if (resourceId8 == -1) {
                            this.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId9;
                        if (resourceId9 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.m);
                        this.m = resourceId10;
                        if (resourceId10 == -1) {
                            this.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                        this.s = resourceId11;
                        if (resourceId11 == -1) {
                            this.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.t);
                        this.t = resourceId12;
                        if (resourceId12 == -1) {
                            this.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
                        this.u = resourceId13;
                        if (resourceId13 == -1) {
                            this.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.v);
                        this.v = resourceId14;
                        if (resourceId14 == -1) {
                            this.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        break;
                    case 22:
                        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        break;
                    case 23:
                        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        break;
                    case 24:
                        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.W = typedArrayObtainStyledAttributes.getBoolean(index, this.W);
                        break;
                    case 28:
                        this.X = typedArrayObtainStyledAttributes.getBoolean(index, this.X);
                        break;
                    case 29:
                        this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                        break;
                    case 30:
                        this.F = typedArrayObtainStyledAttributes.getFloat(index, this.F);
                        break;
                    case 31:
                        int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.L = i3;
                        if (i3 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.M = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.P) == -2) {
                                this.P = -2;
                            }
                        }
                        break;
                    case 35:
                        this.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.R));
                        this.L = 2;
                        break;
                    case 36:
                        try {
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.O) == -2) {
                                this.O = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.Q) == -2) {
                                this.Q = -2;
                            }
                        }
                        break;
                    case 38:
                        this.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.S));
                        this.M = 2;
                        break;
                    default:
                        switch (i2) {
                            case 44:
                                androidx.constraintlayout.widget.b.h(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                                break;
                            case 46:
                                this.I = typedArrayObtainStyledAttributes.getFloat(index, this.I);
                                break;
                            case 47:
                                this.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.T);
                                break;
                            case 50:
                                this.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.U);
                                break;
                            case 51:
                                this.Y = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.n);
                                this.n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.o);
                                this.o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i2) {
                                    case 64:
                                        androidx.constraintlayout.widget.b.g(this, typedArrayObtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.b.g(this, typedArrayObtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 67:
                                        this.d = typedArrayObtainStyledAttributes.getBoolean(index, this.d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public final void a() {
            this.d0 = false;
            this.a0 = true;
            this.b0 = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.W) {
                this.a0 = false;
                if (this.L == 0) {
                    this.L = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.X) {
                this.b0 = false;
                if (this.M == 0) {
                    this.M = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.a0 = false;
                if (i == 0 && this.L == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.W = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.b0 = false;
                if (i2 == 0 && this.M == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.X = true;
                }
            }
            if (this.c == -1.0f && this.a == -1 && this.b == -1) {
                return;
            }
            this.d0 = true;
            this.a0 = true;
            this.b0 = true;
            if (!(this.q0 instanceof Bg)) {
                this.q0 = new Bg();
            }
            ((Bg) this.q0).S(this.V);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0050  */
        /* JADX WARN: Code duplicated, block: B:22:0x0057  */
        /* JADX WARN: Code duplicated, block: B:25:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0064  */
        /* JADX WARN: Code duplicated, block: B:31:0x006a  */
        /* JADX WARN: Code duplicated, block: B:40:0x0080  */
        /* JADX WARN: Code duplicated, block: B:41:0x0088 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008a  */
        /* JADX WARN: Code duplicated, block: B:43:0x0091 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x0093  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public final void resolveLayoutDirection(int i) {
            boolean z;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            boolean z2 = false;
            if (Build.VERSION.SDK_INT >= 17) {
                super.resolveLayoutDirection(i);
                if (1 == getLayoutDirection()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.i0 = -1;
            this.j0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.k0 = this.w;
            this.l0 = this.y;
            float f = this.E;
            this.m0 = f;
            int i8 = this.a;
            this.n0 = i8;
            int i9 = this.b;
            this.o0 = i9;
            float f2 = this.c;
            this.p0 = f2;
            if (z) {
                int i10 = this.s;
                if (i10 != -1) {
                    this.i0 = i10;
                } else {
                    int i11 = this.t;
                    if (i11 != -1) {
                        this.j0 = i11;
                    } else {
                        i2 = this.u;
                        if (i2 != -1) {
                            this.h0 = i2;
                            z2 = true;
                        }
                        i3 = this.v;
                        if (i3 != -1) {
                            this.g0 = i3;
                            z2 = true;
                        }
                        i4 = this.A;
                        if (i4 != Integer.MIN_VALUE) {
                            this.l0 = i4;
                        }
                        i5 = this.B;
                        if (i5 != Integer.MIN_VALUE) {
                            this.k0 = i5;
                        }
                        if (z2) {
                            this.m0 = 1.0f - f;
                        }
                        if (this.d0 && this.V == 1 && this.d) {
                            if (f2 != -1.0f) {
                                this.p0 = 1.0f - f2;
                                this.n0 = -1;
                                this.o0 = -1;
                            } else if (i8 != -1) {
                                this.o0 = i8;
                                this.n0 = -1;
                                this.p0 = -1.0f;
                            } else if (i9 != -1) {
                                this.n0 = i9;
                                this.o0 = -1;
                                this.p0 = -1.0f;
                            }
                        }
                    }
                }
                z2 = true;
                i2 = this.u;
                if (i2 != -1) {
                    this.h0 = i2;
                    z2 = true;
                }
                i3 = this.v;
                if (i3 != -1) {
                    this.g0 = i3;
                    z2 = true;
                }
                i4 = this.A;
                if (i4 != Integer.MIN_VALUE) {
                    this.l0 = i4;
                }
                i5 = this.B;
                if (i5 != Integer.MIN_VALUE) {
                    this.k0 = i5;
                }
                if (z2) {
                    this.m0 = 1.0f - f;
                }
                if (this.d0) {
                    if (f2 != -1.0f) {
                        this.p0 = 1.0f - f2;
                        this.n0 = -1;
                        this.o0 = -1;
                    } else if (i8 != -1) {
                        this.o0 = i8;
                        this.n0 = -1;
                        this.p0 = -1.0f;
                    } else if (i9 != -1) {
                        this.n0 = i9;
                        this.o0 = -1;
                        this.p0 = -1.0f;
                    }
                }
            } else {
                int i12 = this.s;
                if (i12 != -1) {
                    this.h0 = i12;
                }
                int i13 = this.t;
                if (i13 != -1) {
                    this.g0 = i13;
                }
                int i14 = this.u;
                if (i14 != -1) {
                    this.i0 = i14;
                }
                int i15 = this.v;
                if (i15 != -1) {
                    this.j0 = i15;
                }
                int i16 = this.A;
                if (i16 != Integer.MIN_VALUE) {
                    this.k0 = i16;
                }
                int i17 = this.B;
                if (i17 != Integer.MIN_VALUE) {
                    this.l0 = i17;
                }
            }
            if (this.u == -1 && this.v == -1 && this.t == -1 && this.s == -1) {
                int i18 = this.g;
                if (i18 != -1) {
                    this.i0 = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                } else {
                    int i19 = this.h;
                    if (i19 != -1) {
                        this.j0 = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                        }
                    }
                }
                int i20 = this.e;
                if (i20 != -1) {
                    this.g0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                    return;
                }
                int i21 = this.f;
                if (i21 != -1) {
                    this.h0 = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                }
            }
        }

        public a() {
            super(-2, -2);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Graphics3D.COMMAND_END;
            this.x = Graphics3D.COMMAND_END;
            this.y = Graphics3D.COMMAND_END;
            this.z = Graphics3D.COMMAND_END;
            this.A = Graphics3D.COMMAND_END;
            this.B = Graphics3D.COMMAND_END;
            this.C = Graphics3D.COMMAND_END;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.a0 = true;
            this.b0 = true;
            this.c0 = false;
            this.d0 = false;
            this.e0 = false;
            this.f0 = false;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = -1;
            this.k0 = Graphics3D.COMMAND_END;
            this.l0 = Graphics3D.COMMAND_END;
            this.m0 = 0.5f;
            this.q0 = new C0648qa();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = -1;
            this.b = -1;
            this.c = -1.0f;
            this.d = true;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            this.q = 0;
            this.r = 0.0f;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = Graphics3D.COMMAND_END;
            this.x = Graphics3D.COMMAND_END;
            this.y = Graphics3D.COMMAND_END;
            this.z = Graphics3D.COMMAND_END;
            this.A = Graphics3D.COMMAND_END;
            this.B = Graphics3D.COMMAND_END;
            this.C = Graphics3D.COMMAND_END;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.a0 = true;
            this.b0 = true;
            this.c0 = false;
            this.d0 = false;
            this.e0 = false;
            this.f0 = false;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = -1;
            this.k0 = Graphics3D.COMMAND_END;
            this.l0 = Graphics3D.COMMAND_END;
            this.m0 = 0.5f;
            this.q0 = new C0648qa();
        }
    }
}
