package org.acra.plugins;

import defpackage.Bi;
import defpackage.C0505mb;
import defpackage.Eo;
import defpackage.InterfaceC0254fa;
import defpackage.Ja;

/* JADX INFO: compiled from: HasConfigPlugin.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class HasConfigPlugin implements Eo {
    private final Class<? extends InterfaceC0254fa> configClass;

    public HasConfigPlugin(Class<? extends InterfaceC0254fa> cls) {
        Bi.e("configClass", cls);
        this.configClass = cls;
    }

    @Override // defpackage.Eo
    public boolean enabled(Ja ja) {
        Bi.e("config", ja);
        InterfaceC0254fa interfaceC0254faQ = C0505mb.q(ja, this.configClass);
        if (interfaceC0254faQ != null) {
            return interfaceC0254faQ.g();
        }
        return false;
    }
}
