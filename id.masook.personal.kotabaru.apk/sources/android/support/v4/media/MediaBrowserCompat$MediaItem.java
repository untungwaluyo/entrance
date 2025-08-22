package android.support.v4.media;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;

public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new a(19);

    /* renamed from: a  reason: collision with root package name */
    public final int f6764a;

    /* renamed from: b  reason: collision with root package name */
    public final MediaDescriptionCompat f6765b;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f6764a = parcel.readInt();
        this.f6765b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f6764a + ", mDescription=" + this.f6765b + '}';
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f6764a);
        this.f6765b.writeToParcel(parcel, i6);
    }
}
