package android.support.v4.media.session;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new a(23);

    /* renamed from: a  reason: collision with root package name */
    public final MediaDescriptionCompat f6792a;

    /* renamed from: b  reason: collision with root package name */
    public final long f6793b;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f6792a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f6793b = parcel.readLong();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.f6792a);
        sb.append(", Id=");
        return h.p(sb, this.f6793b, " }");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        this.f6792a.writeToParcel(parcel, i6);
        parcel.writeLong(this.f6793b);
    }
}
