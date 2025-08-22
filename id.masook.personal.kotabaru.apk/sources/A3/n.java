package A3;

import android.os.Parcel;
import android.os.Parcelable;
import y3.u;

public final class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new m(0);

    /* renamed from: a  reason: collision with root package name */
    public int f110a;

    /* renamed from: b  reason: collision with root package name */
    public u f111b;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f110a);
        parcel.writeParcelable(this.f111b, 0);
    }
}
