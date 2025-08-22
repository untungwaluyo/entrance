package F2;

import A3.m;
import I2.C0083o;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class d extends a {
    public static final Parcelable.Creator<d> CREATOR = new m(4);

    /* renamed from: a  reason: collision with root package name */
    public final String f1138a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1139b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1140c;

    public d(int i6, long j, String str) {
        this.f1138a = str;
        this.f1139b = i6;
        this.f1140c = j;
    }

    public final long a() {
        long j = this.f1140c;
        if (j == -1) {
            return (long) this.f1139b;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f1138a;
            if (((str == null || !str.equals(dVar.f1138a)) && (str != null || dVar.f1138a != null)) || a() != dVar.a()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1138a, Long.valueOf(a())});
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        oVar.a(this.f1138a, "name");
        oVar.a(Long.valueOf(a()), "version");
        return oVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.B(parcel, 1, this.f1138a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f1139b);
        long a3 = a();
        e.G(parcel, 3, 8);
        parcel.writeLong(a3);
        e.F(parcel, E9);
    }

    public d(long j, String str) {
        this.f1138a = str;
        this.f1140c = j;
        this.f1139b = -1;
    }
}
