package javax.microedition.pim;

import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface PIMList {
    public static final String UNCATEGORIZED = null;

    void addCategory(String str);

    void close();

    void deleteCategory(String str, boolean z);

    String getArrayElementLabel(int i, int i2);

    String getAttributeLabel(int i);

    String[] getCategories();

    int getFieldDataType(int i);

    String getFieldLabel(int i);

    String getName();

    int[] getSupportedArrayElements(int i);

    int[] getSupportedAttributes(int i);

    int[] getSupportedFields();

    boolean isCategory(String str);

    boolean isSupportedArrayElement(int i, int i2);

    boolean isSupportedAttribute(int i, int i2);

    boolean isSupportedField(int i);

    Enumeration items();

    Enumeration items(String str);

    Enumeration items(PIMItem pIMItem);

    Enumeration itemsByCategory(String str);

    int maxCategories();

    int maxValues(int i);

    void renameCategory(String str, String str2);

    int stringArraySize(int i);
}
