package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.pim.RepeatRule;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Xd extends L {
    public static final Rect n = new Rect(ReverbSourceControl.DISCONNECT, ReverbSourceControl.DISCONNECT, Graphics3D.COMMAND_END, Graphics3D.COMMAND_END);
    public static final a o = new a();
    public static final b p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Graphics3D.COMMAND_END;
    public int l = Graphics3D.COMMAND_END;
    public int m = Graphics3D.COMMAND_END;

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class a implements C0152cf.a<C0494m0> {
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class b {
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    public class c extends C0530n0 {
        public c() {
        }

        @Override // defpackage.C0530n0
        public final C0494m0 a(int i) {
            return new C0494m0(AccessibilityNodeInfo.obtain(Xd.this.n(i).a));
        }

        @Override // defpackage.C0530n0
        public final C0494m0 b(int i) {
            Xd xd = Xd.this;
            int i2 = i == 2 ? xd.k : xd.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i2);
        }

        @Override // defpackage.C0530n0
        public final boolean c(int i, int i2, Bundle bundle) {
            int i3;
            Xd xd = Xd.this;
            View view = xd.i;
            boolean z = false;
            if (i == -1) {
                AtomicInteger atomicInteger = Fx.a;
                if (Build.VERSION.SDK_INT >= 16) {
                    return Fx.d.j(view, i2, bundle);
                }
                return false;
            }
            if (i2 == 1) {
                return xd.p(i);
            }
            if (i2 == 2) {
                return xd.j(i);
            }
            if (i2 == 64) {
                AccessibilityManager accessibilityManager = xd.h;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = xd.k) == i) {
                    return false;
                }
                if (i3 != Integer.MIN_VALUE) {
                    xd.k = Graphics3D.COMMAND_END;
                    xd.i.invalidate();
                    xd.q(i3, 65536);
                }
                xd.k = i;
                view.invalidate();
                xd.q(i, RepeatRule.MONDAY);
            } else {
                if (i2 != 128) {
                    Chip.b bVar = (Chip.b) xd;
                    if (i2 != 16) {
                        return false;
                    }
                    Chip chip = Chip.this;
                    if (i == 0) {
                        return chip.performClick();
                    }
                    if (i != 1) {
                        return false;
                    }
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.i;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    if (!chip.t) {
                        return z;
                    }
                    chip.s.q(1, 1);
                    return z;
                }
                if (xd.k != i) {
                    return false;
                }
                xd.k = Graphics3D.COMMAND_END;
                view.invalidate();
                xd.q(i, 65536);
            }
            return true;
        }
    }

    public Xd(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (Fx.j(view) == 0) {
            Fx.L(view, 1);
        }
    }

    @Override // defpackage.L
    public final C0530n0 b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // defpackage.L
    public final void d(View view, C0494m0 c0494m0) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = Chip.this;
        accessibilityNodeInfo.setCheckable(chip.e());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        accessibilityNodeInfo.setClassName(chip.getAccessibilityClassName());
        CharSequence text = chip.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            c0494m0.l(text);
        } else {
            accessibilityNodeInfo.setContentDescription(text);
        }
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Graphics3D.COMMAND_END;
        Chip.b bVar = (Chip.b) this;
        if (i == 1) {
            Chip chip = Chip.this;
            chip.n = false;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final C0494m0 k(int i) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        C0494m0 c0494m0 = new C0494m0(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        accessibilityNodeInfoObtain.setClassName("android.view.View");
        Rect rect = n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        c0494m0.b = -1;
        View view = this.i;
        accessibilityNodeInfoObtain.setParent(view);
        o(i, c0494m0);
        if (c0494m0.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.e;
        c0494m0.e(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        c0494m0.c = i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 16) {
            accessibilityNodeInfoObtain.setSource(view, i);
        }
        if (this.k == i) {
            if (i2 >= 16) {
                accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            }
            c0494m0.a(128);
        } else {
            if (i2 >= 16) {
                accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            }
            c0494m0.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            c0494m0.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            c0494m0.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            c0494m0.e(rect3);
            if (c0494m0.b != -1) {
                C0494m0 c0494m1 = new C0494m0(AccessibilityNodeInfo.obtain());
                int i3 = c0494m0.b;
                while (true) {
                    accessibilityNodeInfo = c0494m1.a;
                    if (i3 == -1) {
                        break;
                    }
                    c0494m1.b = -1;
                    if (Build.VERSION.SDK_INT >= 16) {
                        accessibilityNodeInfo.setParent(view, -1);
                    }
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i3, c0494m1);
                    c0494m1.e(rect2);
                    rect3.offset(rect2.left, rect2.top);
                    i3 = c0494m1.b;
                }
                accessibilityNodeInfo.recycle();
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                c0494m0.a.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null && Build.VERSION.SDK_INT >= 16) {
                        accessibilityNodeInfoObtain.setVisibleToUser(true);
                    }
                }
            }
        }
        return c0494m0;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:121:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0132  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    public final boolean m(int i, Rect rect) {
        Object obj;
        C0494m0 c0494m0;
        int i2;
        Rect rect2;
        int iF;
        Rect rect3;
        int i3;
        C0494m0 c0494m1;
        int i4;
        int iD;
        int iE;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        C0595ot c0595ot = new C0595ot();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            c0595ot.e(((Integer) arrayList.get(i5)).intValue(), k(((Integer) arrayList.get(i5)).intValue()));
        }
        int i6 = this.l;
        int i7 = Graphics3D.COMMAND_END;
        C0494m0 c0494m2 = i6 == Integer.MIN_VALUE ? null : (C0494m0) c0595ot.d(i6, null);
        a aVar = o;
        b bVar = p;
        View view = this.i;
        if (i == 1 || i == 2) {
            boolean z = Fx.k(view) == 1;
            bVar.getClass();
            int iF2 = c0595ot.f();
            ArrayList arrayList2 = new ArrayList(iF2);
            for (int i8 = 0; i8 < iF2; i8++) {
                arrayList2.add((C0494m0) c0595ot.g(i8));
            }
            Collections.sort(arrayList2, new C0152cf.b(z, aVar));
            if (i == 1) {
                int size = arrayList2.size();
                if (c0494m2 != null) {
                    size = arrayList2.indexOf(c0494m2);
                }
                int i9 = size - 1;
                if (i9 >= 0) {
                    obj = arrayList2.get(i9);
                } else {
                    obj = null;
                }
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (c0494m2 == null ? -1 : arrayList2.lastIndexOf(c0494m2)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            c0494m0 = (C0494m0) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i10 = this.l;
            if (i10 != Integer.MIN_VALUE) {
                n(i10).e(rect4);
            } else if (rect != null) {
                rect4.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i == 17) {
                    rect4.set(width, 0, width, height);
                } else if (i == 33) {
                    rect4.set(0, height, width, height);
                } else if (i == 66) {
                    rect4.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect4.set(0, -1, width, -1);
                }
                rect2 = new Rect(rect4);
                if (i != 17) {
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i != 33) {
                    rect2.offset(0, rect4.height() + 1);
                } else if (i != 66) {
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.offset(0, -(rect4.height() + 1));
                }
                bVar.getClass();
                iF = c0595ot.f();
                rect3 = new Rect();
                c0494m0 = null;
                for (i3 = 0; i3 < iF; i3++) {
                    c0494m1 = (C0494m0) c0595ot.g(i3);
                    if (c0494m1 == c0494m2) {
                        aVar.getClass();
                        c0494m1.e(rect3);
                        if (C0152cf.c(i, rect4, rect3)) {
                            if (C0152cf.c(i, rect4, rect2) || C0152cf.a(i, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                c0494m0 = c0494m1;
                            } else if (C0152cf.a(i, rect4, rect2, rect3)) {
                                int iD2 = C0152cf.d(i, rect4, rect3);
                                int iE2 = C0152cf.e(i, rect4, rect3);
                                i4 = (iE2 * iE2) + (iD2 * 13 * iD2);
                                iD = C0152cf.d(i, rect4, rect2);
                                iE = C0152cf.e(i, rect4, rect2);
                                if (i4 < (iE * iE) + (iD * 13 * iD)) {
                                    rect2.set(rect3);
                                    c0494m0 = c0494m1;
                                }
                            }
                        }
                    }
                }
            }
            rect2 = new Rect(rect4);
            if (i != 17) {
                rect2.offset(rect4.width() + 1, 0);
            } else if (i != 33) {
                rect2.offset(0, rect4.height() + 1);
            } else if (i != 66) {
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect2.offset(0, -(rect4.height() + 1));
            }
            bVar.getClass();
            iF = c0595ot.f();
            rect3 = new Rect();
            c0494m0 = null;
            while (i3 < iF) {
                c0494m1 = (C0494m0) c0595ot.g(i3);
                if (c0494m1 == c0494m2) {
                    aVar.getClass();
                    c0494m1.e(rect3);
                    if (C0152cf.c(i, rect4, rect3)) {
                        if (C0152cf.c(i, rect4, rect2)) {
                            rect2.set(rect3);
                            c0494m0 = c0494m1;
                        } else if (C0152cf.a(i, rect4, rect2, rect3)) {
                            int iD3 = C0152cf.d(i, rect4, rect3);
                            int iE3 = C0152cf.e(i, rect4, rect3);
                            i4 = (iE3 * iE3) + (iD3 * 13 * iD3);
                            iD = C0152cf.d(i, rect4, rect2);
                            iE = C0152cf.e(i, rect4, rect2);
                            if (i4 < (iE * iE) + (iD * 13 * iD)) {
                                rect2.set(rect3);
                                c0494m0 = c0494m1;
                            }
                        }
                    }
                }
            }
        }
        C0494m0 c0494m3 = c0494m0;
        if (c0494m3 != null) {
            if (c0595ot.b) {
                c0595ot.c();
            }
            int i11 = 0;
            while (true) {
                if (i11 >= c0595ot.e) {
                    i2 = -1;
                    break;
                }
                if (c0595ot.d[i11] == c0494m3) {
                    i2 = i11;
                    break;
                }
                i11++;
            }
            if (c0595ot.b) {
                c0595ot.c();
            }
            i7 = c0595ot.c[i2];
        }
        return p(i7);
    }

    public final C0494m0 n(int i) {
        if (i != -1) {
            return k(i);
        }
        View view = this.i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        C0494m0 c0494m0 = new C0494m0(accessibilityNodeInfoObtain);
        AtomicInteger atomicInteger = Fx.a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) arrayList.get(i2)).intValue();
            if (Build.VERSION.SDK_INT >= 16) {
                c0494m0.a.addChild(view, iIntValue);
            }
        }
        return c0494m0;
    }

    public abstract void o(int i, C0494m0 c0494m0);

    public final boolean p(int i) {
        int i2;
        View view = this.i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        Chip.b bVar = (Chip.b) this;
        if (i == 1) {
            Chip chip = Chip.this;
            chip.n = true;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final void q(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            C0494m0 c0494m0N = n(i);
            accessibilityEventObtain.getText().add(c0494m0N.g());
            AccessibilityNodeInfo accessibilityNodeInfo = c0494m0N.a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            if (Build.VERSION.SDK_INT >= 16) {
                C0602p0.a(accessibilityEventObtain, view, i);
            }
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
