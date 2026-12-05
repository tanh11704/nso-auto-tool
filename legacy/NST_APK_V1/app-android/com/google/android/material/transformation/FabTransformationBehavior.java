package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.arthenica.mobileffmpeg.Config;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.C0319h3;
import defpackage.C0505mb;
import defpackage.C0803um;
import defpackage.C0813uw;
import defpackage.C0839vm;
import defpackage.C0849vw;
import defpackage.C0854w1;
import defpackage.C8;
import defpackage.Cc;
import defpackage.Fx;
import defpackage.Ms;
import defpackage.Q8;
import defpackage.R8;
import defpackage.T8;
import defpackage.U8;
import defpackage.Vi;
import defpackage.Xv;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;
    public float h;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(boolean z, View view, View view2) {
            this.a = z;
            this.b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            this.b.setVisibility(4);
            View view = this.c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.a) {
                this.b.setVisibility(0);
                View view = this.c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    public static class b {
        public C0803um a;
        public Vi b;
    }

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    public static Pair u(float f, float f2, boolean z, b bVar) {
        C0839vm c0839vmD;
        C0839vm c0839vmD2;
        if (f == 0.0f || f2 == 0.0f) {
            c0839vmD = bVar.a.d("translationXLinear");
            c0839vmD2 = bVar.a.d("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            c0839vmD = bVar.a.d("translationXCurveDownwards");
            c0839vmD2 = bVar.a.d("translationYCurveDownwards");
        } else {
            c0839vmD = bVar.a.d("translationXCurveUpwards");
            c0839vmD2 = bVar.a.d("translationYCurveUpwards");
        }
        return new Pair(c0839vmD, c0839vmD2);
    }

    public static float x(b bVar, C0839vm c0839vm, float f) {
        long j = c0839vm.a;
        C0839vm c0839vmD = bVar.a.d("expansion");
        return C0854w1.a(f, 0.0f, c0839vm.b().getInterpolation((((c0839vmD.a + c0839vmD.b) + 17) - j) / c0839vm.b));
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean b(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        if (fVar.h == 0) {
            fVar.h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ArrayList arrayList;
        Animator animator;
        ArrayList arrayList2;
        U8 u8;
        long j;
        boolean z3;
        b bVar;
        ArrayList arrayList3;
        Object obj;
        ColorStateList supportBackgroundTintList;
        Object obj2;
        int colorForState;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        ?? r5;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfInt2;
        ObjectAnimator objectAnimatorOfFloat4;
        b bVarZ = z(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            float fG = Fx.g(view2) - Fx.g(view);
            if (z) {
                if (!z2) {
                    view2.setTranslationZ(-fG);
                }
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Z, 0.0f);
            } else {
                objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Z, -fG);
            }
            bVarZ.a.d("elevation").a(objectAnimatorOfFloat4);
            arrayList4.add(objectAnimatorOfFloat4);
        }
        RectF rectF = this.d;
        float fV = v(view, view2, bVarZ.b);
        float fW = w(view, view2, bVarZ.b);
        Pair pairU = u(fV, fW, z, bVarZ);
        C0839vm c0839vm = (C0839vm) pairU.first;
        C0839vm c0839vm2 = (C0839vm) pairU.second;
        RectF rectF2 = this.e;
        Rect rect = this.c;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fV);
                view2.setTranslationY(-fW);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Y, 0.0f);
            float fX = x(bVarZ, c0839vm, -fV);
            float fX2 = x(bVarZ, c0839vm2, -fW);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            y(view2, rectF2);
            rectF2.offset(fX, fX2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat2 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_X, -fV);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Y, -fW);
        }
        c0839vm.a(objectAnimatorOfFloat);
        c0839vm2.a(objectAnimatorOfFloat2);
        arrayList4.add(objectAnimatorOfFloat);
        arrayList4.add(objectAnimatorOfFloat2);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fV2 = v(view, view2, bVarZ.b);
        float fW2 = w(view, view2, bVarZ.b);
        Pair pairU2 = u(fV2, fW2, z, bVarZ);
        C0839vm c0839vm3 = (C0839vm) pairU2.first;
        C0839vm c0839vm4 = (C0839vm) pairU2.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fV2 = this.g;
        }
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fV2);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, z ? fW2 : this.h);
        c0839vm3.a(objectAnimatorOfFloat7);
        c0839vm4.a(objectAnimatorOfFloat8);
        arrayList4.add(objectAnimatorOfFloat7);
        arrayList4.add(objectAnimatorOfFloat8);
        boolean z4 = view2 instanceof U8;
        if (z4 && (view instanceof ImageView)) {
            U8 u9 = (U8) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList5;
            } else {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(Config.RETURN_CODE_CANCEL);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, Cc.b, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, Cc.b, Config.RETURN_CODE_CANCEL);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                bVarZ.a.d("iconFade").a(objectAnimatorOfInt2);
                arrayList4.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(u9, drawable);
                arrayList = arrayList5;
                arrayList.add(bVar3);
            }
        } else {
            arrayList = arrayList5;
        }
        if (z4) {
            U8 u10 = (U8) view2;
            Vi vi = bVarZ.b;
            y(view, rectF);
            rectF.offset(this.g, this.h);
            y(view2, rectF2);
            rectF2.offset(-v(view, view2, vi), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            Vi vi2 = bVarZ.b;
            y(view, rectF);
            rectF.offset(this.g, this.h);
            y(view2, rectF2);
            rectF2.offset(0.0f, -w(view, view2, vi2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (Fx.t(floatingActionButton)) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.k(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            C0839vm c0839vmD = bVarZ.a.d("expansion");
            if (z) {
                if (!z2) {
                    u10.setRevealInfo(new U8.d(fCenterX, fCenterY, fWidth2));
                }
                if (z2) {
                    fWidth2 = u10.getRevealInfo().c;
                }
                float fE = Vi.e(fCenterX, fCenterY, 0.0f, 0.0f);
                float fE2 = Vi.e(fCenterX, fCenterY, fWidth, 0.0f);
                float fE3 = Vi.e(fCenterX, fCenterY, fWidth, fHeight);
                float fE4 = Vi.e(fCenterX, fCenterY, 0.0f, fHeight);
                if (fE > fE2 && fE > fE3 && fE > fE4) {
                    fE3 = fE;
                } else if (fE2 > fE3 && fE2 > fE4) {
                    fE3 = fE2;
                } else if (fE3 <= fE4) {
                    fE3 = fE4;
                }
                Animator animatorA = R8.a(u10, fCenterX, fCenterY, fE3);
                animatorA.addListener(new c(u10));
                long j2 = c0839vmD.a;
                int i2 = (int) fCenterX;
                int i3 = (int) fCenterY;
                animator = animatorA;
                if (i >= 21 && j2 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i2, i3, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j2);
                    arrayList4.add(animatorCreateCircularReveal);
                }
                z3 = z4;
                bVar = bVarZ;
                arrayList2 = arrayList;
                u8 = u10;
            } else {
                float f = u10.getRevealInfo().c;
                Animator animatorA2 = R8.a(u10, fCenterX, fCenterY, fWidth2);
                long j3 = c0839vmD.a;
                int i4 = (int) fCenterX;
                int i5 = (int) fCenterY;
                animator = animatorA2;
                arrayList2 = arrayList;
                if (i >= 21) {
                    u8 = u10;
                    j = 0;
                    if (j3 > 0) {
                        Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i4, i5, f, f);
                        animatorCreateCircularReveal2.setStartDelay(0L);
                        animatorCreateCircularReveal2.setDuration(j3);
                        arrayList4.add(animatorCreateCircularReveal2);
                    }
                } else {
                    u8 = u10;
                    j = 0;
                }
                Ms<String, C0839vm> ms = bVarZ.a.a;
                int i6 = ms.d;
                long jMax = j;
                int i7 = 0;
                while (i7 < i6) {
                    C0839vm c0839vmL = ms.l(i7);
                    jMax = Math.max(jMax, c0839vmL.a + c0839vmL.b);
                    i7++;
                    ms = ms;
                    i6 = i6;
                    bVarZ = bVarZ;
                    z4 = z4;
                }
                z3 = z4;
                bVar = bVarZ;
                if (Build.VERSION.SDK_INT >= 21) {
                    long j4 = c0839vmD.a + c0839vmD.b;
                    if (j4 < jMax) {
                        Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i4, i5, fWidth2, fWidth2);
                        animatorCreateCircularReveal3.setStartDelay(j4);
                        animatorCreateCircularReveal3.setDuration(jMax - j4);
                        arrayList4.add(animatorCreateCircularReveal3);
                    }
                }
            }
            Animator animator2 = animator;
            c0839vmD.a(animator2);
            arrayList4.add(animator2);
            arrayList3 = arrayList2;
            arrayList3.add(new Q8(u8));
        } else {
            z3 = z4;
            bVar = bVarZ;
            arrayList3 = arrayList;
        }
        ViewGroup viewGroup = null;
        if (z3) {
            U8 u11 = (U8) view2;
            AtomicInteger atomicInteger = Fx.a;
            if (Build.VERSION.SDK_INT >= 21) {
                supportBackgroundTintList = Fx.i.g(view);
                obj2 = view;
            } else {
                obj = view;
                supportBackgroundTintList = obj instanceof Xv ? ((Xv) obj).getSupportBackgroundTintList() : null;
            }
            if (supportBackgroundTintList != null) {
                obj2 = obj;
                obj2 = obj;
                colorForState = supportBackgroundTintList.getColorForState(view.getDrawableState(), supportBackgroundTintList.getDefaultColor());
            } else {
                obj2 = obj;
                obj2 = obj;
                colorForState = 0;
            }
            int i8 = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    u11.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(u11, U8.c.a, i8);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(u11, U8.c.a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(C0319h3.a);
            bVar2 = bVar;
            bVar2.a.d("color").a(objectAnimatorOfInt);
            arrayList4.add(objectAnimatorOfInt);
            r5 = obj2;
        } else {
            r5 = view;
            bVar2 = bVar;
        }
        if ((view2 instanceof ViewGroup) && (!(view2 instanceof U8) || T8.a != 0)) {
            View viewFindViewById = view2.findViewById(2131296669);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof C0849vw) || (view2 instanceof C0813uw)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup != null) {
                if (z) {
                    if (!z2) {
                        C8.a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, C8.a, 1.0f);
                } else {
                    objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, C8.a, 0.0f);
                }
                bVar2.a.d("contentFade").a(objectAnimatorOfFloat3);
                arrayList4.add(objectAnimatorOfFloat3);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C0505mb.G(animatorSet, arrayList4);
        animatorSet.addListener(new a(z, view2, r5));
        int size = arrayList3.size();
        for (int i9 = 0; i9 < size; i9++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList3.get(i9));
        }
        return animatorSet;
    }

    public final float v(View view, View view2, Vi vi) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        y(view, rectF);
        rectF.offset(this.g, this.h);
        y(view2, rectF2);
        vi.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, Vi vi) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        y(view, rectF);
        rectF.offset(this.g, this.h);
        y(view2, rectF2);
        vi.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b z(Context context, boolean z);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }
}
