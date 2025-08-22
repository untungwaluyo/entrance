package s0;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;

/* renamed from: s0.B  reason: case insensitive filesystem */
public final class C1686B implements Parcelable {
    public static final Parcelable.Creator<C1686B> CREATOR = new C0362j(27);

    /* renamed from: a  reason: collision with root package name */
    public String f22891a;

    /* renamed from: b  reason: collision with root package name */
    public int f22892b;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f22891a);
        parcel.writeInt(this.f22892b);
    }
}
