package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: rq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0699rq extends ConstraintLayout {
    public final I t;
    public int u;
    public final C0551nl v;

    public C0699rq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(Fx.c());
        }
        Handler handler = getHandler();
        if (handler != null) {
            I i2 = this.t;
            handler.removeCallbacks(i2);
            handler.post(i2);
        }
    }

    public void j() {
        b bVar = new b();
        bVar.b(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != 2131296446 && !"skip".equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(2131296628);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.u * 0.66f) : this.u;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap<Integer, b.a> map2 = bVar.c;
                if (!map2.containsKey(Integer.valueOf(id))) {
                    map2.put(Integer.valueOf(id), new b.a());
                }
                b.C0021b c0021b = map2.get(Integer.valueOf(id)).d;
                c0021b.z = 2131296446;
                c0021b.A = iRound;
                c0021b.B = size;
                size += 360.0f / list.size();
            }
        }
        bVar.a(this);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        j();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            I i = this.t;
            handler.removeCallbacks(i);
            handler.post(i);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.v.l(ColorStateList.valueOf(i));
    }

    public C0699rq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(2131492942, this);
        C0551nl c0551nl = new C0551nl();
        this.v = c0551nl;
        C0987zq c0987zq = new C0987zq(0.5f);
        C0845vs c0845vs = c0551nl.b.a;
        c0845vs.getClass();
        C0845vs.a aVar = new C0845vs.a(c0845vs);
        aVar.e = c0987zq;
        aVar.f = c0987zq;
        aVar.g = c0987zq;
        aVar.h = c0987zq;
        c0551nl.setShapeAppearanceModel(new C0845vs(aVar));
        this.v.l(ColorStateList.valueOf(-1));
        Fx.J(this, this.v);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.u, i, 0);
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.t = new I(23, this);
        typedArrayObtainStyledAttributes.recycle();
    }
}
