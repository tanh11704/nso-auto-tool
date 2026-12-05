package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionMenuView;
import com.mascotcapsule.micro3d.v3.Graphics3D;

/* JADX INFO: renamed from: j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0385j extends ViewGroup {
    public final a b;
    public final Context c;
    public ActionMenuView d;
    public androidx.appcompat.widget.a e;
    public int f;
    public C0099ay g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j$a */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    public class a implements InterfaceC0206dy {
        public boolean a = false;
        public int b;

        public a() {
        }

        @Override // defpackage.InterfaceC0206dy
        public final void a(View view) {
            this.a = true;
        }

        @Override // defpackage.InterfaceC0206dy
        public final void b(View view) {
            if (this.a) {
                return;
            }
            AbstractC0385j abstractC0385j = AbstractC0385j.this;
            abstractC0385j.g = null;
            AbstractC0385j.super.setVisibility(this.b);
        }

        @Override // defpackage.InterfaceC0206dy
        public final void c(View view) {
            AbstractC0385j.super.setVisibility(0);
            this.a = false;
        }
    }

    public AbstractC0385j(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int c(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Graphics3D.COMMAND_END), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int d(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final C0099ay e(int i, long j) {
        C0099ay c0099ay = this.g;
        if (c0099ay != null) {
            c0099ay.b();
        }
        a aVar = this.b;
        if (i != 0) {
            C0099ay c0099ayA = Fx.a(this);
            c0099ayA.a(0.0f);
            c0099ayA.c(j);
            AbstractC0385j.this.g = c0099ayA;
            aVar.b = i;
            c0099ayA.d(aVar);
            return c0099ayA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0099ay c0099ayA2 = Fx.a(this);
        c0099ayA2.a(1.0f);
        c0099ayA2.c(j);
        AbstractC0385j.this.g = c0099ayA2;
        aVar.b = i;
        c0099ayA2.d(aVar);
        return c0099ayA2;
    }

    public int getAnimatedVisibility() {
        return this.g != null ? this.b.b : getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C0664qq.a, 2130968583, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        androidx.appcompat.widget.a aVar = this.e;
        if (aVar != null) {
            Configuration configuration2 = aVar.c.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            aVar.q = i;
            f fVar = aVar.d;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.i = false;
        }
        if (!this.i) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.i = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            C0099ay c0099ay = this.g;
            if (c0099ay != null) {
                c0099ay.b();
            }
            super.setVisibility(i);
        }
    }

    public AbstractC0385j(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(2130968580, typedValue, true) || typedValue.resourceId == 0) {
            this.c = context;
        } else {
            this.c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
