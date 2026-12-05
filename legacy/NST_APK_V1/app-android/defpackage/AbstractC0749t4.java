package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: renamed from: t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0749t4 {
    public final Context a;
    public Ms<InterfaceMenuItemC0346hu, MenuItem> b;
    public Ms<InterfaceSubMenuC0596ou, SubMenu> c;

    public AbstractC0749t4(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC0346hu)) {
            return menuItem;
        }
        InterfaceMenuItemC0346hu interfaceMenuItemC0346hu = (InterfaceMenuItemC0346hu) menuItem;
        if (this.b == null) {
            this.b = new Ms<>();
        }
        MenuItem orDefault = this.b.getOrDefault(interfaceMenuItemC0346hu, null);
        if (orDefault != null) {
            return orDefault;
        }
        Il il = new Il(this.a, interfaceMenuItemC0346hu);
        this.b.put(interfaceMenuItemC0346hu, il);
        return il;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC0596ou)) {
            return subMenu;
        }
        InterfaceSubMenuC0596ou interfaceSubMenuC0596ou = (InterfaceSubMenuC0596ou) subMenu;
        if (this.c == null) {
            this.c = new Ms<>();
        }
        SubMenu orDefault = this.c.getOrDefault(interfaceSubMenuC0596ou, null);
        if (orDefault != null) {
            return orDefault;
        }
        Zt zt = new Zt(this.a, interfaceSubMenuC0596ou);
        this.c.put(interfaceSubMenuC0596ou, zt);
        return zt;
    }
}
