package defpackage;

import android.app.Activity;
import com.faendir.kotlin.autodsl.DslInspect;
import javax.microedition.media.control.MetaDataControl;
import javax.wireless.messaging.MessageConnection;

/* JADX INFO: renamed from: ec, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogConfigurationDsl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@DslInspect
public final class C0220ec {
    public static final /* synthetic */ InterfaceC0513mj<Object>[] l;
    public int a = -1;
    public final b b = new b();
    public final c c = new c();
    public final d d = new d();
    public final e e = new e();
    public final f f = new f();
    public final g g = new g();
    public final h h = new h();
    public final i i = new i();
    public final j j = new j();
    public final a k = new a();

    /* JADX INFO: renamed from: ec$a */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class a extends En<Integer> {
        public a() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Integer num, Integer num2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -513;
        }
    }

    /* JADX INFO: renamed from: ec$b */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class b extends En<Boolean> {
        public b() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -2;
        }
    }

    /* JADX INFO: renamed from: ec$c */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class c extends En<Class<? extends Activity>> {
        public c() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Class<? extends Activity> cls, Class<? extends Activity> cls2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -3;
        }
    }

    /* JADX INFO: renamed from: ec$d */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class d extends En<String> {
        public d() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -5;
        }
    }

    /* JADX INFO: renamed from: ec$e */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class e extends En<String> {
        public e() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -9;
        }
    }

    /* JADX INFO: renamed from: ec$f */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class f extends En<String> {
        public f() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -17;
        }
    }

    /* JADX INFO: renamed from: ec$g */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class g extends En<String> {
        public g() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -33;
        }
    }

    /* JADX INFO: renamed from: ec$h */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class h extends En<Integer> {
        public h() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Integer num, Integer num2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -65;
        }
    }

    /* JADX INFO: renamed from: ec$i */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class i extends En<String> {
        public i() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -129;
        }
    }

    /* JADX INFO: renamed from: ec$j */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class j extends En<String> {
        public j() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            C0220ec.this.a &= -257;
        }
    }

    static {
        Im im = new Im(C0220ec.class, "enabled", "getEnabled()Ljava/lang/Boolean;");
        C0915xq.a.getClass();
        l = new InterfaceC0513mj[]{im, new Im(C0220ec.class, "reportDialogClass", "getReportDialogClass()Ljava/lang/Class;"), new Im(C0220ec.class, "positiveButtonText", "getPositiveButtonText()Ljava/lang/String;"), new Im(C0220ec.class, "negativeButtonText", "getNegativeButtonText()Ljava/lang/String;"), new Im(C0220ec.class, "commentPrompt", "getCommentPrompt()Ljava/lang/String;"), new Im(C0220ec.class, "emailPrompt", "getEmailPrompt()Ljava/lang/String;"), new Im(C0220ec.class, "resIcon", "getResIcon()Ljava/lang/Integer;"), new Im(C0220ec.class, MessageConnection.TEXT_MESSAGE, "getText()Ljava/lang/String;"), new Im(C0220ec.class, MetaDataControl.TITLE_KEY, "getTitle()Ljava/lang/String;"), new Im(C0220ec.class, "resTheme", "getResTheme()Ljava/lang/Integer;")};
    }
}
