package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: zy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0995zy extends AbstractC0921xw {
    public static final String[] y = {"android:visibility:visibility", "android:visibility:parent"};
    public int x = 3;

    /* JADX INFO: renamed from: zy$b */
    /* JADX INFO: compiled from: Visibility.java */
    public static class b {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public ViewGroup e;
        public ViewGroup f;
    }

    public static void F(Ew ew) {
        int visibility = ew.b.getVisibility();
        HashMap map = ew.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = ew.b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static b G(Ew ew, Ew ew2) {
        b bVar = new b();
        bVar.a = false;
        bVar.b = false;
        if (ew != null) {
            HashMap map = ew.a;
            if (map.containsKey("android:visibility:visibility")) {
                bVar.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                bVar.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                bVar.c = -1;
                bVar.e = null;
            }
        } else {
            bVar.c = -1;
            bVar.e = null;
        }
        if (ew2 != null) {
            HashMap map2 = ew2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                bVar.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                bVar.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                bVar.d = -1;
                bVar.f = null;
            }
        } else {
            bVar.d = -1;
            bVar.f = null;
        }
        if (ew != null && ew2 != null) {
            int i = bVar.c;
            int i2 = bVar.d;
            if (i == i2 && bVar.e == bVar.f) {
                return bVar;
            }
            if (i != i2) {
                if (i == 0) {
                    bVar.b = false;
                    bVar.a = true;
                } else if (i2 == 0) {
                    bVar.b = true;
                    bVar.a = true;
                }
            } else if (bVar.f == null) {
                bVar.b = false;
                bVar.a = true;
            } else if (bVar.e == null) {
                bVar.b = true;
                bVar.a = true;
            }
        } else if (ew == null && bVar.d == 0) {
            bVar.b = true;
            bVar.a = true;
        } else if (ew2 == null && bVar.c == 0) {
            bVar.b = false;
            bVar.a = true;
        }
        return bVar;
    }

    @Override // defpackage.AbstractC0921xw
    public final void d(Ew ew) {
        F(ew);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0236  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ff  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (G(n(r3, false), q(r3, false)).a != false) goto L20;
     */
    @Override // defpackage.AbstractC0921xw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(ViewGroup viewGroup, Ew ew, Ew ew2) {
        View view;
        boolean z;
        int i;
        Object obj;
        View view2;
        boolean z2;
        boolean zIsAttachedToWindow;
        boolean z3;
        ViewGroup viewGroup2;
        int i2;
        int iRound;
        Bitmap bitmapCreateBitmap;
        float f;
        float fFloatValue;
        float f2;
        float fFloatValue2;
        Float f3;
        b bVarG = G(ew, ew2);
        if (!bVarG.a || (bVarG.e == null && bVarG.f == null)) {
            return null;
        }
        boolean z4 = false;
        if (bVarG.b) {
            if ((this.x & 1) == 1 && ew2 != null) {
                View view3 = ew2.b;
                if (ew == null) {
                    View view4 = (View) view3.getParent();
                }
                C0366ie c0366ie = (C0366ie) this;
                float fFloatValue3 = (ew == null || (f3 = (Float) ew.a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f3.floatValue();
                return c0366ie.H(view3, fFloatValue3 != 1.0f ? fFloatValue3 : 0.0f, 1.0f);
            }
            return null;
        }
        int i3 = bVarG.d;
        if ((this.x & 2) == 2 && ew != null) {
            View view5 = ew2 != null ? ew2.b : null;
            View view6 = ew.b;
            View view7 = (View) view6.getTag(2131296761);
            if (view7 != null) {
                ew = ew;
                i = i3;
                obj = "android:fade:transitionAlpha";
                view2 = null;
                z4 = true;
            } else {
                if (view5 == null || view5.getParent() == null) {
                    if (view5 != null) {
                        view = null;
                        z = false;
                    } else {
                        view5 = null;
                        view = null;
                        z = true;
                    }
                } else if (i3 == 4 || view6 == view5) {
                    view = view5;
                    view5 = null;
                    z = false;
                } else {
                    view5 = null;
                    view = null;
                    z = true;
                }
                if (!z) {
                    i = i3;
                    obj = "android:fade:transitionAlpha";
                    view = view;
                    view7 = view5;
                    view2 = view;
                    z4 = false;
                } else if (view6.getParent() == null) {
                    ew = ew;
                    i = i3;
                    obj = "android:fade:transitionAlpha";
                    view2 = view;
                    view7 = view6;
                } else {
                    if (view6.getParent() instanceof View) {
                        View view8 = (View) view6.getParent();
                        if (G(q(view8, true), n(view8, true)).a) {
                            i = i3;
                            obj = "android:fade:transitionAlpha";
                            view = view;
                            int id = view8.getId();
                            if (view8.getParent() == null && id != -1) {
                                viewGroup.findViewById(id);
                            }
                        } else {
                            boolean z5 = Dw.a;
                            Matrix matrix = new Matrix();
                            matrix.setTranslate(-view8.getScrollX(), -view8.getScrollY());
                            C0509mf c0509mf = C0384iy.a;
                            c0509mf.G(view6, matrix);
                            c0509mf.H(viewGroup, matrix);
                            RectF rectF = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                            matrix.mapRect(rectF);
                            int iRound2 = Math.round(rectF.left);
                            int iRound3 = Math.round(rectF.top);
                            int iRound4 = Math.round(rectF.right);
                            int iRound5 = Math.round(rectF.bottom);
                            ImageView imageView = new ImageView(view6.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            if (Dw.a) {
                                z2 = !view6.isAttachedToWindow();
                                if (viewGroup != null) {
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                }
                                z3 = Dw.b;
                                if (z3 || !z2) {
                                    viewGroup2 = null;
                                    i2 = 0;
                                } else {
                                    if (zIsAttachedToWindow) {
                                        ViewGroup viewGroup3 = (ViewGroup) view6.getParent();
                                        int iIndexOfChild = viewGroup3.indexOfChild(view6);
                                        viewGroup.getOverlay().add(view6);
                                        viewGroup2 = viewGroup3;
                                        i2 = iIndexOfChild;
                                    } else {
                                        i = i3;
                                        obj = "android:fade:transitionAlpha";
                                        view = view;
                                        bitmapCreateBitmap = null;
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view7 = imageView;
                                }
                                i = i3;
                                iRound = Math.round(rectF.width());
                                obj = "android:fade:transitionAlpha";
                                int iRound6 = Math.round(rectF.height());
                                if (iRound > 0 || iRound6 <= 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                    int iRound7 = Math.round(iRound * fMin);
                                    int iRound8 = Math.round(iRound6 * fMin);
                                    matrix.postTranslate(-rectF.left, -rectF.top);
                                    matrix.postScale(fMin, fMin);
                                    if (Dw.c) {
                                        Picture picture = new Picture();
                                        Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                        canvasBeginRecording.concat(matrix);
                                        view6.draw(canvasBeginRecording);
                                        picture.endRecording();
                                        bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                    } else {
                                        bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                                        canvas.concat(matrix);
                                        view6.draw(canvas);
                                    }
                                }
                                if (z3 && z2) {
                                    viewGroup.getOverlay().remove(view6);
                                    viewGroup2.addView(view6, i2);
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                view7 = imageView;
                            } else {
                                z2 = false;
                            }
                            zIsAttachedToWindow = false;
                            z3 = Dw.b;
                            if (z3) {
                                viewGroup2 = null;
                                i2 = 0;
                                i = i3;
                                iRound = Math.round(rectF.width());
                                obj = "android:fade:transitionAlpha";
                                int iRound9 = Math.round(rectF.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    bitmapCreateBitmap = null;
                                }
                                if (z3) {
                                    viewGroup.getOverlay().remove(view6);
                                    viewGroup2.addView(view6, i2);
                                }
                            } else {
                                viewGroup2 = null;
                                i2 = 0;
                                i = i3;
                                iRound = Math.round(rectF.width());
                                obj = "android:fade:transitionAlpha";
                                int iRound10 = Math.round(rectF.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    bitmapCreateBitmap = null;
                                }
                                if (z3) {
                                    viewGroup.getOverlay().remove(view6);
                                    viewGroup2.addView(view6, i2);
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                imageView.setImageBitmap(bitmapCreateBitmap);
                            }
                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                            view7 = imageView;
                        }
                        view2 = view;
                        z4 = false;
                    } else {
                        i = i3;
                        obj = "android:fade:transitionAlpha";
                        view = view;
                    }
                    view7 = view5;
                    view2 = view;
                    z4 = false;
                }
            }
            HashMap map = ew.a;
            if (view7 != null) {
                if (!z4) {
                    int[] iArr = (int[]) map.get("android:visibility:screenLocation");
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view7.offsetLeftAndRight((i4 - iArr2[0]) - view7.getLeft());
                    view7.offsetTopAndBottom((i5 - iArr2[1]) - view7.getTop());
                    Lx.a(viewGroup).b(view7);
                }
                C0366ie c0366ie2 = (C0366ie) this;
                C0384iy.a.z(view7);
                Float f4 = (Float) map.get(obj);
                if (f4 != null) {
                    fFloatValue2 = f4.floatValue();
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    fFloatValue2 = 1.0f;
                }
                ObjectAnimator objectAnimatorH = c0366ie2.H(view7, fFloatValue2, f2);
                if (z4) {
                    return objectAnimatorH;
                }
                if (objectAnimatorH == null) {
                    Lx.a(viewGroup).e(view7);
                    return objectAnimatorH;
                }
                view6.setTag(2131296761, view7);
                a(new C0959yy(this, viewGroup, view7, view6));
                return objectAnimatorH;
            }
            Object obj2 = obj;
            if (view2 != null) {
                int visibility = view2.getVisibility();
                C0509mf c0509mf2 = C0384iy.a;
                c0509mf2.F(0, view2);
                C0366ie c0366ie3 = (C0366ie) this;
                c0509mf2.z(view2);
                Float f5 = (Float) map.get(obj2);
                if (f5 != null) {
                    fFloatValue = f5.floatValue();
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    fFloatValue = 1.0f;
                }
                ObjectAnimator objectAnimatorH2 = c0366ie3.H(view2, fFloatValue, f);
                if (objectAnimatorH2 != null) {
                    a aVar = new a(i, view2);
                    objectAnimatorH2.addListener(aVar);
                    if (Build.VERSION.SDK_INT >= 19) {
                        objectAnimatorH2.addPauseListener(aVar);
                    }
                    a(aVar);
                } else {
                    c0509mf2.F(visibility, view2);
                }
                return objectAnimatorH2;
            }
        }
        return null;
    }

    @Override // defpackage.AbstractC0921xw
    public final String[] p() {
        return y;
    }

    @Override // defpackage.AbstractC0921xw
    public final boolean r(Ew ew, Ew ew2) {
        if (ew == null && ew2 == null) {
            return false;
        }
        if (ew != null && ew2 != null && ew2.a.containsKey("android:visibility:visibility") != ew.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarG = G(ew, ew2);
        if (bVarG.a) {
            return bVarG.c == 0 || bVarG.d == 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: zy$a */
    /* JADX INFO: compiled from: Visibility.java */
    public static class a extends AnimatorListenerAdapter implements AbstractC0921xw.d, InterfaceC0962z1 {
        public final View a;
        public final int b;
        public final ViewGroup c;
        public boolean e;
        public boolean f = false;
        public final boolean d = true;

        public a(int i, View view) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void b() {
            f(false);
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void c() {
            f(true);
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void d(AbstractC0921xw abstractC0921xw) {
            if (!this.f) {
                C0384iy.a.F(this.b, this.a);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            abstractC0921xw.u(this);
        }

        public final void f(boolean z) {
            ViewGroup viewGroup;
            if (!this.d || this.e == z || (viewGroup = this.c) == null) {
                return;
            }
            this.e = z;
            Lx.b(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f) {
                C0384iy.a.F(this.b, this.a);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, defpackage.InterfaceC0962z1
        public final void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            C0384iy.a.F(this.b, this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, defpackage.InterfaceC0962z1
        public final void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            C0384iy.a.F(0, this.a);
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void e() {
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void a(AbstractC0921xw abstractC0921xw) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
