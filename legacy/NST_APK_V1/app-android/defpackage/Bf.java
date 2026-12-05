package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.i;
import androidx.fragment.app.k;
import androidx.fragment.app.m;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bf implements LayoutInflater.Factory2 {
    public final i b;

    public Bf(i iVar) {
        this.b = iVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        k kVarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        i iVar = this.b;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, iVar);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0520mq.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = ComponentCallbacksC0760tf.class.isAssignableFrom(C0976zf.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                ComponentCallbacksC0760tf componentCallbacksC0760tfW = resourceId != -1 ? iVar.w(resourceId) : null;
                if (componentCallbacksC0760tfW == null && string != null) {
                    componentCallbacksC0760tfW = iVar.x(string);
                }
                if (componentCallbacksC0760tfW == null && id != -1) {
                    componentCallbacksC0760tfW = iVar.w(id);
                }
                if (componentCallbacksC0760tfW == null) {
                    C0976zf c0976zfZ = iVar.z();
                    context.getClassLoader();
                    componentCallbacksC0760tfW = c0976zfZ.a(attributeValue);
                    componentCallbacksC0760tfW.n = true;
                    componentCallbacksC0760tfW.w = resourceId != 0 ? resourceId : id;
                    componentCallbacksC0760tfW.x = id;
                    componentCallbacksC0760tfW.y = string;
                    componentCallbacksC0760tfW.o = true;
                    componentCallbacksC0760tfW.s = iVar;
                    Af<?> af = iVar.p;
                    componentCallbacksC0760tfW.t = af;
                    Context context2 = af.d;
                    componentCallbacksC0760tfW.F = true;
                    if ((af != null ? af.c : null) != null) {
                        componentCallbacksC0760tfW.F = true;
                    }
                    kVarF = iVar.a(componentCallbacksC0760tfW);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        componentCallbacksC0760tfW.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    if (componentCallbacksC0760tfW.o) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    componentCallbacksC0760tfW.o = true;
                    componentCallbacksC0760tfW.s = iVar;
                    Af<?> af2 = iVar.p;
                    componentCallbacksC0760tfW.t = af2;
                    Context context3 = af2.d;
                    componentCallbacksC0760tfW.F = true;
                    if ((af2 != null ? af2.c : null) != null) {
                        componentCallbacksC0760tfW.F = true;
                    }
                    kVarF = iVar.f(componentCallbacksC0760tfW);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        componentCallbacksC0760tfW.toString();
                        Integer.toHexString(resourceId);
                    }
                }
                componentCallbacksC0760tfW.G = (ViewGroup) view;
                kVarF.k();
                kVarF.j();
                View view2 = componentCallbacksC0760tfW.H;
                if (view2 == null) {
                    throw new IllegalStateException(V0.r("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (componentCallbacksC0760tfW.H.getTag() == null) {
                    componentCallbacksC0760tfW.H.setTag(string);
                }
                componentCallbacksC0760tfW.H.addOnAttachStateChangeListener(new a(kVarF));
                return componentCallbacksC0760tfW.H;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ k b;

        public a(k kVar) {
            this.b = kVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            k kVar = this.b;
            ComponentCallbacksC0760tf componentCallbacksC0760tf = kVar.c;
            kVar.k();
            m.f((ViewGroup) componentCallbacksC0760tf.H.getParent(), Bf.this.b.A()).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
