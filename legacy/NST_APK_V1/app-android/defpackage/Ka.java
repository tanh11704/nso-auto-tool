package defpackage;

import com.faendir.kotlin.autodsl.DslInspect;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.acra.ReportField;
import org.acra.data.StringFormat;
import org.acra.file.Directory;

/* JADX INFO: compiled from: CoreConfigurationDsl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@DslInspect
public final class Ka {
    public static final /* synthetic */ InterfaceC0513mj<Object>[] D;
    public int a = -1;
    public final k b = new k();
    public final u c = new u();
    public final v d = new v();
    public final w e = new w();
    public final x f = new x();
    public final y g = new y();
    public final z h = new z();
    public final A i = new A();
    public final B j = new B();
    public final C0056a k = new C0056a();
    public final C0057b l = new C0057b();
    public final c m = new c();
    public final d n = new d();
    public final e o = new e();
    public final f p = new f();
    public final g q = new g();
    public final h r = new h();
    public final i s = new i();
    public final j t = new j();
    public final l u = new l();
    public final m v = new m();
    public final n w = new n();
    public final o x = new o();
    public final p y = new p();
    public final q z = new q();
    public final r A = new r();
    public final s B = new s();
    public final t C = new t();

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class A extends En<Boolean> {
        public A() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -129;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class B extends En<List<? extends String>> {
        public B() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -257;
        }
    }

    /* JADX INFO: renamed from: Ka$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class C0056a extends En<Boolean> {
        public C0056a() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -513;
        }
    }

    /* JADX INFO: renamed from: Ka$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class C0057b extends En<Boolean> {
        public C0057b() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -1025;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class c extends En<Boolean> {
        public c() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -2049;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class d extends En<List<? extends String>> {
        public d() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -4097;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class e extends En<List<? extends String>> {
        public e() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -8193;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class f extends En<Class<?>> {
        public f() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Class<?> cls, Class<?> cls2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -16385;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class g extends En<String> {
        public g() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -32769;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class h extends En<Integer> {
        public h() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Integer num, Integer num2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -65537;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class i extends En<Directory> {
        public i() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Directory directory, Directory directory2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -131073;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class j extends En<Class<? extends InterfaceC0343hr>> {
        public j() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Class<? extends InterfaceC0343hr> cls, Class<? extends InterfaceC0343hr> cls2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -262145;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class k extends En<String> {
        public k() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -2;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class l extends En<Boolean> {
        public l() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -524289;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class m extends En<List<? extends String>> {
        public m() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -1048577;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class n extends En<Class<Object>> {
        public n() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Class<Object> cls, Class<Object> cls2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -2097153;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class o extends En<String> {
        public o() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -4194305;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class p extends En<String> {
        public p() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, String str, String str2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -8388609;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class q extends En<StringFormat> {
        public q() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, StringFormat stringFormat, StringFormat stringFormat2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -16777217;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class r extends En<Boolean> {
        public r() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -33554433;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class s extends En<Fo> {
        public s() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Fo fo, Fo fo2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -67108865;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class t extends En<List<? extends InterfaceC0254fa>> {
        public t() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends InterfaceC0254fa> list, List<? extends InterfaceC0254fa> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -134217729;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class u extends En<Boolean> {
        public u() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -3;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class v extends En<List<? extends String>> {
        public v() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -5;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class w extends En<Integer> {
        public w() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Integer num, Integer num2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -9;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class x extends En<List<? extends String>> {
        public x() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends String> list, List<? extends String> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -17;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class y extends En<List<? extends ReportField>> {
        public y() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, List<? extends ReportField> list, List<? extends ReportField> list2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -33;
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    public static final class z extends En<Boolean> {
        public z() {
            super(null);
        }

        @Override // defpackage.En
        public final void a(InterfaceC0513mj<?> interfaceC0513mj, Boolean bool, Boolean bool2) {
            Bi.e("property", interfaceC0513mj);
            Ka.this.a &= -65;
        }
    }

    static {
        Im im = new Im(Ka.class, "sharedPreferencesName", "getSharedPreferencesName()Ljava/lang/String;");
        C0915xq.a.getClass();
        D = new InterfaceC0513mj[]{im, new Im(Ka.class, "includeDropBoxSystemTags", "getIncludeDropBoxSystemTags()Ljava/lang/Boolean;"), new Im(Ka.class, "additionalDropBoxTags", "getAdditionalDropBoxTags()Ljava/util/List;"), new Im(Ka.class, "dropboxCollectionMinutes", "getDropboxCollectionMinutes()Ljava/lang/Integer;"), new Im(Ka.class, "logcatArguments", "getLogcatArguments()Ljava/util/List;"), new Im(Ka.class, "reportContent", "getReportContent()Ljava/util/List;"), new Im(Ka.class, "deleteUnapprovedReportsOnApplicationStart", "getDeleteUnapprovedReportsOnApplicationStart()Ljava/lang/Boolean;"), new Im(Ka.class, "alsoReportToAndroidFramework", "getAlsoReportToAndroidFramework()Ljava/lang/Boolean;"), new Im(Ka.class, "additionalSharedPreferences", "getAdditionalSharedPreferences()Ljava/util/List;"), new Im(Ka.class, "logcatFilterByPid", "getLogcatFilterByPid()Ljava/lang/Boolean;"), new Im(Ka.class, "logcatReadNonBlocking", "getLogcatReadNonBlocking()Ljava/lang/Boolean;"), new Im(Ka.class, "sendReportsInDevMode", "getSendReportsInDevMode()Ljava/lang/Boolean;"), new Im(Ka.class, "excludeMatchingSharedPreferencesKeys", "getExcludeMatchingSharedPreferencesKeys()Ljava/util/List;"), new Im(Ka.class, "excludeMatchingSettingsKeys", "getExcludeMatchingSettingsKeys()Ljava/util/List;"), new Im(Ka.class, "buildConfigClass", "getBuildConfigClass()Ljava/lang/Class;"), new Im(Ka.class, "applicationLogFile", "getApplicationLogFile()Ljava/lang/String;"), new Im(Ka.class, "applicationLogFileLines", "getApplicationLogFileLines()Ljava/lang/Integer;"), new Im(Ka.class, "applicationLogFileDir", "getApplicationLogFileDir()Lorg/acra/file/Directory;"), new Im(Ka.class, "retryPolicyClass", "getRetryPolicyClass()Ljava/lang/Class;"), new Im(Ka.class, "stopServicesOnCrash", "getStopServicesOnCrash()Ljava/lang/Boolean;"), new Im(Ka.class, "attachmentUris", "getAttachmentUris()Ljava/util/List;"), new Im(Ka.class, "attachmentUriProvider", "getAttachmentUriProvider()Ljava/lang/Class;"), new Im(Ka.class, "reportSendSuccessToast", "getReportSendSuccessToast()Ljava/lang/String;"), new Im(Ka.class, "reportSendFailureToast", "getReportSendFailureToast()Ljava/lang/String;"), new Im(Ka.class, "reportFormat", "getReportFormat()Lorg/acra/data/StringFormat;"), new Im(Ka.class, "parallel", "getParallel()Ljava/lang/Boolean;"), new Im(Ka.class, "pluginLoader", "getPluginLoader()Lorg/acra/plugins/PluginLoader;"), new Im(Ka.class, "pluginConfigurations", "getPluginConfigurations()Ljava/util/List;")};
    }

    public final Ja a() throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        Constructor constructor = Ja.class.getConstructor(String.class, cls, List.class, cls2, List.class, List.class, cls, cls, List.class, cls, cls, cls, List.class, List.class, Class.class, String.class, cls2, Directory.class, Class.class, cls, List.class, Class.class, String.class, String.class, StringFormat.class, cls, Fo.class, List.class, cls2, C0684rb.class);
        InterfaceC0513mj<Object>[] interfaceC0513mjArr = D;
        String str = (String) this.b.b(interfaceC0513mjArr[0]);
        Boolean bool = (Boolean) this.c.b(interfaceC0513mjArr[1]);
        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        List list = (List) this.d.b(interfaceC0513mjArr[2]);
        Integer num = (Integer) this.e.b(interfaceC0513mjArr[3]);
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
        List list2 = (List) this.f.b(interfaceC0513mjArr[4]);
        List list3 = (List) this.g.b(interfaceC0513mjArr[5]);
        Boolean bool2 = (Boolean) this.h.b(interfaceC0513mjArr[6]);
        Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
        Boolean bool3 = (Boolean) this.i.b(interfaceC0513mjArr[7]);
        Boolean boolValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
        List list4 = (List) this.j.b(interfaceC0513mjArr[8]);
        Boolean bool4 = (Boolean) this.k.b(interfaceC0513mjArr[9]);
        Boolean boolValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
        Boolean bool5 = (Boolean) this.l.b(interfaceC0513mjArr[10]);
        Boolean boolValueOf5 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
        Boolean bool6 = (Boolean) this.m.b(interfaceC0513mjArr[11]);
        Boolean boolValueOf6 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false);
        List list5 = (List) this.n.b(interfaceC0513mjArr[12]);
        List list6 = (List) this.o.b(interfaceC0513mjArr[13]);
        Class cls3 = (Class) this.p.b(interfaceC0513mjArr[14]);
        String str2 = (String) this.q.b(interfaceC0513mjArr[15]);
        Integer num2 = (Integer) this.r.b(interfaceC0513mjArr[16]);
        Integer numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        Directory directory = (Directory) this.s.b(interfaceC0513mjArr[17]);
        Class cls4 = (Class) this.t.b(interfaceC0513mjArr[18]);
        Boolean bool7 = (Boolean) this.u.b(interfaceC0513mjArr[19]);
        Boolean boolValueOf7 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
        List list7 = (List) this.v.b(interfaceC0513mjArr[20]);
        Class cls5 = (Class) this.w.b(interfaceC0513mjArr[21]);
        String str3 = (String) this.x.b(interfaceC0513mjArr[22]);
        String str4 = (String) this.y.b(interfaceC0513mjArr[23]);
        StringFormat stringFormat = (StringFormat) this.z.b(interfaceC0513mjArr[24]);
        Boolean bool8 = (Boolean) this.A.b(interfaceC0513mjArr[25]);
        Object objNewInstance = constructor.newInstance(str, boolValueOf, list, numValueOf, list2, list3, boolValueOf2, boolValueOf3, list4, boolValueOf4, boolValueOf5, boolValueOf6, list5, list6, cls3, str2, numValueOf2, directory, cls4, boolValueOf7, list7, cls5, str3, str4, stringFormat, Boolean.valueOf(bool8 != null ? bool8.booleanValue() : false), (Fo) this.B.b(interfaceC0513mjArr[26]), (List) this.C.b(interfaceC0513mjArr[27]), Integer.valueOf(this.a), null);
        Bi.d("CoreConfiguration::class… _defaultsBitFlags, null)", objNewInstance);
        return (Ja) objNewInstance;
    }
}
