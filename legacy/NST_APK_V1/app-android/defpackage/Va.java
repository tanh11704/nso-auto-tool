package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.acra.collector.Collector;
import org.acra.interaction.ReportInteraction;

/* JADX INFO: compiled from: CrashReportDataFactory.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Va {
    public final Context a;
    public final Ja b;
    public final List c;

    /* JADX INFO: compiled from: Comparisons.kt */
    public final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Collector.Order order;
            Collector.Order order2;
            Collector collector = (Collector) t;
            Va.this.getClass();
            try {
                order = collector.getOrder();
            } catch (Exception unused) {
                order = Collector.Order.NORMAL;
            }
            try {
                order2 = ((Collector) t2).getOrder();
            } catch (Exception unused2) {
                order2 = Collector.Order.NORMAL;
            }
            return C0548ni.m(order, order2);
        }
    }

    public Va(Context context, Ja ja, int i) {
        List listA;
        switch (i) {
            case 1:
                Bi.e("context", context);
                Bi.e("config", ja);
                this.a = context;
                this.b = ja;
                this.c = ja.z.j(ja, ReportInteraction.class);
                break;
            default:
                Bi.e("context", context);
                this.a = context;
                this.b = ja;
                ArrayList arrayListJ = ja.z.j(ja, Collector.class);
                a aVar = new a();
                if (arrayListJ.size() <= 1) {
                    listA = C0467l9.V(arrayListJ);
                } else {
                    Object[] array = arrayListJ.toArray(new Object[0]);
                    Bi.e("<this>", array);
                    if (array.length > 1) {
                        Arrays.sort(array, aVar);
                    }
                    listA = C0641q3.A(array);
                }
                this.c = listA;
                break;
        }
    }

    public boolean a(final File file) {
        Bi.e("reportFile", file);
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        List<ReportInteraction> list = this.c;
        ArrayList<Future> arrayList = new ArrayList(C0539n9.S(list));
        for (final ReportInteraction reportInteraction : list) {
            arrayList.add(executorServiceNewCachedThreadPool.submit(new Callable() { // from class: Iq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ReportInteraction reportInteraction2 = reportInteraction;
                    Bi.e("$it", reportInteraction2);
                    Va va = this;
                    Bi.e("this$0", va);
                    File file2 = file;
                    Bi.e("$reportFile", file2);
                    C0101b c0101b = C0101b.a;
                    return Boolean.valueOf(reportInteraction2.performInteraction(va.a, va.b, file2));
                }
            }));
        }
        boolean zBooleanValue = true;
        for (Future future : arrayList) {
            do {
                try {
                    Object obj = future.get();
                    Bi.d("future.get()", obj);
                    zBooleanValue &= ((Boolean) obj).booleanValue();
                } catch (InterruptedException unused) {
                } catch (ExecutionException unused2) {
                }
            } while (!future.isDone());
        }
        return zBooleanValue;
    }
}
