package I2;

import A3.m;
import F2.d;
import J2.a;
import K5.e;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class K extends a {
    public static final Parcelable.Creator<K> CREATOR = new m(18);

    /* renamed from: a  reason: collision with root package name */
    public Bundle f2448a;

    /* renamed from: b  reason: collision with root package name */
    public d[] f2449b;

    /* renamed from: c  reason: collision with root package name */
    public int f2450c;

    /* renamed from: d  reason: collision with root package name */
    public C0076h f2451d;

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.y(parcel, 1, this.f2448a);
        e.C(parcel, 2, this.f2449b, i6);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f2450c);
        e.A(parcel, 4, this.f2451d, i6);
        e.F(parcel, E9);
    }
}
