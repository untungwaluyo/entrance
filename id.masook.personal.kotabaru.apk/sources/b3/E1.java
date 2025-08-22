package b3;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class E1 extends a {
    public static final Parcelable.Creator<E1> CREATOR = new C0362j(6);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8074a;

    public E1(ArrayList arrayList) {
        this.f8074a = arrayList;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.D(parcel, 1, this.f8074a);
        e.F(parcel, E9);
    }
}
