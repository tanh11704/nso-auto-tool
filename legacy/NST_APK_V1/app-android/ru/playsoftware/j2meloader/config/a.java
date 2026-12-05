package ru.playsoftware.j2meloader.config;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: ConfigActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class a implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ ConfigActivity b;

    public a(ConfigActivity configActivity) {
        this.b = configActivity;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        c cVar = (c) adapterView.getItemAtPosition(i);
        c.b[] bVarArr = cVar.i;
        float[] fArr = cVar.j;
        if (fArr == null) {
            for (int i2 = 0; i2 < 4; i2++) {
                c.b bVar = bVarArr[i2];
                if (bVar != null) {
                    if (fArr == null) {
                        fArr = new float[4];
                    }
                    fArr[i2] = bVar.c;
                }
            }
        }
        ConfigActivity configActivity = this.b;
        if (fArr == null) {
            configActivity.p.R.setVisibility(8);
        } else {
            cVar.j = fArr;
            configActivity.p.R.setVisibility(0);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
