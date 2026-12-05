package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.C0229el;
import defpackage.C0420jy;
import defpackage.C0535n5;
import defpackage.C0626po;
import defpackage.C0660qm;
import defpackage.C0706rx;
import defpackage.Fx;
import defpackage.InterfaceC0327hb;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar b;
    public final boolean c;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = C0706rx.e(null);
        if (d.k0(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(2131296429);
            setNextFocusRightId(2131296456);
        }
        this.c = d.k0(getContext(), 2130969446);
        Fx.G(this, new C0229el());
    }

    public final e a() {
        return (e) super.getAdapter();
    }

    public final View b(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (e) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((e) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iB;
        int width;
        int iB2;
        int width2;
        int width3;
        int i;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        e eVar = (e) super.getAdapter();
        InterfaceC0327hb<?> interfaceC0327hb = eVar.c;
        C0535n5 c0535n5 = eVar.e;
        int iMax = Math.max(eVar.b(), getFirstVisiblePosition());
        int iMin = Math.min(eVar.d(), getLastVisiblePosition());
        Long item = eVar.getItem(iMax);
        Long item2 = eVar.getItem(iMin);
        Iterator<C0626po<Long, Long>> it = interfaceC0327hb.d().iterator();
        while (it.hasNext()) {
            C0626po<Long, Long> next = it.next();
            Long l = next.a;
            if (l != null) {
                Long l2 = next.b;
                if (l2 != null) {
                    Long l3 = l;
                    long jLongValue = l3.longValue();
                    Long l4 = l2;
                    long jLongValue2 = l4.longValue();
                    if (item == null || item2 == null || l3.longValue() > item2.longValue() || l4.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        it = it;
                        eVar = eVar;
                    } else {
                        boolean zA = C0420jy.a(this);
                        long jLongValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.b;
                        Iterator<C0626po<Long, Long>> it2 = it;
                        C0660qm c0660qm = eVar.b;
                        if (jLongValue < jLongValue3) {
                            if (iMax % c0660qm.e == 0) {
                                right = 0;
                            } else {
                                right = !zA ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                            }
                            width = right;
                            iB = iMax;
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iB = eVar.b() + (calendar.get(5) - 1);
                            View viewB = materialCalendarGridView.b(iB);
                            width = (viewB.getWidth() / 2) + viewB.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            if ((iMin + 1) % c0660qm.e == 0) {
                                width2 = getWidth();
                            } else {
                                width2 = !zA ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                            }
                            iB2 = iMin;
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iB2 = eVar.b() + (calendar.get(5) - 1);
                            View viewB2 = materialCalendarGridView.b(iB2);
                            width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                        }
                        int itemId = (int) eVar.getItemId(iB);
                        int itemId2 = (int) eVar.getItemId(iB2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View viewB3 = materialCalendarGridView.b(numColumns);
                            int top = viewB3.getTop() + c0535n5.a.a.top;
                            e eVar2 = eVar;
                            int bottom = viewB3.getBottom() - c0535n5.a.a.bottom;
                            if (zA) {
                                int i2 = iB2 > numColumns2 ? 0 : width2;
                                width3 = numColumns > iB ? getWidth() : width;
                                i = i2;
                            } else {
                                i = numColumns > iB ? 0 : width;
                                width3 = iB2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i, top, width3, bottom, c0535n5.h);
                            itemId++;
                            materialCalendarGridView = this;
                            width2 = width2;
                            eVar = eVar2;
                        }
                        materialCalendarGridView = this;
                        it = it2;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33) {
            setSelection(((e) super.getAdapter()).d());
        } else if (i == 130) {
            setSelection(((e) super.getAdapter()).b());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((e) super.getAdapter()).b()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(((e) super.getAdapter()).b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.c) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Graphics3D.COMMAND_END));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        if (i < ((e) super.getAdapter()).b()) {
            super.setSelection(((e) super.getAdapter()).b());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (e) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof e)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), e.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
