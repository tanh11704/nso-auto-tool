package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: jw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TooltipCompatHandler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewOnLongClickListenerC0418jw implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static ViewOnLongClickListenerC0418jw l;
    public static ViewOnLongClickListenerC0418jw m;
    public final View b;
    public final CharSequence c;
    public final int d;
    public final RunnableC0240ew e = new RunnableC0240ew(1, this);
    public final V4 f = new V4(24, this);
    public int g;
    public int h;
    public C0454kw i;
    public boolean j;
    public boolean k;

    public ViewOnLongClickListenerC0418jw(View view, CharSequence charSequence) {
        this.b = view;
        this.c = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = Hx.a;
        this.d = Build.VERSION.SDK_INT >= 28 ? Hx.b.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.k = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw) {
        ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw2 = l;
        if (viewOnLongClickListenerC0418jw2 != null) {
            viewOnLongClickListenerC0418jw2.b.removeCallbacks(viewOnLongClickListenerC0418jw2.e);
        }
        l = viewOnLongClickListenerC0418jw;
        if (viewOnLongClickListenerC0418jw != null) {
            viewOnLongClickListenerC0418jw.b.postDelayed(viewOnLongClickListenerC0418jw.e, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw = m;
        View view = this.b;
        if (viewOnLongClickListenerC0418jw == this) {
            m = null;
            C0454kw c0454kw = this.i;
            if (c0454kw != null) {
                View view2 = c0454kw.b;
                if (view2.getParent() != null) {
                    ((WindowManager) c0454kw.a.getSystemService("window")).removeView(view2);
                }
                this.i = null;
                this.k = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (l == this) {
            b(null);
        }
        view.removeCallbacks(this.f);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int iG;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.b;
        if (Fx.s(view)) {
            b(null);
            ViewOnLongClickListenerC0418jw viewOnLongClickListenerC0418jw = m;
            if (viewOnLongClickListenerC0418jw != null) {
                viewOnLongClickListenerC0418jw.a();
            }
            m = this;
            this.j = z;
            C0454kw c0454kw = new C0454kw(view.getContext());
            this.i = c0454kw;
            int width = this.g;
            int i2 = this.h;
            boolean z2 = this.j;
            View view2 = c0454kw.b;
            ViewParent parent = view2.getParent();
            Context context = c0454kw.a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            c0454kw.c.setText(this.c);
            WindowManager.LayoutParams layoutParams = c0454kw.d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131165971);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2131165970);
                height = i2 + dimensionPixelOffset2;
                i = i2 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? 2131165974 : 2131165973);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                iG = 0;
            } else {
                Rect rect = c0454kw.e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    iG = 0;
                } else {
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    iG = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = c0454kw.g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = c0454kw.f;
                view.getLocationOnScreen(iArr2);
                int i3 = iArr2[iG] - iArr[iG];
                iArr2[iG] = i3;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i3 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iG, iG);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i4 = iArr2[1];
                int i5 = ((i + i4) - dimensionPixelOffset3) - measuredHeight;
                int i6 = i4 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i5 >= 0) {
                        layoutParams.y = i5;
                    } else {
                        layoutParams.y = i6;
                    }
                } else if (measuredHeight + i6 <= rect.height()) {
                    layoutParams.y = i6;
                } else {
                    layoutParams.y = i5;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.j) {
                j2 = 2500;
            } else {
                if (Build.VERSION.SDK_INT >= 16) {
                    iG = Fx.d.g(view);
                }
                if ((iG & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            V4 v4 = this.f;
            view.removeCallbacks(v4);
            view.postDelayed(v4, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.i != null && this.j) {
            return false;
        }
        View view2 = this.b;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.k = true;
                a();
            }
        } else if (view2.isEnabled() && this.i == null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.k) {
                this.g = x;
                this.h = y;
                this.k = false;
                b(this);
            } else {
                int iAbs = Math.abs(x - this.g);
                int i = this.d;
                if (iAbs > i || Math.abs(y - this.h) > i) {
                    this.g = x;
                    this.h = y;
                    this.k = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.g = view.getWidth() / 2;
        this.h = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
