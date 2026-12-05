package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.Excluder;
import defpackage.C0078aj;
import defpackage.C0227ej;
import defpackage.C0370ij;
import defpackage.C0791ua;
import defpackage.Id;
import defpackage.InterfaceC0419jx;
import defpackage.InterfaceC0580oe;
import defpackage.InterfaceC0804un;
import defpackage.Lw;
import defpackage.Os;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ReflectiveTypeAdapterFactory implements Lw {
    public final C0791ua b;
    public final InterfaceC0580oe c;
    public final Excluder d;
    public final JsonAdapterAnnotationTypeAdapterFactory e;

    public static final class Adapter<T> extends TypeAdapter<T> {
        public final InterfaceC0804un<T> a;
        public final Map<String, a> b;

        public Adapter(InterfaceC0804un interfaceC0804un, LinkedHashMap linkedHashMap) {
            this.a = interfaceC0804un;
            this.b = linkedHashMap;
        }

        @Override // com.google.gson.TypeAdapter
        public final T read(C0227ej c0227ej) throws IOException {
            if (c0227ej.W() == 9) {
                c0227ej.S();
                return null;
            }
            T tK = this.a.k();
            try {
                c0227ej.o();
                while (c0227ej.J()) {
                    a aVar = this.b.get(c0227ej.Q());
                    if (aVar == null || !aVar.c) {
                        c0227ej.b0();
                    } else {
                        aVar.a(c0227ej, tK);
                    }
                }
                c0227ej.v();
                return tK;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new C0078aj(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(C0370ij c0370ij, T t) throws IOException {
            if (t == null) {
                c0370ij.E();
                return;
            }
            c0370ij.q();
            try {
                for (a aVar : this.b.values()) {
                    if (aVar.c(t)) {
                        c0370ij.x(aVar.a);
                        aVar.b(c0370ij, t);
                    }
                }
                c0370ij.v();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static abstract class a {
        public final String a;
        public final boolean b;
        public final boolean c;

        public a(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public abstract void a(C0227ej c0227ej, Object obj);

        public abstract void b(C0370ij c0370ij, Object obj);

        public abstract boolean c(Object obj);
    }

    public ReflectiveTypeAdapterFactory(C0791ua c0791ua, InterfaceC0580oe interfaceC0580oe, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.b = c0791ua;
        this.c = interfaceC0580oe;
        this.d = excluder;
        this.e = jsonAdapterAnnotationTypeAdapterFactory;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // defpackage.Lw
    public final <T> com.google.gson.TypeAdapter<T> a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r35v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:39:0x0088->B:49:?, LOOP_END, SYNTHETIC] */
    public final boolean b(Field field, boolean z) {
        List<Id> list;
        Iterator<Id> it;
        Class<?> type;
        Class<?> type2 = field.getType();
        Excluder excluder = this.d;
        if (!excluder.b(type2) && !excluder.c(type2, z) && (field.getModifiers() & excluder.c) == 0) {
            if (excluder.b != -1.0d) {
                Os os = (Os) field.getAnnotation(Os.class);
                InterfaceC0419jx interfaceC0419jx = (InterfaceC0419jx) field.getAnnotation(InterfaceC0419jx.class);
                double d = excluder.b;
                if ((os == null || os.value() <= d) && (interfaceC0419jx == null || interfaceC0419jx.value() > d)) {
                    if (!field.isSynthetic()) {
                        if (!excluder.d) {
                            type = field.getType();
                            if (type.isMemberClass() || (type.getModifiers() & 8) != 0) {
                                if (!Excluder.d(field.getType())) {
                                    if (z) {
                                        list = excluder.e;
                                    } else {
                                        list = excluder.f;
                                    }
                                    if (!list.isEmpty()) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (it.next().b()) {
                                            }
                                        }
                                    }
                                    return true;
                                }
                            }
                        } else if (!Excluder.d(field.getType())) {
                            if (z) {
                                list = excluder.e;
                            } else {
                                list = excluder.f;
                            }
                            if (!list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().b()) {
                                    }
                                }
                            }
                            return true;
                        }
                    }
                }
            } else if (!field.isSynthetic()) {
                if (!excluder.d) {
                    type = field.getType();
                    if (type.isMemberClass()) {
                        if (!Excluder.d(field.getType())) {
                            if (z) {
                                list = excluder.e;
                            } else {
                                list = excluder.f;
                            }
                            if (!list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().b()) {
                                    }
                                }
                            }
                            return true;
                        }
                    } else if (!Excluder.d(field.getType())) {
                        if (z) {
                            list = excluder.e;
                        } else {
                            list = excluder.f;
                        }
                        if (!list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next().b()) {
                                }
                            }
                        }
                        return true;
                    }
                } else if (!Excluder.d(field.getType())) {
                    if (z) {
                        list = excluder.e;
                    } else {
                        list = excluder.f;
                    }
                    if (!list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (it.next().b()) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
