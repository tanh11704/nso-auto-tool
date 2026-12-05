package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;

/* JADX INFO: renamed from: u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSpinner.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0783u2 extends Spinner implements Xv {

    @SuppressLint({"ResourceType"})
    public static final int[] j = {R.attr.spinnerMode};
    public final M1 b;
    public final Context c;
    public final C0747t2 d;
    public SpinnerAdapter e;
    public final boolean f;
    public final i g;
    public int h;
    public final Rect i;

    /* JADX INFO: renamed from: u2$a */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C0783u2 c0783u2 = C0783u2.this;
            if (!c0783u2.getInternalPopup().b()) {
                c0783u2.b();
            }
            ViewTreeObserver viewTreeObserver = c0783u2.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    b.a(viewTreeObserver, this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u2$b */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static final class b {
        public static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: u2$c */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static final class c {
        public static int a(View view) {
            return view.getTextAlignment();
        }

        public static int b(View view) {
            return view.getTextDirection();
        }

        public static void c(View view, int i) {
            view.setTextAlignment(i);
        }

        public static void d(View view, int i) {
            view.setTextDirection(i);
        }
    }

    /* JADX INFO: renamed from: u2$d */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static final class d {
        public static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (C0876wn.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: u2$e */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class e implements i, DialogInterface.OnClickListener {
        public androidx.appcompat.app.d b;
        public ListAdapter c;
        public CharSequence d;

        public e() {
        }

        @Override // defpackage.C0783u2.i
        public final boolean b() {
            androidx.appcompat.app.d dVar = this.b;
            if (dVar != null) {
                return dVar.isShowing();
            }
            return false;
        }

        @Override // defpackage.C0783u2.i
        public final int c() {
            return 0;
        }

        @Override // defpackage.C0783u2.i
        public final Drawable d() {
            return null;
        }

        @Override // defpackage.C0783u2.i
        public final void dismiss() {
            androidx.appcompat.app.d dVar = this.b;
            if (dVar != null) {
                dVar.dismiss();
                this.b = null;
            }
        }

        @Override // defpackage.C0783u2.i
        public final void e(CharSequence charSequence) {
            this.d = charSequence;
        }

        @Override // defpackage.C0783u2.i
        public final void g(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // defpackage.C0783u2.i
        public final void h(int i) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // defpackage.C0783u2.i
        public final void i(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // defpackage.C0783u2.i
        public final void j(int i) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // defpackage.C0783u2.i
        public final void k(int i, int i2) {
            if (this.c == null) {
                return;
            }
            C0783u2 c0783u2 = C0783u2.this;
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(c0783u2.getPopupContext());
            CharSequence charSequence = this.d;
            AlertController.b bVar = aVar.a;
            if (charSequence != null) {
                bVar.e = charSequence;
            }
            ListAdapter listAdapter = this.c;
            int selectedItemPosition = c0783u2.getSelectedItemPosition();
            bVar.s = listAdapter;
            bVar.t = this;
            bVar.z = selectedItemPosition;
            bVar.y = true;
            androidx.appcompat.app.d dVarA = aVar.a();
            this.b = dVarA;
            AlertController.RecycleListView recycleListView = dVarA.f.g;
            if (Build.VERSION.SDK_INT >= 17) {
                c.d(recycleListView, i);
                c.c(recycleListView, i2);
            }
            this.b.show();
        }

        @Override // defpackage.C0783u2.i
        public final int l() {
            return 0;
        }

        @Override // defpackage.C0783u2.i
        public final CharSequence n() {
            return this.d;
        }

        @Override // defpackage.C0783u2.i
        public final void o(ListAdapter listAdapter) {
            this.c = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            C0783u2 c0783u2 = C0783u2.this;
            c0783u2.setSelection(i);
            if (c0783u2.getOnItemClickListener() != null) {
                c0783u2.performItemClick(null, i, this.c.getItemId(i));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: u2$f */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static class f implements ListAdapter, SpinnerAdapter {
        public final SpinnerAdapter b;
        public final ListAdapter c;

        public f(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.c = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && F.n(spinnerAdapter)) {
                    d.a(C0208e0.e(spinnerAdapter), theme);
                } else if (spinnerAdapter instanceof Hv) {
                    Hv hv = (Hv) spinnerAdapter;
                    if (hv.getDropDownViewTheme() == null) {
                        hv.a();
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.c;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.b;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i) {
            ListAdapter listAdapter = this.c;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.b;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: u2$g */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class g extends Sj implements i {
        public CharSequence E;
        public ListAdapter F;
        public final Rect G;
        public int H;

        /* JADX INFO: renamed from: u2$g$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                g gVar = g.this;
                C0783u2.this.setSelection(i);
                if (C0783u2.this.getOnItemClickListener() != null) {
                    C0783u2.this.performItemClick(view, i, gVar.F.getItemId(i));
                }
                gVar.dismiss();
            }
        }

        /* JADX INFO: renamed from: u2$g$b */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                g gVar = g.this;
                C0783u2 c0783u2 = C0783u2.this;
                gVar.getClass();
                if (!Fx.s(c0783u2) || !c0783u2.getGlobalVisibleRect(gVar.G)) {
                    gVar.dismiss();
                } else {
                    gVar.r();
                    gVar.show();
                }
            }
        }

        /* JADX INFO: renamed from: u2$g$c */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class c implements PopupWindow.OnDismissListener {
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener b;

            public c(b bVar) {
                this.b = bVar;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = C0783u2.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.b);
                }
            }
        }

        public g(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i, 0);
            this.G = new Rect();
            this.p = C0783u2.this;
            this.z = true;
            this.A.setFocusable(true);
            this.q = new a();
        }

        @Override // defpackage.C0783u2.i
        public final void e(CharSequence charSequence) {
            this.E = charSequence;
        }

        @Override // defpackage.C0783u2.i
        public final void i(int i) {
            this.H = i;
        }

        @Override // defpackage.C0783u2.i
        public final void k(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            C0496m2 c0496m2 = this.A;
            boolean zIsShowing = c0496m2.isShowing();
            r();
            this.A.setInputMethodMode(2);
            show();
            Ic ic = this.d;
            ic.setChoiceMode(1);
            if (Build.VERSION.SDK_INT >= 17) {
                c.d(ic, i);
                c.c(ic, i2);
            }
            C0783u2 c0783u2 = C0783u2.this;
            int selectedItemPosition = c0783u2.getSelectedItemPosition();
            Ic ic2 = this.d;
            if (c0496m2.isShowing() && ic2 != null) {
                ic2.setListSelectionHidden(false);
                ic2.setSelection(selectedItemPosition);
                if (ic2.getChoiceMode() != 0) {
                    ic2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zIsShowing || (viewTreeObserver = c0783u2.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.A.setOnDismissListener(new c(bVar));
        }

        @Override // defpackage.C0783u2.i
        public final CharSequence n() {
            return this.E;
        }

        @Override // defpackage.Sj, defpackage.C0783u2.i
        public final void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.F = listAdapter;
        }

        public final void r() {
            int i;
            C0496m2 c0496m2 = this.A;
            Drawable background = c0496m2.getBackground();
            C0783u2 c0783u2 = C0783u2.this;
            if (background != null) {
                background.getPadding(c0783u2.i);
                boolean zA = C0456ky.a(c0783u2);
                Rect rect = c0783u2.i;
                i = zA ? rect.right : -rect.left;
            } else {
                Rect rect2 = c0783u2.i;
                rect2.right = 0;
                rect2.left = 0;
                i = 0;
            }
            int paddingLeft = c0783u2.getPaddingLeft();
            int paddingRight = c0783u2.getPaddingRight();
            int width = c0783u2.getWidth();
            int i2 = c0783u2.h;
            if (i2 == -2) {
                int iA = c0783u2.a((SpinnerAdapter) this.F, c0496m2.getBackground());
                int i3 = c0783u2.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = c0783u2.i;
                int i4 = (i3 - rect3.left) - rect3.right;
                if (iA > i4) {
                    iA = i4;
                }
                q(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i2 == -1) {
                q((width - paddingLeft) - paddingRight);
            } else {
                q(i2);
            }
            this.g = C0456ky.a(c0783u2) ? (((width - paddingRight) - this.f) - this.H) + i : paddingLeft + this.H + i;
        }
    }

    /* JADX INFO: renamed from: u2$h */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static class h extends View.BaseSavedState {
        public static final Parcelable.Creator<h> CREATOR = new a();
        public boolean b;

        /* JADX INFO: renamed from: u2$h$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class a implements Parcelable.Creator<h> {
            @Override // android.os.Parcelable.Creator
            public final h createFromParcel(Parcel parcel) {
                return new h(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final h[] newArray(int i) {
                return new h[i];
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        }

        public h(Parcel parcel) {
            super(parcel);
            this.b = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: u2$i */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public interface i {
        boolean b();

        int c();

        Drawable d();

        void dismiss();

        void e(CharSequence charSequence);

        void g(Drawable drawable);

        void h(int i);

        void i(int i);

        void j(int i);

        void k(int i, int i2);

        int l();

        CharSequence n();

        void o(ListAdapter listAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    public C0783u2(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, 2130969609);
        this.i = new Rect();
        Gv.a(getContext(), this);
        int[] iArr = C0664qq.v;
        Wv wvE = Wv.e(context, attributeSet, iArr, 2130969609, 0);
        this.b = new M1(this);
        TypedArray typedArray = wvE.b;
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.c = new Ea(context, resourceId);
        } else {
            this.c = context;
        }
        int i2 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j, 2130969609, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i2 = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i2 != 0) {
                    e eVar = new e();
                    this.g = eVar;
                    eVar.d = typedArray.getString(2);
                } else if (i2 == 1) {
                    g gVar = new g(this.c, attributeSet, 2130969609);
                    Wv wvE2 = Wv.e(this.c, attributeSet, iArr, 2130969609, 0);
                    this.h = wvE2.b.getLayoutDimension(3, -2);
                    gVar.g(wvE2.b(1));
                    gVar.E = typedArray.getString(2);
                    wvE2.f();
                    this.g = gVar;
                    this.d = new C0747t2(this, this, gVar);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(2131493021);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                wvE.f();
                this.f = true;
                spinnerAdapter = this.e;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.e = null;
                }
                this.b.d(attributeSet, 2130969609);
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i2 != 0) {
            e eVar2 = new e();
            this.g = eVar2;
            eVar2.d = typedArray.getString(2);
        } else if (i2 == 1) {
            g gVar2 = new g(this.c, attributeSet, 2130969609);
            Wv wvE3 = Wv.e(this.c, attributeSet, iArr, 2130969609, 0);
            this.h = wvE3.b.getLayoutDimension(3, -2);
            gVar2.g(wvE3.b(1));
            gVar2.E = typedArray.getString(2);
            wvE3.f();
            this.g = gVar2;
            this.d = new C0747t2(this, this, gVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(2131493021);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        wvE.f();
        this.f = true;
        spinnerAdapter = this.e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.e = null;
        }
        this.b.d(attributeSet, 2130969609);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.i;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    public final void b() {
        int i2 = Build.VERSION.SDK_INT;
        i iVar = this.g;
        if (i2 >= 17) {
            iVar.k(c.b(this), c.a(this));
        } else {
            iVar.k(-1, -1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        M1 m1 = this.b;
        if (m1 != null) {
            m1.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        i iVar = this.g;
        if (iVar != null) {
            return iVar.c();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownHorizontalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        i iVar = this.g;
        if (iVar != null) {
            return iVar.l();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownVerticalOffset();
        }
        return 0;
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.g != null) {
            return this.h;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getDropDownWidth();
        }
        return 0;
    }

    public final i getInternalPopup() {
        return this.g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        i iVar = this.g;
        if (iVar != null) {
            return iVar.d();
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return super.getPopupBackground();
        }
        return null;
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        i iVar = this.g;
        return iVar != null ? iVar.n() : super.getPrompt();
    }

    @Override // defpackage.Xv
    public ColorStateList getSupportBackgroundTintList() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.b();
        }
        return null;
    }

    @Override // defpackage.Xv
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        M1 m1 = this.b;
        if (m1 != null) {
            return m1.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.g;
        if (iVar == null || !iVar.b()) {
            return;
        }
        iVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.g == null || View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        if (!hVar.b || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        i iVar = this.g;
        hVar.b = iVar != null && iVar.b();
        return hVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0747t2 c0747t2 = this.d;
        if (c0747t2 == null || !c0747t2.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        i iVar = this.g;
        if (iVar == null) {
            return super.performClick();
        }
        if (iVar.b()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        M1 m1 = this.b;
        if (m1 != null) {
            m1.f(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        i iVar = this.g;
        if (iVar != null) {
            iVar.i(i2);
            iVar.j(i2);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownHorizontalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        i iVar = this.g;
        if (iVar != null) {
            iVar.h(i2);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.g != null) {
            this.h = i2;
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        i iVar = this.g;
        if (iVar != null) {
            iVar.g(drawable);
        } else if (Build.VERSION.SDK_INT >= 16) {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(C0548ni.s(getPopupContext(), i2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        i iVar = this.g;
        if (iVar != null) {
            iVar.e(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.h(colorStateList);
        }
    }

    @Override // defpackage.Xv
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        M1 m1 = this.b;
        if (m1 != null) {
            m1.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f) {
            this.e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        i iVar = this.g;
        if (iVar != null) {
            Context context = this.c;
            if (context == null) {
                context = getContext();
            }
            iVar.o(new f(spinnerAdapter, context.getTheme()));
        }
    }
}
