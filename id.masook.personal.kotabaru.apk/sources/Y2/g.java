package Y2;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class g extends a {
    public static final Parcelable.Creator<g> CREATOR = new N5.a(15);

    /* renamed from: a  reason: collision with root package name */
    public final Status f6482a;

    /* renamed from: b  reason: collision with root package name */
    public final h f6483b;

    public g(Status status, h hVar) {
        this.f6482a = status;
        this.f6483b = hVar;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.A(parcel, 1, this.f6482a, i6);
        e.A(parcel, 2, this.f6483b, i6);
        e.F(parcel, E9);
    }
}
