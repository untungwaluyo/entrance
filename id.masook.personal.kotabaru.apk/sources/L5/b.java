package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new m(23);

    /* renamed from: a  reason: collision with root package name */
    public final Integer f3716a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3717b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3718c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3719d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3720e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3721f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3722g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f3723h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3724i;
    public final String j;

    public b(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2, String str7, String str8) {
        this.f3716a = num;
        this.f3717b = str;
        this.f3718c = str2;
        this.f3719d = str3;
        this.f3720e = str4;
        this.f3721f = str5;
        this.f3722g = str6;
        this.f3723h = num2;
        this.f3724i = str7;
        this.j = str8;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (k.a(this.f3716a, bVar.f3716a) && k.a(this.f3717b, bVar.f3717b) && k.a(this.f3718c, bVar.f3718c) && k.a(this.f3719d, bVar.f3719d) && k.a(this.f3720e, bVar.f3720e) && k.a(this.f3721f, bVar.f3721f) && k.a(this.f3722g, bVar.f3722g) && k.a(this.f3723h, bVar.f3723h) && k.a(this.f3724i, bVar.f3724i) && k.a(this.j, bVar.j)) {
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
        Integer num = this.f3716a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i18 = i6 * 31;
        String str = this.f3717b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i19 = (i18 + i9) * 31;
        String str2 = this.f3718c;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i20 = (i19 + i10) * 31;
        String str3 = this.f3719d;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i21 = (i20 + i11) * 31;
        String str4 = this.f3720e;
        if (str4 == null) {
            i12 = 0;
        } else {
            i12 = str4.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        String str5 = this.f3721f;
        if (str5 == null) {
            i13 = 0;
        } else {
            i13 = str5.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str6 = this.f3722g;
        if (str6 == null) {
            i14 = 0;
        } else {
            i14 = str6.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        Integer num2 = this.f3723h;
        if (num2 == null) {
            i15 = 0;
        } else {
            i15 = num2.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        String str7 = this.f3724i;
        if (str7 == null) {
            i16 = 0;
        } else {
            i16 = str7.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        String str8 = this.j;
        if (str8 != null) {
            i17 = str8.hashCode();
        }
        return i26 + i17;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DaftarCuti(cutiId=");
        sb.append(this.f3716a);
        sb.append(", tglAkhir=");
        sb.append(this.f3717b);
        sb.append(", tglAwal=");
        sb.append(this.f3718c);
        sb.append(", keterangan=");
        sb.append(this.f3719d);
        sb.append(", fileLampiran=");
        sb.append(this.f3720e);
        sb.append(", nama=");
        sb.append(this.f3721f);
        sb.append(", lampiran=");
        sb.append(this.f3722g);
        sb.append(", kStatus=");
        sb.append(this.f3723h);
        sb.append(", status=");
        sb.append(this.f3724i);
        sb.append(", tingkat=");
        return c.n(sb, this.j, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.f3716a;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.f3717b);
        parcel.writeString(this.f3718c);
        parcel.writeString(this.f3719d);
        parcel.writeString(this.f3720e);
        parcel.writeString(this.f3721f);
        parcel.writeString(this.f3722g);
        Integer num2 = this.f3723h;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        parcel.writeString(this.f3724i);
        parcel.writeString(this.j);
    }
}
