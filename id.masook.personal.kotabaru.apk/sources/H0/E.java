package H0;

import A3.m;
import android.os.Parcel;
import android.os.Parcelable;

public final class E implements Parcelable {
    public static final Parcelable.Creator<E> CREATOR = new m(9);

    /* renamed from: a  reason: collision with root package name */
    public int f1550a;

    /* renamed from: b  reason: collision with root package name */
    public int f1551b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1552c;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f1550a);
        parcel.writeInt(this.f1551b);
        parcel.writeInt(this.f1552c ? 1 : 0);
    }
}
