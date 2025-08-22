package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new m(22);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3708a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3709b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3710c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3711d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3712e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3713f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3714g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3715h;

    public a(Long l5, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f3708a = l5;
        this.f3709b = str;
        this.f3710c = str2;
        this.f3711d = str3;
        this.f3712e = str4;
        this.f3713f = str5;
        this.f3714g = str6;
        this.f3715h = str7;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (k.a(this.f3708a, aVar.f3708a) && k.a(this.f3709b, aVar.f3709b) && k.a(this.f3710c, aVar.f3710c) && k.a(this.f3711d, aVar.f3711d) && k.a(this.f3712e, aVar.f3712e) && k.a(this.f3713f, aVar.f3713f) && k.a(this.f3714g, aVar.f3714g) && k.a(this.f3715h, aVar.f3715h)) {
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
        Long l5 = this.f3708a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i16 = i6 * 31;
        String str = this.f3709b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i17 = (i16 + i9) * 31;
        String str2 = this.f3710c;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i18 = (i17 + i10) * 31;
        String str3 = this.f3711d;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i19 = (i18 + i11) * 31;
        String str4 = this.f3712e;
        if (str4 == null) {
            i12 = 0;
        } else {
            i12 = str4.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str5 = this.f3713f;
        if (str5 == null) {
            i13 = 0;
        } else {
            i13 = str5.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str6 = this.f3714g;
        if (str6 == null) {
            i14 = 0;
        } else {
            i14 = str6.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str7 = this.f3715h;
        if (str7 != null) {
            i15 = str7.hashCode();
        }
        return i22 + i15;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AktivitasManual(id=");
        sb.append(this.f3708a);
        sb.append(", userId=");
        sb.append(this.f3709b);
        sb.append(", aktivitas=");
        sb.append(this.f3710c);
        sb.append(", waktu=");
        sb.append(this.f3711d);
        sb.append(", lokasiPresensiId=");
        sb.append(this.f3712e);
        sb.append(", presensiId=");
        sb.append(this.f3713f);
        sb.append(", presensiManualId=");
        sb.append(this.f3714g);
        sb.append(", isManual=");
        return c.n(sb, this.f3715h, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3708a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        parcel.writeString(this.f3709b);
        parcel.writeString(this.f3710c);
        parcel.writeString(this.f3711d);
        parcel.writeString(this.f3712e);
        parcel.writeString(this.f3713f);
        parcel.writeString(this.f3714g);
        parcel.writeString(this.f3715h);
    }
}
