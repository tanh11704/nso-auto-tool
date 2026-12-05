package defpackage;

import android.os.Build;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: renamed from: md, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0507md {
    public final b a;

    /* JADX INFO: renamed from: md$a */
    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class a extends b {
        public final TextView a;
        public final C0365id b;
        public boolean c = true;

        public a(TextView textView) {
            this.a = textView;
            this.b = new C0365id(textView);
        }

        @Override // defpackage.C0507md.b
        public final InputFilter[] a(InputFilter[] inputFilterArr) {
            if (!this.c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i = 0; i < inputFilterArr.length; i++) {
                    InputFilter inputFilter = inputFilterArr[i];
                    if (inputFilter instanceof C0365id) {
                        sparseArray.put(i, inputFilter);
                    }
                }
                if (sparseArray.size() == 0) {
                    return inputFilterArr;
                }
                int length = inputFilterArr.length;
                InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (sparseArray.indexOfKey(i3) < 0) {
                        inputFilterArr2[i2] = inputFilterArr[i3];
                        i2++;
                    }
                }
                return inputFilterArr2;
            }
            int length2 = inputFilterArr.length;
            int i4 = 0;
            while (true) {
                C0365id c0365id = this.b;
                if (i4 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = c0365id;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i4] == c0365id) {
                    return inputFilterArr;
                }
                i4++;
            }
        }

        @Override // defpackage.C0507md.b
        public final boolean b() {
            return this.c;
        }

        @Override // defpackage.C0507md.b
        public final void c(boolean z) {
            if (z) {
                TextView textView = this.a;
                textView.setTransformationMethod(e(textView.getTransformationMethod()));
            }
        }

        @Override // defpackage.C0507md.b
        public final void d(boolean z) {
            this.c = z;
            TextView textView = this.a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
            textView.setFilters(a(textView.getFilters()));
        }

        @Override // defpackage.C0507md.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            if (this.c) {
                return ((transformationMethod instanceof C0579od) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C0579od(transformationMethod);
            }
            return transformationMethod instanceof C0579od ? ((C0579od) transformationMethod).a : transformationMethod;
        }
    }

    /* JADX INFO: renamed from: md$c */
    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class c extends b {
        public final a a;

        public c(TextView textView) {
            this.a = new a(textView);
        }

        @Override // defpackage.C0507md.b
        public final InputFilter[] a(InputFilter[] inputFilterArr) {
            return (androidx.emoji2.text.c.j != null) ^ true ? inputFilterArr : this.a.a(inputFilterArr);
        }

        @Override // defpackage.C0507md.b
        public final boolean b() {
            return this.a.c;
        }

        @Override // defpackage.C0507md.b
        public final void c(boolean z) {
            if (!(androidx.emoji2.text.c.j != null)) {
                return;
            }
            this.a.c(z);
        }

        @Override // defpackage.C0507md.b
        public final void d(boolean z) {
            boolean z2 = !(androidx.emoji2.text.c.j != null);
            a aVar = this.a;
            if (z2) {
                aVar.c = z;
            } else {
                aVar.d(z);
            }
        }

        @Override // defpackage.C0507md.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            return (androidx.emoji2.text.c.j != null) ^ true ? transformationMethod : this.a.e(transformationMethod);
        }
    }

    public C0507md(TextView textView) {
        C0509mf.g("textView cannot be null", textView);
        if (Build.VERSION.SDK_INT < 19) {
            this.a = new b();
        } else {
            this.a = new c(textView);
        }
    }

    /* JADX INFO: renamed from: md$b */
    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    public static class b {
        public boolean b() {
            return false;
        }

        public InputFilter[] a(InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public void c(boolean z) {
        }

        public void d(boolean z) {
        }

        public TransformationMethod e(TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }
}
