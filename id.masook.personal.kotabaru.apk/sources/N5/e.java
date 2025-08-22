package N5;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a(3);
    @b("absenDatangUser")
    private String absenDatangUser;
    @b("absenIstirahatMulaiUser")
    private String absenIstirahatMulaiUser;
    @b("absenIstirahatSelesaiUser")
    private String absenIstirahatSelesaiUser;
    @b("absenPulangUser")
    private String absenPulangUser;
    @b("isNotLateAbsenDatang")
    private boolean isNotLateAbsenDatang;
    @b("isNotLateAbsenPulang")
    private boolean isNotLateAbsenPulang;
    @b("isNotLateIstirahatMulai")
    private boolean isNotLateIstirahatMulai;
    @b("isNotLateIstirahatSelesai")
    private boolean isNotLateIstirahatSelesai;
    @b("jadwalDetailId")
    private long jadwalDetailId;
    @b("today")
    private String today;

    public e() {
        this(0, "00:00:00", "00:00:00", "00:00:00", "00:00:00", "", false, false, false, false);
    }

    public final String a() {
        return this.absenDatangUser;
    }

    public final String b() {
        return this.absenIstirahatMulaiUser;
    }

    public final String c() {
        return this.absenIstirahatSelesaiUser;
    }

    public final String d() {
        return this.absenPulangUser;
    }

    public final int describeContents() {
        return 0;
    }

    public final long e() {
        return this.jadwalDetailId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (k.a(this.absenDatangUser, eVar.absenDatangUser) && k.a(this.absenPulangUser, eVar.absenPulangUser) && k.a(this.absenIstirahatMulaiUser, eVar.absenIstirahatMulaiUser) && k.a(this.absenIstirahatSelesaiUser, eVar.absenIstirahatSelesaiUser) && this.isNotLateAbsenDatang == eVar.isNotLateAbsenDatang && this.isNotLateAbsenPulang == eVar.isNotLateAbsenPulang && this.isNotLateIstirahatMulai == eVar.isNotLateIstirahatMulai && this.isNotLateIstirahatSelesai == eVar.isNotLateIstirahatSelesai && this.jadwalDetailId == eVar.jadwalDetailId && k.a(this.today, eVar.today)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.isNotLateAbsenDatang;
    }

    public final boolean g() {
        return this.isNotLateAbsenPulang;
    }

    public final boolean h() {
        return this.isNotLateIstirahatMulai;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int d9 = c.d(this.absenIstirahatSelesaiUser, c.d(this.absenIstirahatMulaiUser, c.d(this.absenPulangUser, this.absenDatangUser.hashCode() * 31, 31), 31), 31);
        int i11 = 1237;
        if (this.isNotLateAbsenDatang) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i12 = (d9 + i6) * 31;
        if (this.isNotLateAbsenPulang) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i13 = (i12 + i9) * 31;
        if (this.isNotLateIstirahatMulai) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i14 = (i13 + i10) * 31;
        if (this.isNotLateIstirahatSelesai) {
            i11 = 1231;
        }
        long j = this.jadwalDetailId;
        return this.today.hashCode() + ((((i14 + i11) * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final boolean i() {
        return this.isNotLateIstirahatSelesai;
    }

    public final String toString() {
        String str = this.absenDatangUser;
        String str2 = this.absenPulangUser;
        String str3 = this.absenIstirahatMulaiUser;
        String str4 = this.absenIstirahatSelesaiUser;
        boolean z9 = this.isNotLateAbsenDatang;
        boolean z10 = this.isNotLateAbsenPulang;
        boolean z11 = this.isNotLateIstirahatMulai;
        boolean z12 = this.isNotLateIstirahatSelesai;
        long j = this.jadwalDetailId;
        String str5 = this.today;
        StringBuilder sb = new StringBuilder("StatAbsenUser(absenDatangUser=");
        sb.append(str);
        sb.append(", absenPulangUser=");
        sb.append(str2);
        sb.append(", absenIstirahatMulaiUser=");
        c.p(sb, str3, ", absenIstirahatSelesaiUser=", str4, ", isNotLateAbsenDatang=");
        sb.append(z9);
        sb.append(", isNotLateAbsenPulang=");
        sb.append(z10);
        sb.append(", isNotLateIstirahatMulai=");
        sb.append(z11);
        sb.append(", isNotLateIstirahatSelesai=");
        sb.append(z12);
        sb.append(", jadwalDetailId=");
        sb.append(j);
        sb.append(", today=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.absenDatangUser);
        parcel.writeString(this.absenPulangUser);
        parcel.writeString(this.absenIstirahatMulaiUser);
        parcel.writeString(this.absenIstirahatSelesaiUser);
        parcel.writeInt(this.isNotLateAbsenDatang ? 1 : 0);
        parcel.writeInt(this.isNotLateAbsenPulang ? 1 : 0);
        parcel.writeInt(this.isNotLateIstirahatMulai ? 1 : 0);
        parcel.writeInt(this.isNotLateIstirahatSelesai ? 1 : 0);
        parcel.writeLong(this.jadwalDetailId);
        parcel.writeString(this.today);
    }

    public e(long j, String str, String str2, String str3, String str4, String str5, boolean z9, boolean z10, boolean z11, boolean z12) {
        k.f(str, "absenDatangUser");
        k.f(str2, "absenPulangUser");
        k.f(str3, "absenIstirahatMulaiUser");
        k.f(str4, "absenIstirahatSelesaiUser");
        k.f(str5, "today");
        this.absenDatangUser = str;
        this.absenPulangUser = str2;
        this.absenIstirahatMulaiUser = str3;
        this.absenIstirahatSelesaiUser = str4;
        this.isNotLateAbsenDatang = z9;
        this.isNotLateAbsenPulang = z10;
        this.isNotLateIstirahatMulai = z11;
        this.isNotLateIstirahatSelesai = z12;
        this.jadwalDetailId = j;
        this.today = str5;
    }
}
