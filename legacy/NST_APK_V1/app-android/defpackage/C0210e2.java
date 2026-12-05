package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;

/* JADX INFO: renamed from: e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0210e2 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static C0210e2 c;
    public Xq a;

    /* JADX INFO: renamed from: e2$a */
    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    public class a implements Xq.f {
        public final int[] a = {2131230836, 2131230834, 2131230760};
        public final int[] b = {2131230784, 2131230819, 2131230791, 2131230786, 2131230787, 2131230790, 2131230789};
        public final int[] c = {2131230833, 2131230835, 2131230777, 2131230829, 2131230830, 2131230831, 2131230832};
        public final int[] d = {2131230809, 2131230775, 2131230808};
        public final int[] e = {2131230827, 2131230837};
        public final int[] f = {2131230763, 2131230769, 2131230764, 2131230770};

        public static boolean a(int i, int[] iArr) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public static ColorStateList b(Context context, int i) {
            int iC = Gv.c(context, 2130968829);
            return new ColorStateList(new int[][]{Gv.b, Gv.d, Gv.c, Gv.f}, new int[]{Gv.b(context, 2130968826), C0826v9.b(iC, i), C0826v9.b(iC, i), i});
        }

        public static LayerDrawable c(Xq xq, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableF = xq.f(context, 2131230823);
            Drawable drawableF2 = xq.f(context, 2131230824);
            if ((drawableF instanceof BitmapDrawable) && drawableF.getIntrinsicWidth() == dimensionPixelSize && drawableF.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableF;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableF2 instanceof BitmapDrawable) && drawableF2.getIntrinsicWidth() == dimensionPixelSize && drawableF2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableF2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        public static void e(Drawable drawable, int i) {
            PorterDuff.Mode mode = C0210e2.b;
            if (Fc.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(C0210e2.c(i, mode));
        }

        public final ColorStateList d(Context context, int i) {
            if (i == 2131230780) {
                return Da.c(context, 2131099669);
            }
            if (i == 2131230826) {
                return Da.c(context, 2131099672);
            }
            if (i != 2131230825) {
                if (i == 2131230768) {
                    return b(context, Gv.c(context, 2130968826));
                }
                if (i == 2131230762) {
                    return b(context, 0);
                }
                if (i == 2131230767) {
                    return b(context, Gv.c(context, 2130968824));
                }
                if (i == 2131230821 || i == 2131230822) {
                    return Da.c(context, 2131099671);
                }
                if (a(i, this.b)) {
                    return Gv.d(context, 2130968830);
                }
                if (a(i, this.e)) {
                    return Da.c(context, 2131099668);
                }
                if (a(i, this.f)) {
                    return Da.c(context, 2131099667);
                }
                if (i == 2131230818) {
                    return Da.c(context, 2131099670);
                }
                return null;
            }
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListD = Gv.d(context, 2130968879);
            if (colorStateListD == null || !colorStateListD.isStateful()) {
                iArr[0] = Gv.b;
                iArr2[0] = Gv.b(context, 2130968879);
                iArr[1] = Gv.e;
                iArr2[1] = Gv.c(context, 2130968828);
                iArr[2] = Gv.f;
                iArr2[2] = Gv.c(context, 2130968879);
            } else {
                int[] iArr3 = Gv.b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
                iArr[1] = Gv.e;
                iArr2[1] = Gv.c(context, 2130968828);
                iArr[2] = Gv.f;
                iArr2[2] = colorStateListD.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
    }

    public static synchronized C0210e2 a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return Xq.h(i, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            C0210e2 c0210e2 = new C0210e2();
            c = c0210e2;
            c0210e2.a = Xq.d();
            c.a.m(new a());
        }
    }

    public static void e(Drawable drawable, Uv uv, int[] iArr) {
        PorterDuff.Mode mode = Xq.h;
        int[] state = drawable.getState();
        if (!Fc.a(drawable) || drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = uv.d;
            if (z || uv.c) {
                PorterDuffColorFilter porterDuffColorFilterH = null;
                ColorStateList colorStateList = z ? uv.a : null;
                PorterDuff.Mode mode2 = uv.c ? uv.b : Xq.h;
                if (colorStateList != null && mode2 != null) {
                    porterDuffColorFilterH = Xq.h(colorStateList.getColorForState(iArr, 0), mode2);
                }
                drawable.setColorFilter(porterDuffColorFilterH);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.f(context, i);
    }
}
