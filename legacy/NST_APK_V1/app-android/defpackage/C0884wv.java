package defpackage;

/* JADX INFO: renamed from: wv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0884wv {
    public static final d a = new d(null, false);
    public static final d b = new d(null, true);
    public static final d c;
    public static final d d;

    /* JADX INFO: renamed from: wv$a */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class a implements b {
        public static final a a = new a();

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        @Override // defpackage.C0884wv.b
        public final int a(CharSequence charSequence, int i) {
            int i2 = 2;
            for (int i3 = 0; i3 < i && i2 == 2; i3++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                d dVar = C0884wv.a;
                if (directionality == 0) {
                    i2 = 1;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i2 = 1;
                            break;
                        case 16:
                        case 17:
                            i2 = 0;
                            break;
                        default:
                            i2 = 2;
                            break;
                    }
                } else {
                    i2 = 0;
                }
            }
            return i2;
        }
    }

    /* JADX INFO: renamed from: wv$b */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public interface b {
        int a(CharSequence charSequence, int i);
    }

    /* JADX INFO: renamed from: wv$c */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static abstract class c implements InterfaceC0848vv {
        public final b a;

        public c(b bVar) {
            this.a = bVar;
        }

        public abstract boolean a();

        public final boolean b(CharSequence charSequence, int i) {
            if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
                throw new IllegalArgumentException();
            }
            b bVar = this.a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: wv$d */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    public static class d extends c {
        public final boolean b;

        public d(b bVar, boolean z) {
            super(bVar);
            this.b = z;
        }

        @Override // defpackage.C0884wv.c
        public final boolean a() {
            return this.b;
        }
    }

    static {
        a aVar = a.a;
        c = new d(aVar, false);
        d = new d(aVar, true);
    }
}
