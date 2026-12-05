package defpackage;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AmbilWarnaDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnTouchListenerC0209e1 implements View.OnTouchListener {
    public final /* synthetic */ C0387j1 b;

    public ViewOnTouchListenerC0209e1(C0387j1 c0387j1) {
        this.b = c0387j1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2 && motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (x < 0.0f) {
            x = 0.0f;
        }
        C0387j1 c0387j1 = this.b;
        if (x > c0387j1.d.getMeasuredWidth()) {
            x = c0387j1.d.getMeasuredWidth();
        }
        if (y < 0.0f) {
            y = 0.0f;
        }
        if (y > c0387j1.d.getMeasuredHeight()) {
            y = c0387j1.d.getMeasuredHeight();
        }
        c0387j1.j[1] = (1.0f / c0387j1.d.getMeasuredWidth()) * x;
        c0387j1.j[2] = 1.0f - ((1.0f / c0387j1.d.getMeasuredHeight()) * y);
        c0387j1.c();
        c0387j1.f.setBackgroundColor(C0387j1.a(c0387j1));
        return true;
    }
}
