package javax.microedition.shell;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.microemu.cldc.socket.proxy.ProxyConfig;
import org.microemu.cldc.socket.proxy.TabResolver;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class NetworkSession {
    private String appId;
    private final int slot;
    private final Set<Resource> resources = new LinkedHashSet();
    private State state = State.OPEN;

    public interface Resource {
        void closeFromSession();
    }

    public enum State {
        OPEN,
        CLOSING,
        CLOSED
    }

    public NetworkSession(int i) {
        this.slot = i;
    }

    private void closeSnapshot(boolean z) {
        synchronized (this) {
            if (!z) {
                try {
                    if (this.state != State.OPEN) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.resources);
            this.resources.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((Resource) it.next()).closeFromSession();
                } catch (IOException unused) {
                }
            }
        }
    }

    public synchronized void assertOpen() {
        if (this.state != State.OPEN) {
            throw new IOException("Network session is closing (slot " + (this.slot + 1) + ")");
        }
    }

    public void disconnectActive() {
        closeSnapshot(false);
    }

    public String getAppId() {
        return this.appId;
    }

    public int getSlot() {
        return this.slot;
    }

    public ProxyConfig.ProxyRoute resolveRoute() throws IOException {
        assertOpen();
        String str = this.appId;
        if (str == null || str.isEmpty()) {
            throw new IOException("Network session has no app id (slot " + (this.slot + 1) + ")");
        }
        try {
            return ProxyConfig.get().routeFor(this.appId, this.slot, TabResolver.currentTab());
        } catch (RuntimeException e) {
            throw new IOException("Cannot resolve proxy route for slot " + (this.slot + 1), e);
        }
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void shutdown() {
        synchronized (this) {
            try {
                if (this.state != State.OPEN) {
                    return;
                }
                this.state = State.CLOSING;
                closeSnapshot(true);
                synchronized (this) {
                    this.state = State.CLOSED;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void track(Resource resource) {
        if (this.state != State.OPEN) {
            try {
                resource.closeFromSession();
            } catch (IOException unused) {
            }
            throw new IOException("Network session is closing (slot " + (this.slot + 1) + ")");
        }
        this.resources.add(resource);
    }

    public synchronized void untrack(Resource resource) {
        this.resources.remove(resource);
    }
}
