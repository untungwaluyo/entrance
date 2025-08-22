package b3;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

public final class z1 extends a {
    public static final Parcelable.Creator<z1> CREATOR = new C0362j(3);

    /* renamed from: a  reason: collision with root package name */
    public final String f8839a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8840b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8841c;

    public z1(int i6, long j, String str) {
        this.f8839a = str;
        this.f8840b = j;
        this.f8841c = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.B(parcel, 1, this.f8839a);
        e.G(parcel, 2, 8);
        parcel.writeLong(this.f8840b);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f8841c);
        e.F(parcel, E9);
    }
}
