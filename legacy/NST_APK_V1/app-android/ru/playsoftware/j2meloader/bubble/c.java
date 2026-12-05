package ru.playsoftware.j2meloader.bubble;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import defpackage.I;
import defpackage.P5;
import defpackage.R4;
import defpackage.V4;
import defpackage.Y4;
import defpackage.Z4;
import javax.microedition.shell.MicroActivity;
import ru.playsoftware.j2meloader.bubble.c;

/* JADX INFO: compiled from: BubbleTouchHandler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c implements View.OnTouchListener {
    public final Context b;
    public final Z4 c;
    public final WindowManager d;
    public final WindowManager.LayoutParams e;
    public final BubbleService.a f;
    public final int g;
    public final Handler h = new Handler(Looper.getMainLooper());
    public float i;
    public float j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public long q;
    public final I r;
    public final V4 s;
    public ValueAnimator t;

    public c(Context context, Z4 z4, WindowManager.LayoutParams layoutParams, WindowManager windowManager, a aVar) {
        this.b = context.getApplicationContext();
        this.c = z4;
        this.d = windowManager;
        this.e = layoutParams;
        this.f = aVar;
        this.g = Math.round(z4.getResources().getDisplayMetrics().density * 12.0f);
        int i = 1;
        this.r = new I(i, this);
        this.s = new V4(i, this);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.t.cancel();
        }
        this.t = null;
    }

    public final void b() {
        try {
            Vibrator vibrator = (Vibrator) this.b.getSystemService("vibrator");
            if (vibrator == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(30L, -1));
            } else {
                vibrator.vibrate(30L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c8 A[PHI: r1 r2
      0x00c8: PHI (r1v14 int) = (r1v9 int), (r1v15 int) binds: [B:49:0x00d9, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r2v8 int) = (r2v4 int), (r2v1 int) binds: [B:49:0x00d9, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[PHI: r2 r3
      0x00ca: PHI (r2v7 int) = (r2v4 int), (r2v1 int) binds: [B:49:0x00d9, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r3v5 int) = (r3v4 int), (r3v6 int) binds: [B:49:0x00d9, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9 A[PHI: r3 r6
      0x00e9: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:65:0x00f8, B:57:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r6v7 int) = (r6v5 int), (r6v4 int) binds: [B:65:0x00f8, B:57:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[PHI: r1 r6
      0x00eb: PHI (r1v7 int) = (r1v6 int), (r1v8 int) binds: [B:65:0x00f8, B:57:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r6v6 int) = (r6v5 int), (r6v4 int) binds: [B:65:0x00f8, B:57:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i;
        int i2;
        int i3;
        int i4;
        Z4 z4 = this.c;
        DisplayMetrics displayMetrics = z4.getResources().getDisplayMetrics();
        int[] iArr = {displayMetrics.widthPixels, displayMetrics.heightPixels};
        int i5 = 0;
        int i6 = iArr[0];
        int i7 = iArr[1];
        try {
            WindowInsets rootWindowInsets = z4.getRootWindowInsets();
            if (rootWindowInsets != null) {
                dimensionPixelSize = Build.VERSION.SDK_INT;
                try {
                    if (dimensionPixelSize >= 30) {
                        dimensionPixelSize = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).top;
                        dimensionPixelSize2 = rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
                    } else {
                        dimensionPixelSize = rootWindowInsets.getSystemWindowInsetTop();
                        dimensionPixelSize2 = rootWindowInsets.getSystemWindowInsetBottom();
                    }
                } catch (Throwable unused) {
                    dimensionPixelSize2 = 0;
                }
            } else {
                dimensionPixelSize2 = 0;
                dimensionPixelSize = 0;
            }
        } catch (Throwable unused2) {
            dimensionPixelSize = 0;
        }
        if (dimensionPixelSize == 0) {
            int identifier = z4.getResources().getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? z4.getResources().getDimensionPixelSize(identifier) : 0;
        }
        if (dimensionPixelSize2 == 0) {
            int identifier2 = z4.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            dimensionPixelSize2 = identifier2 > 0 ? z4.getResources().getDimensionPixelSize(identifier2) : 0;
        }
        int[] iArr2 = {dimensionPixelSize, dimensionPixelSize2};
        int i8 = iArr2[0];
        int i9 = iArr2[1];
        int measuredWidth = z4.getMeasuredWidth();
        int measuredHeight = z4.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = z4.getSizePx();
        }
        if (measuredHeight <= 0) {
            measuredHeight = z4.getSizePx();
        }
        WindowManager.LayoutParams layoutParams = this.e;
        int i10 = layoutParams.x;
        int i11 = i6 - (i10 + measuredWidth);
        int i12 = layoutParams.y;
        int i13 = i12 - i8;
        int i14 = i7 - i9;
        int iMin = Math.min(Math.min(i10, i11), Math.min(i13, i14 - (i12 + measuredHeight)));
        if (iMin == i10) {
            i3 = layoutParams.y;
            i4 = i14 - measuredHeight;
            if (i4 >= i8 && i3 >= i8) {
                if (i3 > i4) {
                    i8 = i4;
                } else {
                    i8 = i3;
                }
            }
        } else if (iMin == i11) {
            i5 = i6 - measuredWidth;
            i3 = layoutParams.y;
            i4 = i14 - measuredHeight;
            if (i4 >= i8 && i3 >= i8) {
                if (i3 > i4) {
                    i8 = i4;
                } else {
                    i8 = i3;
                }
            }
        } else if (iMin == i13) {
            i = layoutParams.x;
            i2 = i6 - measuredWidth;
            if (i2 >= 0 && i >= 0) {
                if (i > i2) {
                    i5 = i2;
                } else {
                    i5 = i;
                }
            }
        } else {
            i8 = i14 - measuredHeight;
            i = layoutParams.x;
            i2 = i6 - measuredWidth;
            if (i2 >= 0 && i >= 0) {
                if (i > i2) {
                    i5 = i2;
                } else {
                    i5 = i;
                }
            }
        }
        a();
        final int i15 = layoutParams.x;
        final int i16 = layoutParams.y;
        final int i17 = i5 - i15;
        final int i18 = i8 - i16;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(350L);
        this.t = duration;
        duration.setInterpolator(new OvershootInterpolator(1.1f));
        this.t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c cVar = this.a;
                cVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int iRound = Math.round(i17 * fFloatValue) + i15;
                WindowManager.LayoutParams layoutParams2 = cVar.e;
                layoutParams2.x = iRound;
                layoutParams2.y = Math.round(i18 * fFloatValue) + i16;
                try {
                    cVar.d.updateViewLayout(cVar.c, layoutParams2);
                } catch (Throwable unused3) {
                }
            }
        });
        this.t.addListener(new b(this));
        this.t.start();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        WindowManager windowManager;
        WindowManager windowManager2;
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.h;
        WindowManager.LayoutParams layoutParams = this.e;
        I i = this.r;
        BubbleService.a aVar = this.f;
        if (actionMasked == 0) {
            a();
            this.i = motionEvent.getRawX();
            this.j = motionEvent.getRawY();
            this.k = layoutParams.x;
            this.l = layoutParams.y;
            this.m = SystemClock.uptimeMillis();
            this.n = false;
            this.o = false;
            view.animate().scaleX(0.9f).scaleY(0.9f).setDuration(80L).start();
            a aVar2 = (a) aVar;
            aVar2.getClass();
            int i2 = BubbleService.m;
            aVar2.a.d();
            handler.postDelayed(i, 500L);
            return true;
        }
        Z4 z4 = this.c;
        if (actionMasked == 1) {
            handler.removeCallbacks(i);
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
            if (this.o) {
                return true;
            }
            boolean z = this.n;
            Context context = this.b;
            if (!z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = jUptimeMillis - this.q;
                V4 v4 = this.s;
                if (j >= 280) {
                    this.q = jUptimeMillis;
                    handler.postDelayed(v4, 280L);
                    return true;
                }
                handler.removeCallbacks(v4);
                this.q = 0L;
                int iU = 2;
                try {
                    iU = P5.u(R4.c(context).getString("pref_bubble_double_tap_action", P5.q(2)));
                } catch (Exception unused) {
                }
                P5.e(context, iU);
                a aVar3 = (a) aVar;
                aVar3.getClass();
                int i3 = BubbleService.m;
                aVar3.a.d();
                return true;
            }
            int sizePx = z4.getSizePx() / 2;
            a aVar4 = (a) aVar;
            boolean zA = aVar4.a(layoutParams.x + sizePx, layoutParams.y + sizePx);
            aVar4.getClass();
            int i4 = BubbleService.m;
            BubbleService bubbleService = aVar4.a;
            Y4 y4 = bubbleService.i;
            if (y4 != null && (windowManager = bubbleService.b) != null) {
                try {
                    windowManager.removeView(y4);
                } catch (Throwable unused2) {
                }
            }
            bubbleService.i = null;
            bubbleService.j = null;
            this.p = false;
            if (!zA) {
                c();
                return true;
            }
            b();
            MicroActivity.exitAll(context);
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            handler.removeCallbacks(i);
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
            if (this.n) {
                a aVar5 = (a) aVar;
                aVar5.getClass();
                int i5 = BubbleService.m;
                BubbleService bubbleService2 = aVar5.a;
                Y4 y5 = bubbleService2.i;
                if (y5 != null && (windowManager2 = bubbleService2.b) != null) {
                    try {
                        windowManager2.removeView(y5);
                    } catch (Throwable unused3) {
                    }
                }
                bubbleService2.i = null;
                bubbleService2.j = null;
                this.p = false;
                c();
            }
            return true;
        }
        float rawX = motionEvent.getRawX() - this.i;
        float rawY = motionEvent.getRawY() - this.j;
        long jUptimeMillis2 = SystemClock.uptimeMillis() - this.m;
        if (!this.n) {
            if (Math.hypot(rawX, rawY) <= this.g || jUptimeMillis2 <= 80) {
                return true;
            }
            this.n = true;
            handler.removeCallbacks(i);
            BubbleService bubbleService3 = ((a) aVar).a;
            if (bubbleService3.i == null && bubbleService3.b != null) {
                bubbleService3.i = new Y4(bubbleService3);
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 792, -3);
                layoutParams2.gravity = 8388659;
                DisplayMetrics displayMetrics = bubbleService3.getResources().getDisplayMetrics();
                int iRound = Math.round(displayMetrics.density * 64.0f);
                layoutParams2.x = (displayMetrics.widthPixels / 2) - (iRound / 2);
                layoutParams2.y = (displayMetrics.heightPixels - iRound) - Math.round(displayMetrics.density * 100.0f);
                bubbleService3.j = layoutParams2;
                try {
                    bubbleService3.b.addView(bubbleService3.i, layoutParams2);
                    bubbleService3.getResources().getDisplayMetrics();
                    int sizePx2 = bubbleService3.i.getSizePx() / 2;
                    WindowManager.LayoutParams layoutParams3 = bubbleService3.j;
                    bubbleService3.k = layoutParams3.x + sizePx2;
                    bubbleService3.l = layoutParams3.y + sizePx2;
                    bubbleService3.i.setAlpha(0.0f);
                    bubbleService3.i.animate().alpha(1.0f).setDuration(180L).start();
                } catch (Throwable th) {
                    Log.w("BubbleService", "addView trash failed", th);
                    bubbleService3.i = null;
                }
            }
        }
        layoutParams.x = (int) (this.k + rawX);
        layoutParams.y = (int) (this.l + rawY);
        try {
            this.d.updateViewLayout(z4, layoutParams);
        } catch (Throwable unused4) {
        }
        int sizePx3 = z4.getSizePx() / 2;
        boolean zA2 = ((a) aVar).a(layoutParams.x + sizePx3, layoutParams.y + sizePx3);
        if (zA2 && !this.p) {
            b();
        }
        this.p = zA2;
        return true;
    }
}
