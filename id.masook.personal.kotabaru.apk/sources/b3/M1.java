package b3;

import I2.D;
import J2.a;
import android.os.Parcel;
import android.os.Parcelable;

public final class M1 extends a {
    public static final Parcelable.Creator<M1> CREATOR = new C0362j(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f8280a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8281b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8282c;

    /* renamed from: d  reason: collision with root package name */
    public final Long f8283d;

    /* renamed from: e  reason: collision with root package name */
    public final String f8284e;

    /* renamed from: f  reason: collision with root package name */
    public final String f8285f;

    /* renamed from: g  reason: collision with root package name */
    public final Double f8286g;

    public M1(int i6, String str, long j, Long l5, Float f9, String str2, String str3, Double d9) {
        this.f8280a = i6;
        this.f8281b = str;
        this.f8282c = j;
        this.f8283d = l5;
        this.f8286g = i6 == 1 ? f9 != null ? Double.valueOf(f9.doubleValue()) : null : d9;
        this.f8284e = str2;
        this.f8285f = str3;
    }

    public final Object a() {
        Long l5 = this.f8283d;
        if (l5 != null) {
            return l5;
        }
        Double d9 = this.f8286g;
        if (d9 != null) {
            return d9;
        }
        String str = this.f8284e;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        C0362j.b(this, parcel);
    }

    public M1(long j, Object obj, String str, String str2) {
        D.d(str);
        this.f8280a = 2;
        this.f8281b = str;
        this.f8282c = j;
        this.f8285f = str2;
        if (obj == null) {
            this.f8283d = null;
            this.f8286g = null;
            this.f8284e = null;
        } else if (obj instanceof Long) {
            this.f8283d = (Long) obj;
            this.f8286g = null;
            this.f8284e = null;
        } else if (obj instanceof String) {
            this.f8283d = null;
            this.f8286g = null;
            this.f8284e = (String) obj;
        } else if (obj instanceof Double) {
            this.f8283d = null;
            this.f8286g = (Double) obj;
            this.f8284e = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public M1(b3.N1 r7) {
        /*
            r6 = this;
            java.lang.String r4 = r7.f8292c
            java.lang.Object r3 = r7.f8294e
            java.lang.String r5 = r7.f8291b
            long r1 = r7.f8293d
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.M1.<init>(b3.N1):void");
    }
}
