package d3;

import J2.a;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.ArrayList;

public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new C0362j(16);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15682a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15683b;

    public e(String str, ArrayList arrayList) {
        this.f15682a = arrayList;
        this.f15683b = str;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = K5.e.E(parcel, 20293);
        ArrayList arrayList = this.f15682a;
        if (arrayList != null) {
            int E10 = K5.e.E(parcel, 1);
            parcel.writeStringList(arrayList);
            K5.e.F(parcel, E10);
        }
        K5.e.B(parcel, 2, this.f15683b);
        K5.e.F(parcel, E9);
    }
}
