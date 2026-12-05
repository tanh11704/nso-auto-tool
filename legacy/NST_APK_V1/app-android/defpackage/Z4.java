package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;

/* JADX INFO: compiled from: BubbleView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z4 extends FrameLayout {
    public final TextView b;
    public final ImageView c;
    public final GradientDrawable d;
    public int e;
    public int f;
    public int g;
    public int h;
    public AbstractC0665qr i;
    public long j;

    public Z4(Context context) {
        super(context);
        this.e = 2;
        this.g = -16718337;
        setClipChildren(false);
        setClipToPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.d = gradientDrawable;
        gradientDrawable.setShape(1);
        this.d.setColor(-871360480);
        setBackground(this.d);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextColor(-1);
        TextView textView2 = this.b;
        textView2.setTypeface(textView2.getTypeface(), 1);
        this.b.setIncludeFontPadding(false);
        this.b.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.b, layoutParams);
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        int iD = d(8);
        this.c.setPadding(iD, iD, iD, iD);
        addView(this.c, layoutParams2);
        this.f = d(52);
    }

    private void setCircularIcon(Bitmap bitmap) {
        Resources resources = getResources();
        AbstractC0665qr c0629pr = Build.VERSION.SDK_INT >= 21 ? new C0629pr(resources, bitmap) : new C0700rr(resources, bitmap);
        c0629pr.k = true;
        c0629pr.j = true;
        BitmapShader bitmapShader = c0629pr.e;
        Paint paint = c0629pr.d;
        c0629pr.g = Math.min(c0629pr.m, c0629pr.l) / 2;
        paint.setShader(bitmapShader);
        c0629pr.invalidateSelf();
        paint.setAntiAlias(true);
        c0629pr.invalidateSelf();
        this.i = c0629pr;
        a(c0629pr);
    }

    private void setElev(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            setElevation(d(i));
        }
    }

    public final void a(AbstractC0665qr abstractC0665qr) {
        this.c.setImageDrawable(abstractC0665qr);
        int iD = d(2);
        this.c.setPadding(iD, iD, iD, iD);
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.c.clearColorFilter();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r0.lastModified() == r9.j) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, String str) {
        if (this.i != null && i == this.h) {
            if (i == 4) {
                File file = new File(getContext().getFilesDir(), "bubble_icon.png");
                if (file.exists()) {
                }
            }
            a(this.i);
            return;
        }
        int iS = P5.s(i);
        int i2 = 1;
        if (iS == 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(getResources(), 2131230858, options);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            int iD = this.f;
            if (iD <= 0) {
                iD = d(56);
            }
            while (true) {
                int i5 = i2 * 2;
                if (i3 / i5 < iD || i4 / i5 < iD) {
                    break;
                } else {
                    i2 = i5;
                }
            }
            options2.inSampleSize = i2;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), 2131230858, options2);
            if (bitmapDecodeResource == null) {
                b(2, str);
                return;
            }
            setCircularIcon(bitmapDecodeResource);
            this.h = i;
            this.j = 0L;
            return;
        }
        if (iS == 1) {
            this.c.setVisibility(8);
            this.b.setVisibility(0);
            this.b.setText((str == null || str.isEmpty()) ? "·" : str.substring(0, 1).toUpperCase());
            return;
        }
        if (iS == 2) {
            int iD2 = d(8);
            this.c.setPadding(iD2, iD2, iD2, iD2);
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            try {
                this.c.setImageDrawable(getContext().getPackageManager().getApplicationIcon(getContext().getApplicationInfo()));
            } catch (Exception unused) {
                this.c.setImageResource(2131689473);
            }
            if (this.e == 3) {
                this.c.setColorFilter(new PorterDuffColorFilter(this.g, PorterDuff.Mode.SRC_ATOP));
                return;
            } else {
                this.c.clearColorFilter();
                return;
            }
        }
        if (iS != 3) {
            return;
        }
        File file2 = new File(getContext().getFilesDir(), "bubble_icon.png");
        if (file2.exists()) {
            try {
                BitmapFactory.Options options3 = new BitmapFactory.Options();
                options3.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file2.getAbsolutePath(), options3);
                BitmapFactory.Options options4 = new BitmapFactory.Options();
                int i6 = options3.outWidth;
                int i7 = options3.outHeight;
                int iD3 = this.f;
                if (iD3 <= 0) {
                    iD3 = d(56);
                }
                int i8 = 1;
                while (true) {
                    int i9 = i8 * 2;
                    if (i6 / i9 < iD3 || i7 / i9 < iD3) {
                        break;
                    } else {
                        i8 = i9;
                    }
                }
                options4.inSampleSize = i8;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file2.getAbsolutePath(), options4);
                if (bitmapDecodeFile != null) {
                    setCircularIcon(bitmapDecodeFile);
                    long jLastModified = file2.lastModified();
                    this.h = i;
                    this.j = jLastModified;
                    return;
                }
            } catch (Throwable unused2) {
            }
        }
        b(1, str);
    }

    public final void c(int i) {
        this.e = i;
        int iS = P5.s(i);
        if (iS == 0) {
            this.d.setColor(-435152864);
            this.d.setStroke(0, 0);
            setElev(2);
            this.b.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else if (iS == 1) {
            this.d.setColor(-871360480);
            this.d.setStroke(d(2), -1);
            setElev(4);
            this.b.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else if (iS == 2) {
            this.d.setColor(-1290790880);
            this.d.setStroke(d(2), this.g);
            setElev(10);
            this.b.setShadowLayer(d(6), 0.0f, 0.0f, this.g);
            if (this.c.getDrawable() != null) {
                this.c.setColorFilter(new PorterDuffColorFilter(this.g, PorterDuff.Mode.SRC_ATOP));
            }
        }
        invalidate();
    }

    public final int d(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public int getSizePx() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f, 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        int i3 = this.f;
        setMeasuredDimension(i3, i3);
    }
}
