package androidx.emoji2.text;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import defpackage.AbstractC0471ld;
import defpackage.C0241ex;
import defpackage.C0435kd;
import defpackage.C0509mf;
import defpackage.C0559nt;
import defpackage.C0605p3;
import defpackage.Ol;
import defpackage.Yw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c {
    public static final Object i = new Object();
    public static volatile c j;
    public final ReentrantReadWriteLock a;
    public final C0605p3 b;
    public volatile int c;
    public final Handler d;
    public final b e;
    public final g f;
    public final int g;
    public final androidx.emoji2.text.b h;

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static final class a extends b {
        public volatile androidx.emoji2.text.e b;
        public volatile androidx.emoji2.text.g c;

        /* JADX INFO: renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmojiCompat.java */
        public class C0023a extends h {
            public C0023a() {
            }

            @Override // androidx.emoji2.text.c.h
            public final void a(Throwable th) {
                a.this.a.d(th);
            }

            @Override // androidx.emoji2.text.c.h
            public final void b(androidx.emoji2.text.g gVar) {
                a aVar = a.this;
                aVar.c = gVar;
                aVar.b = new androidx.emoji2.text.e(aVar.c, new i(), aVar.a.h);
                aVar.a.e();
            }
        }

        public a(c cVar) {
            super(cVar);
        }

        @Override // androidx.emoji2.text.c.b
        public final void a() {
            c cVar = this.a;
            try {
                cVar.f.a(new C0023a());
            } catch (Throwable th) {
                cVar.d(th);
            }
        }

        @Override // androidx.emoji2.text.c.b
        public final CharSequence b(CharSequence charSequence, int i, int i2, boolean z) {
            C0241ex c0241ex;
            int iCharCount;
            AbstractC0471ld[] abstractC0471ldArr;
            androidx.emoji2.text.e eVar = this.b;
            eVar.getClass();
            boolean z2 = charSequence instanceof C0559nt;
            if (z2) {
                ((C0559nt) charSequence).a();
            }
            if (!z2) {
                try {
                    c0241ex = charSequence instanceof Spannable ? new C0241ex((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i + (-1), i2 + 1, AbstractC0471ld.class) > i2) ? null : new C0241ex(charSequence);
                } finally {
                    if (z2) {
                        ((C0559nt) charSequence).b();
                    }
                }
            }
            if (c0241ex != null && (abstractC0471ldArr = (AbstractC0471ld[]) c0241ex.c.getSpans(i, i2, AbstractC0471ld.class)) != null && abstractC0471ldArr.length > 0) {
                for (AbstractC0471ld abstractC0471ld : abstractC0471ldArr) {
                    int spanStart = c0241ex.c.getSpanStart(abstractC0471ld);
                    int spanEnd = c0241ex.c.getSpanEnd(abstractC0471ld);
                    if (spanStart != i2) {
                        c0241ex.removeSpan(abstractC0471ld);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            if (i != i2 && i < charSequence.length()) {
                androidx.emoji2.text.e.a aVar = new androidx.emoji2.text.e.a(eVar.b.c);
                C0241ex c0241ex2 = c0241ex;
                int iCodePointAt = Character.codePointAt(charSequence, i);
                int i3 = 0;
                loop1: while (true) {
                    iCharCount = i;
                    while (true) {
                        if (i >= i2 || i3 >= Integer.MAX_VALUE) {
                            break loop1;
                        }
                        int iA = aVar.a(iCodePointAt);
                        if (iA == 1) {
                            iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                            if (iCharCount < i2) {
                                iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                            }
                            i = iCharCount;
                        } else if (iA == 2) {
                            i += Character.charCount(iCodePointAt);
                            if (i < i2) {
                                iCodePointAt = Character.codePointAt(charSequence, i);
                            }
                        } else if (iA != 3) {
                        }
                    }
                    if (z || !eVar.b(charSequence, iCharCount, i, aVar.d.b)) {
                        if (c0241ex2 == null) {
                            c0241ex2 = new C0241ex((Spannable) new SpannableString(charSequence));
                        }
                        C0435kd c0435kd = aVar.d.b;
                        eVar.a.getClass();
                        c0241ex2.setSpan(new Yw(c0435kd), iCharCount, i, 33);
                        i3++;
                    }
                }
                if (aVar.a == 2 && aVar.c.b != null && ((aVar.f > 1 || aVar.c()) && i3 < Integer.MAX_VALUE && (z || !eVar.b(charSequence, iCharCount, i, aVar.c.b)))) {
                    if (c0241ex2 == null) {
                        c0241ex2 = new C0241ex(charSequence);
                    }
                    C0435kd c0435kd2 = aVar.c.b;
                    eVar.a.getClass();
                    c0241ex2.setSpan(new Yw(c0435kd2), iCharCount, i, 33);
                }
                if (c0241ex2 != null) {
                    return c0241ex2.c;
                }
                if (!z2) {
                    return charSequence;
                }
            } else if (!z2) {
                return charSequence;
            }
            return charSequence;
        }

        @Override // androidx.emoji2.text.c.b
        public final void c(EditorInfo editorInfo) {
            Bundle bundle = editorInfo.extras;
            Ol ol = this.c.a;
            int iA = ol.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ol.b.getInt(iA + ol.a) : 0);
            Bundle bundle2 = editorInfo.extras;
            this.a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class AbstractC0024c {
        public final g a;
        public int b = 0;
        public final androidx.emoji2.text.b c = new androidx.emoji2.text.b();

        public AbstractC0024c(g gVar) {
            this.a = gVar;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface d {
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class f implements Runnable {
        public final ArrayList b;
        public final int c;

        public f(List list, int i, Throwable th) {
            C0509mf.g("initCallbacks cannot be null", list);
            this.b = new ArrayList(list);
            this.c = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            if (this.c != 1) {
                while (i < size) {
                    ((e) arrayList.get(i)).a();
                    i++;
                }
            } else {
                while (i < size) {
                    ((e) arrayList.get(i)).b();
                    i++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface g {
        void a(h hVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(androidx.emoji2.text.g gVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class i {
    }

    public c(EmojiCompatInitializer.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        this.f = aVar.a;
        int i2 = aVar.b;
        this.g = i2;
        this.h = aVar.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new C0605p3();
        b bVar = Build.VERSION.SDK_INT < 19 ? new b(this) : new a(this);
        this.e = bVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            bVar.a();
        }
    }

    public static c a() {
        c cVar;
        synchronized (i) {
            cVar = j;
            C0509mf.i("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", cVar != null);
        }
        return cVar;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        C0509mf.i("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.g == 1);
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            this.e.a();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new f(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new f(arrayList, this.c, null));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence f(CharSequence charSequence, int i2, int i3) {
        C0509mf.i("Not initialized yet", b() == 1);
        if (i2 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        C0509mf.c("start should be <= than end", i2 <= i3);
        if (charSequence == null) {
            return null;
        }
        C0509mf.c("start should be < than charSequence length", i2 <= charSequence.length());
        C0509mf.c("end should be < than charSequence length", i3 <= charSequence.length());
        return (charSequence.length() == 0 || i2 == i3) ? charSequence : this.e.b(charSequence, i2, i3, false);
    }

    public final void g(e eVar) {
        C0509mf.g("initCallback cannot be null", eVar);
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new f(Arrays.asList(eVar), this.c, null));
            } else {
                this.b.add(eVar);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class e {
        public void a() {
        }

        public void b() {
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class b {
        public final c a;

        public b(c cVar) {
            this.a = cVar;
        }

        public void a() {
            this.a.e();
        }

        public void c(EditorInfo editorInfo) {
        }

        public CharSequence b(CharSequence charSequence, int i, int i2, boolean z) {
            return charSequence;
        }
    }
}
