package javax.microedition.util;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ArrayStack<E> {
    public static final int DELTA = 100;
    private Object[] data;
    private int index;

    public ArrayStack() {
        clear();
    }

    public synchronized void clear() {
        this.data = new Object[0];
        this.index = -1;
    }

    public synchronized E pop() {
        int i = this.index;
        if (i < 0) {
            return null;
        }
        Object[] objArr = this.data;
        this.index = i - 1;
        return (E) objArr[i];
    }

    public synchronized void push(E e) {
        try {
            int i = this.index;
            Object[] objArr = this.data;
            if (i >= objArr.length - 1) {
                Object[] objArr2 = new Object[objArr.length + 100];
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                this.data = objArr2;
            }
            Object[] objArr3 = this.data;
            int i2 = this.index + 1;
            this.index = i2;
            objArr3[i2] = e;
        } catch (Throwable th) {
            throw th;
        }
    }
}
