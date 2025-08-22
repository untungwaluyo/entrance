package E2;

import K5.e;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class a extends J2.a {
    public static final Parcelable.Creator<a> CREATOR = new c(0);

    /* renamed from: a  reason: collision with root package name */
    public final Intent f937a;

    public a(Intent intent) {
        this.f937a = intent;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.A(parcel, 1, this.f937a, i6);
        e.F(parcel, E9);
    }
}
