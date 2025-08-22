package F2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import v7.C1806a;
import w.C1807a;

public final class q extends a {
    public static final Parcelable.Creator<q> CREATOR = new m(5);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1171a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1172b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1173c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1174d;

    public q(String str, int i6, int i9, boolean z9) {
        this.f1171a = z9;
        this.f1172b = str;
        this.f1173c = C1807a.r(i6) - 1;
        this.f1174d = C1806a.o(i9) - 1;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f1171a ? 1 : 0);
        e.B(parcel, 2, this.f1172b);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f1173c);
        e.G(parcel, 4, 4);
        parcel.writeInt(this.f1174d);
        e.F(parcel, E9);
    }
}
