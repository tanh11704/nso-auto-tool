package defpackage;

import java.io.Serializable;
import java.util.List;
import javax.microedition.pim.RepeatRule;
import org.acra.ReportField;
import org.acra.attachment.DefaultAttachmentProvider;
import org.acra.data.StringFormat;
import org.acra.file.Directory;

/* JADX INFO: compiled from: CoreConfiguration.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ja implements Serializable, InterfaceC0254fa {
    public final List<InterfaceC0254fa> A;
    public final String b;
    public final boolean c;
    public final List<String> d;
    public final int e;
    public final List<String> f;
    public final List<ReportField> g;
    public final boolean h;
    public final boolean i;
    public final List<String> j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final List<String> n;
    public final List<String> o;
    public final Class<?> p;
    public final String q;
    public final int r;
    public final Directory s;
    public final Class<? extends InterfaceC0343hr> t;
    public final boolean u;
    public final List<String> v;
    public final String w;
    public final String x;
    public final boolean y;
    public final Fo z;

    public Ja() {
        this(null, false, null, 0, null, null, false, false, null, false, false, false, null, null, null, null, 0, null, null, false, null, null, null, null, null, false, null, null, 268435455, null);
    }

    @Override // defpackage.InterfaceC0254fa
    public final boolean g() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Ja(String str, boolean z, List<String> list, int i, List<String> list2, List<? extends ReportField> list3, boolean z2, boolean z3, List<String> list4, boolean z4, boolean z5, boolean z6, List<String> list5, List<String> list6, Class<?> cls, String str2, int i2, Directory directory, Class<? extends InterfaceC0343hr> cls2, boolean z7, List<String> list7, Class<Object> cls3, String str3, String str4, StringFormat stringFormat, boolean z8, Fo fo, List<? extends InterfaceC0254fa> list8) {
        Bi.e("additionalDropBoxTags", list);
        Bi.e("logcatArguments", list2);
        Bi.e("reportContent", list3);
        Bi.e("additionalSharedPreferences", list4);
        Bi.e("excludeMatchingSharedPreferencesKeys", list5);
        Bi.e("excludeMatchingSettingsKeys", list6);
        Bi.e("applicationLogFile", str2);
        Bi.e("applicationLogFileDir", directory);
        Bi.e("retryPolicyClass", cls2);
        Bi.e("attachmentUris", list7);
        Bi.e("attachmentUriProvider", cls3);
        Bi.e("reportFormat", stringFormat);
        Bi.e("pluginLoader", fo);
        Bi.e("pluginConfigurations", list8);
        this.b = str;
        this.c = z;
        this.d = list;
        this.e = i;
        this.f = list2;
        this.g = list3;
        this.h = z2;
        this.i = z3;
        this.j = list4;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = list5;
        this.o = list6;
        this.p = cls;
        this.q = str2;
        this.r = i2;
        this.s = directory;
        this.t = cls2;
        this.u = z7;
        this.v = list7;
        this.w = str3;
        this.x = str4;
        this.y = z8;
        this.z = fo;
        this.A = list8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Ja(String str, boolean z, List list, int i, List list2, List list3, boolean z2, boolean z3, List list4, boolean z4, boolean z5, boolean z6, List list5, List list6, Class cls, String str2, int i2, Directory directory, Class cls2, boolean z7, List list7, Class cls3, String str3, String str4, StringFormat stringFormat, boolean z8, Fo fo, List list8, int i3, C0684rb c0684rb) {
        String str5 = (i3 & 1) != 0 ? null : str;
        boolean z9 = (i3 & 2) != 0 ? false : z;
        int i4 = i3 & 4;
        C0830vd c0830vd = C0830vd.b;
        this(str5, z9, i4 != 0 ? c0830vd : list, (i3 & 8) != 0 ? 5 : i, (i3 & 16) != 0 ? C0503m9.R("-t", "100", "-v", "time") : list2, (i3 & 32) != 0 ? C0467l9.V(C0136c.b) : list3, (i3 & 64) != 0 ? true : z2, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? c0830vd : list4, (i3 & 512) != 0 ? true : z4, (i3 & 1024) != 0 ? false : z5, (i3 & 2048) != 0 ? true : z6, (i3 & 4096) != 0 ? c0830vd : list5, (i3 & 8192) != 0 ? c0830vd : list6, (i3 & 16384) != 0 ? null : cls, (i3 & RepeatRule.MONDAY) != 0 ? "" : str2, (i3 & 65536) != 0 ? 100 : i2, (i3 & 131072) != 0 ? Directory.FILES_LEGACY : directory, (i3 & 262144) != 0 ? C0828vb.class : cls2, (i3 & 524288) != 0 ? false : z7, (i3 & 1048576) != 0 ? c0830vd : list7, (i3 & 2097152) != 0 ? DefaultAttachmentProvider.class : cls3, (i3 & 4194304) != 0 ? null : str3, (i3 & 8388608) != 0 ? null : str4, (i3 & 16777216) != 0 ? StringFormat.JSON : stringFormat, (i3 & 33554432) != 0 ? true : z8, (i3 & 67108864) != 0 ? new C0379is() : fo, (i3 & RepeatRule.NOVEMBER) != 0 ? c0830vd : list8);
    }
}
