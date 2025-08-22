package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new m(27);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3793a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3794b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3795c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3796d;

    /* renamed from: e  reason: collision with root package name */
    public final Double f3797e;

    /* renamed from: f  reason: collision with root package name */
    public final Double f3798f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3799g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3800h;

    public j(Long l5, String str, String str2, String str3, Double d9, Double d10, String str4, String str5) {
        this.f3793a = l5;
        this.f3794b = str;
        this.f3795c = str2;
        this.f3796d = str3;
        this.f3797e = d9;
        this.f3798f = d10;
        this.f3799g = str4;
        this.f3800h = str5;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (k.a(this.f3793a, jVar.f3793a) && k.a(this.f3794b, jVar.f3794b) && k.a(this.f3795c, jVar.f3795c) && k.a(this.f3796d, jVar.f3796d) && k.a(this.f3797e, jVar.f3797e) && k.a(this.f3798f, jVar.f3798f) && k.a(this.f3799g, jVar.f3799g) && k.a(this.f3800h, jVar.f3800h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        Long l5 = this.f3793a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i16 = i6 * 31;
        String str = this.f3794b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i17 = (i16 + i9) * 31;
        String str2 = this.f3795c;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i18 = (i17 + i10) * 31;
        String str3 = this.f3796d;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i19 = (i18 + i11) * 31;
        Double d9 = this.f3797e;
        if (d9 == null) {
            i12 = 0;
        } else {
            i12 = d9.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        Double d10 = this.f3798f;
        if (d10 == null) {
            i13 = 0;
        } else {
            i13 = d10.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.f3799g;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.f3800h;
        if (str5 != null) {
            i15 = str5.hashCode();
        }
        return i22 + i15;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresensiNonBiometrik(id=");
        sb.append(this.f3793a);
        sb.append(", user_id=");
        sb.append(this.f3794b);
        sb.append(", waktu_scan=");
        sb.append(this.f3795c);
        sb.append(", kode=");
        sb.append(this.f3796d);
        sb.append(", latitude=");
        sb.append(this.f3797e);
        sb.append(", longitude=");
        sb.append(this.f3798f);
        sb.append(", nama_perangkat=");
        sb.append(this.f3799g);
        sb.append(", percobaan_ke=");
        return c.n(sb, this.f3800h, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3793a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        parcel.writeString(this.f3794b);
        parcel.writeString(this.f3795c);
        parcel.writeString(this.f3796d);
        Double d9 = this.f3797e;
        if (d9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d9.doubleValue());
        }
        Double d10 = this.f3798f;
        if (d10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d10.doubleValue());
        }
        parcel.writeString(this.f3799g);
        parcel.writeString(this.f3800h);
    }
}
