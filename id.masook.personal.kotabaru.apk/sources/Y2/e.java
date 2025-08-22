package Y2;

import J2.a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;

public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new N5.a(14);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6479a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6480b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6481c;

    public e(ArrayList arrayList, boolean z9, boolean z10) {
        this.f6479a = arrayList;
        this.f6480b = z9;
        this.f6481c = z10;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = K5.e.E(parcel, 20293);
        K5.e.D(parcel, 1, Collections.unmodifiableList(this.f6479a));
        K5.e.G(parcel, 2, 4);
        parcel.writeInt(this.f6480b ? 1 : 0);
        K5.e.G(parcel, 3, 4);
        parcel.writeInt(this.f6481c ? 1 : 0);
        K5.e.F(parcel, E9);
    }
}
