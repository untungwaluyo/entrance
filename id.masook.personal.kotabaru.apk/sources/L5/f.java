package L5;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class f implements Parcelable {
    public static final e CREATOR = new Object();

    /* renamed from: A  reason: collision with root package name */
    public final Double f3735A;

    /* renamed from: B  reason: collision with root package name */
    public final Boolean f3736B;

    /* renamed from: C  reason: collision with root package name */
    public final Double f3737C;

    /* renamed from: D  reason: collision with root package name */
    public final String f3738D;

    /* renamed from: E  reason: collision with root package name */
    public final String f3739E;

    /* renamed from: F  reason: collision with root package name */
    public final Integer f3740F;

    /* renamed from: G  reason: collision with root package name */
    public final Integer f3741G;

    /* renamed from: a  reason: collision with root package name */
    public final Long f3742a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f3743b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3744c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3745d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3746e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3747f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3748g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3749h;

    /* renamed from: i  reason: collision with root package name */
    public final String f3750i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final Integer f3751k;

    /* renamed from: l  reason: collision with root package name */
    public final Integer f3752l;

    /* renamed from: m  reason: collision with root package name */
    public final Integer f3753m;

    /* renamed from: n  reason: collision with root package name */
    public final Integer f3754n;

    /* renamed from: o  reason: collision with root package name */
    public final String f3755o;

    /* renamed from: p  reason: collision with root package name */
    public final String f3756p;

    /* renamed from: q  reason: collision with root package name */
    public final String f3757q;

    /* renamed from: r  reason: collision with root package name */
    public final String f3758r;

    /* renamed from: s  reason: collision with root package name */
    public final String f3759s;

    /* renamed from: t  reason: collision with root package name */
    public final String f3760t;

    /* renamed from: u  reason: collision with root package name */
    public final String f3761u;

    /* renamed from: v  reason: collision with root package name */
    public final String f3762v;

    /* renamed from: w  reason: collision with root package name */
    public final Long f3763w;
    public final Integer x;

    /* renamed from: y  reason: collision with root package name */
    public final Long f3764y;

    /* renamed from: z  reason: collision with root package name */
    public final Double f3765z;

    public f(Long l5, Long l7, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Integer num2, Integer num3, Integer num4, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Long l8, Integer num5, Long l9, Double d9, Double d10, Boolean bool, Double d11, String str17, String str18, Integer num6, Integer num7) {
        this.f3742a = l5;
        this.f3743b = l7;
        this.f3744c = str;
        this.f3745d = str2;
        this.f3746e = str3;
        this.f3747f = str4;
        this.f3748g = str5;
        this.f3749h = str6;
        this.f3750i = str7;
        this.j = str8;
        this.f3751k = num;
        this.f3752l = num2;
        this.f3753m = num3;
        this.f3754n = num4;
        this.f3755o = str9;
        this.f3756p = str10;
        this.f3757q = str11;
        this.f3758r = str12;
        this.f3759s = str13;
        this.f3760t = str14;
        this.f3761u = str15;
        this.f3762v = str16;
        this.f3763w = l8;
        this.x = num5;
        this.f3764y = l9;
        this.f3765z = d9;
        this.f3735A = d10;
        this.f3736B = bool;
        this.f3737C = d11;
        this.f3738D = str17;
        this.f3739E = str18;
        this.f3740F = num6;
        this.f3741G = num7;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (k.a(this.f3742a, fVar.f3742a) && k.a(this.f3743b, fVar.f3743b) && k.a(this.f3744c, fVar.f3744c) && k.a(this.f3745d, fVar.f3745d) && k.a(this.f3746e, fVar.f3746e) && k.a(this.f3747f, fVar.f3747f) && k.a(this.f3748g, fVar.f3748g) && k.a(this.f3749h, fVar.f3749h) && k.a(this.f3750i, fVar.f3750i) && k.a(this.j, fVar.j) && k.a(this.f3751k, fVar.f3751k) && k.a(this.f3752l, fVar.f3752l) && k.a(this.f3753m, fVar.f3753m) && k.a(this.f3754n, fVar.f3754n) && k.a(this.f3755o, fVar.f3755o) && k.a(this.f3756p, fVar.f3756p) && k.a(this.f3757q, fVar.f3757q) && k.a(this.f3758r, fVar.f3758r) && k.a(this.f3759s, fVar.f3759s) && k.a(this.f3760t, fVar.f3760t) && k.a(this.f3761u, fVar.f3761u) && k.a(this.f3762v, fVar.f3762v) && k.a(this.f3763w, fVar.f3763w) && k.a(this.x, fVar.x) && k.a(this.f3764y, fVar.f3764y) && k.a(this.f3765z, fVar.f3765z) && k.a(this.f3735A, fVar.f3735A) && k.a(this.f3736B, fVar.f3736B) && k.a(this.f3737C, fVar.f3737C) && k.a(this.f3738D, fVar.f3738D) && k.a(this.f3739E, fVar.f3739E) && k.a(this.f3740F, fVar.f3740F) && k.a(this.f3741G, fVar.f3741G)) {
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
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40 = 0;
        Long l5 = this.f3742a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i41 = i6 * 31;
        Long l7 = this.f3743b;
        if (l7 == null) {
            i9 = 0;
        } else {
            i9 = l7.hashCode();
        }
        int i42 = (i41 + i9) * 31;
        String str = this.f3744c;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i43 = (i42 + i10) * 31;
        String str2 = this.f3745d;
        if (str2 == null) {
            i11 = 0;
        } else {
            i11 = str2.hashCode();
        }
        int i44 = (i43 + i11) * 31;
        String str3 = this.f3746e;
        if (str3 == null) {
            i12 = 0;
        } else {
            i12 = str3.hashCode();
        }
        int i45 = (i44 + i12) * 31;
        String str4 = this.f3747f;
        if (str4 == null) {
            i13 = 0;
        } else {
            i13 = str4.hashCode();
        }
        int i46 = (i45 + i13) * 31;
        String str5 = this.f3748g;
        if (str5 == null) {
            i14 = 0;
        } else {
            i14 = str5.hashCode();
        }
        int i47 = (i46 + i14) * 31;
        String str6 = this.f3749h;
        if (str6 == null) {
            i15 = 0;
        } else {
            i15 = str6.hashCode();
        }
        int i48 = (i47 + i15) * 31;
        String str7 = this.f3750i;
        if (str7 == null) {
            i16 = 0;
        } else {
            i16 = str7.hashCode();
        }
        int i49 = (i48 + i16) * 31;
        String str8 = this.j;
        if (str8 == null) {
            i17 = 0;
        } else {
            i17 = str8.hashCode();
        }
        int i50 = (i49 + i17) * 31;
        Integer num = this.f3751k;
        if (num == null) {
            i18 = 0;
        } else {
            i18 = num.hashCode();
        }
        int i51 = (i50 + i18) * 31;
        Integer num2 = this.f3752l;
        if (num2 == null) {
            i19 = 0;
        } else {
            i19 = num2.hashCode();
        }
        int i52 = (i51 + i19) * 31;
        Integer num3 = this.f3753m;
        if (num3 == null) {
            i20 = 0;
        } else {
            i20 = num3.hashCode();
        }
        int i53 = (i52 + i20) * 31;
        Integer num4 = this.f3754n;
        if (num4 == null) {
            i21 = 0;
        } else {
            i21 = num4.hashCode();
        }
        int i54 = (i53 + i21) * 31;
        String str9 = this.f3755o;
        if (str9 == null) {
            i22 = 0;
        } else {
            i22 = str9.hashCode();
        }
        int i55 = (i54 + i22) * 31;
        String str10 = this.f3756p;
        if (str10 == null) {
            i23 = 0;
        } else {
            i23 = str10.hashCode();
        }
        int i56 = (i55 + i23) * 31;
        String str11 = this.f3757q;
        if (str11 == null) {
            i24 = 0;
        } else {
            i24 = str11.hashCode();
        }
        int i57 = (i56 + i24) * 31;
        String str12 = this.f3758r;
        if (str12 == null) {
            i25 = 0;
        } else {
            i25 = str12.hashCode();
        }
        int i58 = (i57 + i25) * 31;
        String str13 = this.f3759s;
        if (str13 == null) {
            i26 = 0;
        } else {
            i26 = str13.hashCode();
        }
        int i59 = (i58 + i26) * 31;
        String str14 = this.f3760t;
        if (str14 == null) {
            i27 = 0;
        } else {
            i27 = str14.hashCode();
        }
        int i60 = (i59 + i27) * 31;
        String str15 = this.f3761u;
        if (str15 == null) {
            i28 = 0;
        } else {
            i28 = str15.hashCode();
        }
        int i61 = (i60 + i28) * 31;
        String str16 = this.f3762v;
        if (str16 == null) {
            i29 = 0;
        } else {
            i29 = str16.hashCode();
        }
        int i62 = (i61 + i29) * 31;
        Long l8 = this.f3763w;
        if (l8 == null) {
            i30 = 0;
        } else {
            i30 = l8.hashCode();
        }
        int i63 = (i62 + i30) * 31;
        Integer num5 = this.x;
        if (num5 == null) {
            i31 = 0;
        } else {
            i31 = num5.hashCode();
        }
        int i64 = (i63 + i31) * 31;
        Long l9 = this.f3764y;
        if (l9 == null) {
            i32 = 0;
        } else {
            i32 = l9.hashCode();
        }
        int i65 = (i64 + i32) * 31;
        Double d9 = this.f3765z;
        if (d9 == null) {
            i33 = 0;
        } else {
            i33 = d9.hashCode();
        }
        int i66 = (i65 + i33) * 31;
        Double d10 = this.f3735A;
        if (d10 == null) {
            i34 = 0;
        } else {
            i34 = d10.hashCode();
        }
        int i67 = (i66 + i34) * 31;
        Boolean bool = this.f3736B;
        if (bool == null) {
            i35 = 0;
        } else {
            i35 = bool.hashCode();
        }
        int i68 = (i67 + i35) * 31;
        Double d11 = this.f3737C;
        if (d11 == null) {
            i36 = 0;
        } else {
            i36 = d11.hashCode();
        }
        int i69 = (i68 + i36) * 31;
        String str17 = this.f3738D;
        if (str17 == null) {
            i37 = 0;
        } else {
            i37 = str17.hashCode();
        }
        int i70 = (i69 + i37) * 31;
        String str18 = this.f3739E;
        if (str18 == null) {
            i38 = 0;
        } else {
            i38 = str18.hashCode();
        }
        int i71 = (i70 + i38) * 31;
        Integer num6 = this.f3740F;
        if (num6 == null) {
            i39 = 0;
        } else {
            i39 = num6.hashCode();
        }
        int i72 = (i71 + i39) * 31;
        Integer num7 = this.f3741G;
        if (num7 != null) {
            i40 = num7.hashCode();
        }
        return i72 + i40;
    }

    public final String toString() {
        return "Jadwal(id=" + this.f3742a + ", jadwalDetailId=" + this.f3743b + ", version=" + this.f3744c + ", hari=" + this.f3745d + ", jamDatang=" + this.f3746e + ", jamPulang=" + this.f3747f + ", jamIstirahatMulai=" + this.f3748g + ", jamIstirahatSelesai=" + this.f3749h + ", jamToleransiDatang=" + this.f3750i + ", jamToleransiPulang=" + this.j + ", toleransiDatang=" + this.f3751k + ", toleransiPulang=" + this.f3752l + ", toleransiIstirahatMulai=" + this.f3753m + ", toleransiIstirahatSelesai=" + this.f3754n + ", batasJamDatangMulai=" + this.f3755o + ", batasJamDatangAkhir=" + this.f3756p + ", batasJamPulangMulai=" + this.f3757q + ", batasJamPulangAkhir=" + this.f3758r + ", batasAwalJamIstirahatMulai=" + this.f3759s + ", batasAwalJamIstirahatSelesai=" + this.f3760t + ", batasAkhirJamIstirahatMulai=" + this.f3761u + ", batasAkhirJamIstirahatSelesai=" + this.f3762v + ", konfigurasiJadwalId=" + this.f3763w + ", kTipeJadwal=" + this.x + ", userId=" + this.f3764y + ", latitude=" + this.f3765z + ", longitude=" + this.f3735A + ", isRadius=" + this.f3736B + ", radius=" + this.f3737C + ", jamToleransiIstirahatMulai=" + this.f3738D + ", jamToleransiIstirahatSelesai=" + this.f3739E + ", kJenisPresensi=" + this.f3740F + ", isJadwalDisable=" + this.f3741G + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "parcel");
        parcel.writeValue(this.f3742a);
        parcel.writeValue(this.f3743b);
        parcel.writeString(this.f3744c);
        parcel.writeString(this.f3745d);
        parcel.writeString(this.f3746e);
        parcel.writeString(this.f3747f);
        parcel.writeString(this.f3748g);
        parcel.writeString(this.f3749h);
        parcel.writeString(this.f3750i);
        parcel.writeString(this.j);
        parcel.writeValue(this.f3751k);
        parcel.writeValue(this.f3752l);
        parcel.writeValue(this.f3753m);
        parcel.writeValue(this.f3754n);
        parcel.writeString(this.f3755o);
        parcel.writeString(this.f3756p);
        parcel.writeString(this.f3757q);
        parcel.writeString(this.f3758r);
        parcel.writeString(this.f3759s);
        parcel.writeString(this.f3760t);
        parcel.writeString(this.f3761u);
        parcel.writeString(this.f3762v);
        parcel.writeValue(this.f3763w);
        parcel.writeValue(this.x);
        parcel.writeValue(this.f3764y);
        parcel.writeValue(this.f3765z);
        parcel.writeValue(this.f3735A);
        parcel.writeValue(this.f3736B);
        parcel.writeValue(this.f3737C);
        parcel.writeValue(this.f3738D);
        parcel.writeValue(this.f3739E);
        parcel.writeValue(this.f3740F);
        parcel.writeValue(this.f3741G);
    }
}
