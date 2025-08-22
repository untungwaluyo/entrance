package I2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: I2.f  reason: case insensitive filesystem */
public final class C0074f extends a {
    public static final Parcelable.Creator<C0074f> CREATOR = new m(12);

    /* renamed from: a  reason: collision with root package name */
    public final int f2497a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2498b;

    public C0074f(int i6, String str) {
        this.f2497a = i6;
        this.f2498b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0074f)) {
            return false;
        }
        C0074f fVar = (C0074f) obj;
        if (fVar.f2497a != this.f2497a || !D.j(fVar.f2498b, this.f2498b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2497a;
    }

    public final String toString() {
        return this.f2497a + ":" + this.f2498b;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2497a);
        e.B(parcel, 2, this.f2498b);
        e.F(parcel, E9);
    }
}
