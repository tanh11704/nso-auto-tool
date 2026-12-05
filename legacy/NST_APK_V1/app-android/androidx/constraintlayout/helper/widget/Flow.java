package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import defpackage.AbstractC0887wy;
import defpackage.C0412jq;
import defpackage.C0648qa;
import defpackage.C0923xy;
import defpackage.Ke;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Flow extends AbstractC0887wy {
    public Ke l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // defpackage.AbstractC0887wy, androidx.constraintlayout.widget.a
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.l = new Ke();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0412jq.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.l.X0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    Ke ke = this.l;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    ke.u0 = dimensionPixelSize;
                    ke.v0 = dimensionPixelSize;
                    ke.w0 = dimensionPixelSize;
                    ke.x0 = dimensionPixelSize;
                } else if (index == 18) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        Ke ke2 = this.l;
                        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        ke2.w0 = dimensionPixelSize2;
                        ke2.y0 = dimensionPixelSize2;
                        ke2.z0 = dimensionPixelSize2;
                    }
                } else if (index == 19) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        this.l.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    }
                } else if (index == 2) {
                    this.l.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.l.u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.l.z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.l.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.l.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.l.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.l.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.l.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.l.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.l.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.l.K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.l.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.l.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.l.P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.l.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.l.Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.l.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.l.T0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.l.U0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.l.R0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.l.S0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.l.W0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.e = this.l;
        k();
    }

    @Override // androidx.constraintlayout.widget.a
    public final void i(C0648qa c0648qa, boolean z) {
        Ke ke = this.l;
        int i = ke.w0;
        if (i > 0 || ke.x0 > 0) {
            if (z) {
                ke.y0 = ke.x0;
                ke.z0 = i;
            } else {
                ke.y0 = i;
                ke.z0 = ke.x0;
            }
        }
    }

    @Override // defpackage.AbstractC0887wy
    public final void l(C0923xy c0923xy, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (c0923xy == null) {
            setMeasuredDimension(0, 0);
        } else {
            c0923xy.T(mode, size, mode2, size2);
            setMeasuredDimension(c0923xy.B0, c0923xy.C0);
        }
    }

    @Override // androidx.constraintlayout.widget.a, android.view.View
    @SuppressLint({"WrongCall"})
    public final void onMeasure(int i, int i2) {
        l(this.l, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.l.N0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.l.H0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.l.O0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.l.I0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.l.T0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.l.L0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.l.R0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.l.F0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.l.P0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.l.J0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.l.Q0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.l.K0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.l.W0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.l.X0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        Ke ke = this.l;
        ke.u0 = i;
        ke.v0 = i;
        ke.w0 = i;
        ke.x0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.l.v0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.l.y0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.l.z0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.l.u0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.l.U0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.l.M0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.l.S0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.l.G0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.l.V0 = i;
        requestLayout();
    }
}
