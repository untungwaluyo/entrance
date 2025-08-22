package android.support.v4.media.session;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;

public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new a(25);

    /* renamed from: a  reason: collision with root package name */
    public final Parcelable f6795a;

    /* renamed from: b  reason: collision with root package name */
    public c f6796b;

    public MediaSessionCompat$Token(Parcelable parcelable, c cVar) {
        this.f6795a = parcelable;
        this.f6796b = cVar;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Parcelable parcelable = this.f6795a;
        if (parcelable != null) {
            Parcelable parcelable2 = mediaSessionCompat$Token.f6795a;
            if (parcelable2 == null) {
                return false;
            }
            return parcelable.equals(parcelable2);
        } else if (mediaSessionCompat$Token.f6795a == null) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        Parcelable parcelable = this.f6795a;
        if (parcelable == null) {
            return 0;
        }
        return parcelable.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f6795a, i6);
    }
}
