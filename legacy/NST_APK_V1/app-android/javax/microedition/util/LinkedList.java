package javax.microedition.util;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LinkedList<E> {
    private final LinkedEntry<E> head;
    private final ArrayStack<LinkedEntry<E>> pool = new ArrayStack<>();
    private final LinkedEntry<E> tail;

    public LinkedList() {
        LinkedEntry<E> linkedEntry = new LinkedEntry<>();
        this.head = linkedEntry;
        LinkedEntry<E> linkedEntry2 = new LinkedEntry<>();
        this.tail = linkedEntry2;
        linkedEntry.insertBefore(linkedEntry2);
    }

    public void addLast(E e) {
        getEntryInstance(e).insertBefore(this.tail);
    }

    public void clear() {
        this.head.remove();
        this.tail.remove();
        this.head.insertBefore(this.tail);
    }

    public LinkedEntry<E> firstEntry() {
        return this.head.nextEntry();
    }

    public LinkedEntry<E> getEntryInstance(E e) {
        LinkedEntry<E> linkedEntryPop = this.pool.pop();
        if (linkedEntryPop == null) {
            linkedEntryPop = new LinkedEntry<>();
        }
        linkedEntryPop.setElement(e);
        return linkedEntryPop;
    }

    public E getFirst() {
        return this.head.nextEntry().getElement();
    }

    public E getLast() {
        return this.tail.prevEntry().getElement();
    }

    public boolean isEmpty() {
        return this.head.nextEntry() == this.tail;
    }

    public LinkedEntry<E> lastEntry() {
        return this.tail.prevEntry();
    }

    public E recycleEntry(LinkedEntry<E> linkedEntry) {
        E element = linkedEntry.getElement();
        linkedEntry.remove();
        linkedEntry.setElement(null);
        this.pool.push(linkedEntry);
        return element;
    }

    public E removeFirst() {
        LinkedEntry<E> linkedEntryNextEntry = this.head.nextEntry();
        if (linkedEntryNextEntry != this.tail) {
            return recycleEntry(linkedEntryNextEntry);
        }
        return null;
    }
}
