package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourceManagerInternal.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Xq {
    public static Xq i;
    public WeakHashMap<Context, C0595ot<ColorStateList>> a;
    public Ms<String, e> b;
    public C0595ot<String> c;
    public final WeakHashMap<Context, C0765tk<WeakReference<Drawable.ConstantState>>> d = new WeakHashMap<>(0);
    public TypedValue e;
    public boolean f;
    public f g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final c j = new c();

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class a implements e {
        @Override // Xq.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0746t1.g(context, context.getResources(), xmlResourceParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class b implements e {
        @Override // Xq.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                C0782u1 c0782u1 = new C0782u1(context);
                c0782u1.inflate(resources, xmlResourceParser, attributeSet, theme);
                return c0782u1;
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class c extends C0873wk<Integer, PorterDuffColorFilter> {
        public c() {
            super(6);
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class d implements e {
        @Override // Xq.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    if (Build.VERSION.SDK_INT >= 21) {
                        A9.c(drawable, context.getResources(), xmlResourceParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlResourceParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public interface e {
        Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public interface f {
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class g implements e {
        @Override // Xq.e
        public final Drawable a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                C0778tx c0778tx = new C0778tx();
                c0778tx.inflate(resources, xmlResourceParser, attributeSet, theme);
                return c0778tx;
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    public static synchronized Xq d() {
        try {
            if (i == null) {
                Xq xq = new Xq();
                i = xq;
                j(xq);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = j;
        cVar.getClass();
        int i3 = (31 + i2) * 31;
        porterDuffColorFilterA = cVar.a(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i2, mode);
            cVar.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public static void j(Xq xq) {
        if (Build.VERSION.SDK_INT < 24) {
            xq.a("vector", new g());
            xq.a("animated-vector", new b());
            xq.a("animated-selector", new a());
            xq.a("drawable", new d());
        }
    }

    public final void a(String str, e eVar) {
        if (this.b == null) {
            this.b = new Ms<>();
        }
        this.b.put(str, eVar);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C0765tk<WeakReference<Drawable.ConstantState>> c0765tk = this.d.get(context);
                if (c0765tk == null) {
                    c0765tk = new C0765tk<>();
                    this.d.put(context, c0765tk);
                }
                c0765tk.f(j2, new WeakReference<>(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable c(Context context, int i2) {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j2);
        if (drawableE != null) {
            return drawableE;
        }
        LayerDrawable layerDrawableC = null;
        if (this.g != null) {
            if (i2 == 2131230776) {
                layerDrawableC = new LayerDrawable(new Drawable[]{f(context, 2131230775), f(context, 2131230777)});
            } else if (i2 == 2131230811) {
                layerDrawableC = C0210e2.a.c(this, context, 2131165243);
            } else if (i2 == 2131230810) {
                layerDrawableC = C0210e2.a.c(this, context, 2131165244);
            } else if (i2 == 2131230812) {
                layerDrawableC = C0210e2.a.c(this, context, 2131165245);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable e(Context context, long j2) {
        C0765tk<WeakReference<Drawable.ConstantState>> c0765tk = this.d.get(context);
        if (c0765tk == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c0765tk.e(j2, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iG = C0548ni.g(c0765tk.c, c0765tk.e, j2);
            if (iG >= 0) {
                Object[] objArr = c0765tk.d;
                Object obj = objArr[iG];
                Object obj2 = C0765tk.f;
                if (obj != obj2) {
                    objArr[iG] = obj2;
                    c0765tk.b = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    public final synchronized Drawable g(Context context, int i2, boolean z) {
        Drawable drawableK;
        try {
            if (!this.f) {
                this.f = true;
                Drawable drawableF = f(context, 2131230838);
                if (drawableF == null || (!(drawableF instanceof C0778tx) && !"android.graphics.drawable.VectorDrawable".equals(drawableF.getClass().getName()))) {
                    this.f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableK = k(context, i2);
            if (drawableK == null) {
                drawableK = c(context, i2);
            }
            if (drawableK == null) {
                drawableK = Da.d(context, i2);
            }
            if (drawableK != null) {
                drawableK = n(context, i2, z, drawableK);
            }
            if (drawableK != null) {
                Fc.b(drawableK);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableK;
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        C0595ot<ColorStateList> c0595ot;
        WeakHashMap<Context, C0595ot<ColorStateList>> weakHashMap = this.a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (c0595ot = weakHashMap.get(context)) == null) ? null : (ColorStateList) c0595ot.d(i2, null);
        if (colorStateList == null) {
            f fVar = this.g;
            if (fVar != null) {
                colorStateListD = ((C0210e2.a) fVar).d(context, i2);
            }
            if (colorStateListD != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap<>();
                }
                C0595ot<ColorStateList> c0595ot2 = this.a.get(context);
                if (c0595ot2 == null) {
                    c0595ot2 = new C0595ot<>();
                    this.a.put(context, c0595ot2);
                }
                c0595ot2.a(i2, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        Ms<String, e> ms = this.b;
        if (ms == null || ms.isEmpty()) {
            return null;
        }
        C0595ot<String> c0595ot = this.c;
        if (c0595ot != null) {
            String str = (String) c0595ot.d(i2, null);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.b.getOrDefault(str, null) == null)) {
                return null;
            }
        } else {
            this.c = new C0595ot<>();
        }
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j2);
        if (drawableE != null) {
            return drawableE;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.c.a(i2, name);
                e orDefault = this.b.getOrDefault(name, null);
                if (orDefault != null) {
                    drawableE = orDefault.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableE != null) {
                    drawableE.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, j2, drawableE);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableE == null) {
            this.c.a(i2, "appcompat_skip_skip");
        }
        return drawableE;
    }

    public final synchronized void l(Context context) {
        C0765tk<WeakReference<Drawable.ConstantState>> c0765tk = this.d.get(context);
        if (c0765tk != null) {
            c0765tk.b();
        }
    }

    public final synchronized void m(C0210e2.a aVar) {
        this.g = aVar;
    }

    public final Drawable n(Context context, int i2, boolean z, Drawable drawable) {
        ColorStateList colorStateListI = i(context, i2);
        PorterDuff.Mode mode = null;
        if (colorStateListI != null) {
            if (Fc.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableJ = Dc.j(drawable);
            Dc.h(drawableJ, colorStateListI);
            if (this.g != null && i2 == 2131230825) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return drawableJ;
            }
            Dc.i(drawableJ, mode);
            return drawableJ;
        }
        if (this.g != null) {
            if (i2 == 2131230820) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int iC = Gv.c(context, 2130968830);
                PorterDuff.Mode mode2 = C0210e2.b;
                C0210e2.a.e(drawableFindDrawableByLayerId, iC);
                C0210e2.a.e(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), Gv.c(context, 2130968830));
                C0210e2.a.e(layerDrawable.findDrawableByLayerId(R.id.progress), Gv.c(context, 2130968828));
                return drawable;
            }
            if (i2 == 2131230811 || i2 == 2131230810 || i2 == 2131230812) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int iB = Gv.b(context, 2130968830);
                PorterDuff.Mode mode3 = C0210e2.b;
                C0210e2.a.e(drawableFindDrawableByLayerId2, iB);
                C0210e2.a.e(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), Gv.c(context, 2130968828));
                C0210e2.a.e(layerDrawable2.findDrawableByLayerId(R.id.progress), Gv.c(context, 2130968828));
                return drawable;
            }
        }
        if (o(context, i2, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public final boolean o(Context context, int i2, Drawable drawable) {
        int i3;
        int iRound;
        boolean z;
        f fVar = this.g;
        if (fVar == null) {
            return false;
        }
        C0210e2.a aVar = (C0210e2.a) fVar;
        PorterDuff.Mode mode = C0210e2.b;
        if (C0210e2.a.a(i2, aVar.a)) {
            i3 = 2130968830;
        } else if (C0210e2.a.a(i2, aVar.c)) {
            i3 = 2130968828;
        } else {
            if (!C0210e2.a.a(i2, aVar.d)) {
                if (i2 == 2131230797) {
                    iRound = Math.round(40.8f);
                    i3 = R.attr.colorForeground;
                    z = true;
                } else if (i2 != 2131230779) {
                    i3 = 0;
                    iRound = -1;
                    z = false;
                }
                if (z) {
                    return false;
                }
                if (Fc.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(C0210e2.c(Gv.c(context, i3), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i3 = R.attr.colorBackground;
        }
        iRound = -1;
        z = true;
        if (z) {
            return false;
        }
        if (Fc.a(drawable)) {
            drawable = drawable.mutate();
        }
        drawable.setColorFilter(C0210e2.c(Gv.c(context, i3), mode));
        if (iRound != -1) {
            drawable.setAlpha(iRound);
        }
        return true;
    }
}
