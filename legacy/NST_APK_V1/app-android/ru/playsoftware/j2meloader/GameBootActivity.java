package ru.playsoftware.j2meloader;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.e;
import defpackage.Be;
import defpackage.C0509mf;
import defpackage.I;
import defpackage.Jp;
import defpackage.Lp;
import defpackage.Ub;
import defpackage.X9;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.microedition.shell.SlotTabBar;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class GameBootActivity extends e {
    public static final /* synthetic */ int c = 0;
    public TextView b;

    public static String j(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            for (String str4 : str.split("\n")) {
                if (!str4.split(":", 2)[0].trim().equals(str2)) {
                    sb.append(str4);
                    sb.append('\n');
                }
            }
        }
        sb.append(str2);
        sb.append(": ");
        sb.append(str3);
        sb.append('\n');
        return sb.toString();
    }

    public final void h() throws IOException {
        File file = new File(X9.d, BuildConfig.GAME_DIR);
        Jp jpC = Lp.c(file);
        if (jpC == null) {
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IOException("Không tạo được " + file);
            }
            jpC = new Jp(file);
        }
        jpC.e = BuildConfig.GAME_SCREEN_HEIGHT;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        jpC.d = Math.round((BuildConfig.GAME_SCREEN_HEIGHT * Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)) / (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) - SlotTabBar.heightPx(this)));
        jpC.f = 0;
        jpC.h = 3;
        jpC.A = true;
        jpC.B = false;
        String strJ = j(jpC.O, "nst.analog", "true");
        jpC.O = strJ;
        jpC.O = j(strJ, "pb.log.buff", "false");
        if (Lp.d(jpC)) {
            getSharedPreferences(androidx.preference.e.b(this), 0).edit().putBoolean("pref_add_cutout_area", true).commit();
        } else {
            throw new IOException("Không lưu được cấu hình " + file);
        }
    }

    public final void i(File file) throws IOException {
        File file2 = new File(X9.b);
        if (!Be.h(file2)) {
            throw new IOException("Không ghi được thư mục " + file2);
        }
        File file3 = new File(file.getParentFile(), ".tmp_NST_PB_BASE");
        Be.d(file3);
        if (!file3.mkdirs()) {
            throw new IOException("Không tạo được " + file3);
        }
        File file4 = new File(file3, "/res.jar");
        InputStream inputStreamOpen = getAssets().open("game.jar");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file4);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileOutputStream.close();
                inputStreamOpen.close();
                C0509mf.l(file4, new File(file3, "/converted.dex"));
                ZipFile zipFile = new ZipFile(file4);
                try {
                    ZipEntry entry = zipFile.getEntry("META-INF/MANIFEST.MF");
                    if (entry == null) {
                        throw new IOException("Jar thiếu META-INF/MANIFEST.MF");
                    }
                    InputStream inputStream = zipFile.getInputStream(entry);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr2 = new byte[8192];
                        while (true) {
                            int i2 = inputStream.read(bArr2);
                            if (i2 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr2, 0, i2);
                            }
                        }
                        String string = byteArrayOutputStream.toString("UTF-8");
                        inputStream.close();
                        zipFile.close();
                        Ub ub = new Ub(string);
                        try {
                            String strA = ub.a();
                            if (strA != null) {
                                if (strA.startsWith("/")) {
                                    strA = strA.substring(1);
                                }
                                C0509mf.I(file4, new File(file3, "/icon.png"), strA);
                            }
                        } catch (Exception e) {
                            Log.w("NSTBOOT", "icon", e);
                        }
                        ub.i(new File(file3, "/converted.dex.conf"));
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file3, ".embedded_stamp"));
                        try {
                            fileOutputStream2.write(BuildConfig.GAME_STAMP.getBytes(StandardCharsets.UTF_8));
                            fileOutputStream2.close();
                            Be.d(file);
                            if (file3.renameTo(file)) {
                                return;
                            }
                            throw new IOException("Không đổi được " + file3 + " thành " + file);
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                } catch (Exception unused2) {
                                }
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        zipFile.close();
                    } catch (Throwable th6) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                        } catch (Exception unused3) {
                        }
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th8) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th7, th8);
                    } catch (Exception unused4) {
                    }
                }
                throw th7;
            }
        } catch (Throwable th9) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th10) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th9, th10);
                    } catch (Exception unused5) {
                    }
                }
            }
            throw th9;
        }
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(-16777216);
        linearLayout.addView(new ProgressBar(this));
        TextView textView = new TextView(this);
        this.b = textView;
        textView.setTextColor(-1);
        this.b.setGravity(17);
        this.b.setPadding(0, 32, 0, 0);
        this.b.setText(2131820650);
        linearLayout.addView(this.b);
        setContentView(linearLayout);
        new Thread(new I(17, this), "GameBoot").start();
    }
}
