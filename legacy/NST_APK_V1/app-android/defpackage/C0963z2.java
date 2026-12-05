package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: renamed from: z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0963z2 {
    public static final RectF l = new RectF();

    @SuppressLint({"BanConcurrentHashMap"})
    public static final ConcurrentHashMap<String, Method> m = new ConcurrentHashMap<>();

    @SuppressLint({"BanConcurrentHashMap"})
    public static final ConcurrentHashMap<String, Field> n = new ConcurrentHashMap<>();
    public int a = 0;
    public boolean b = false;
    public float c = -1.0f;
    public float d = -1.0f;
    public float e = -1.0f;
    public int[] f = new int[0];
    public boolean g = false;
    public TextPaint h;
    public final TextView i;
    public final Context j;
    public final f k;

    /* JADX INFO: renamed from: z2$a */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static final class a {
        public static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        public static int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* JADX INFO: renamed from: z2$b */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static final class b {
        public static boolean a(View view) {
            return view.isInLayout();
        }
    }

    /* JADX INFO: renamed from: z2$c */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static final class c {
        public static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i2 == -1) {
                i2 = ReverbSourceControl.DISCONNECT;
            }
            hyphenationFrequency.setMaxLines(i2);
            try {
                fVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: z2$d */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class d extends f {
        @Override // defpackage.C0963z2.f
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(C0173d0.d(C0963z2.g(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR)));
        }
    }

    /* JADX INFO: renamed from: z2$e */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class e extends d {
        @Override // defpackage.C0963z2.d, defpackage.C0963z2.f
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // defpackage.C0963z2.f
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public C0963z2(TextView textView) {
        this.i = textView;
        this.j = textView.getContext();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            this.k = new e();
        } else if (i >= 23) {
            this.k = new d();
        } else {
            this.k = new f();
        }
    }

    public static <T> T a(Object obj, String str, T t) {
        try {
            Field fieldE = e(str);
            return fieldE == null ? t : (T) fieldE.get(obj);
        } catch (IllegalAccessException e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e2);
            return t;
        }
    }

    public static int[] c(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    public static Field e(String str) {
        try {
            ConcurrentHashMap<String, Field> concurrentHashMap = n;
            Field declaredField = concurrentHashMap.get(str);
            if (declaredField == null && (declaredField = TextView.class.getDeclaredField(str)) != null) {
                declaredField.setAccessible(true);
                concurrentHashMap.put(str, declaredField);
            }
            return declaredField;
        } catch (NoSuchFieldException e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e2);
            return null;
        }
    }

    public static Method f(String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = m;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e2);
            return null;
        }
    }

    public static <T> T g(Object obj, String str, T t) {
        try {
            return (T) f(str).invoke(obj, null);
        } catch (Exception e2) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e2);
            return t;
        }
    }

    public final void b() {
        if (h()) {
            if (this.b) {
                if (this.i.getMeasuredHeight() <= 0 || this.i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.k.b(this.i) ? 1048576 : (this.i.getMeasuredWidth() - this.i.getTotalPaddingLeft()) - this.i.getTotalPaddingRight();
                int height = (this.i.getHeight() - this.i.getCompoundPaddingBottom()) - this.i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fD = d(rectF);
                        if (fD != this.i.getTextSize()) {
                            i(0, fD);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.b = true;
        }
    }

    public final int d(RectF rectF) {
        int i;
        StaticLayout staticLayout;
        int i2;
        CharSequence transformation;
        int length = this.f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 <= i3) {
            int i6 = (i4 + i3) / 2;
            int i7 = this.f[i6];
            TextView textView = this.i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i8 = Build.VERSION.SDK_INT;
            int iB = i8 >= 16 ? a.b(textView) : -1;
            TextPaint textPaint = this.h;
            if (textPaint == null) {
                this.h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.h.set(textView.getPaint());
            this.h.setTextSize(i7);
            Layout.Alignment alignment = (Layout.Alignment) g(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int iRound = Math.round(rectF.right);
            if (i8 >= 23) {
                i = iB;
                i2 = -1;
                staticLayout = c.a(text, alignment, iRound, iB, this.i, this.h, this.k);
            } else {
                i = iB;
                if (i8 >= 16) {
                    staticLayout = a.a(text, alignment, iRound, textView, this.h);
                    i2 = -1;
                } else {
                    i2 = -1;
                    staticLayout = new StaticLayout(text, this.h, iRound, alignment, ((Float) a(textView, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) a(textView, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) a(textView, "mIncludePad", Boolean.TRUE)).booleanValue());
                }
            }
            if (i != i2 && (staticLayout.getLineCount() > i || staticLayout.getLineEnd(staticLayout.getLineCount() - 1) != text.length())) {
                i5 = i6 - 1;
                i3 = i5;
            } else if (staticLayout.getHeight() > rectF.bottom) {
                i5 = i6 - 1;
                i3 = i5;
            } else {
                int i9 = i6 + 1;
                i5 = i4;
                i4 = i9;
            }
        }
        return this.f[i5];
    }

    public final boolean h() {
        return l() && this.a != 0;
    }

    public final void i(int i, float f2) {
        Context context = this.j;
        float fApplyDimension = TypedValue.applyDimension(i, f2, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zA = Build.VERSION.SDK_INT >= 18 ? b.a(textView) : false;
            if (textView.getLayout() != null) {
                this.b = false;
                try {
                    Method methodF = f("nullLayouts");
                    if (methodF != null) {
                        methodF.invoke(textView, null);
                    }
                } catch (Exception e2) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e2);
                }
                if (zA) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean j() {
        if (l() && this.a == 1) {
            if (!this.g || this.f.length == 0) {
                int iFloor = ((int) Math.floor((this.e - this.d) / this.c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round((i * this.c) + this.d);
                }
                this.f = c(iArr);
            }
            this.b = true;
        } else {
            this.b = false;
        }
        return this.b;
    }

    public final boolean k() {
        int[] iArr = this.f;
        int length = iArr.length;
        boolean z = length > 0;
        this.g = z;
        if (z) {
            this.a = 1;
            this.d = iArr[0];
            this.e = iArr[length - 1];
            this.c = -1.0f;
        }
        return z;
    }

    public final boolean l() {
        return !(this.i instanceof C0246f2);
    }

    public final void m(float f2, float f3, float f4) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
        }
        if (f3 <= f2) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        }
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f4 + "px) is less or equal to (0px)");
        }
        this.a = 1;
        this.d = f2;
        this.e = f3;
        this.c = f4;
        this.g = false;
    }

    /* JADX INFO: renamed from: z2$f */
    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    public static class f {
        public boolean b(TextView textView) {
            return ((Boolean) C0963z2.g(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }

        public void a(StaticLayout.Builder builder, TextView textView) {
        }
    }
}
