package b3;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class D1 extends a {
    public static final Parcelable.Creator<D1> CREATOR = new C0362j(5);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8070a;

    public D1(ArrayList arrayList) {
        this.f8070a = arrayList;
    }

    public static D1 a(X0... x0Arr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(x0Arr[0].f8417a));
        return new D1(arrayList);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        ArrayList arrayList = this.f8070a;
        if (arrayList != null) {
            int E10 = e.E(parcel, 1);
            int size = arrayList.size();
            parcel.writeInt(size);
            for (int i9 = 0; i9 < size; i9++) {
                parcel.writeInt(((Integer) arrayList.get(i9)).intValue());
            }
            e.F(parcel, E10);
        }
        e.F(parcel, E9);
    }
}
