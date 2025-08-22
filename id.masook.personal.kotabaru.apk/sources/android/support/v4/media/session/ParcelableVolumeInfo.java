package android.support.v4.media.session;

import N5.a;
import android.os.Parcel;
import android.os.Parcelable;

public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(26);

    /* renamed from: a  reason: collision with root package name */
    public int f6797a;

    /* renamed from: b  reason: collision with root package name */
    public int f6798b;

    /* renamed from: c  reason: collision with root package name */
    public int f6799c;

    /* renamed from: d  reason: collision with root package name */
    public int f6800d;

    /* renamed from: e  reason: collision with root package name */
    public int f6801e;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f6797a);
        parcel.writeInt(this.f6799c);
        parcel.writeInt(this.f6800d);
        parcel.writeInt(this.f6801e);
        parcel.writeInt(this.f6798b);
    }
}
