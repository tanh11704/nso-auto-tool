package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Aa {
    public final e a;

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a implements b {
        public final ContentInfo.Builder a;

        public a(ClipData clipData, int i) {
            this.a = new ContentInfo.Builder(clipData, i);
        }

        @Override // Aa.b
        public final void a(Bundle bundle) {
            this.a.setExtras(bundle);
        }

        @Override // Aa.b
        public final void b(Uri uri) {
            this.a.setLinkUri(uri);
        }

        @Override // Aa.b
        public final Aa build() {
            return new Aa(new d(this.a.build()));
        }

        @Override // Aa.b
        public final void c(int i) {
            this.a.setFlags(i);
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public interface b {
        void a(Bundle bundle);

        void b(Uri uri);

        Aa build();

        void c(int i);
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class c implements b {
        public final ClipData a;
        public final int b;
        public int c;
        public Uri d;
        public Bundle e;

        public c(ClipData clipData, int i) {
            this.a = clipData;
            this.b = i;
        }

        @Override // Aa.b
        public final void a(Bundle bundle) {
            this.e = bundle;
        }

        @Override // Aa.b
        public final void b(Uri uri) {
            this.d = uri;
        }

        @Override // Aa.b
        public final Aa build() {
            return new Aa(new f(this));
        }

        @Override // Aa.b
        public final void c(int i) {
            this.c = i;
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class d implements e {
        public final ContentInfo a;

        public d(ContentInfo contentInfo) {
            contentInfo.getClass();
            this.a = C0935ya.b(contentInfo);
        }

        @Override // Aa.e
        public final ClipData a() {
            return this.a.getClip();
        }

        @Override // Aa.e
        public final int b() {
            return this.a.getFlags();
        }

        @Override // Aa.e
        public final ContentInfo c() {
            return this.a;
        }

        @Override // Aa.e
        public final int d() {
            return this.a.getSource();
        }

        public final String toString() {
            return "ContentInfoCompat{" + this.a + "}";
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public interface e {
        ClipData a();

        int b();

        ContentInfo c();

        int d();
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class f implements e {
        public final ClipData a;
        public final int b;
        public final int c;
        public final Uri d;
        public final Bundle e;

        public f(c cVar) {
            ClipData clipData = cVar.a;
            clipData.getClass();
            this.a = clipData;
            int i = cVar.b;
            C0509mf.e(i, 0, 5, "source");
            this.b = i;
            int i2 = cVar.c;
            if ((i2 & 1) == i2) {
                this.c = i2;
                this.d = cVar.d;
                this.e = cVar.e;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }

        @Override // Aa.e
        public final ClipData a() {
            return this.a;
        }

        @Override // Aa.e
        public final int b() {
            return this.c;
        }

        @Override // Aa.e
        public final ContentInfo c() {
            return null;
        }

        @Override // Aa.e
        public final int d() {
            return this.b;
        }

        public final String toString() {
            String strValueOf;
            String str;
            StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
            sb.append(this.a.getDescription());
            sb.append(", source=");
            int i = this.b;
            if (i == 0) {
                strValueOf = "SOURCE_APP";
            } else if (i == 1) {
                strValueOf = "SOURCE_CLIPBOARD";
            } else if (i == 2) {
                strValueOf = "SOURCE_INPUT_METHOD";
            } else if (i == 3) {
                strValueOf = "SOURCE_DRAG_AND_DROP";
            } else if (i != 4) {
                strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
            } else {
                strValueOf = "SOURCE_AUTOFILL";
            }
            sb.append(strValueOf);
            sb.append(", flags=");
            int i2 = this.c;
            sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
            Uri uri = this.d;
            if (uri == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb.append(str);
            return Yt.d(sb, this.e != null ? ", hasExtras" : "", "}");
        }
    }

    public Aa(e eVar) {
        this.a = eVar;
    }

    public final String toString() {
        return this.a.toString();
    }
}
