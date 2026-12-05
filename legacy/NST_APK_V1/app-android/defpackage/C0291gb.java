package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: gb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DatabaseConfiguration.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0291gb {
    public final Context a;
    public final String b;
    public final InterfaceC0452ku.c c;
    public final AbstractC0485lr.c d;
    public final List<AbstractC0485lr.b> e;
    public final int f;
    public final Executor g;
    public final Executor h;
    public final boolean i;
    public final Set<Integer> j;
    public final List<Object> k;
    public final List<Object> l;

    @SuppressLint({"LambdaLast"})
    public C0291gb(Context context, String str, C0509mf c0509mf, AbstractC0485lr.c cVar, List list, int i, Executor executor, Executor executor2, boolean z, Set set, List list2, List list3) {
        Bi.e("context", context);
        Bi.e("migrationContainer", cVar);
        V0.s(i, "journalMode");
        Bi.e("queryExecutor", executor);
        Bi.e("transactionExecutor", executor2);
        Bi.e("typeConverters", list2);
        Bi.e("autoMigrationSpecs", list3);
        this.a = context;
        this.b = str;
        this.c = c0509mf;
        this.d = cVar;
        this.e = list;
        this.f = i;
        this.g = executor;
        this.h = executor2;
        this.i = z;
        this.j = set;
        this.k = list2;
        this.l = list3;
    }

    public final boolean a(int i, int i2) {
        Set<Integer> set;
        return this.i && ((set = this.j) == null || !set.contains(Integer.valueOf(i)));
    }
}
