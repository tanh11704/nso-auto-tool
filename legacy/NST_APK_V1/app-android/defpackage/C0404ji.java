package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: ji, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0404ji {
    public final c a;

    /* JADX INFO: renamed from: ji$c */
    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    public interface c {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    public C0404ji(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    /* JADX INFO: renamed from: ji$a */
    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    public static final class a implements c {
        public final InputContentInfo a;

        public a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // defpackage.C0404ji.c
        public final Object a() {
            return this.a;
        }

        @Override // defpackage.C0404ji.c
        public final Uri b() {
            return this.a.getContentUri();
        }

        @Override // defpackage.C0404ji.c
        public final void c() {
            this.a.requestPermission();
        }

        @Override // defpackage.C0404ji.c
        public final Uri d() {
            return this.a.getLinkUri();
        }

        @Override // defpackage.C0404ji.c
        public final ClipDescription getDescription() {
            return this.a.getDescription();
        }

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public C0404ji(a aVar) {
        this.a = aVar;
    }

    /* JADX INFO: renamed from: ji$b */
    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    public static final class b implements c {
        public final Uri a;
        public final ClipDescription b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // defpackage.C0404ji.c
        public final Object a() {
            return null;
        }

        @Override // defpackage.C0404ji.c
        public final Uri b() {
            return this.a;
        }

        @Override // defpackage.C0404ji.c
        public final Uri d() {
            return this.c;
        }

        @Override // defpackage.C0404ji.c
        public final ClipDescription getDescription() {
            return this.b;
        }

        @Override // defpackage.C0404ji.c
        public final void c() {
        }
    }
}
