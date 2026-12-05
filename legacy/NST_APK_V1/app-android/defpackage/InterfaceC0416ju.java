package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: renamed from: ju, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SupportSQLiteDatabase.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0416ju extends Closeable {
    void A();

    Cursor B(InterfaceC0524mu interfaceC0524mu, CancellationSignal cancellationSignal);

    void C();

    void d();

    void e();

    Cursor g(InterfaceC0524mu interfaceC0524mu);

    void h(String str);

    boolean isOpen();

    InterfaceC0560nu n(String str);

    boolean r();

    boolean y();
}
