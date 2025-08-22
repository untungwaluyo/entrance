package Y2;

import I2.D;
import M2.d;
import V2.m;
import V2.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import java.util.Arrays;
import z.e;

public final class a extends J2.a {
    public static final Parcelable.Creator<a> CREATOR = new N5.a(18);

    /* renamed from: a  reason: collision with root package name */
    public final long f6457a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6458b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6459c;

    /* renamed from: d  reason: collision with root package name */
    public final long f6460d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6461e;

    /* renamed from: f  reason: collision with root package name */
    public final int f6462f;

    /* renamed from: g  reason: collision with root package name */
    public final WorkSource f6463g;

    /* renamed from: h  reason: collision with root package name */
    public final m f6464h;

    public a(long j, int i6, int i9, long j5, boolean z9, int i10, WorkSource workSource, m mVar) {
        this.f6457a = j;
        this.f6458b = i6;
        this.f6459c = i9;
        this.f6460d = j5;
        this.f6461e = z9;
        this.f6462f = i10;
        this.f6463g = workSource;
        this.f6464h = mVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f6457a == aVar.f6457a && this.f6458b == aVar.f6458b && this.f6459c == aVar.f6459c && this.f6460d == aVar.f6460d && this.f6461e == aVar.f6461e && this.f6462f == aVar.f6462f && D.j(this.f6463g, aVar.f6463g) && D.j(this.f6464h, aVar.f6464h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f6457a), Integer.valueOf(this.f6458b), Integer.valueOf(this.f6459c), Long.valueOf(this.f6460d)});
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder b9 = e.b("CurrentLocationRequest[");
        b9.append(b.c(this.f6459c));
        long j = this.f6457a;
        if (j != Long.MAX_VALUE) {
            b9.append(", maxAge=");
            r.a(j, b9);
        }
        long j5 = this.f6460d;
        if (j5 != Long.MAX_VALUE) {
            b9.append(", duration=");
            b9.append(j5);
            b9.append("ms");
        }
        int i6 = this.f6458b;
        if (i6 != 0) {
            b9.append(", ");
            if (i6 == 0) {
                str2 = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i6 == 1) {
                str2 = "GRANULARITY_COARSE";
            } else if (i6 == 2) {
                str2 = "GRANULARITY_FINE";
            } else {
                throw new IllegalArgumentException();
            }
            b9.append(str2);
        }
        if (this.f6461e) {
            b9.append(", bypass");
        }
        int i9 = this.f6462f;
        if (i9 != 0) {
            b9.append(", ");
            if (i9 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i9 == 1) {
                str = "THROTTLE_ALWAYS";
            } else if (i9 == 2) {
                str = "THROTTLE_NEVER";
            } else {
                throw new IllegalArgumentException();
            }
            b9.append(str);
        }
        WorkSource workSource = this.f6463g;
        if (!d.c(workSource)) {
            b9.append(", workSource=");
            b9.append(workSource);
        }
        m mVar = this.f6464h;
        if (mVar != null) {
            b9.append(", impersonation=");
            b9.append(mVar);
        }
        b9.append(']');
        return b9.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = K5.e.E(parcel, 20293);
        K5.e.G(parcel, 1, 8);
        parcel.writeLong(this.f6457a);
        K5.e.G(parcel, 2, 4);
        parcel.writeInt(this.f6458b);
        K5.e.G(parcel, 3, 4);
        parcel.writeInt(this.f6459c);
        K5.e.G(parcel, 4, 8);
        parcel.writeLong(this.f6460d);
        K5.e.G(parcel, 5, 4);
        parcel.writeInt(this.f6461e ? 1 : 0);
        K5.e.A(parcel, 6, this.f6463g, i6);
        K5.e.G(parcel, 7, 4);
        parcel.writeInt(this.f6462f);
        K5.e.A(parcel, 9, this.f6464h, i6);
        K5.e.F(parcel, E9);
    }
}
