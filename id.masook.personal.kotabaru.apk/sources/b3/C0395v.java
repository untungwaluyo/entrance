package b3;

import J2.a;
import K5.e;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* renamed from: b3.v  reason: case insensitive filesystem */
public final class C0395v extends a implements Iterable {
    public static final Parcelable.Creator<C0395v> CREATOR = new C0362j(1);

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f8782a;

    public C0395v(Bundle bundle) {
        this.f8782a = bundle;
    }

    public final Object a(String str) {
        return this.f8782a.get(str);
    }

    public final Double b() {
        return Double.valueOf(this.f8782a.getDouble("value"));
    }

    public final String c() {
        return this.f8782a.getString("currency");
    }

    public final Bundle f() {
        return new Bundle(this.f8782a);
    }

    public final Iterator iterator() {
        return new C0393u(this);
    }

    public final String toString() {
        return this.f8782a.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.y(parcel, 2, f());
        e.F(parcel, E9);
    }
}
