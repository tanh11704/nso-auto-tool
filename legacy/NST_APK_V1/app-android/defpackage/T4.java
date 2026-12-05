package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.preference.Preference;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import ru.playsoftware.j2meloader.bubble.BubbleService;
import ru.playsoftware.j2meloader.settings.BubbleSettingsFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class T4 implements Preference.e, J0 {
    public final /* synthetic */ BubbleSettingsFragment b;

    public /* synthetic */ T4(BubbleSettingsFragment bubbleSettingsFragment) {
        this.b = bubbleSettingsFragment;
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        Uri uri = (Uri) obj;
        BubbleSettingsFragment bubbleSettingsFragment = this.b;
        if (uri == null) {
            bubbleSettingsFragment.getClass();
            return;
        }
        ActivityC0868wf activityC0868wfG = bubbleSettingsFragment.g();
        if (activityC0868wfG == null) {
            return;
        }
        File file = new File(activityC0868wfG.getFilesDir(), "bubble_icon.png");
        try {
            InputStream inputStreamOpenInputStream = activityC0868wfG.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new IOException("input stream null");
                    }
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    R4.c(activityC0868wfG).edit().putString("pref_bubble_icon_source", "CUSTOM_PNG").apply();
                    Toast.makeText(activityC0868wfG, 2131820676, 0).show();
                    if (R4.c(activityC0868wfG).getBoolean("pref_bubble_enable", false)) {
                        Intent action = new Intent(activityC0868wfG.getApplicationContext(), (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.REFRESH_STYLE");
                        int i2 = BubbleService.m;
                        try {
                            activityC0868wfG.getApplicationContext().startService(action);
                        } catch (Exception unused) {
                        }
                    }
                    fileOutputStream.close();
                    inputStreamOpenInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th4) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                        } catch (Exception unused3) {
                        }
                    }
                }
                throw th3;
            }
        } catch (Exception unused4) {
            Toast.makeText(activityC0868wfG, 2131820675, 0).show();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.preference.Preference.e
    public void c(Preference preference) {
        BubbleSettingsFragment bubbleSettingsFragment = this.b;
        bubbleSettingsFragment.getClass();
        try {
            bubbleSettingsFragment.f0.a(new String[]{"image/png", "image/*"});
        } catch (Exception unused) {
            Toast.makeText(bubbleSettingsFragment.i(), 2131820675, 0).show();
        }
    }
}
