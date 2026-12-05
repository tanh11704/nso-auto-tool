package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.arthenica.mobileffmpeg.Config;
import defpackage.C0060a1;
import defpackage.DialogC0175d2;
import defpackage.Fx;
import defpackage.RunnableC0103b1;
import defpackage.Y0;
import defpackage.Z0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class d extends DialogC0175d2 implements DialogInterface {
    public final AlertController f;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {
        public final AlertController.b a;
        public final int b;

        public a(Context context) {
            this(context, d.f(context, 0));
        }

        public final d a() {
            ListAdapter dVar;
            AlertController.b bVar = this.a;
            d dVar2 = new d((ContextThemeWrapper) bVar.a, this.b);
            View view = bVar.f;
            AlertController alertController = dVar2.f;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.e;
                if (charSequence != null) {
                    alertController.e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.d;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
                int i = bVar.c;
                if (i != 0) {
                    alertController.C = null;
                    alertController.B = i;
                    ImageView imageView2 = alertController.D;
                    if (imageView2 != null) {
                        if (i != 0) {
                            imageView2.setVisibility(0);
                            alertController.D.setImageResource(alertController.B);
                        } else {
                            imageView2.setVisibility(8);
                        }
                    }
                }
            }
            CharSequence charSequence2 = bVar.g;
            if (charSequence2 != null) {
                alertController.f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.h;
            if (charSequence3 != null) {
                alertController.d(-1, charSequence3, bVar.i);
            }
            CharSequence charSequence4 = bVar.j;
            if (charSequence4 != null) {
                alertController.d(-2, charSequence4, bVar.k);
            }
            CharSequence charSequence5 = bVar.l;
            if (charSequence5 != null) {
                alertController.d(-3, charSequence5, bVar.m);
            }
            if (bVar.r != null || bVar.s != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.b.inflate(alertController.K, (ViewGroup) null);
                boolean z = bVar.x;
                Context context = bVar.a;
                if (z) {
                    dVar = new androidx.appcompat.app.a(bVar, (ContextThemeWrapper) context, alertController.L, bVar.r, recycleListView);
                } else {
                    int i2 = bVar.y ? alertController.M : alertController.N;
                    dVar = bVar.s;
                    if (dVar == null) {
                        dVar = new AlertController.d((ContextThemeWrapper) context, i2, bVar.r);
                    }
                }
                alertController.H = dVar;
                alertController.I = bVar.z;
                if (bVar.t != null) {
                    recycleListView.setOnItemClickListener(new b(bVar, alertController));
                } else if (bVar.A != null) {
                    recycleListView.setOnItemClickListener(new c(bVar, recycleListView, alertController));
                }
                if (bVar.y) {
                    recycleListView.setChoiceMode(1);
                } else if (bVar.x) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.g = recycleListView;
            }
            View view2 = bVar.v;
            if (view2 != null) {
                alertController.h = view2;
                alertController.i = 0;
                alertController.n = false;
            } else {
                int i3 = bVar.u;
                if (i3 != 0) {
                    alertController.h = null;
                    alertController.i = i3;
                    alertController.n = false;
                }
            }
            dVar2.setCancelable(bVar.n);
            if (bVar.n) {
                dVar2.setCanceledOnTouchOutside(true);
            }
            dVar2.setOnCancelListener(bVar.o);
            dVar2.setOnDismissListener(bVar.p);
            DialogInterface.OnKeyListener onKeyListener = bVar.q;
            if (onKeyListener != null) {
                dVar2.setOnKeyListener(onKeyListener);
            }
            return dVar2;
        }

        public final void b(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.r = charSequenceArr;
            bVar.t = onClickListener;
        }

        public final void c(int i) {
            AlertController.b bVar = this.a;
            bVar.g = bVar.a.getText(i);
        }

        public final void d(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.j = bVar.a.getText(i);
            bVar.k = onClickListener;
        }

        public final void e(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.j = charSequence;
            bVar.k = onClickListener;
        }

        public final void f(int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.h = bVar.a.getText(i);
            bVar.i = onClickListener;
        }

        public final void g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.h = charSequence;
            bVar.i = onClickListener;
        }

        public final void h(int i) {
            AlertController.b bVar = this.a;
            bVar.e = bVar.a.getText(i);
        }

        public final void i(View view) {
            AlertController.b bVar = this.a;
            bVar.v = view;
            bVar.u = 0;
        }

        public final void j() {
            a().show();
        }

        public a(Context context, int i) {
            this.a = new AlertController.b(new ContextThemeWrapper(context, d.f(context, i)));
            this.b = i;
        }
    }

    public d(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, f(contextThemeWrapper, i));
        this.f = new AlertController(getContext(), this, getWindow());
    }

    public static int f(Context context, int i) {
        if (((i >>> 24) & Config.RETURN_CODE_CANCEL) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968622, typedValue, true);
        return typedValue.resourceId;
    }

    public final Button e(int i) {
        AlertController alertController = this.f;
        if (i == -3) {
            return alertController.w;
        }
        if (i == -2) {
            return alertController.s;
        }
        if (i == -1) {
            return alertController.o;
        }
        alertController.getClass();
        return null;
    }

    @Override // defpackage.DialogC0175d2, defpackage.N9, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        View view;
        ListAdapter listAdapter;
        View view2;
        View viewFindViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f;
        alertController.b.setContentView(alertController.J);
        Window window = alertController.c;
        View viewFindViewById2 = window.findViewById(2131296727);
        View viewFindViewById3 = viewFindViewById2.findViewById(2131296907);
        View viewFindViewById4 = viewFindViewById2.findViewById(2131296460);
        View viewFindViewById5 = viewFindViewById2.findViewById(2131296421);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(2131296469);
        View viewInflate = alertController.h;
        Context context = alertController.a;
        if (viewInflate == null) {
            viewInflate = alertController.i != 0 ? LayoutInflater.from(context).inflate(alertController.i, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !AlertController.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(2131296468);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.n) {
                frameLayout.setPadding(alertController.j, alertController.k, alertController.l, alertController.m);
            }
            if (alertController.g != null) {
                ((LinearLayout.LayoutParams) ((androidx.appcompat.widget.c.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(2131296907);
        View viewFindViewById7 = viewGroup.findViewById(2131296460);
        View viewFindViewById8 = viewGroup.findViewById(2131296421);
        ViewGroup viewGroupC = AlertController.c(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupC2 = AlertController.c(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupC3 = AlertController.c(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(2131296781);
        alertController.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(R.id.message);
        alertController.F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.A.removeView(alertController.F);
                if (alertController.g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupC2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupC3.findViewById(R.id.button1);
        alertController.o = button;
        AlertController.a aVar = alertController.Q;
        button.setOnClickListener(aVar);
        boolean zIsEmpty = TextUtils.isEmpty(alertController.p);
        int i2 = alertController.d;
        if (zIsEmpty && alertController.r == null) {
            alertController.o.setVisibility(8);
            i = 0;
        } else {
            alertController.o.setText(alertController.p);
            Drawable drawable = alertController.r;
            if (drawable != null) {
                drawable.setBounds(0, 0, i2, i2);
                alertController.o.setCompoundDrawables(alertController.r, null, null, null);
            }
            alertController.o.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroupC3.findViewById(R.id.button2);
        alertController.s = button2;
        button2.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.t) && alertController.v == null) {
            alertController.s.setVisibility(8);
        } else {
            alertController.s.setText(alertController.t);
            Drawable drawable2 = alertController.v;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i2, i2);
                alertController.s.setCompoundDrawables(alertController.v, null, null, null);
            }
            alertController.s.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroupC3.findViewById(R.id.button3);
        alertController.w = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.x) && alertController.z == null) {
            alertController.w.setVisibility(8);
            view = null;
        } else {
            alertController.w.setText(alertController.x);
            Drawable drawable3 = alertController.z;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i2, i2);
                view = null;
                alertController.w.setCompoundDrawables(alertController.z, null, null, null);
            } else {
                view = null;
            }
            alertController.w.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968620, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = alertController.o;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = alertController.s;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = alertController.w;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupC3.setVisibility(8);
        }
        if (alertController.G != null) {
            viewGroupC.addView(alertController.G, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(2131296903).setVisibility(8);
        } else {
            alertController.D = (ImageView) window.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(alertController.e)) && alertController.O) {
                TextView textView2 = (TextView) window.findViewById(2131296376);
                alertController.E = textView2;
                textView2.setText(alertController.e);
                int i3 = alertController.B;
                if (i3 != 0) {
                    alertController.D.setImageResource(i3);
                } else {
                    Drawable drawable4 = alertController.C;
                    if (drawable4 != null) {
                        alertController.D.setImageDrawable(drawable4);
                    } else {
                        alertController.E.setPadding(alertController.D.getPaddingLeft(), alertController.D.getPaddingTop(), alertController.D.getPaddingRight(), alertController.D.getPaddingBottom());
                        alertController.D.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(2131296903).setVisibility(8);
                alertController.D.setVisibility(8);
                viewGroupC.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i4 = (viewGroupC == null || viewGroupC.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupC3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupC2.findViewById(2131296887)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i4 != 0) {
            NestedScrollView nestedScrollView2 = alertController.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f == null && alertController.g == null) ? view : viewGroupC.findViewById(2131296902);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupC2.findViewById(2131296888);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController.RecycleListView recycleListView = alertController.g;
        if (recycleListView instanceof AlertController.RecycleListView) {
            recycleListView.getClass();
            if (!z3 || i4 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i4 != 0 ? recycleListView.getPaddingTop() : recycleListView.b, recycleListView.getPaddingRight(), z3 ? recycleListView.getPaddingBottom() : recycleListView.c);
            }
        }
        if (!z2) {
            View view3 = alertController.g;
            if (view3 == null) {
                view3 = alertController.A;
            }
            if (view3 != null) {
                int i5 = (z3 ? 2 : 0) | i4;
                View viewFindViewById11 = window.findViewById(2131296780);
                View viewFindViewById12 = window.findViewById(2131296779);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 23) {
                    AtomicInteger atomicInteger = Fx.a;
                    if (i6 >= 23) {
                        Fx.j.d(view3, i5, 3);
                    }
                    if (viewFindViewById11 != null) {
                        viewGroupC2.removeView(viewFindViewById11);
                    }
                    if (viewFindViewById12 != null) {
                        viewGroupC2.removeView(viewFindViewById12);
                    }
                } else {
                    if (viewFindViewById11 != null && (i5 & 1) == 0) {
                        viewGroupC2.removeView(viewFindViewById11);
                        viewFindViewById11 = view;
                    }
                    if (viewFindViewById12 == null || (2 & i5) != 0) {
                        view2 = viewFindViewById12;
                    } else {
                        viewGroupC2.removeView(viewFindViewById12);
                        view2 = view;
                    }
                    if (viewFindViewById11 != null || view2 != null) {
                        if (alertController.f != null) {
                            alertController.A.setOnScrollChangeListener(new Y0(viewFindViewById11, view2));
                            alertController.A.post(new Z0(alertController, viewFindViewById11, view2));
                        } else {
                            AlertController.RecycleListView recycleListView2 = alertController.g;
                            if (recycleListView2 != null) {
                                recycleListView2.setOnScrollListener(new C0060a1(viewFindViewById11, view2));
                                alertController.g.post(new RunnableC0103b1(alertController, viewFindViewById11, view2));
                            } else {
                                if (viewFindViewById11 != null) {
                                    viewGroupC2.removeView(viewFindViewById11);
                                }
                                if (view2 != null) {
                                    viewGroupC2.removeView(view2);
                                }
                            }
                        }
                    }
                }
            }
        }
        AlertController.RecycleListView recycleListView3 = alertController.g;
        if (recycleListView3 == null || (listAdapter = alertController.H) == null) {
            return;
        }
        recycleListView3.setAdapter(listAdapter);
        int i7 = alertController.I;
        if (i7 > -1) {
            recycleListView3.setItemChecked(i7, true);
            recycleListView3.setSelection(i7);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.A;
        if (nestedScrollView == null || !nestedScrollView.e(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.A;
        if (nestedScrollView == null || !nestedScrollView.e(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.DialogC0175d2, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f;
        alertController.e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
