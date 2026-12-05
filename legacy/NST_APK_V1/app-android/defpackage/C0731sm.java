package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: sm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MotionLayout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0731sm extends ConstraintLayout implements Qm {
    public static final /* synthetic */ int N = 0;
    public float A;
    public c B;
    public Wb C;
    public boolean D;
    public ArrayList<C0695rm> E;
    public ArrayList<C0695rm> F;
    public CopyOnWriteArrayList<c> G;
    public int H;
    public float I;
    public boolean J;
    public b K;
    public boolean L;
    public d M;
    public float t;
    public int u;
    public int v;
    public int w;
    public float x;
    public float y;
    public long z;

    /* JADX INFO: renamed from: sm$a */
    /* JADX INFO: compiled from: MotionLayout.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0731sm.this.K.a();
        }
    }

    /* JADX INFO: renamed from: sm$b */
    /* JADX INFO: compiled from: MotionLayout.java */
    public class b {
        public float a = Float.NaN;
        public float b = Float.NaN;
        public int c = -1;
        public int d = -1;

        public b() {
        }

        public final void a() {
            int i = this.c;
            C0731sm c0731sm = C0731sm.this;
            if (i != -1 || this.d != -1) {
                d dVar = d.SETUP;
                if (i == -1) {
                    int i2 = this.d;
                    if (c0731sm.isAttachedToWindow()) {
                        int i3 = c0731sm.v;
                        if (i3 != i2 && c0731sm.u != i2 && c0731sm.w != i2) {
                            c0731sm.w = i2;
                            if (i3 == -1) {
                                c0731sm.A = 1.0f;
                                c0731sm.x = 0.0f;
                                c0731sm.y = 0.0f;
                                c0731sm.z = c0731sm.getNanoTime();
                                c0731sm.getNanoTime();
                                throw null;
                            }
                            if (!c0731sm.isAttachedToWindow()) {
                                if (c0731sm.K == null) {
                                    c0731sm.K = c0731sm.new b();
                                }
                                b bVar = c0731sm.K;
                                bVar.c = i3;
                                bVar.d = i2;
                            }
                            c0731sm.y = 0.0f;
                        }
                    } else {
                        if (c0731sm.K == null) {
                            c0731sm.K = c0731sm.new b();
                        }
                        c0731sm.K.d = i2;
                    }
                } else {
                    int i4 = this.d;
                    if (i4 == -1) {
                        c0731sm.setState(dVar);
                        c0731sm.v = i;
                        c0731sm.u = -1;
                        c0731sm.w = -1;
                        C0612pa c0612pa = c0731sm.l;
                        if (c0612pa != null) {
                            float f = -1;
                            int i5 = c0612pa.b;
                            SparseArray<C0612pa.a> sparseArray = c0612pa.d;
                            int i6 = 0;
                            ConstraintLayout constraintLayout = c0612pa.a;
                            if (i5 == i) {
                                C0612pa.a aVarValueAt = i == -1 ? sparseArray.valueAt(0) : sparseArray.get(i5);
                                int i7 = c0612pa.c;
                                if (i7 == -1 || !aVarValueAt.b.get(i7).a(f, f)) {
                                    while (true) {
                                        ArrayList<C0612pa.b> arrayList = aVarValueAt.b;
                                        if (i6 >= arrayList.size()) {
                                            i6 = -1;
                                            break;
                                        } else if (arrayList.get(i6).a(f, f)) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    }
                                    if (c0612pa.c != i6) {
                                        ArrayList<C0612pa.b> arrayList2 = aVarValueAt.b;
                                        androidx.constraintlayout.widget.b bVar2 = i6 == -1 ? null : arrayList2.get(i6).f;
                                        if (i6 != -1) {
                                            int i8 = arrayList2.get(i6).e;
                                        }
                                        if (bVar2 != null) {
                                            c0612pa.c = i6;
                                            bVar2.a(constraintLayout);
                                            constraintLayout.setConstraintSet(null);
                                            constraintLayout.requestLayout();
                                        }
                                    }
                                }
                            } else {
                                c0612pa.b = i;
                                C0612pa.a aVar = sparseArray.get(i);
                                while (true) {
                                    ArrayList<C0612pa.b> arrayList3 = aVar.b;
                                    if (i6 >= arrayList3.size()) {
                                        i6 = -1;
                                        break;
                                    } else if (arrayList3.get(i6).a(f, f)) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                ArrayList<C0612pa.b> arrayList4 = aVar.b;
                                androidx.constraintlayout.widget.b bVar3 = i6 == -1 ? aVar.d : arrayList4.get(i6).f;
                                if (i6 != -1) {
                                    int i9 = arrayList4.get(i6).e;
                                }
                                if (bVar3 != null) {
                                    c0612pa.c = i6;
                                    bVar3.a(constraintLayout);
                                    constraintLayout.setConstraintSet(null);
                                    constraintLayout.requestLayout();
                                }
                            }
                        }
                    } else if (!c0731sm.isAttachedToWindow()) {
                        if (c0731sm.K == null) {
                            c0731sm.K = c0731sm.new b();
                        }
                        b bVar4 = c0731sm.K;
                        bVar4.c = i;
                        bVar4.d = i4;
                    }
                }
                c0731sm.setState(dVar);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                c0731sm.setProgress(this.a);
                return;
            }
            float f2 = this.a;
            float f3 = this.b;
            if (c0731sm.isAttachedToWindow()) {
                c0731sm.setProgress(f2);
                c0731sm.setState(d.MOVING);
                c0731sm.t = f3;
            } else {
                if (c0731sm.K == null) {
                    c0731sm.K = c0731sm.new b();
                }
                b bVar5 = c0731sm.K;
                bVar5.a = f2;
                bVar5.b = f3;
            }
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
        }
    }

    /* JADX INFO: renamed from: sm$c */
    /* JADX INFO: compiled from: MotionLayout.java */
    public interface c {
    }

    /* JADX INFO: renamed from: sm$d */
    /* JADX INFO: compiled from: MotionLayout.java */
    public enum d {
        /* JADX INFO: Fake field, exist only in values array */
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    @Override // defpackage.Pm
    public final void c(View view, View view2, int i, int i2) {
        getNanoTime();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        if (this.z == -1) {
            this.z = getNanoTime();
        }
        float f = this.y;
        if (f > 0.0f && f < 1.0f) {
            this.v = -1;
        }
        boolean z2 = false;
        if (this.D) {
            float fSignum = Math.signum(this.A - f);
            long nanoTime = getNanoTime();
            float f2 = (((nanoTime - this.z) * fSignum) * 1.0E-9f) / 0.0f;
            float f3 = this.y + f2;
            if ((fSignum > 0.0f && f3 >= this.A) || (fSignum <= 0.0f && f3 <= this.A)) {
                f3 = this.A;
            }
            this.y = f3;
            this.x = f3;
            this.z = nanoTime;
            this.t = f2;
            if (Math.abs(f2) > 1.0E-5f) {
                setState(d.MOVING);
            }
            if ((fSignum > 0.0f && f3 >= this.A) || (fSignum <= 0.0f && f3 <= this.A)) {
                f3 = this.A;
            }
            d dVar = d.FINISHED;
            if (f3 >= 1.0f || f3 <= 0.0f) {
                setState(dVar);
            }
            int childCount = getChildCount();
            this.D = false;
            getNanoTime();
            if (childCount > 0) {
                getChildAt(0);
                throw null;
            }
            boolean z3 = (fSignum > 0.0f && f3 >= this.A) || (fSignum <= 0.0f && f3 <= this.A);
            if (!this.D && z3) {
                setState(dVar);
            }
            boolean z4 = (!z3) | this.D;
            this.D = z4;
            if (f3 <= 0.0f && (i = this.u) != -1 && this.v != i) {
                this.v = i;
                throw null;
            }
            if (f3 >= 1.0d) {
                int i2 = this.v;
                int i3 = this.w;
                if (i2 != i3) {
                    this.v = i3;
                    throw null;
                }
            }
            if (z4) {
                invalidate();
            } else if ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f)) {
                setState(dVar);
            }
            if (!this.D && ((fSignum <= 0.0f || f3 != 1.0f) && fSignum < 0.0f)) {
                int i4 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            }
        }
        float f4 = this.y;
        if (f4 < 1.0f) {
            if (f4 <= 0.0f) {
                int i5 = this.v;
                int i6 = this.u;
                z = i5 != i6;
                this.v = i6;
            }
            if (z2 && !this.J) {
                super.requestLayout();
            }
            this.x = this.y;
            super.dispatchDraw(canvas);
        }
        int i7 = this.v;
        int i8 = this.w;
        z = i7 != i8;
        this.v = i8;
        z2 = z;
        if (z2) {
            super.requestLayout();
        }
        this.x = this.y;
        super.dispatchDraw(canvas);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void f(int i) {
        this.l = null;
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.v;
    }

    public ArrayList<C0767tm.a> getDefinedTransitions() {
        return null;
    }

    public Wb getDesignTool() {
        if (this.C == null) {
            this.C = new Wb();
        }
        return this.C;
    }

    public int getEndState() {
        return this.w;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.y;
    }

    public C0767tm getScene() {
        return null;
    }

    public int getStartState() {
        return this.u;
    }

    public float getTargetPosition() {
        return this.A;
    }

    public Bundle getTransitionState() {
        if (this.K == null) {
            this.K = new b();
        }
        b bVar = this.K;
        C0731sm c0731sm = C0731sm.this;
        bVar.d = c0731sm.w;
        bVar.c = c0731sm.u;
        bVar.b = c0731sm.getVelocity();
        bVar.a = c0731sm.getProgress();
        b bVar2 = this.K;
        bVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", bVar2.a);
        bundle.putFloat("motion.velocity", bVar2.b);
        bundle.putInt("motion.StartState", bVar2.c);
        bundle.putInt("motion.EndState", bVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        return (long) 0.0f;
    }

    public float getVelocity() {
        return this.t;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 19) {
            return super.isAttachedToWindow();
        }
        return getWindowToken() != null;
    }

    public final void j() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        CopyOnWriteArrayList<c> copyOnWriteArrayList2;
        if ((this.B == null && ((copyOnWriteArrayList2 = this.G) == null || copyOnWriteArrayList2.isEmpty())) || this.I == this.x) {
            return;
        }
        if (this.H != -1 && (copyOnWriteArrayList = this.G) != null) {
            Iterator<c> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
        this.H = -1;
        this.I = this.x;
        CopyOnWriteArrayList<c> copyOnWriteArrayList3 = this.G;
        if (copyOnWriteArrayList3 != null) {
            Iterator<c> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
        }
    }

    public final void k() {
        CopyOnWriteArrayList<c> copyOnWriteArrayList;
        if (!(this.B == null && ((copyOnWriteArrayList = this.G) == null || copyOnWriteArrayList.isEmpty())) && this.H == -1) {
            this.H = this.v;
            throw null;
        }
        if (this.B != null) {
            throw null;
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList2 = this.G;
        if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty()) {
            throw null;
        }
    }

    @Override // defpackage.Qm
    public final void m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i == 0 && i2 == 0) {
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
    }

    @Override // defpackage.Pm
    public final boolean o(View view, View view2, int i, int i2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Display display;
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 17 && (display = getDisplay()) != null) {
            display.getRotation();
        }
        b bVar = this.K;
        if (bVar != null) {
            if (this.L) {
                post(new a());
            } else {
                bVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.J = true;
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            this.J = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.Rm
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C0695rm) {
            C0695rm c0695rm = (C0695rm) view;
            if (this.G == null) {
                this.G = new CopyOnWriteArrayList<>();
            }
            this.G.add(c0695rm);
            if (c0695rm.j) {
                if (this.E == null) {
                    this.E = new ArrayList<>();
                }
                this.E.add(c0695rm);
            }
            if (c0695rm.k) {
                if (this.F == null) {
                    this.F = new ArrayList<>();
                }
                this.F.add(c0695rm);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<C0695rm> arrayList = this.E;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<C0695rm> arrayList2 = this.F;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void setDebugMode(int i) {
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.L = z;
    }

    public void setInterpolatedProgress(float f) {
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList<C0695rm> arrayList = this.F;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.F.get(i).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList<C0695rm> arrayList = this.E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.E.get(i).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.K == null) {
                this.K = new b();
            }
            this.K.a = f;
            return;
        }
        d dVar = d.FINISHED;
        d dVar2 = d.MOVING;
        if (f <= 0.0f) {
            if (this.y == 1.0f && this.v == this.w) {
                setState(dVar2);
            }
            this.v = this.u;
            if (this.y == 0.0f) {
                setState(dVar);
                return;
            }
            return;
        }
        if (f < 1.0f) {
            this.v = -1;
            setState(dVar2);
            return;
        }
        if (this.y == 0.0f && this.v == this.u) {
            setState(dVar2);
        }
        this.v = this.w;
        if (this.y == 1.0f) {
            setState(dVar);
        }
    }

    public void setScene(C0767tm c0767tm) {
        e();
        throw null;
    }

    public void setStartState(int i) {
        if (isAttachedToWindow()) {
            this.v = i;
            return;
        }
        if (this.K == null) {
            this.K = new b();
        }
        b bVar = this.K;
        bVar.c = i;
        bVar.d = i;
    }

    public void setState(d dVar) {
        d dVar2 = d.FINISHED;
        if (dVar == dVar2 && this.v == -1) {
            return;
        }
        d dVar3 = this.M;
        this.M = dVar;
        d dVar4 = d.MOVING;
        if (dVar3 == dVar4 && dVar == dVar4) {
            j();
        }
        int iOrdinal = dVar3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && dVar == dVar2) {
                k();
                return;
            }
            return;
        }
        if (dVar == dVar4) {
            j();
        }
        if (dVar == dVar2) {
            k();
        }
    }

    public void setTransition(int i) {
    }

    public void setTransitionDuration(int i) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(c cVar) {
        this.B = cVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.K == null) {
            this.K = new b();
        }
        b bVar = this.K;
        bVar.getClass();
        bVar.a = bundle.getFloat("motion.progress");
        bVar.b = bundle.getFloat("motion.velocity");
        bVar.c = bundle.getInt("motion.StartState");
        bVar.d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.K.a();
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return C0433kb.a(context, this.u) + "->" + C0433kb.a(context, this.w) + " (pos:" + this.y + " Dpos/Dt:" + this.t;
    }

    public void setTransition(C0767tm.a aVar) {
        throw null;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
    }

    public void setInteractionEnabled(boolean z) {
    }

    @Override // defpackage.Pm
    public final void l(int i, View view) {
    }

    @Override // defpackage.Pm
    public final void n(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // defpackage.Pm
    public final void i(View view, int i, int i2, int[] iArr, int i3) {
    }
}
