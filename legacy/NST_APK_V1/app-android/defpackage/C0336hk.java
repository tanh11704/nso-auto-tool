package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: hk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0336hk implements InterfaceC0300gk {
    public final LocaleList a;

    public C0336hk(Object obj) {
        this.a = C0386j0.f(obj);
    }

    @Override // defpackage.InterfaceC0300gk
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // defpackage.InterfaceC0300gk
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((InterfaceC0300gk) obj).b());
    }

    @Override // defpackage.InterfaceC0300gk
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.InterfaceC0300gk
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.InterfaceC0300gk
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
