package javax.microedition.util;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LinkedEntry<E> {
    private E element;
    private LinkedEntry<E> next;
    private LinkedEntry<E> prev;

    private void updateLinks() {
        LinkedEntry<E> linkedEntry = this.prev;
        if (linkedEntry != null) {
            linkedEntry.next = this;
        }
        LinkedEntry<E> linkedEntry2 = this.next;
        if (linkedEntry2 != null) {
            linkedEntry2.prev = this;
        }
    }

    public E getElement() {
        return this.element;
    }

    public void insertBefore(LinkedEntry<E> linkedEntry) {
        remove();
        this.prev = linkedEntry.prev;
        this.next = linkedEntry;
        updateLinks();
    }

    public LinkedEntry<E> nextEntry() {
        return this.next;
    }

    public LinkedEntry<E> prevEntry() {
        return this.prev;
    }

    public void remove() {
        LinkedEntry<E> linkedEntry = this.prev;
        if (linkedEntry != null) {
            linkedEntry.next = this.next;
        }
        LinkedEntry<E> linkedEntry2 = this.next;
        if (linkedEntry2 != null) {
            linkedEntry2.prev = linkedEntry;
        }
        this.prev = null;
        this.next = null;
    }

    public void setElement(E e) {
        this.element = e;
    }
}
