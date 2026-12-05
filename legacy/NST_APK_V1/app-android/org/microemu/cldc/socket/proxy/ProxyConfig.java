package org.microemu.cldc.socket.proxy;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import javax.microedition.sensor.SensorInfo;
import javax.microedition.util.ContextHolder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.microemu.cldc.socket.proxy.ProxyConfig;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ProxyConfig {
    private static final String FILE_NAME = "proxy_config.json";
    private static final char KEY_SEPARATOR = 31;
    private static final int SCHEMA_VERSION = 2;
    private static final String SCREEN_SCOPE = "@screen";
    private static final String TAG = "ProxyConfig";
    private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: Qp
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return ProxyConfig.lambda$static$0(runnable);
        }
    });
    private static Context appContext;
    private static ProxyConfig instance;
    private volatile boolean loadFailed;
    private final List<ProxyInfo> proxies = new ArrayList();
    private final Map<String, Integer> routeAssign = new HashMap();
    private final Map<String, Integer> legacyTabAssign = new HashMap();
    private int nextId = 1;

    public static final class ParsedProxy {
        String host;
        String pass;
        int port;
        String user;

        private ParsedProxy() {
            this.user = "";
            this.pass = "";
        }
    }

    public static final class ProxyRoute {
        public final String error;
        public final ProxyInfo proxy;
        public final boolean proxyRequired;

        public static ProxyRoute direct() {
            return new ProxyRoute(false, null, null);
        }

        private ProxyRoute(boolean z, ProxyInfo proxyInfo, String str) {
            this.proxyRequired = z;
            this.proxy = proxyInfo;
            this.error = str;
        }
    }

    private ProxyConfig() {
    }

    private static File backupFile(File file) {
        return new File(file.getPath() + ".bak");
    }

    private static ProxyInfo copy(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return null;
        }
        return new ProxyInfo(proxyInfo.id, proxyInfo.type, proxyInfo.host, proxyInfo.port, proxyInfo.user, proxyInfo.pass, proxyInfo.label);
    }

    private File file() {
        Context appContext2 = appContext;
        if (appContext2 == null) {
            appContext2 = ContextHolder.getAppContext();
        }
        if (appContext2 != null) {
            return new File(appContext2.getFilesDir(), FILE_NAME);
        }
        return null;
    }

    private ProxyInfo findInternal(int i) {
        for (ProxyInfo proxyInfo : this.proxies) {
            if (proxyInfo.id == i) {
                return proxyInfo;
            }
        }
        return null;
    }

    public static synchronized ProxyConfig get() {
        try {
            if (instance == null) {
                ProxyConfig proxyConfig = new ProxyConfig();
                instance = proxyConfig;
                proxyConfig.load();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static synchronized void init(Context context) {
        if (context != null) {
            appContext = context.getApplicationContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "NstProxySave");
        thread.setDaemon(true);
        return thread;
    }

    private void load() {
        int i;
        File file = file();
        if (file != null) {
            if (file.exists() || backupFile(file).exists()) {
                try {
                    this.loadFailed = false;
                    JSONObject jSONObject = new JSONObject(new String(readAtomic(file), "UTF-8"));
                    this.proxies.clear();
                    this.routeAssign.clear();
                    this.legacyTabAssign.clear();
                    this.nextId = 1;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("proxies");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject != null) {
                                ProxyInfo proxyInfo = new ProxyInfo(jSONObjectOptJSONObject.optInt("id"), normalizeType(jSONObjectOptJSONObject.optString("type")), jSONObjectOptJSONObject.optString("host"), jSONObjectOptJSONObject.optInt("port"), jSONObjectOptJSONObject.optString(SensorInfo.CONTEXT_TYPE_USER), jSONObjectOptJSONObject.has("passEnc") ? ProxySecretStore.decrypt(jSONObjectOptJSONObject.optString("passEnc")) : jSONObjectOptJSONObject.optString("pass"), jSONObjectOptJSONObject.optString("label"));
                                if (proxyInfo.id > 0 && !proxyInfo.host.trim().isEmpty() && (i = proxyInfo.port) >= 1 && i <= 65535) {
                                    this.proxies.add(proxyInfo);
                                    this.nextId = Math.max(this.nextId, proxyInfo.id + 1);
                                }
                            }
                        }
                    }
                    readMap(jSONObject.optJSONObject("routes"), this.routeAssign);
                    readMap(jSONObject.optJSONObject("legacyAssign"), this.legacyTabAssign);
                    readMap(jSONObject.optJSONObject("assign"), this.legacyTabAssign);
                } catch (Throwable th) {
                    this.loadFailed = true;
                    Log.w(TAG, "Cannot load proxy config", th);
                }
            }
        }
    }

    private static String normalizeType(String str) {
        return ProxyInfo.TYPE_HTTP.equals(str) ? ProxyInfo.TYPE_HTTP : ProxyInfo.TYPE_SOCKS5;
    }

    private static ParsedProxy parseImportLine(String str) {
        String strSubstring;
        int i;
        if (str.isEmpty()) {
            return null;
        }
        try {
            ParsedProxy parsedProxy = new ParsedProxy();
            if (str.charAt(0) == '[') {
                int iIndexOf = str.indexOf(93);
                if (iIndexOf >= 2 && (i = iIndexOf + 2) <= str.length() && str.charAt(iIndexOf + 1) == ':') {
                    parsedProxy.host = str.substring(1, iIndexOf);
                    strSubstring = str.substring(i);
                }
                return null;
            }
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf2 <= 0) {
                return null;
            }
            parsedProxy.host = str.substring(0, iIndexOf2).trim();
            strSubstring = str.substring(iIndexOf2 + 1);
            String[] strArrSplit = strSubstring.split(":", 3);
            parsedProxy.port = Integer.parseInt(strArrSplit[0].trim());
            if (strArrSplit.length == 3) {
                parsedProxy.user = strArrSplit[1].trim();
                parsedProxy.pass = strArrSplit[2];
            }
            validate(parsedProxy.host, parsedProxy.port);
            return parsedProxy;
        } catch (Exception unused) {
            return null;
        }
    }

    private void putAssignment(String str, int i) {
        if (i <= 0) {
            this.routeAssign.remove(str);
        } else {
            this.routeAssign.put(str, Integer.valueOf(i));
        }
    }

    private static byte[] readAtomic(File file) throws IOException {
        File fileBackupFile = backupFile(file);
        if (!file.exists()) {
            file = fileBackupFile;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long size = fileInputStream.getChannel().size();
            if (size < 0 || size > 2147483647L) {
                throw new IllegalStateException("Proxy config is too large");
            }
            int i = (int) size;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = fileInputStream.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            if (i2 != i) {
                throw new IllegalStateException("Truncated proxy config");
            }
            fileInputStream.close();
            return bArr;
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    private static void readMap(JSONObject jSONObject, Map<String, Integer> map) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int iOptInt = jSONObject.optInt(next);
            if (iOptInt > 0) {
                map.put(next, Integer.valueOf(iOptInt));
            }
        }
    }

    private ProxyRoute requiredRoute(int i) {
        ProxyInfo proxyInfoCopy = copy(findInternal(i));
        return new ProxyRoute(true, proxyInfoCopy, proxyInfoCopy == null ? "Màn này đã gán proxy nhưng proxy không còn trong danh sách" : null);
    }

    private static String routeKey(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(KEY_SEPARATOR);
        sb.append(i);
        sb.append(KEY_SEPARATOR);
        if (str2 == null) {
            str2 = SCREEN_SCOPE;
        }
        sb.append(str2);
        return sb.toString();
    }

    private void save() {
        final File file = file();
        if (file == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList(this.proxies.size());
        for (ProxyInfo proxyInfo : this.proxies) {
            arrayList.add(new ProxyInfo(proxyInfo.id, proxyInfo.type, proxyInfo.host, proxyInfo.port, proxyInfo.user, proxyInfo.pass, proxyInfo.label));
        }
        final HashMap map = new HashMap(this.routeAssign);
        final HashMap map2 = new HashMap(this.legacyTabAssign);
        WRITER.execute(new Runnable() { // from class: Pp
            @Override // java.lang.Runnable
            public final void run() {
                this.b.lambda$save$1(file, (ArrayList) arrayList, (HashMap) map, (HashMap) map2);
            }
        });
    }

    private static JSONObject toJson(Map<String, Integer> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    private static void validate(String str, int i) {
        if (str == null || str.trim().isEmpty() || i < 1 || i > 65535) {
            throw new IllegalArgumentException("Host/port proxy không hợp lệ");
        }
    }

    private static void validateCredentialSupport(String str) {
        if (str != null && !str.isEmpty() && Build.VERSION.SDK_INT < 23) {
            throw new IllegalArgumentException("Android dưới 6.0 không thể lưu password proxy an toàn");
        }
    }

    private static void writeAtomic(File file, byte[] bArr) throws Throwable {
        boolean z = true;
        File fileBackupFile = backupFile(file);
        File file2 = new File(file.getPath() + ".new");
        if (file2.exists() && !file2.delete()) {
            throw new IllegalStateException("Cannot clear pending proxy config");
        }
        if (file.exists()) {
            if (fileBackupFile.exists() && !fileBackupFile.delete()) {
                throw new IllegalStateException("Cannot clear stale proxy backup");
            }
            if (!file.renameTo(fileBackupFile)) {
                throw new IllegalStateException("Cannot back up proxy config");
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException("Cannot commit proxy config");
                }
                try {
                    if (!fileBackupFile.exists() || fileBackupFile.delete()) {
                        return;
                    }
                    Log.w(TAG, "Cannot remove old proxy config backup");
                } catch (Throwable th) {
                    th = th;
                    if (!z) {
                        if (file2.exists() && !file2.delete()) {
                            Log.w(TAG, "Cannot remove pending proxy config");
                        }
                        if (!file.exists() && fileBackupFile.exists() && !fileBackupFile.renameTo(file)) {
                            Log.e(TAG, "Cannot restore proxy config backup");
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    } catch (Exception unused) {
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: writeSnapshot, reason: merged with bridge method [inline-methods] */
    public void lambda$save$1(File file, List<ProxyInfo> list, Map<String, Integer> map, Map<String, Integer> map2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("schema", 2);
            JSONArray jSONArray = new JSONArray();
            for (ProxyInfo proxyInfo : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", proxyInfo.id);
                jSONObject2.put("type", proxyInfo.type);
                jSONObject2.put("host", proxyInfo.host);
                jSONObject2.put("port", proxyInfo.port);
                jSONObject2.put(SensorInfo.CONTEXT_TYPE_USER, proxyInfo.user);
                String strEncrypt = ProxySecretStore.encrypt(proxyInfo.pass);
                String str = proxyInfo.pass;
                if (str != null && !str.isEmpty() && strEncrypt == null) {
                    throw new IllegalStateException("Cannot encrypt proxy password");
                }
                if (strEncrypt != null && !strEncrypt.isEmpty()) {
                    jSONObject2.put("passEnc", strEncrypt);
                }
                jSONObject2.put("label", proxyInfo.label);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("proxies", jSONArray);
            jSONObject.put("routes", toJson(map));
            if (!map2.isEmpty()) {
                jSONObject.put("legacyAssign", toJson(map2));
            }
            writeAtomic(file, jSONObject.toString().getBytes("UTF-8"));
            this.loadFailed = false;
        } catch (Throwable th) {
            Log.w(TAG, "Cannot save proxy config", th);
        }
    }

    public synchronized ProxyInfo addProxy(String str, String str2, int i, String str3, String str4, String str5) {
        ProxyInfo proxyInfo;
        validate(str2, i);
        validateCredentialSupport(str4);
        int i2 = this.nextId;
        this.nextId = i2 + 1;
        proxyInfo = new ProxyInfo(i2, normalizeType(str), str2.trim(), i, str3, str4, str5);
        this.proxies.add(proxyInfo);
        save();
        return copy(proxyInfo);
    }

    public synchronized void assignScreen(String str, int i, int i2) {
        putAssignment(routeKey(str, i, null), i2);
        save();
    }

    public synchronized void assignTab(String str, int i, String str2, int i2) {
        if (str2 == null) {
            return;
        }
        putAssignment(routeKey(str, i, str2), i2);
        save();
    }

    public synchronized void assignTabs(String str, int i, Map<String, Integer> map) {
        try {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    putAssignment(routeKey(str, i, entry.getKey()), entry.getValue().intValue());
                }
            }
            save();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized ProxyInfo findById(int i) {
        return copy(findInternal(i));
    }

    public synchronized int importProxies(String str, String str2) {
        if (str == null) {
            return 0;
        }
        try {
            int i = 0;
            for (String str3 : str.split("\\r?\\n")) {
                ParsedProxy importLine = parseImportLine(str3.trim());
                if (importLine != null && (importLine.pass.isEmpty() || Build.VERSION.SDK_INT >= 23)) {
                    List<ProxyInfo> list = this.proxies;
                    int i2 = this.nextId;
                    this.nextId = i2 + 1;
                    list.add(new ProxyInfo(i2, normalizeType(str2), importLine.host, importLine.port, importLine.user, importLine.pass, importLine.host + ":" + importLine.port));
                    i++;
                }
            }
            if (i > 0) {
                save();
            }
            return i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized List<ProxyInfo> listProxies() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.proxies.size());
        Iterator<ProxyInfo> it = this.proxies.iterator();
        while (it.hasNext()) {
            arrayList.add(copy(it.next()));
        }
        return arrayList;
    }

    public synchronized int proxyIdForScreen(String str, int i) {
        Integer num;
        num = this.routeAssign.get(routeKey(str, i, null));
        return num != null ? num.intValue() : 0;
    }

    public synchronized int proxyIdForTab(String str, int i, String str2) {
        Integer num;
        num = this.routeAssign.get(routeKey(str, i, str2));
        return num != null ? num.intValue() : 0;
    }

    public synchronized boolean removeProxy(int i) {
        try {
            if (routeCount(i) > 0) {
                return false;
            }
            for (int size = this.proxies.size() - 1; size >= 0; size--) {
                if (this.proxies.get(size).id == i) {
                    this.proxies.remove(size);
                }
            }
            this.legacyTabAssign.values().removeAll(Collections.singleton(Integer.valueOf(i)));
            save();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int routeCount(int i) {
        int i2;
        Iterator<Integer> it = this.routeAssign.values().iterator();
        i2 = 0;
        while (it.hasNext()) {
            if (it.next().intValue() == i) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized ProxyRoute routeFor(String str, int i, String str2) {
        Integer num;
        ProxyInfo proxyInfo = null;
        Object[] objArr = 0;
        if (this.loadFailed) {
            return new ProxyRoute(true, proxyInfo, "Không đọc được cấu hình proxy, chặn kết nối để không lộ IP thật");
        }
        if (str != null && !str.isEmpty()) {
            if (str2 != null && (num = this.routeAssign.get(routeKey(str, i, str2))) != null) {
                return requiredRoute(num.intValue());
            }
            Integer num2 = this.routeAssign.get(routeKey(str, i, null));
            return num2 != null ? requiredRoute(num2.intValue()) : ProxyRoute.direct();
        }
        return ProxyRoute.direct();
    }

    public synchronized void updateProxy(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return;
        }
        validate(proxyInfo.host, proxyInfo.port);
        validateCredentialSupport(proxyInfo.pass);
        for (int i = 0; i < this.proxies.size(); i++) {
            if (this.proxies.get(i).id == proxyInfo.id) {
                ProxyInfo proxyInfoCopy = copy(proxyInfo);
                proxyInfoCopy.type = normalizeType(proxyInfoCopy.type);
                proxyInfoCopy.host = proxyInfoCopy.host.trim();
                this.proxies.set(i, proxyInfoCopy);
                save();
                return;
            }
        }
    }
}
