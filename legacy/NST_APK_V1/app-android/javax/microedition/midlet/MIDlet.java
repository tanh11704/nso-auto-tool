package javax.microedition.midlet;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import defpackage.C0548ni;
import defpackage.G2;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Map;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.microedition.lcdui.Display;
import javax.microedition.shell.MidletThread;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import javax.microedition.util.ContextHolder;
import org.microemu.cldc.file.Connection;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class MIDlet {
    private static final String TAG = "javax.microedition.midlet.MIDlet";
    private static Map<String, String> properties;

    public MIDlet() {
        Display.getDisplay(this);
    }

    public static void initProps(Map<String, String> map) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            slotSessionCurrent.setProperties(map);
        }
        properties = map;
    }

    private void parseJavaAppProtocol(String str) throws ConnectionNotFoundException {
        String strSubstring = str;
        int i = 0;
        if (!strSubstring.contains("midlet-name") && !strSubstring.contains("midlet-uid")) {
            throw new ConnectionNotFoundException("No midlet-name value");
        }
        if (strSubstring.startsWith("localapp:")) {
            strSubstring = strSubstring.substring(9);
        } else if (strSubstring.startsWith("javaapp:")) {
            strSubstring = strSubstring.substring(8);
        }
        if (strSubstring.startsWith("//")) {
            strSubstring = strSubstring.substring(2);
        }
        if (strSubstring.startsWith("jam/launch?")) {
            strSubstring = strSubstring.substring(11);
        }
        String[] strArrSplit = URLDecoder.decode(strSubstring).split(";");
        StringBuilder sb = new StringBuilder();
        int length = strArrSplit.length;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        while (i2 < length) {
            String str5 = strArrSplit[i2];
            if (str5.length() != 0) {
                if (str5.contains("=")) {
                    int iIndexOf = str5.indexOf(61);
                    String strSubstring2 = str5.substring(i, iIndexOf);
                    String strSubstring3 = str5.substring(iIndexOf + 1);
                    if (strSubstring2.equals("midlet-name")) {
                        str2 = strSubstring3;
                    } else if (strSubstring2.equals("midlet-vendor")) {
                        str4 = strSubstring3;
                    } else if (strSubstring2.equals("midlet-uid")) {
                        str3 = strSubstring3;
                    } else if (!strSubstring2.equals("midlet-n") && System.getProperty(strSubstring2) == null) {
                        sb.append(str5);
                        sb.append(";");
                    }
                } else if (System.getProperty(str5) == null) {
                    sb.append(str5);
                    sb.append(";");
                }
            }
            i2++;
            i = 0;
        }
        if (str2 == null && str3 == null) {
            throw new ConnectionNotFoundException();
        }
        sb.deleteCharAt(sb.length() - 1);
        String string = sb.toString();
        try {
            G2 g2P = C0548ni.p(str2, str4, str3);
            if (g2P != null) {
                MidletThread.startAfterDestroy = new String[]{g2P.c, g2P.b(), string};
                return;
            }
            throw new ConnectionNotFoundException("App (" + str2 + ", " + str4 + ", " + str3 + ") was not found!");
        } catch (Exception e) {
            e.printStackTrace();
            throw new ConnectionNotFoundException(e);
        }
    }

    public final int checkPermission(String str) {
        return 1;
    }

    public abstract void destroyApp(boolean z);

    public String getAppProperty(String str) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        Map<String, String> properties2 = (slotSessionCurrent == null || slotSessionCurrent.getProperties() == null) ? properties : slotSessionCurrent.getProperties();
        if (properties2 == null) {
            return null;
        }
        return properties2.get(str);
    }

    public final void notifyDestroyed() {
        MidletThread.notifyDestroyed();
    }

    public final void notifyPaused() {
        MidletThread.notifyPaused();
    }

    public abstract void pauseApp();

    public boolean platformRequest(String str) throws ConnectionNotFoundException {
        try {
            if (str.startsWith("localapp:")) {
                if (!str.contains("jam/launch?")) {
                    throw new ConnectionNotFoundException("Protocol not supported");
                }
                parseJavaAppProtocol(str);
                return true;
            }
            if (str.startsWith("javaapp:")) {
                parseJavaAppProtocol(str);
                return true;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            if (str.startsWith(Connection.PROTOCOL)) {
                FileSystemFileConnection fileSystemFileConnection = (FileSystemFileConnection) Connector.open(str);
                intent.setData(fileSystemFileConnection.getURI());
                intent.addFlags(1);
                fileSystemFileConnection.close();
            } else {
                intent.setData(Uri.parse(str));
            }
            ContextHolder.getActivity().startActivity(intent);
            return false;
        } catch (ActivityNotFoundException e) {
            e = e;
            throw new ConnectionNotFoundException(e);
        } catch (ConnectionNotFoundException e2) {
            throw e2;
        } catch (IOException e3) {
            e = e3;
            throw new ConnectionNotFoundException(e);
        }
    }

    public final void resumeRequest() {
        MidletThread.resumeApp();
    }

    public abstract void startApp();
}
