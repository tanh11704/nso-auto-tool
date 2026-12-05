package defpackage;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: compiled from: ListFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Mj extends ComponentCallbacksC0760tf {
    public final Handler X = new Handler();
    public final a Y = new a();
    public final b Z = new b();
    public ListAdapter a0;
    public ListView b0;
    public View c0;
    public View d0;
    public View e0;
    public boolean f0;

    /* JADX INFO: compiled from: ListFragment.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ListView listView = Mj.this.b0;
            listView.focusableViewAvailable(listView);
        }
    }

    /* JADX INFO: compiled from: ListFragment.java */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Mj.this.g0(i);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void J(Bundle bundle) {
        f0();
    }

    public final void f0() {
        if (this.b0 != null) {
            return;
        }
        View view = this.H;
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.b0 = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            if (textView == null) {
                this.c0 = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.d0 = view.findViewById(16711682);
            this.e0 = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.b0 = listView;
            View view2 = this.c0;
            if (view2 != null) {
                listView.setEmptyView(view2);
            }
        }
        this.f0 = true;
        this.b0.setOnItemClickListener(this.Z);
        ListAdapter listAdapter = this.a0;
        if (listAdapter != null) {
            this.a0 = null;
            h0(listAdapter);
        } else if (this.d0 != null) {
            i0(false, false);
        }
        this.X.post(this.Y);
    }

    public final void h0(ListAdapter listAdapter) {
        boolean z = this.a0 != null;
        this.a0 = listAdapter;
        ListView listView = this.b0;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f0 || z) {
                return;
            }
            i0(true, Z().getWindowToken() != null);
        }
    }

    public final void i0(boolean z, boolean z2) {
        f0();
        View view = this.d0;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(i(), R.anim.fade_out));
                this.e0.startAnimation(AnimationUtils.loadAnimation(i(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.e0.clearAnimation();
            }
            this.d0.setVisibility(8);
            this.e0.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(i(), R.anim.fade_in));
            this.e0.startAnimation(AnimationUtils.loadAnimation(i(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.e0.clearAnimation();
        }
        this.d0.setVisibility(0);
        this.e0.setVisibility(8);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextY = Y();
        FrameLayout frameLayout = new FrameLayout(contextY);
        LinearLayout linearLayout = new LinearLayout(contextY);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextY, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextY);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextY);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextY);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void z() {
        this.X.removeCallbacks(this.Y);
        this.b0 = null;
        this.f0 = false;
        this.e0 = null;
        this.d0 = null;
        this.c0 = null;
        this.F = true;
    }

    public void g0(int i) {
    }
}
