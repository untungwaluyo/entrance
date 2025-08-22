package android.support.v4.media.session;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

public final class MediaSessionCompat$ResultReceiverWrapper implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$ResultReceiverWrapper> CREATOR = new a(24);

    /* renamed from: a  reason: collision with root package name */
    public ResultReceiver f6794a;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        this.f6794a.writeToParcel(parcel, i6);
    }
}
