package defpackage;

import android.R;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.preference.Preference;
import java.io.File;
import ru.playsoftware.j2meloader.settings.BubbleSettingsActivity;
import ru.playsoftware.j2meloader.settings.SettingsFragment;

/* JADX INFO: renamed from: qs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0666qs implements J0, Preference.e {
    public final /* synthetic */ SettingsFragment b;

    public /* synthetic */ C0666qs(SettingsFragment settingsFragment) {
        this.b = settingsFragment;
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
    @Override // defpackage.J0
    public void b(Object obj) {
        Uri uri = (Uri) obj;
        SettingsFragment settingsFragment = this.b;
        settingsFragment.getClass();
        if (uri == null) {
            return;
        }
        File fileJ = Vi.j(uri);
        String absolutePath = fileJ.getAbsolutePath();
        if (Be.h(fileJ)) {
            settingsFragment.Y.e().edit().putString("emulator_dir", absolutePath).apply();
            settingsFragment.f0.v(absolutePath);
            return;
        }
        d.a aVar = new d.a(settingsFragment.W());
        aVar.h(2131820732);
        AlertController.b bVar = aVar.a;
        bVar.n = false;
        bVar.g = settingsFragment.o(2131820725, absolutePath);
        aVar.d(R.string.cancel, null);
        aVar.f(2131820716, new DialogInterfaceOnClickListenerC0315h(4, settingsFragment));
        aVar.j();
    }

    @Override // androidx.preference.Preference.e
    public void c(Preference preference) {
        SettingsFragment settingsFragment = this.b;
        settingsFragment.getClass();
        settingsFragment.e0(new Intent(settingsFragment.W(), (Class<?>) BubbleSettingsActivity.class));
    }
}
