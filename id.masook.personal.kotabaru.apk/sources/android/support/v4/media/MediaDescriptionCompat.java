package android.support.v4.media;

import N5.a;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a(20);

    /* renamed from: a  reason: collision with root package name */
    public final String f6766a;

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f6767b;

    /* renamed from: c  reason: collision with root package name */
    public final CharSequence f6768c;

    /* renamed from: d  reason: collision with root package name */
    public final CharSequence f6769d;

    /* renamed from: e  reason: collision with root package name */
    public final Bitmap f6770e;

    /* renamed from: f  reason: collision with root package name */
    public final Uri f6771f;

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f6772g;

    /* renamed from: h  reason: collision with root package name */
    public final Uri f6773h;

    /* renamed from: i  reason: collision with root package name */
    public Object f6774i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f6766a = str;
        this.f6767b = charSequence;
        this.f6768c = charSequence2;
        this.f6769d = charSequence3;
        this.f6770e = bitmap;
        this.f6771f = uri;
        this.f6772g = bundle;
        this.f6773h = uri2;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.f6767b + ", " + this.f6768c + ", " + this.f6769d;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int i9 = Build.VERSION.SDK_INT;
        Object obj = this.f6774i;
        if (obj == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f6766a);
            builder.setTitle(this.f6767b);
            builder.setSubtitle(this.f6768c);
            builder.setDescription(this.f6769d);
            builder.setIconBitmap(this.f6770e);
            builder.setIconUri(this.f6771f);
            Uri uri = this.f6773h;
            Bundle bundle = this.f6772g;
            if (i9 < 23 && uri != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                    bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                }
                bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", uri);
            }
            builder.setExtras(bundle);
            if (i9 >= 23) {
                builder.setMediaUri(uri);
            }
            obj = builder.build();
            this.f6774i = obj;
        }
        ((MediaDescription) obj).writeToParcel(parcel, i6);
    }
}
