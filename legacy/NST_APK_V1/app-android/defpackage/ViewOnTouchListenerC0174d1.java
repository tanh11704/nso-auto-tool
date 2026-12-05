package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AmbilWarnaDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnTouchListenerC0174d1 implements View.OnTouchListener {
    public final /* synthetic */ C0387j1 b;

    public ViewOnTouchListenerC0174d1(C0387j1 c0387j1) {
        this.b = c0387j1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2 && motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            return false;
        }
        float y = motionEvent.getY();
        if (y < 0.0f) {
            y = 0.0f;
        }
        C0387j1 c0387j1 = this.b;
        float measuredHeight = c0387j1.c.getMeasuredHeight();
        View view2 = c0387j1.c;
        if (y > measuredHeight) {
            y = view2.getMeasuredHeight() - 0.001f;
        }
        float measuredHeight2 = 360.0f - ((360.0f / view2.getMeasuredHeight()) * y);
        float f = measuredHeight2 != 360.0f ? measuredHeight2 : 0.0f;
        float[] fArr = c0387j1.j;
        fArr[0] = f;
        c0387j1.d.setHue(f);
        c0387j1.b();
        c0387j1.f.setBackgroundColor(C0387j1.a(c0387j1));
        c0387j1.g.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.HSVToColor(fArr), 0}));
        return true;
    }
}
