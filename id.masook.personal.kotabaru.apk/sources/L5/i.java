package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new m(26);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3784a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f3785b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3786c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3787d;

    /* renamed from: e  reason: collision with root package name */
    public final Double f3788e;

    /* renamed from: f  reason: collision with root package name */
    public final Double f3789f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3790g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3791h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3792i;
    public final String j;

    public i(Long l5, Long l7, String str, String str2, Double d9, Double d10, String str3, String str4, String str5, String str6) {
        this.f3784a = l5;
        this.f3785b = l7;
        this.f3786c = str;
        this.f3787d = str2;
        this.f3788e = d9;
        this.f3789f = d10;
        this.f3790g = str3;
        this.f3791h = str4;
        this.f3792i = str5;
        this.j = str6;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (k.a(this.f3784a, iVar.f3784a) && k.a(this.f3785b, iVar.f3785b) && k.a(this.f3786c, iVar.f3786c) && k.a(this.f3787d, iVar.f3787d) && k.a(this.f3788e, iVar.f3788e) && k.a(this.f3789f, iVar.f3789f) && k.a(this.f3790g, iVar.f3790g) && k.a(this.f3791h, iVar.f3791h) && k.a(this.f3792i, iVar.f3792i) && k.a(this.j, iVar.j)) {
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
        int i15;
        int i16;
        int i17 = 0;
        Long l5 = this.f3784a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i18 = i6 * 31;
        Long l7 = this.f3785b;
        if (l7 == null) {
            i9 = 0;
        } else {
            i9 = l7.hashCode();
        }
        int i19 = (i18 + i9) * 31;
        String str = this.f3786c;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i20 = (i19 + i10) * 31;
        String str2 = this.f3787d;
        if (str2 == null) {
            i11 = 0;
        } else {
            i11 = str2.hashCode();
        }
        int i21 = (i20 + i11) * 31;
        Double d9 = this.f3788e;
        if (d9 == null) {
            i12 = 0;
        } else {
            i12 = d9.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        Double d10 = this.f3789f;
        if (d10 == null) {
            i13 = 0;
        } else {
            i13 = d10.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str3 = this.f3790g;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        String str4 = this.f3791h;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        String str5 = this.f3792i;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        String str6 = this.j;
        if (str6 != null) {
            i17 = str6.hashCode();
        }
        return i26 + i17;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresensiManual(id=");
        sb.append(this.f3784a);
        sb.append(", userId=");
        sb.append(this.f3785b);
        sb.append(", lokasiPresensiId=");
        sb.append(this.f3786c);
        sb.append(", kode=");
        sb.append(this.f3787d);
        sb.append(", latitude=");
        sb.append(this.f3788e);
        sb.append(", longitude=");
        sb.append(this.f3789f);
        sb.append(", namaPerangkat=");
        sb.append(this.f3790g);
        sb.append(", nama=");
        sb.append(this.f3791h);
        sb.append(", waktuScan=");
        sb.append(this.f3792i);
        sb.append(", photoPath=");
        return c.n(sb, this.j, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3784a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        Long l7 = this.f3785b;
        if (l7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l7.longValue());
        }
        parcel.writeString(this.f3786c);
        parcel.writeString(this.f3787d);
        Double d9 = this.f3788e;
        if (d9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d9.doubleValue());
        }
        Double d10 = this.f3789f;
        if (d10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d10.doubleValue());
        }
        parcel.writeString(this.f3790g);
        parcel.writeString(this.f3791h);
        parcel.writeString(this.f3792i);
        parcel.writeString(this.j);
    }
}
