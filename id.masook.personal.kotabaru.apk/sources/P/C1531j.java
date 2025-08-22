package p;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;

/* renamed from: p.j  reason: case insensitive filesystem */
public final class C1531j implements Parcelable {
    public static final Parcelable.Creator<C1531j> CREATOR = new C0362j(21);

    /* renamed from: a  reason: collision with root package name */
    public int f21820a;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f21820a);
    }
}
