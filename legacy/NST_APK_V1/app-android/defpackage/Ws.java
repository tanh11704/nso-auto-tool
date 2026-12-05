package defpackage;

/* JADX INFO: compiled from: SingleObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Ws<T> {
    void onError(Throwable th);

    void onSubscribe(InterfaceC0865wc interfaceC0865wc);

    void onSuccess(T t);
}
