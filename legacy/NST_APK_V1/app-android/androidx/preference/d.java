package androidx.preference;

import android.os.Handler;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: PreferenceGroupAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class d implements Preference.e {
    public final /* synthetic */ PreferenceGroup b;
    public final /* synthetic */ c c;

    public d(c cVar, PreferenceGroup preferenceGroup) {
        this.c = cVar;
        this.b = preferenceGroup;
    }

    @Override // androidx.preference.Preference.e
    public final void c(Preference preference) {
        this.b.T = ReverbSourceControl.DISCONNECT;
        c cVar = this.c;
        Handler handler = cVar.g;
        c.a aVar = cVar.h;
        handler.removeCallbacks(aVar);
        handler.post(aVar);
    }
}
