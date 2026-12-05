package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import defpackage.C0982zl;
import defpackage.E8;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();
    public final String b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final Bitmap f;
    public final Uri g;
    public final Bundle h;
    public final Uri i;
    public Object j;

    public static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            int i;
            Uri uri;
            Uri mediaUri;
            if (Build.VERSION.SDK_INT < 21) {
                return new MediaDescriptionCompat(parcel);
            }
            Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
            if (objCreateFromParcel == null || (i = Build.VERSION.SDK_INT) < 21) {
                return null;
            }
            String mediaId = E8.g(objCreateFromParcel).getMediaId();
            CharSequence title = E8.g(objCreateFromParcel).getTitle();
            CharSequence subtitle = E8.g(objCreateFromParcel).getSubtitle();
            CharSequence description = E8.g(objCreateFromParcel).getDescription();
            Bitmap iconBitmap = E8.g(objCreateFromParcel).getIconBitmap();
            Uri iconUri = E8.g(objCreateFromParcel).getIconUri();
            Bundle extras = E8.g(objCreateFromParcel).getExtras();
            if (extras != null) {
                MediaSessionCompat.a(extras);
                uri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
            } else {
                uri = null;
            }
            if (uri != null) {
                if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                    extras = null;
                } else {
                    extras.remove("android.support.v4.media.description.MEDIA_URI");
                    extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            if (uri != null) {
                mediaUri = uri;
            } else {
                mediaUri = i >= 23 ? E8.g(objCreateFromParcel).getMediaUri() : null;
            }
            MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, extras, mediaUri);
            mediaDescriptionCompat.j = objCreateFromParcel;
            return mediaDescriptionCompat;
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.b = str;
        this.c = charSequence;
        this.d = charSequence2;
        this.e = charSequence3;
        this.f = bitmap;
        this.g = uri;
        this.h = bundle;
        this.i = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.c) + ", " + ((Object) this.d) + ", " + ((Object) this.e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = Build.VERSION.SDK_INT;
        Uri uri = this.i;
        Bundle bundle = this.h;
        Uri uri2 = this.g;
        Bitmap bitmap = this.f;
        CharSequence charSequence = this.e;
        CharSequence charSequence2 = this.d;
        CharSequence charSequence3 = this.c;
        String str = this.b;
        if (i2 < 21) {
            parcel.writeString(str);
            TextUtils.writeToParcel(charSequence3, parcel, i);
            TextUtils.writeToParcel(charSequence2, parcel, i);
            TextUtils.writeToParcel(charSequence, parcel, i);
            parcel.writeParcelable(bitmap, i);
            parcel.writeParcelable(uri2, i);
            parcel.writeBundle(bundle);
            parcel.writeParcelable(uri, i);
            return;
        }
        Object objBuild = this.j;
        if (objBuild == null && i2 >= 21) {
            Object objA = C0982zl.a();
            E8.f(objA).setMediaId(str);
            E8.f(objA).setTitle(charSequence3);
            E8.f(objA).setSubtitle(charSequence2);
            E8.f(objA).setDescription(charSequence);
            E8.f(objA).setIconBitmap(bitmap);
            E8.f(objA).setIconUri(uri2);
            if (i2 < 23 && uri != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                    bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                }
                bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", uri);
            }
            E8.f(objA).setExtras(bundle);
            if (i2 >= 23) {
                E8.f(objA).setMediaUri(uri);
            }
            objBuild = E8.f(objA).build();
            this.j = objBuild;
        }
        E8.g(objBuild).writeToParcel(parcel, i);
    }

    public MediaDescriptionCompat(Parcel parcel) {
        this.b = parcel.readString();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.c = (CharSequence) creator.createFromParcel(parcel);
        this.d = (CharSequence) creator.createFromParcel(parcel);
        this.e = (CharSequence) creator.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.f = (Bitmap) parcel.readParcelable(classLoader);
        this.g = (Uri) parcel.readParcelable(classLoader);
        this.h = parcel.readBundle(classLoader);
        this.i = (Uri) parcel.readParcelable(classLoader);
    }
}
