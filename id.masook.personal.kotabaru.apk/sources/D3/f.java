package d3;

import F2.b;
import I2.w;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;

public final class f extends a {
    public static final Parcelable.Creator<f> CREATOR = new C0362j(17);

    /* renamed from: a  reason: collision with root package name */
    public final int f15684a;

    /* renamed from: b  reason: collision with root package name */
    public final b f15685b;

    /* renamed from: c  reason: collision with root package name */
    public final w f15686c;

    public f(int i6, b bVar, w wVar) {
        this.f15684a = i6;
        this.f15685b = bVar;
        this.f15686c = wVar;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f15684a);
        e.A(parcel, 2, this.f15685b, i6);
        e.A(parcel, 3, this.f15686c, i6);
        e.F(parcel, E9);
    }
}
