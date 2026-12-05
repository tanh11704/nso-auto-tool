package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.io.File;
import java.util.List;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.ProxyDialog;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.socket.proxy.ProxyInfo;
import ru.playsoftware.j2meloader.MainActivity;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0105b3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ DialogInterfaceOnClickListenerC0105b3(Object obj, int i, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139  */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                C0211e3 c0211e3 = (C0211e3) obj2;
                c0211e3.getClass();
                int i3 = C0548ni.m;
                G2 g2 = (G2) obj;
                Be.d(new File(g2.b()));
                String str = X9.c;
                String str2 = g2.f;
                Be.d(new File(str, str2));
                Be.d(new File(X9.d, str2));
                W2 w2 = c0211e3.j0;
                w2.getClass();
                new B9(new V2(w2, g2, i2)).n(Wr.c).j(w2.g);
                break;
            case 1:
                C0211e3 c0211e4 = (C0211e3) obj2;
                c0211e4.getClass();
                C0211e3.b bVar = (C0211e3.b) obj;
                bVar.b = i == bVar.b ? i | Graphics3D.COMMAND_END : i;
                bVar.notifyDataSetChanged();
                if (c0211e4.j0.j == i) {
                    i |= Graphics3D.COMMAND_END;
                }
                c0211e4.i0.edit().putInt("pref_app_sort", i).apply();
                dialogInterface.dismiss();
                break;
            case 2:
                int i4 = ConfigActivity.q;
                ConfigActivity configActivity = (ConfigActivity) obj2;
                configActivity.getClass();
                String str3 = "microedition.encoding: " + ((String[]) obj)[i];
                String[] strArrSplit = configActivity.p.Q.getText().toString().split("[\\n\\r]+");
                int length = strArrSplit.length;
                if (length == 0) {
                    configActivity.p.Q.setText(str3);
                } else {
                    for (int i5 = length - 1; i5 >= 0; i5--) {
                        if (strArrSplit[i5].startsWith("microedition.encoding")) {
                            strArrSplit[i5] = str3;
                            if (i5 < 0) {
                                configActivity.p.Q.append(str3);
                            } else {
                                configActivity.p.Q.setText(TextUtils.join("\n", strArrSplit));
                            }
                        }
                        break;
                    }
                    if (i5 < 0) {
                        configActivity.p.Q.append(str3);
                    } else {
                        configActivity.p.Q.setText(TextUtils.join("\n", strArrSplit));
                    }
                }
                break;
            case 3:
                String str4 = (String) obj;
                Zj zj = (Zj) obj2;
                zj.getClass();
                try {
                    int checkedItemPosition = zj.o0.d.getCheckedItemPosition();
                    boolean zIsChecked = zj.o0.b.isChecked();
                    boolean zIsChecked2 = zj.o0.c.isChecked();
                    if (checkedItemPosition == -1) {
                        Toast.makeText(zj.W(), 2131820732, 0).show();
                    } else {
                        Lp.b((Ip) zj.o0.d.getItemAtPosition(checkedItemPosition), str4, zIsChecked, zIsChecked2);
                        ((ConfigActivity) zj.W()).m(true);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(zj.W(), 2131820732, 0).show();
                    return;
                }
                break;
            case 4:
                ((MainActivity) obj2).c.a((String) obj);
                break;
            case 5:
                MicroActivity.lambda$showSaveVkAlert$25((AppCompatCheckBox) obj2, (VirtualKeyboard) obj, dialogInterface, i);
                break;
            case 6:
                ((MicroActivity) obj2).lambda$showLimitFpsDialog$28((EditText) obj, dialogInterface, i);
                break;
            case 7:
                String str5 = (String) obj2;
                Activity activity = (Activity) obj;
                try {
                    try {
                        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                        intent.setData(Uri.parse("package:" + str5));
                        activity.startActivity(intent);
                    } catch (Exception unused) {
                        activity.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                        return;
                    }
                } catch (Exception unused2) {
                    return;
                }
                break;
            case 8:
                ((ProxyDialog) obj2).lambda$showAdvancedProxyPicker$22((SlotSession) obj, dialogInterface, i);
                break;
            case 9:
                ((ProxyDialog) obj2).lambda$showProxyActions$5((ProxyInfo) obj, dialogInterface, i);
                break;
            case 10:
                ((ProxyDialog) obj2).lambda$showProxyList$0((List) obj, dialogInterface, i);
                break;
            default:
                Fr fr = (Fr) obj2;
                fr.o0.e.setText((String) obj);
                fr.o0.e.requestFocus();
                EditText editText = fr.o0.e;
                editText.setSelection(0, editText.getText().length());
                break;
        }
    }
}
