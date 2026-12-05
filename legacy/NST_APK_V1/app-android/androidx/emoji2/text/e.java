package androidx.emoji2.text;

import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import defpackage.AbstractC0471ld;
import defpackage.C0435kd;
import defpackage.C0554no;
import defpackage.C0626po;
import defpackage.Nl;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class e {
    public final c.i a;
    public final g b;
    public final c.d c;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    public static final class a {
        public int a = 1;
        public final g.a b;
        public g.a c;
        public g.a d;
        public int e;
        public int f;

        public a(g.a aVar) {
            this.b = aVar;
            this.c = aVar;
        }

        public final int a(int i) {
            SparseArray<g.a> sparseArray = this.c.a;
            g.a aVar = sparseArray == null ? null : sparseArray.get(i);
            int i2 = 1;
            if (this.a == 2) {
                if (aVar != null) {
                    this.c = aVar;
                    this.f++;
                } else if (i == 65038) {
                    b();
                } else if (i != 65039) {
                    g.a aVar2 = this.c;
                    if (aVar2.b != null) {
                        if (this.f != 1) {
                            this.d = aVar2;
                            b();
                        } else if (c()) {
                            this.d = this.c;
                            b();
                        } else {
                            b();
                        }
                        i2 = 3;
                    } else {
                        b();
                    }
                }
                i2 = 2;
            } else if (aVar == null) {
                b();
            } else {
                this.a = 2;
                this.c = aVar;
                this.f = 1;
                i2 = 2;
            }
            this.e = i;
            return i2;
        }

        public final void b() {
            this.a = 1;
            this.c = this.b;
            this.f = 0;
        }

        public final boolean c() {
            Nl nlC = this.c.b.c();
            int iA = nlC.a(6);
            return !(iA == 0 || nlC.b.get(iA + nlC.a) == 0) || this.e == 65039;
        }
    }

    public e(g gVar, c.i iVar, c.d dVar) {
        this.a = iVar;
        this.b = gVar;
        this.c = dVar;
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z) {
        AbstractC0471ld[] abstractC0471ldArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (abstractC0471ldArr = (AbstractC0471ld[]) editable.getSpans(selectionStart, selectionEnd, AbstractC0471ld.class)) != null && abstractC0471ldArr.length > 0) {
            for (AbstractC0471ld abstractC0471ld : abstractC0471ldArr) {
                int spanStart = editable.getSpanStart(abstractC0471ld);
                int spanEnd = editable.getSpanEnd(abstractC0471ld);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public final boolean b(CharSequence charSequence, int i, int i2, C0435kd c0435kd) {
        boolean zA;
        if (c0435kd.c == 0) {
            c.d dVar = this.c;
            Nl nlC = c0435kd.c();
            int iA = nlC.a(8);
            short s = iA != 0 ? nlC.b.getShort(iA + nlC.a) : (short) 0;
            b bVar = (b) dVar;
            bVar.getClass();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 23 || s <= i3) {
                ThreadLocal<StringBuilder> threadLocal = b.b;
                if (threadLocal.get() == null) {
                    threadLocal.set(new StringBuilder());
                }
                StringBuilder sb = threadLocal.get();
                sb.setLength(0);
                while (i < i2) {
                    sb.append(charSequence.charAt(i));
                    i++;
                }
                TextPaint textPaint = bVar.a;
                String string = sb.toString();
                ThreadLocal<C0626po<Rect, Rect>> threadLocal2 = C0554no.a;
                if (Build.VERSION.SDK_INT >= 23) {
                    zA = C0554no.a.a(textPaint, string);
                } else {
                    int length = string.length();
                    if (length == 1 && Character.isWhitespace(string.charAt(0))) {
                        zA = true;
                    } else {
                        float fMeasureText = textPaint.measureText("\udfffd");
                        float fMeasureText2 = textPaint.measureText("m");
                        float fMeasureText3 = textPaint.measureText(string);
                        float fMeasureText4 = 0.0f;
                        if (fMeasureText3 != 0.0f) {
                            if (string.codePointCount(0, string.length()) > 1) {
                                if (fMeasureText3 <= fMeasureText2 * 2.0f) {
                                    int i4 = 0;
                                    while (i4 < length) {
                                        int iCharCount = Character.charCount(string.codePointAt(i4)) + i4;
                                        fMeasureText4 += textPaint.measureText(string, i4, iCharCount);
                                        i4 = iCharCount;
                                    }
                                    if (fMeasureText3 >= fMeasureText4) {
                                    }
                                }
                                zA = false;
                            }
                            if (fMeasureText3 != fMeasureText) {
                                zA = true;
                            } else {
                                ThreadLocal<C0626po<Rect, Rect>> threadLocal3 = C0554no.a;
                                C0626po<Rect, Rect> c0626po = threadLocal3.get();
                                if (c0626po == null) {
                                    c0626po = new C0626po<>(new Rect(), new Rect());
                                    threadLocal3.set(c0626po);
                                } else {
                                    c0626po.a.setEmpty();
                                    c0626po.b.setEmpty();
                                }
                                Rect rect = c0626po.a;
                                textPaint.getTextBounds("\udfffd", 0, 2, rect);
                                Rect rect2 = c0626po.b;
                                textPaint.getTextBounds(string, 0, length, rect2);
                                zA = !rect.equals(rect2);
                            }
                        } else {
                            zA = false;
                        }
                    }
                }
            } else {
                zA = false;
            }
            c0435kd.c = zA ? 2 : 1;
        }
        return c0435kd.c == 2;
    }
}
