package V2;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class y extends a {
    public static final Parcelable.Creator<y> CREATOR = new N5.a(8);

    /* renamed from: a  reason: collision with root package name */
    public final Status f5960a;

    public y(Status status) {
        this.f5960a = status;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.A(parcel, 1, this.f5960a, i6);
        e.F(parcel, E9);
    }
}
