package javax.microedition.location;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class HelperEnumeration implements Enumeration {
    private int count = 0;
    private Object[] elements;

    public HelperEnumeration(Object[] objArr) {
        this.elements = objArr;
    }

    @Override // java.util.Enumeration
    public synchronized boolean hasMoreElements() {
        Object[] objArr;
        objArr = this.elements;
        return objArr != null && this.count < objArr.length;
    }

    @Override // java.util.Enumeration
    public synchronized Object nextElement() {
        int i;
        Object[] objArr;
        i = this.count;
        objArr = this.elements;
        if (i >= objArr.length) {
            throw new NoSuchElementException();
        }
        this.count = i + 1;
        return objArr[i];
    }
}
