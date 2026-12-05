package defpackage;

import java.io.File;
import java.util.Comparator;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.file.FileSystemFileConnection;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: ca, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0147ca implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C0147ca(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                int i = ConfigActivity.q;
                int iIndexOf = str.indexOf(" x ");
                int iIndexOf2 = str2.indexOf(" x ");
                if (iIndexOf == -1) {
                    return iIndexOf2 != -1 ? -1 : 0;
                }
                if (iIndexOf2 == -1) {
                    return 1;
                }
                int iCompareTo = Integer.decode(str.substring(0, iIndexOf)).compareTo(Integer.decode(str2.substring(0, iIndexOf2)));
                return iCompareTo != 0 ? iCompareTo : Integer.decode(str.substring(iIndexOf + 3)).compareTo(Integer.decode(str2.substring(iIndexOf2 + 3)));
            case 1:
                return FileSystemFileConnection.lambda$listPrivileged$0((File) obj, (File) obj2);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b = bArr[i2];
                    byte b2 = bArr2[i2];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            default:
                return SlotRegistry.lambda$all$0((SlotSession) obj, (SlotSession) obj2);
        }
    }
}
