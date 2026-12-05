package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ut extends AbstractC0657qj implements InterfaceC0367ig<CharSequence, Integer, C0590oo<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ List<String> b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ut(List<String> list, boolean z) {
        super(2);
        this.b = list;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d6 A[EDGE_INSN: B:54:0x00d6->B:55:0x00d7 BREAK  A[LOOP:0: B:26:0x006a->B:37:0x009d]] */
    @Override // defpackage.InterfaceC0367ig
    public final C0590oo<? extends Integer, ? extends Integer> a(CharSequence charSequence, Integer num) {
        Object next;
        C0590oo c0590oo;
        String str;
        Object next2;
        String str2;
        CharSequence charSequence2 = charSequence;
        int iIntValue = num.intValue();
        Bi.e("$this$$receiver", charSequence2);
        List<String> list = this.b;
        boolean z = this.c;
        if (z || list.size() != 1) {
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            C0943yi c0943yi = new C0943yi(iIntValue, charSequence2.length());
            boolean z2 = charSequence2 instanceof String;
            int i = c0943yi.d;
            int i2 = c0943yi.c;
            if (!z2) {
                if ((i > 0 && iIntValue <= i2) || (i < 0 && i2 <= iIntValue)) {
                    while (true) {
                        Iterator<T> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            str = (String) next;
                        } while (!Vt.Q(str, charSequence2, iIntValue, str.length(), z));
                        String str3 = (String) next;
                        if (str3 == null) {
                            if (iIntValue == i2) {
                                c0590oo = null;
                                break;
                            }
                            iIntValue += i;
                        } else {
                            c0590oo = new C0590oo(Integer.valueOf(iIntValue), str3);
                            break;
                        }
                    }
                } else {
                    c0590oo = null;
                    break;
                }
            } else if ((i > 0 && iIntValue <= i2) || (i < 0 && i2 <= iIntValue)) {
                while (true) {
                    Iterator<T> it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        str2 = (String) next2;
                    } while (!Vt.P(0, iIntValue, str2.length(), str2, (String) charSequence2, z));
                    String str4 = (String) next2;
                    if (str4 == null) {
                        if (iIntValue == i2) {
                            c0590oo = null;
                            break;
                        }
                        iIntValue += i;
                    } else {
                        c0590oo = new C0590oo(Integer.valueOf(iIntValue), str4);
                        break;
                    }
                }
            } else {
                c0590oo = null;
                break;
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = list.get(0);
            int iO = Vt.O(charSequence2, str5, iIntValue, false, 4);
            if (iO < 0) {
                c0590oo = null;
                break;
            }
            c0590oo = new C0590oo(Integer.valueOf(iO), str5);
        }
        if (c0590oo == null) {
            return null;
        }
        return new C0590oo<>(c0590oo.b, Integer.valueOf(((String) c0590oo.c).length()));
    }
}
