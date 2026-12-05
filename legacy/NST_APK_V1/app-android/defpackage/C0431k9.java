package defpackage;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: k9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectSpliterators.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0431k9 implements Spliterator<Object> {
    public final /* synthetic */ Spliterator a;
    public final /* synthetic */ Function b;

    public C0431k9(Spliterator spliterator, C0816v c0816v) {
        this.a = spliterator;
        this.b = c0816v;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.a.characteristics() & (-262);
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.a.estimateSize();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [i9] */
    @Override // java.util.Spliterator
    public final void forEachRemaining(final Consumer<? super Object> consumer) {
        Spliterator spliterator = this.a;
        final C0816v c0816v = (C0816v) this.b;
        spliterator.forEachRemaining(new Consumer() { // from class: i9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                consumer.accept(((C0816v) c0816v).apply(obj));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [j9] */
    @Override // java.util.Spliterator
    public final boolean tryAdvance(final Consumer<? super Object> consumer) {
        Spliterator spliterator = this.a;
        final C0816v c0816v = (C0816v) this.b;
        return spliterator.tryAdvance(new Consumer() { // from class: j9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                consumer.accept(((C0816v) c0816v).apply(obj));
            }
        });
    }

    @Override // java.util.Spliterator
    @CheckForNull
    public final Spliterator<Object> trySplit() {
        Spliterator spliteratorTrySplit = this.a.trySplit();
        if (spliteratorTrySplit != null) {
            return new C0431k9(spliteratorTrySplit, (C0816v) this.b);
        }
        return null;
    }
}
