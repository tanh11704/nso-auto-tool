package javax.microedition.pim;

import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ToDoList extends PIMList {
    ToDo createToDo();

    ToDo importToDo(ToDo toDo);

    Enumeration items(int i, long j, long j2);

    void removeToDo(ToDo toDo);
}
