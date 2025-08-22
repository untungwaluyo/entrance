package I2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public final class r extends a {
    public static final Parcelable.Creator<r> CREATOR = new m(13);

    /* renamed from: a  reason: collision with root package name */
    public final int f2548a;

    /* renamed from: b  reason: collision with root package name */
    public List f2549b;

    public r(int i6, List list) {
        this.f2548a = i6;
        this.f2549b = list;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2548a);
        e.D(parcel, 2, this.f2549b);
        e.F(parcel, E9);
    }
}
