package javax.microedition.location;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface LocationListener {
    void locationUpdated(LocationProvider locationProvider, Location location);

    void providerStateChanged(LocationProvider locationProvider, int i);
}
