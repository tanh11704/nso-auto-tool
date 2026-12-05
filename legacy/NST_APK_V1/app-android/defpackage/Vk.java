package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vk {
    public static final boolean u;
    public static final boolean v;
    public final MaterialButton a;
    public C0845vs b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public boolean q;
    public LayerDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    static {
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        u = i >= 21;
        if (i >= 21 && i <= 22) {
            z = true;
        }
        v = z;
    }

    public Vk(MaterialButton materialButton, C0845vs c0845vs) {
        this.a = materialButton;
        this.b = c0845vs;
    }

    public final As a() {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (As) this.s.getDrawable(2) : (As) this.s.getDrawable(1);
    }

    public final C0551nl b(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return u ? (C0551nl) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (C0551nl) this.s.getDrawable(!z ? 1 : 0);
    }

    public final void c(C0845vs c0845vs) {
        this.b = c0845vs;
        if (!v || this.o) {
            if (b(false) != null) {
                b(false).setShapeAppearanceModel(c0845vs);
            }
            if (b(true) != null) {
                b(true).setShapeAppearanceModel(c0845vs);
            }
            if (a() != null) {
                a().setShapeAppearanceModel(c0845vs);
                return;
            }
            return;
        }
        MaterialButton materialButton = this.a;
        int iP = Fx.p(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iO = Fx.o(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        e();
        Fx.N(materialButton, iP, paddingTop, iO, paddingBottom);
    }

    public final void d(int i, int i2) {
        MaterialButton materialButton = this.a;
        int iP = Fx.p(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iO = Fx.o(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        Fx.N(materialButton, iP, (paddingTop + i) - i3, iO, (paddingBottom + i2) - i4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e() {
        Drawable insetDrawable;
        C0551nl c0551nl = new C0551nl(this.b);
        MaterialButton materialButton = this.a;
        c0551nl.j(materialButton.getContext());
        Dc.h(c0551nl, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            Dc.i(c0551nl, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        c0551nl.b.k = f;
        c0551nl.invalidateSelf();
        C0551nl.b bVar = c0551nl.b;
        if (bVar.d != colorStateList) {
            bVar.d = colorStateList;
            c0551nl.onStateChange(c0551nl.getState());
        }
        C0551nl c0551nl2 = new C0551nl(this.b);
        c0551nl2.setTint(0);
        float f2 = this.h;
        int iG = this.n ? Vi.g(2130968869, materialButton) : 0;
        c0551nl2.b.k = f2;
        c0551nl2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iG);
        C0551nl.b bVar2 = c0551nl2.b;
        if (bVar2.d != colorStateListValueOf) {
            bVar2.d = colorStateListValueOf;
            c0551nl2.onStateChange(c0551nl2.getState());
        }
        if (u) {
            C0551nl c0551nl3 = new C0551nl(this.b);
            this.m = c0551nl3;
            Dc.g(c0551nl3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C0449kr.a(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{c0551nl2, c0551nl}), this.c, this.e, this.d, this.f), this.m);
            this.s = rippleDrawable;
            insetDrawable = rippleDrawable;
        } else {
            C0413jr c0413jr = new C0413jr(this.b);
            this.m = c0413jr;
            Dc.h(c0413jr, C0449kr.a(this.l));
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c0551nl2, c0551nl, this.m});
            this.s = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, this.c, this.e, this.d, this.f);
        }
        materialButton.setInternalBackground(insetDrawable);
        C0551nl c0551nlB = b(false);
        if (c0551nlB != null) {
            c0551nlB.k(this.t);
            c0551nlB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        C0551nl c0551nlB = b(false);
        C0551nl c0551nlB2 = b(true);
        if (c0551nlB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            c0551nlB.b.k = f;
            c0551nlB.invalidateSelf();
            C0551nl.b bVar = c0551nlB.b;
            if (bVar.d != colorStateList) {
                bVar.d = colorStateList;
                c0551nlB.onStateChange(c0551nlB.getState());
            }
            if (c0551nlB2 != null) {
                float f2 = this.h;
                int iG = this.n ? Vi.g(2130968869, this.a) : 0;
                c0551nlB2.b.k = f2;
                c0551nlB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iG);
                C0551nl.b bVar2 = c0551nlB2.b;
                if (bVar2.d != colorStateListValueOf) {
                    bVar2.d = colorStateListValueOf;
                    c0551nlB2.onStateChange(c0551nlB2.getState());
                }
            }
        }
    }
}
