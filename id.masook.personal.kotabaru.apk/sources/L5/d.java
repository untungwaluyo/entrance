package L5;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class d implements Parcelable {
    public static final c CREATOR = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Long f3725a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f3726b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3727c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3728d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3729e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3730f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3731g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3732h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3733i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final Integer f3734k;

    public d(Long l5, Long l7, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num) {
        this.f3725a = l5;
        this.f3726b = l7;
        this.f3727c = str;
        this.f3728d = str2;
        this.f3729e = str3;
        this.f3730f = str4;
        this.f3731g = str5;
        this.f3732h = str6;
        this.f3733i = str7;
        this.j = str8;
        this.f3734k = num;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (k.a(this.f3725a, dVar.f3725a) && k.a(this.f3726b, dVar.f3726b) && k.a(this.f3727c, dVar.f3727c) && k.a(this.f3728d, dVar.f3728d) && k.a(this.f3729e, dVar.f3729e) && k.a(this.f3730f, dVar.f3730f) && k.a(this.f3731g, dVar.f3731g) && k.a(this.f3732h, dVar.f3732h) && k.a(this.f3733i, dVar.f3733i) && k.a(this.j, dVar.j) && k.a(this.f3734k, dVar.f3734k)) {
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
        int i17;
        int i18 = 0;
        Long l5 = this.f3725a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i19 = i6 * 31;
        Long l7 = this.f3726b;
        if (l7 == null) {
            i9 = 0;
        } else {
            i9 = l7.hashCode();
        }
        int i20 = (i19 + i9) * 31;
        String str = this.f3727c;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i21 = (i20 + i10) * 31;
        String str2 = this.f3728d;
        if (str2 == null) {
            i11 = 0;
        } else {
            i11 = str2.hashCode();
        }
        int i22 = (i21 + i11) * 31;
        String str3 = this.f3729e;
        if (str3 == null) {
            i12 = 0;
        } else {
            i12 = str3.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str4 = this.f3730f;
        if (str4 == null) {
            i13 = 0;
        } else {
            i13 = str4.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str5 = this.f3731g;
        if (str5 == null) {
            i14 = 0;
        } else {
            i14 = str5.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str6 = this.f3732h;
        if (str6 == null) {
            i15 = 0;
        } else {
            i15 = str6.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str7 = this.f3733i;
        if (str7 == null) {
            i16 = 0;
        } else {
            i16 = str7.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        String str8 = this.j;
        if (str8 == null) {
            i17 = 0;
        } else {
            i17 = str8.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        Integer num = this.f3734k;
        if (num != null) {
            i18 = num.hashCode();
        }
        return i28 + i18;
    }

    public final String toString() {
        return "HistoryPresensi(id=" + this.f3725a + ", presensiId=" + this.f3726b + ", waktu_scan=" + this.f3727c + ", kode=" + this.f3728d + ", label=" + this.f3729e + ", latitude=" + this.f3730f + ", longitude=" + this.f3731g + ", namaPerangkat=" + this.f3732h + ", namaLokasi=" + this.f3733i + ", alamat=" + this.j + ", isManual=" + this.f3734k + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "parcel");
        parcel.writeValue(this.f3725a);
        parcel.writeValue(this.f3726b);
        parcel.writeString(this.f3727c);
        parcel.writeString(this.f3728d);
        parcel.writeString(this.f3729e);
        parcel.writeString(this.f3730f);
        parcel.writeString(this.f3731g);
        parcel.writeString(this.f3732h);
        parcel.writeString(this.f3733i);
        parcel.writeString(this.j);
        parcel.writeValue(this.f3734k);
    }
}
