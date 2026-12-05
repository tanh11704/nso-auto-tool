package org.microemu.cldc.socket.proxy;

import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class MidletTabs {
    private static final String MANIFEST_NAME = "converted.dex.conf";

    public static final class Tab {
        public final int index;
        public final String name;
        public final String prefix;

        public Tab(int i, String str, String str2) {
            this.index = i;
            this.name = str;
            this.prefix = str2;
        }
    }

    private MidletTabs() {
    }

    private static String prefixOf(String str) {
        int iLastIndexOf;
        return (str != null && (iLastIndexOf = str.lastIndexOf(46)) >= 0) ? str.substring(0, iLastIndexOf) : "";
    }

    public static List<Tab> read(String str) {
        BufferedReader bufferedReader;
        Object th;
        String strTrim;
        String strTrim2;
        ArrayList arrayList = new ArrayList();
        if (str == null || str.isEmpty()) {
            return arrayList;
        }
        File file = new File(str, MANIFEST_NAME);
        if (!file.exists()) {
            return arrayList;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    TreeMap treeMap = new TreeMap();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        int iIndexOf = line.indexOf(58);
                        if (iIndexOf > 0) {
                            try {
                                int i = Integer.parseInt(line.substring(0, iIndexOf).trim());
                                String strTrim3 = line.substring(iIndexOf + 1).trim();
                                if (strTrim3.indexOf(44) >= 0) {
                                    treeMap.put(Integer.valueOf(i), strTrim3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    Iterator it = treeMap.entrySet().iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        i2++;
                        String[] strArrSplit = ((String) ((Map.Entry) it.next()).getValue()).split(",");
                        if (strArrSplit.length > 0) {
                            strTrim = strArrSplit[0].trim();
                        } else {
                            strTrim = "Tab " + i2;
                        }
                        if (strArrSplit.length >= 3) {
                            strTrim2 = strArrSplit[2].trim();
                        } else {
                            strTrim2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1].trim() : "";
                        }
                        arrayList.add(new Tab(i2, strTrim, prefixOf(strTrim2)));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Log.w("MidletTabs", "read fail: " + th);
                        return arrayList;
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
        return arrayList;
    }
}
