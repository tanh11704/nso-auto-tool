package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class L {
    public static final View.AccessibilityDelegate c = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate a;
    public final a b;

    /* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
    public static final class a extends View.AccessibilityDelegate {
        public final L a;

        public a(L l) {
            this.a = l;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C0530n0 c0530n0B = this.a.b(view);
            if (c0530n0B != null) {
                return K.g(c0530n0B.a);
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.a.c(view, accessibilityEvent);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0067  */
        /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:9:0x0030  */
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Object tag;
            Object tag2;
            Object tag3;
            int iKeyAt;
            int i = 1;
            C0494m0 c0494m0 = new C0494m0(accessibilityNodeInfo);
            AtomicInteger atomicInteger = Fx.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                tag = Boolean.valueOf(Fx.l.d(view));
            } else if (i2 >= 19) {
                tag = view.getTag(2131296878);
                if (!Boolean.class.isInstance(tag)) {
                    tag = null;
                }
            } else {
                tag = null;
            }
            Boolean bool = (Boolean) tag;
            boolean z = bool != null && bool.booleanValue();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                accessibilityNodeInfo.setScreenReaderFocusable(z);
            } else {
                c0494m0.h(1, z);
            }
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                tag2 = Boolean.valueOf(Fx.l.c(view));
            } else if (i4 >= 19) {
                tag2 = view.getTag(2131296873);
                if (!Boolean.class.isInstance(tag2)) {
                    tag2 = null;
                }
            } else {
                tag2 = null;
            }
            Boolean bool2 = (Boolean) tag2;
            boolean z2 = bool2 != null && bool2.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setHeading(z2);
            } else {
                c0494m0.h(2, z2);
            }
            CharSequence charSequenceE = Fx.e(view);
            if (i3 >= 28) {
                accessibilityNodeInfo.setPaneTitle(charSequenceE);
            } else if (i3 >= 19) {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceE);
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                tag3 = Fx.n.a(view);
            } else if (i5 >= 19) {
                tag3 = view.getTag(2131296879);
                if (!CharSequence.class.isInstance(tag3)) {
                    tag3 = null;
                }
            } else {
                tag3 = null;
            }
            CharSequence charSequence = (CharSequence) tag3;
            if (i3 >= 30) {
                accessibilityNodeInfo.setStateDescription(charSequence);
            } else if (i3 >= 19) {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
            }
            this.a.d(view, c0494m0);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i3 >= 19 && i3 < 26) {
                if (i3 >= 19) {
                    accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                    accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                    accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                    accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                }
                SparseArray sparseArray = (SparseArray) view.getTag(2131296872);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                        if (((WeakReference) sparseArray.valueAt(i6)).get() == null) {
                            arrayList.add(Integer.valueOf(i6));
                        }
                    }
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        sparseArray.remove(((Integer) arrayList.get(i7)).intValue());
                    }
                }
                ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
                if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                    c0494m0.f().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", 2131296271);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(2131296872);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(2131296872, sparseArray2);
                    }
                    for (int i8 = 0; i8 < clickableSpanArr.length; i8++) {
                        ClickableSpan clickableSpan = clickableSpanArr[i8];
                        int i9 = 0;
                        while (true) {
                            if (i9 >= sparseArray2.size()) {
                                iKeyAt = C0494m0.d;
                                C0494m0.d = iKeyAt + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i9)).get())) {
                                    iKeyAt = sparseArray2.keyAt(i9);
                                    break;
                                }
                                i9 += i;
                            }
                        }
                        sparseArray2.put(iKeyAt, new WeakReference(clickableSpanArr[i8]));
                        ClickableSpan clickableSpan2 = clickableSpanArr[i8];
                        Spanned spanned = (Spanned) text;
                        c0494m0.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        c0494m0.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        c0494m0.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        c0494m0.c("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(iKeyAt));
                        i = 1;
                    }
                }
            }
            List listEmptyList = (List) view.getTag(2131296871);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i10 = 0; i10 < listEmptyList.size(); i10++) {
                c0494m0.b((C0494m0.a) listEmptyList.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.a.g(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i) {
            this.a.h(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.a.i(view, accessibilityEvent);
        }
    }

    /* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
    public static class b {
        public static AccessibilityNodeProvider a(View.AccessibilityDelegate accessibilityDelegate, View view) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }

        public static boolean b(View.AccessibilityDelegate accessibilityDelegate, View view, int i, Bundle bundle) {
            return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
        }
    }

    public L() {
        this(c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public C0530n0 b(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderA;
        if (Build.VERSION.SDK_INT < 16 || (accessibilityNodeProviderA = b.a(this.a, view)) == null) {
            return null;
        }
        return new C0530n0(accessibilityNodeProviderA);
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, C0494m0 c0494m0) {
        this.a.onInitializeAccessibilityNodeInfo(view, c0494m0.a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i, Bundle bundle) {
        boolean zB;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(2131296871);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < listEmptyList.size()) {
                C0494m0.a aVar = (C0494m0.a) listEmptyList.get(i2);
                if (aVar.a() == i) {
                    InterfaceC0638q0 interfaceC0638q0 = aVar.d;
                    if (interfaceC0638q0 != null) {
                        Class<? extends InterfaceC0638q0.a> cls = aVar.c;
                        if (cls != null) {
                            try {
                                cls.getDeclaredConstructor(null).newInstance(null).getClass();
                            } catch (Exception e) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e);
                            }
                        }
                        zB = interfaceC0638q0.a(view);
                        break;
                    }
                } else {
                    i2++;
                }
            }
            zB = false;
            break;
        }
        if (!zB && Build.VERSION.SDK_INT >= 16) {
            zB = b.b(this.a, view, i, bundle);
        }
        if (zB || i != 2131296271 || bundle == null) {
            return zB;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(2131296872);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i4 = 0; clickableSpanArr != null && i4 < clickableSpanArr.length; i4++) {
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    public void h(View view, int i) {
        this.a.sendAccessibilityEvent(view, i);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public L(View.AccessibilityDelegate accessibilityDelegate) {
        this.a = accessibilityDelegate;
        this.b = new a(this);
    }
}
