package ru.playsoftware.j2meloader.config;

import android.widget.SeekBar;
import android.widget.TextView;
import defpackage.V1;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: ShaderTuneDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class d implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ DecimalFormat a;
    public final /* synthetic */ c.b b;
    public final /* synthetic */ V1 c;
    public final /* synthetic */ e d;

    public d(e eVar, DecimalFormat decimalFormat, c.b bVar, V1 v1) {
        this.d = eVar;
        this.a = decimalFormat;
        this.b = bVar;
        this.c = v1;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        c.b bVar = this.b;
        ((TextView) this.c.c).setText(this.d.o(2131821022, bVar.b, this.a.format((i * bVar.f) + bVar.d)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
