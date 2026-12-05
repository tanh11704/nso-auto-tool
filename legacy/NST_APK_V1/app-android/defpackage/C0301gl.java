package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: gl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0301gl extends AppCompatCheckBox {
    public final LinkedHashSet<c> f;
    public final LinkedHashSet<b> g;
    public ColorStateList h;
    public boolean i;
    public boolean j;
    public boolean k;
    public CharSequence l;
    public Drawable m;
    public Drawable n;
    public boolean o;
    public ColorStateList p;
    public ColorStateList q;
    public PorterDuff.Mode r;
    public int s;
    public int[] t;
    public boolean u;
    public CharSequence v;
    public CompoundButton.OnCheckedChangeListener w;
    public final C0782u1 x;
    public final a y;
    public static final int[] z = {2130969635};
    public static final int[] A = {2130969634};
    public static final int[][] B = {new int[]{R.attr.state_enabled, 2130969634}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @SuppressLint({"DiscouragedApi"})
    public static final int C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: gl$a */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public class a extends AbstractC0710s1 {
        public a() {
        }

        @Override // defpackage.AbstractC0710s1
        public final void a(Drawable drawable) {
            ColorStateList colorStateList = C0301gl.this.p;
            if (colorStateList != null) {
                Dc.h(drawable, colorStateList);
            }
        }

        @Override // defpackage.AbstractC0710s1
        public final void b(Drawable drawable) {
            C0301gl c0301gl = C0301gl.this;
            ColorStateList colorStateList = c0301gl.p;
            if (colorStateList != null) {
                Dc.g(drawable, colorStateList.getColorForState(c0301gl.t, colorStateList.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: gl$b */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface b {
        void a();
    }

    /* JADX INFO: renamed from: gl$c */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface c {
        void a();
    }

    /* JADX INFO: renamed from: gl$d */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public int b;

        /* JADX INFO: renamed from: gl$d$a */
        /* JADX INFO: compiled from: MaterialCheckBox.java */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i) {
                return new d[i];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" CheckedState=");
            int i = this.b;
            if (i != 1) {
                str = i != 2 ? "unchecked" : "indeterminate";
            } else {
                str = "checked";
            }
            return Yt.d(sb, str, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.b));
        }

        public d(Parcel parcel) {
            super(parcel);
            this.b = ((Integer) parcel.readValue(d.class.getClassLoader())).intValue();
        }
    }

    public C0301gl(Context context, AttributeSet attributeSet) {
        C0782u1 c0782u1;
        int next;
        super(C0659ql.a(context, attributeSet, 2130968758, 2131887153), attributeSet, 2130968758);
        this.f = new LinkedHashSet<>();
        this.g = new LinkedHashSet<>();
        Context context2 = getContext();
        if (Build.VERSION.SDK_INT >= 24) {
            c0782u1 = new C0782u1(context2);
            Drawable drawableB = Yq.b(context2.getResources(), 2131230924, context2.getTheme());
            c0782u1.b = drawableB;
            drawableB.setCallback(c0782u1.h);
            new C0782u1.c(c0782u1.b.getConstantState());
        } else {
            int i = C0782u1.i;
            try {
                XmlResourceParser xml = context2.getResources().getXml(2131230924);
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
                Resources resources = context2.getResources();
                Resources.Theme theme = context2.getTheme();
                C0782u1 c0782u2 = new C0782u1(context2);
                c0782u2.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                c0782u1 = c0782u2;
            } catch (IOException e) {
                Log.e("AnimatedVDCompat", "parser error", e);
                c0782u1 = null;
            } catch (XmlPullParserException e2) {
                Log.e("AnimatedVDCompat", "parser error", e2);
                c0782u1 = null;
            }
        }
        this.x = c0782u1;
        this.y = new a();
        Context context3 = getContext();
        this.m = Q9.a(this);
        this.p = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = C0628pq.o;
        Fv.a(context3, attributeSet, 2130968758, 2131887153);
        Fv.b(context3, attributeSet, iArr, 2130968758, 2131887153, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, 2130968758, 2131887153);
        Wv wv = new Wv(context3, typedArrayObtainStyledAttributes);
        this.n = wv.b(2);
        if (this.m != null && Sk.b(context3, 2130969174, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (Build.VERSION.SDK_INT >= 21 ? !(resourceId != C || resourceId2 != 0) : !(resourceId != 2131230763 || resourceId2 != 2131230764)) {
                super.setButtonDrawable((Drawable) null);
                this.m = C0548ni.s(context3, 2131230923);
                this.o = true;
                if (this.n == null) {
                    this.n = C0548ni.s(context3, 2131230925);
                }
            }
        }
        this.q = C0515ml.a(context3, wv, 3);
        this.r = C0420jy.b(typedArrayObtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.i = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.j = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.k = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.l = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        wv.f();
        b();
        if (Build.VERSION.SDK_INT >= 21 || this.n == null) {
            return;
        }
        post(new I(19, this));
    }

    private String getButtonStateDescription() {
        int i = this.s;
        if (i == 1) {
            return getResources().getString(2131820841);
        }
        return i == 0 ? getResources().getString(2131820843) : getResources().getString(2131820842);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.h == null) {
            int iG = Vi.g(2130968828, this);
            int iG2 = Vi.g(2130968831, this);
            int iG3 = Vi.g(2130968869, this);
            int iG4 = Vi.g(2130968847, this);
            this.h = new ColorStateList(B, new int[]{Vi.m(iG3, iG2, 1.0f), Vi.m(iG3, iG, 1.0f), Vi.m(iG3, iG4, 0.54f), Vi.m(iG3, iG4, 0.38f), Vi.m(iG3, iG4, 0.38f)});
        }
        return this.h;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.p;
        if (colorStateList != null) {
            return colorStateList;
        }
        return (Build.VERSION.SDK_INT < 21 || super.getButtonTintList() == null) ? getSupportButtonTintList() : super.getButtonTintList();
    }

    public final void b() {
        int intrinsicWidth;
        int intrinsicHeight;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0818v1 c0818v1;
        Drawable drawable = this.m;
        ColorStateList colorStateList3 = this.p;
        int i = Build.VERSION.SDK_INT;
        this.m = Gc.a(drawable, colorStateList3, i >= 21 ? Q9.a.b(this) : getSupportButtonTintMode());
        this.n = Gc.a(this.n, this.q, this.r);
        if (this.o) {
            C0782u1 c0782u1 = this.x;
            if (c0782u1 != null) {
                Drawable drawable2 = c0782u1.b;
                a aVar = this.y;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawableE = U.e(drawable2);
                    if (aVar.a == null) {
                        aVar.a = new C0674r1(aVar);
                    }
                    animatedVectorDrawableE.unregisterAnimationCallback(aVar.a);
                }
                ArrayList<AbstractC0710s1> arrayList = c0782u1.g;
                C0782u1.b bVar = c0782u1.c;
                if (arrayList != null && aVar != null) {
                    arrayList.remove(aVar);
                    if (c0782u1.g.size() == 0 && (c0818v1 = c0782u1.f) != null) {
                        bVar.b.removeListener(c0818v1);
                        c0782u1.f = null;
                    }
                }
                Drawable drawable3 = c0782u1.b;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawableE2 = U.e(drawable3);
                    if (aVar.a == null) {
                        aVar.a = new C0674r1(aVar);
                    }
                    animatedVectorDrawableE2.registerAnimationCallback(aVar.a);
                } else if (aVar != null) {
                    if (c0782u1.g == null) {
                        c0782u1.g = new ArrayList<>();
                    }
                    if (!c0782u1.g.contains(aVar)) {
                        c0782u1.g.add(aVar);
                        if (c0782u1.f == null) {
                            c0782u1.f = new C0818v1(0, c0782u1);
                        }
                        bVar.b.addListener(c0782u1.f);
                    }
                }
            }
            if (i >= 24 && E8.z(this.m) && c0782u1 != null) {
                G8.g(this.m).addTransition(2131296444, 2131296918, c0782u1, false);
                G8.g(this.m).addTransition(2131296583, 2131296918, c0782u1, false);
            }
        }
        Drawable drawable4 = this.m;
        if (drawable4 != null && (colorStateList2 = this.p) != null) {
            Dc.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.n;
        if (drawable5 != null && (colorStateList = this.q) != null) {
            Dc.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.m;
        Drawable drawable7 = this.n;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            if (drawable7.getIntrinsicWidth() == -1 || drawable7.getIntrinsicHeight() == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
                intrinsicHeight = drawable6.getIntrinsicHeight();
            } else if (drawable7.getIntrinsicWidth() > drawable6.getIntrinsicWidth() || drawable7.getIntrinsicHeight() > drawable6.getIntrinsicHeight()) {
                float intrinsicWidth2 = drawable7.getIntrinsicWidth() / drawable7.getIntrinsicHeight();
                if (intrinsicWidth2 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth3 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth3 / intrinsicWidth2);
                    intrinsicWidth = intrinsicWidth3;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (intrinsicWidth2 * intrinsicHeight);
                }
            } else {
                intrinsicWidth = drawable7.getIntrinsicWidth();
                intrinsicHeight = drawable7.getIntrinsicHeight();
            }
            if (i >= 23) {
                layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
                layerDrawable.setLayerGravity(1, 17);
            } else {
                int intrinsicWidth4 = (drawable6.getIntrinsicWidth() - intrinsicWidth) / 2;
                int intrinsicHeight2 = (drawable6.getIntrinsicHeight() - intrinsicHeight) / 2;
                layerDrawable.setLayerInset(1, intrinsicWidth4, intrinsicHeight2, intrinsicWidth4, intrinsicHeight2);
            }
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.m;
    }

    public Drawable getButtonIconDrawable() {
        return this.n;
    }

    public ColorStateList getButtonIconTintList() {
        return this.q;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.r;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.p;
    }

    public int getCheckedState() {
        return this.s;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.l;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.s == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i && this.p == null && this.q == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        Drawable drawable;
        ColorStateList colorStateList;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        if (this.k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.t = iArrCopyOf;
        if (Build.VERSION.SDK_INT < 21 && (drawable = this.n) != null && (colorStateList = this.q) != null) {
            drawable.setColorFilter(Gc.c(drawable, colorStateList, this.r));
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.j || !TextUtils.isEmpty(getText()) || (drawableA = Q9.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (C0420jy.a(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            Dc.e(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.k) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.l));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.b);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.b = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C0548ni.s(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.n = drawable;
        b();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(C0548ni.s(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.q == colorStateList) {
            return;
        }
        this.q = colorStateList;
        b();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.r == mode) {
            return;
        }
        this.r = mode;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.p == colorStateList) {
            return;
        }
        this.p = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        b();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.j = z2;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.s != i) {
            this.s = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.v == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.u) {
                return;
            }
            this.u = true;
            LinkedHashSet<b> linkedHashSet = this.g;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            if (this.s != 2 && (onCheckedChangeListener = this.w) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.u = false;
            if (i2 >= 21 || this.n == null) {
                return;
            }
            refreshDrawableState();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        Drawable drawable;
        ColorStateList colorStateList;
        super.setEnabled(z2);
        if (Build.VERSION.SDK_INT >= 21 || (drawable = this.n) == null || (colorStateList = this.q) == null) {
            return;
        }
        drawable.setColorFilter(Gc.c(drawable, colorStateList, this.r));
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.l = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z2) {
        if (this.k == z2) {
            return;
        }
        this.k = z2;
        refreshDrawableState();
        Iterator<c> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.w = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.v = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.i = z2;
        if (z2) {
            Q9.b(this, getMaterialThemeColorsTintList());
        } else {
            Q9.b(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.m = drawable;
        this.o = false;
        b();
    }
}
