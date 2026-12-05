package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.media.control.MetaDataControl;

/* JADX INFO: renamed from: mn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0517mn {
    public final Notification.Builder a;
    public final C0481ln.b b;
    public final ArrayList c = new ArrayList();
    public final Bundle d = new Bundle();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, long[]] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.app.Notification, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public C0517mn(C0481ln.b bVar) {
        int i;
        ?? r9;
        ?? r5;
        Icon icon;
        List listA;
        String str;
        Iterator<C0481ln.a> it;
        this.b = bVar;
        Context context = bVar.a;
        int i2 = Build.VERSION.SDK_INT;
        String str2 = bVar.l;
        if (i2 >= 26) {
            this.a = new Notification.Builder(context, str2);
        } else {
            this.a = new Notification.Builder(context);
        }
        Notification notification = bVar.n;
        Context context2 = null;
        this.a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bVar.e).setContentText(bVar.f).setContentInfo(null).setContentIntent(bVar.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        if (i2 < 21) {
            this.a.setSound(notification.sound, notification.audioStreamType);
        }
        int i3 = 23;
        int i4 = 20;
        if (i2 >= 16) {
            this.a.setSubText(null).setUsesChronometer(false).setPriority(bVar.h);
            Iterator<C0481ln.a> it2 = bVar.b.iterator();
            while (it2.hasNext()) {
                C0481ln.a next = it2.next();
                int i5 = Build.VERSION.SDK_INT;
                Notification.Builder builder = this.a;
                if (i5 >= i4) {
                    IconCompat iconCompatA = next.a();
                    PendingIntent pendingIntent = next.k;
                    CharSequence charSequence = next.j;
                    Notification.Action.Builder builder2 = i5 >= i3 ? new Notification.Action.Builder(iconCompatA != null ? iconCompatA.f(context2) : context2, charSequence, pendingIntent) : new Notification.Action.Builder(iconCompatA != null ? iconCompatA.c() : 0, charSequence, pendingIntent);
                    Aq[] aqArr = next.c;
                    if (aqArr != null) {
                        int length = aqArr.length;
                        RemoteInput[] remoteInputArr = new RemoteInput[length];
                        int i6 = 0;
                        while (i6 < aqArr.length) {
                            aqArr[i6].getClass();
                            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(null).setLabel(null).setChoices(null).setAllowFreeFormInput(false).addExtras(null);
                            Iterator<C0481ln.a> it3 = it2;
                            if (Build.VERSION.SDK_INT >= 29) {
                                Aq.b.b(builderAddExtras, 0);
                            }
                            remoteInputArr[i6] = builderAddExtras.build();
                            i6++;
                            it2 = it3;
                        }
                        it = it2;
                        for (int i7 = 0; i7 < length; i7++) {
                            builder2.addRemoteInput(remoteInputArr[i7]);
                        }
                    } else {
                        it = it2;
                    }
                    Bundle bundle = next.a;
                    Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
                    boolean z = next.e;
                    bundle2.putBoolean("android.support.allowGeneratedReplies", z);
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 24) {
                        builder2.setAllowGeneratedReplies(z);
                    }
                    int i9 = next.g;
                    bundle2.putInt("android.support.action.semanticAction", i9);
                    if (i8 >= 28) {
                        builder2.setSemanticAction(i9);
                    }
                    if (i8 >= 29) {
                        builder2.setContextual(next.h);
                    }
                    if (i8 >= 31) {
                        builder2.setAuthenticationRequired(next.l);
                    }
                    bundle2.putBoolean("android.support.action.showsUserInterface", next.f);
                    builder2.addExtras(bundle2);
                    builder.addAction(builder2.build());
                } else {
                    it = it2;
                    if (i5 >= 16) {
                        IconCompat iconCompatA2 = next.a();
                        builder.addAction(iconCompatA2 != null ? iconCompatA2.c() : 0, next.j, next.k);
                        Bundle bundle3 = new Bundle(next.a);
                        Aq[] aqArr2 = next.c;
                        if (aqArr2 != null) {
                            bundle3.putParcelableArray("android.support.remoteInputs", C0553nn.b(aqArr2));
                        }
                        Aq[] aqArr3 = next.d;
                        if (aqArr3 != null) {
                            bundle3.putParcelableArray("android.support.dataRemoteInputs", C0553nn.b(aqArr3));
                        }
                        bundle3.putBoolean("android.support.allowGeneratedReplies", next.e);
                        this.c.add(bundle3);
                    }
                }
                it2 = it;
                i4 = 20;
                context2 = null;
                i3 = 23;
            }
            Bundle bundle4 = bVar.k;
            if (bundle4 != null) {
                this.d.putAll(bundle4);
            }
            if (Build.VERSION.SDK_INT < 20 && (str = bVar.j) != null) {
                this.d.putString("android.support.groupKey", str);
                this.d.putBoolean("android.support.useSideChannel", true);
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 17) {
            this.a.setShowWhen(bVar.i);
        }
        List listA2 = bVar.p;
        ArrayList<C0949yo> arrayList = bVar.c;
        if (i10 >= 19 && i10 < 21 && (listA = a(b(arrayList), listA2)) != null && !listA.isEmpty()) {
            this.d.putStringArray("android.people", (String[]) listA.toArray(new String[listA.size()]));
        }
        if (i10 >= 20) {
            i = 0;
            r9 = 0;
            this.a.setLocalOnly(false).setGroup(bVar.j).setGroupSummary(false).setSortKey(null);
        } else {
            i = 0;
            r9 = 0;
        }
        if (i10 >= 21) {
            this.a.setCategory(r9).setColor(i).setVisibility(i).setPublicVersion(r9).setSound(notification.sound, notification.audioAttributes);
            listA2 = i10 < 28 ? a(b(arrayList), listA2) : listA2;
            if (listA2 != null && !listA2.isEmpty()) {
                Iterator it4 = listA2.iterator();
                while (it4.hasNext()) {
                    this.a.addPerson((String) it4.next());
                }
            }
            ArrayList<C0481ln.a> arrayList2 = bVar.d;
            if (arrayList2.size() > 0) {
                if (bVar.k == null) {
                    bVar.k = new Bundle();
                }
                Bundle bundle5 = bVar.k.getBundle("android.car.EXTENSIONS");
                bundle5 = bundle5 == null ? new Bundle() : bundle5;
                Bundle bundle6 = new Bundle(bundle5);
                Bundle bundle7 = new Bundle();
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    String string = Integer.toString(i11);
                    C0481ln.a aVar = arrayList2.get(i11);
                    Bundle bundle8 = new Bundle();
                    IconCompat iconCompatA3 = aVar.a();
                    bundle8.putInt("icon", iconCompatA3 != null ? iconCompatA3.c() : 0);
                    bundle8.putCharSequence(MetaDataControl.TITLE_KEY, aVar.j);
                    bundle8.putParcelable("actionIntent", aVar.k);
                    Bundle bundle9 = aVar.a;
                    Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                    bundle10.putBoolean("android.support.allowGeneratedReplies", aVar.e);
                    bundle8.putBundle("extras", bundle10);
                    bundle8.putParcelableArray("remoteInputs", C0553nn.b(aVar.c));
                    bundle8.putBoolean("showsUserInterface", aVar.f);
                    bundle8.putInt("semanticAction", aVar.g);
                    bundle7.putBundle(string, bundle8);
                }
                bundle5.putBundle("invisible_actions", bundle7);
                bundle6.putBundle("invisible_actions", bundle7);
                if (bVar.k == null) {
                    bVar.k = new Bundle();
                }
                bVar.k.putBundle("android.car.EXTENSIONS", bundle5);
                this.d.putBundle("android.car.EXTENSIONS", bundle6);
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23 && (icon = bVar.o) != null) {
            this.a.setSmallIcon(icon);
        }
        if (i12 >= 24) {
            r5 = 0;
            this.a.setExtras(bVar.k).setRemoteInputHistory(null);
        } else {
            r5 = 0;
        }
        if (i12 >= 26) {
            this.a.setBadgeIconType(0).setSettingsText(r5).setShortcutId(r5).setTimeoutAfter(0L).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty(str2)) {
                this.a.setSound(r5).setDefaults(0).setLights(0, 0, 0).setVibrate(r5);
            }
        }
        if (i12 >= 28) {
            for (C0949yo c0949yo : arrayList) {
                Notification.Builder builder3 = this.a;
                c0949yo.getClass();
                builder3.addPerson(C0949yo.a.b(c0949yo));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.a.setAllowSystemGeneratedContextualActions(bVar.m);
            this.a.setBubbleMetadata(null);
        }
    }

    public static List a(ArrayList arrayList, List list) {
        if (arrayList == null) {
            return list;
        }
        if (list == null) {
            return arrayList;
        }
        C0605p3 c0605p3 = new C0605p3(list.size() + arrayList.size());
        c0605p3.addAll(arrayList);
        c0605p3.addAll(list);
        return new ArrayList(c0605p3);
    }

    public static ArrayList b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0949yo c0949yo = (C0949yo) it.next();
            String str = c0949yo.c;
            if (str == null) {
                CharSequence charSequence = c0949yo.a;
                if (charSequence != null) {
                    str = "name:" + ((Object) charSequence);
                } else {
                    str = "";
                }
            }
            arrayList.add(str);
        }
        return arrayList;
    }
}
