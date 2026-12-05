package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: an, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0082an extends Sr {
    public static final Br b = new Br(Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), "RxNewThreadScheduler", false);
    public final ThreadFactory a = b;

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new C0125bn(this.a);
    }
}
