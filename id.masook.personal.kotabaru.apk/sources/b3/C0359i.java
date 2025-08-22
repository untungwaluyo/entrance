package b3;

import J2.a;
import K5.e;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b3.i  reason: case insensitive filesystem */
public final class C0359i extends a {
    public static final Parcelable.Creator<C0359i> CREATOR = new C0362j(0);

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f8608a;

    public C0359i(Bundle bundle) {
        this.f8608a = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.y(parcel, 1, this.f8608a);
        e.F(parcel, E9);
    }
}
