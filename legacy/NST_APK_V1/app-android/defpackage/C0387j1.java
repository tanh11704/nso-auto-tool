package defpackage;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import ru.playsoftware.j2meloader.config.ConfigActivity;
import yuku.ambilwarna.AmbilWarnaSquare;

/* JADX INFO: renamed from: j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AmbilWarnaDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0387j1 {
    public final AlertDialog a;
    public final a b;
    public final View c;
    public final AmbilWarnaSquare d;
    public final ImageView e;
    public final View f;
    public final View g;
    public final ImageView h;
    public final ViewGroup i;
    public final float[] j;
    public final int k;

    /* JADX INFO: renamed from: j1$a */
    /* JADX INFO: compiled from: AmbilWarnaDialog.java */
    public interface a {
    }

    public C0387j1(Context context, int i, ConfigActivity.d dVar) {
        float[] fArr = new float[3];
        this.j = fArr;
        this.b = dVar;
        int i2 = i | (-16777216);
        Color.colorToHSV(i2, fArr);
        this.k = Color.alpha(i2);
        View viewInflate = LayoutInflater.from(context).inflate(2131492899, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131296392);
        this.c = viewFindViewById;
        AmbilWarnaSquare ambilWarnaSquare = (AmbilWarnaSquare) viewInflate.findViewById(2131296393);
        this.d = ambilWarnaSquare;
        this.e = (ImageView) viewInflate.findViewById(2131296383);
        View viewFindViewById2 = viewInflate.findViewById(2131296386);
        View viewFindViewById3 = viewInflate.findViewById(2131296385);
        this.f = viewFindViewById3;
        this.h = (ImageView) viewInflate.findViewById(2131296390);
        this.i = (ViewGroup) viewInflate.findViewById(2131296391);
        View viewFindViewById4 = viewInflate.findViewById(2131296387);
        this.g = viewFindViewById4;
        ImageView imageView = (ImageView) viewInflate.findViewById(2131296382);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(2131296381);
        viewFindViewById4.setVisibility(8);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        ambilWarnaSquare.setHue(fArr[0]);
        viewFindViewById2.setBackgroundColor(i2);
        viewFindViewById3.setBackgroundColor(i2);
        viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC0174d1(this));
        ambilWarnaSquare.setOnTouchListener(new ViewOnTouchListenerC0209e1(this));
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setPositiveButton(R.string.ok, new DialogInterfaceOnClickListenerC0317h1(this)).setNegativeButton(R.string.cancel, new DialogInterfaceOnClickListenerC0281g1(this)).setOnCancelListener(new DialogInterfaceOnCancelListenerC0245f1(this)).create();
        this.a = alertDialogCreate;
        alertDialogCreate.setView(viewInflate, 0, 0, 0, 0);
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0353i1(this, viewInflate));
    }

    public static int a(C0387j1 c0387j1) {
        return (c0387j1.k << 24) | (Color.HSVToColor(c0387j1.j) & 16777215);
    }

    public final void b() {
        View view = this.c;
        float measuredHeight = view.getMeasuredHeight() - ((this.j[0] * view.getMeasuredHeight()) / 360.0f);
        if (measuredHeight == view.getMeasuredHeight()) {
            measuredHeight = 0.0f;
        }
        ImageView imageView = this.e;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        double left = view.getLeft();
        double dFloor = Math.floor(imageView.getMeasuredWidth() / 2);
        Double.isNaN(left);
        double d = left - dFloor;
        ViewGroup viewGroup = this.i;
        double paddingLeft = viewGroup.getPaddingLeft();
        Double.isNaN(paddingLeft);
        layoutParams.leftMargin = (int) (d - paddingLeft);
        double top = view.getTop() + measuredHeight;
        double dFloor2 = Math.floor(imageView.getMeasuredHeight() / 2);
        Double.isNaN(top);
        double d2 = top - dFloor2;
        double paddingTop = viewGroup.getPaddingTop();
        Double.isNaN(paddingTop);
        layoutParams.topMargin = (int) (d2 - paddingTop);
        imageView.setLayoutParams(layoutParams);
    }

    public final void c() {
        float[] fArr = this.j;
        float f = fArr[1];
        AmbilWarnaSquare ambilWarnaSquare = this.d;
        float measuredWidth = f * ambilWarnaSquare.getMeasuredWidth();
        float measuredHeight = (1.0f - fArr[2]) * ambilWarnaSquare.getMeasuredHeight();
        ImageView imageView = this.h;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        double left = ambilWarnaSquare.getLeft() + measuredWidth;
        double dFloor = Math.floor(imageView.getMeasuredWidth() / 2);
        Double.isNaN(left);
        double d = left - dFloor;
        ViewGroup viewGroup = this.i;
        double paddingLeft = viewGroup.getPaddingLeft();
        Double.isNaN(paddingLeft);
        layoutParams.leftMargin = (int) (d - paddingLeft);
        double top = ambilWarnaSquare.getTop() + measuredHeight;
        double dFloor2 = Math.floor(imageView.getMeasuredHeight() / 2);
        Double.isNaN(top);
        double d2 = top - dFloor2;
        double paddingTop = viewGroup.getPaddingTop();
        Double.isNaN(paddingTop);
        layoutParams.topMargin = (int) (d2 - paddingTop);
        imageView.setLayoutParams(layoutParams);
    }
}
