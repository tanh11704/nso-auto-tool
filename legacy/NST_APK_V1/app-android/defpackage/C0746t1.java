package defpackage;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0746t1 extends C0990zt implements Sv {
    public b q;
    public f r;
    public int s = -1;
    public int t = -1;
    public boolean u;

    /* JADX INFO: renamed from: t1$a */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static class a extends f {
        public final Animatable a;

        public a(Animatable animatable) {
            this.a = animatable;
        }

        @Override // defpackage.C0746t1.f
        public final void c() {
            this.a.start();
        }

        @Override // defpackage.C0746t1.f
        public final void d() {
            this.a.stop();
        }
    }

    /* JADX INFO: renamed from: t1$b */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static class b extends C0990zt.a {
        public C0765tk<Long> I;
        public C0595ot<Integer> J;

        public b(b bVar, C0746t1 c0746t1, Resources resources) {
            super(bVar, c0746t1, resources);
            if (bVar != null) {
                this.I = bVar.I;
                this.J = bVar.J;
            } else {
                this.I = new C0765tk<>();
                this.J = new C0595ot<>();
            }
        }

        @Override // defpackage.C0990zt.a, Ec.d
        public final void e() {
            this.I = this.I.clone();
            this.J = this.J.clone();
        }

        @Override // defpackage.C0990zt.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new C0746t1(this, null);
        }

        @Override // defpackage.C0990zt.a, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new C0746t1(this, resources);
        }
    }

    /* JADX INFO: renamed from: t1$c */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static class c extends f {
        public final C0782u1 a;

        public c(C0782u1 c0782u1) {
            this.a = c0782u1;
        }

        @Override // defpackage.C0746t1.f
        public final void c() {
            this.a.start();
        }

        @Override // defpackage.C0746t1.f
        public final void d() {
            this.a.stop();
        }
    }

    /* JADX INFO: renamed from: t1$d */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static class d extends f {
        public final ObjectAnimator a;
        public final boolean b;

        public d(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            e eVar = new e(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            if (Build.VERSION.SDK_INT >= 18) {
                C0970z9.a(objectAnimatorOfInt, true);
            }
            objectAnimatorOfInt.setDuration(eVar.c);
            objectAnimatorOfInt.setInterpolator(eVar);
            this.b = z2;
            this.a = objectAnimatorOfInt;
        }

        @Override // defpackage.C0746t1.f
        public final boolean a() {
            return this.b;
        }

        @Override // defpackage.C0746t1.f
        public final void b() {
            this.a.reverse();
        }

        @Override // defpackage.C0746t1.f
        public final void c() {
            this.a.start();
        }

        @Override // defpackage.C0746t1.f
        public final void d() {
            this.a.cancel();
        }
    }

    /* JADX INFO: renamed from: t1$e */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static class e implements TimeInterpolator {
        public final int[] a;
        public final int b;
        public final int c;

        public e(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            int i = (int) ((f * this.c) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.c : 0.0f);
        }
    }

    public C0746t1(b bVar, Resources resources) {
        e(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static C0746t1 g(Context context, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        Drawable drawableF;
        int next;
        int next2;
        Context context2 = context;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        C0746t1 c0746t1 = new C0746t1(null, null);
        TypedArray typedArrayE = Nw.e(resources2, theme, attributeSet, C0342hq.a);
        int i = 1;
        c0746t1.setVisible(typedArrayE.getBoolean(1, true), true);
        b bVar = c0746t1.q;
        if (Build.VERSION.SDK_INT >= 21) {
            bVar.d |= A9.b(typedArrayE);
        }
        int i2 = 2;
        bVar.i = typedArrayE.getBoolean(2, bVar.i);
        int i3 = 3;
        bVar.l = typedArrayE.getBoolean(3, bVar.l);
        int i4 = 4;
        bVar.y = typedArrayE.getInt(4, bVar.y);
        bVar.z = typedArrayE.getInt(5, bVar.z);
        boolean z = false;
        c0746t1.setDither(typedArrayE.getBoolean(0, bVar.w));
        Ec.d dVar = c0746t1.b;
        if (resources2 != null) {
            dVar.b = resources2;
            int i5 = resources.getDisplayMetrics().densityDpi;
            if (i5 == 0) {
                i5 = 160;
            }
            int i6 = dVar.c;
            dVar.c = i5;
            if (i6 != i5) {
                dVar.m = false;
                dVar.j = false;
            }
        } else {
            dVar.getClass();
        }
        typedArrayE.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i3)) {
                break;
            }
            if (next3 == i2 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray typedArrayE2 = Nw.e(resources2, theme, attributeSet, C0342hq.b);
                    int resourceId = typedArrayE2.getResourceId(z ? 1 : 0, z ? 1 : 0);
                    int resourceId2 = typedArrayE2.getResourceId(i, -1);
                    drawableF = resourceId2 > 0 ? Xq.d().f(context2, resourceId2) : null;
                    typedArrayE2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i7 = 0;
                    for (int i8 = 0; i8 < attributeCount; i8++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i9 = i7 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i8, z)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i7] = attributeNameResource;
                            i7 = i9;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i7);
                    if (drawableF == null) {
                        do {
                            next = xmlResourceParser.next();
                        } while (next == i4);
                        if (next != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("vector")) {
                            drawableF = new C0778tx();
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme);
                        } else {
                            drawableF = Build.VERSION.SDK_INT >= 21 ? A9.a(resources, xmlResourceParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlResourceParser, attributeSet);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    b bVar2 = c0746t1.q;
                    int iA = bVar2.a(drawableF);
                    bVar2.H[iA] = iArrTrimStateSet;
                    bVar2.J.e(iA, Integer.valueOf(resourceId));
                } else if (xmlResourceParser.getName().equals("transition")) {
                    TypedArray typedArrayE3 = Nw.e(resources2, theme, attributeSet, C0342hq.c);
                    int resourceId3 = typedArrayE3.getResourceId(2, -1);
                    int resourceId4 = typedArrayE3.getResourceId(1, -1);
                    int resourceId5 = typedArrayE3.getResourceId(z ? 1 : 0, -1);
                    drawableF = resourceId5 > 0 ? Xq.d().f(context2, resourceId5) : null;
                    boolean z2 = typedArrayE3.getBoolean(3, z);
                    typedArrayE3.recycle();
                    if (drawableF == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == i4);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        if (xmlResourceParser.getName().equals("animated-vector")) {
                            drawableF = new C0782u1(context2);
                            drawableF.inflate(resources2, xmlResourceParser, attributeSet, theme);
                        } else {
                            drawableF = Build.VERSION.SDK_INT >= 21 ? A9.a(resources, xmlResourceParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlResourceParser, attributeSet);
                        }
                    }
                    if (drawableF == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    if (resourceId3 == -1 || resourceId4 == -1) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
                    }
                    b bVar3 = c0746t1.q;
                    int iA2 = bVar3.a(drawableF);
                    long j = resourceId3;
                    long j2 = resourceId4;
                    long j3 = (j << 32) | j2;
                    long j4 = z2 ? 8589934592L : 0L;
                    long j5 = iA2;
                    bVar3.I.a(j3, Long.valueOf(j5 | j4));
                    if (z2) {
                        bVar3.I.a(j | (j2 << 32), Long.valueOf(j5 | 4294967296L | j4));
                    }
                    context2 = context;
                    resources2 = resources;
                    i = 1;
                    z = false;
                    i2 = 2;
                    i3 = 3;
                    i4 = 4;
                } else {
                    context2 = context;
                    resources2 = resources;
                }
                i = 1;
                i2 = 2;
                i3 = 3;
            }
        }
        c0746t1.onStateChange(c0746t1.getState());
        return c0746t1;
    }

    @Override // defpackage.C0990zt, defpackage.Ec
    public final Ec.d b() {
        return new b(this.q, this, null);
    }

    @Override // defpackage.C0990zt, defpackage.Ec
    public final void e(Ec.d dVar) {
        super.e(dVar);
        if (dVar instanceof b) {
            this.q = (b) dVar;
        }
    }

    @Override // defpackage.C0990zt
    /* JADX INFO: renamed from: f */
    public final C0990zt.a b() {
        return new b(this.q, this, null);
    }

    @Override // defpackage.Ec, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        f fVar = this.r;
        if (fVar != null) {
            fVar.d();
            this.r = null;
            d(this.s);
            this.s = -1;
            this.t = -1;
        }
    }

    @Override // defpackage.C0990zt, defpackage.Ec, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.u) {
            super.mutate();
            this.q.e();
            this.u = true;
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    @Override // defpackage.C0990zt, defpackage.Ec, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        b bVar;
        int iIntValue;
        int iIntValue2;
        f aVar;
        b bVar2 = this.q;
        int iF = bVar2.f(iArr);
        if (iF < 0) {
            iF = bVar2.f(StateSet.WILD_CARD);
        }
        int i = this.h;
        boolean z = false;
        if (iF != i) {
            f fVar = this.r;
            if (fVar == null) {
                this.r = null;
                this.t = -1;
                this.s = -1;
                bVar = this.q;
                if (i < 0) {
                    bVar.getClass();
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) bVar.J.d(i, 0)).intValue();
                }
                if (iF < 0) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = ((Integer) bVar.J.d(iF, 0)).intValue();
                }
                if (iIntValue2 == 0 && iIntValue != 0) {
                    long j = ((long) iIntValue2) | (((long) iIntValue) << 32);
                    int iLongValue = (int) ((Long) bVar.I.e(j, -1L)).longValue();
                    if (iLongValue >= 0) {
                        boolean z2 = (((Long) bVar.I.e(j, -1L)).longValue() & 8589934592L) != 0;
                        d(iLongValue);
                        Object obj = this.d;
                        if (obj instanceof AnimationDrawable) {
                            aVar = new d((AnimationDrawable) obj, (((Long) bVar.I.e(j, -1L)).longValue() & 4294967296L) != 0, z2);
                        } else if (obj instanceof C0782u1) {
                            aVar = new c((C0782u1) obj);
                        } else if (obj instanceof Animatable) {
                            aVar = new a((Animatable) obj);
                        } else if (d(iF)) {
                            z = true;
                        }
                        aVar.c();
                        this.r = aVar;
                        this.t = i;
                        this.s = iF;
                        z = true;
                    } else if (d(iF)) {
                        z = true;
                    }
                } else if (d(iF)) {
                    z = true;
                }
            } else {
                if (iF != this.s) {
                    if (iF == this.t && fVar.a()) {
                        fVar.b();
                        this.s = this.t;
                        this.t = iF;
                    } else {
                        i = this.s;
                        fVar.d();
                        this.r = null;
                        this.t = -1;
                        this.s = -1;
                        bVar = this.q;
                        if (i < 0) {
                            bVar.getClass();
                            iIntValue = 0;
                        } else {
                            iIntValue = ((Integer) bVar.J.d(i, 0)).intValue();
                        }
                        if (iF < 0) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = ((Integer) bVar.J.d(iF, 0)).intValue();
                        }
                        if (iIntValue2 == 0) {
                            if (d(iF)) {
                            }
                        } else if (d(iF)) {
                        }
                    }
                }
                z = true;
            }
        }
        Drawable drawable = this.d;
        return drawable != null ? z | drawable.setState(iArr) : z;
    }

    @Override // defpackage.Ec, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        f fVar = this.r;
        if (fVar != null && (visible || z2)) {
            if (z) {
                fVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    /* JADX INFO: renamed from: t1$f */
    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    public static abstract class f {
        public boolean a() {
            return false;
        }

        public abstract void c();

        public abstract void d();

        public void b() {
        }
    }
}
