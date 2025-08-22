package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new m(24);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3766a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3767b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f3768c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3769d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3770e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3771f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3772g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3773h;

    /* renamed from: i  reason: collision with root package name */
    public final Integer f3774i;
    public final Integer j;

    public g(Long l5, String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3) {
        this.f3766a = l5;
        this.f3767b = str;
        this.f3768c = num;
        this.f3769d = str2;
        this.f3770e = str3;
        this.f3771f = str4;
        this.f3772g = str5;
        this.f3773h = str6;
        this.f3774i = num2;
        this.j = num3;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (k.a(this.f3766a, gVar.f3766a) && k.a(this.f3767b, gVar.f3767b) && k.a(this.f3768c, gVar.f3768c) && k.a(this.f3769d, gVar.f3769d) && k.a(this.f3770e, gVar.f3770e) && k.a(this.f3771f, gVar.f3771f) && k.a(this.f3772g, gVar.f3772g) && k.a(this.f3773h, gVar.f3773h) && k.a(this.f3774i, gVar.f3774i) && k.a(this.j, gVar.j)) {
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
        Long l5 = this.f3766a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i18 = i6 * 31;
        String str = this.f3767b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i19 = (i18 + i9) * 31;
        Integer num = this.f3768c;
        if (num == null) {
            i10 = 0;
        } else {
            i10 = num.hashCode();
        }
        int i20 = (i19 + i10) * 31;
        String str2 = this.f3769d;
        if (str2 == null) {
            i11 = 0;
        } else {
            i11 = str2.hashCode();
        }
        int i21 = (i20 + i11) * 31;
        String str3 = this.f3770e;
        if (str3 == null) {
            i12 = 0;
        } else {
            i12 = str3.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        String str4 = this.f3771f;
        if (str4 == null) {
            i13 = 0;
        } else {
            i13 = str4.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str5 = this.f3772g;
        if (str5 == null) {
            i14 = 0;
        } else {
            i14 = str5.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        String str6 = this.f3773h;
        if (str6 == null) {
            i15 = 0;
        } else {
            i15 = str6.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        Integer num2 = this.f3774i;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        Integer num3 = this.j;
        if (num3 != null) {
            i17 = num3.hashCode();
        }
        return i26 + i17;
    }

    public final String toString() {
        return "KuesionerVo(id=" + this.f3766a + ", wktSelesai=" + this.f3767b + ", periodeId=" + this.f3768c + ", nama=" + this.f3769d + ", deskripsi=" + this.f3770e + ", persentase=" + this.f3771f + ", url=" + this.f3772g + ", modeKuesioner=" + this.f3773h + ", isRequired=" + this.f3774i + ", isSebelumPresensi=" + this.j + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3766a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        parcel.writeString(this.f3767b);
        Integer num = this.f3768c;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.f3769d);
        parcel.writeString(this.f3770e);
        parcel.writeString(this.f3771f);
        parcel.writeString(this.f3772g);
        parcel.writeString(this.f3773h);
        Integer num2 = this.f3774i;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Integer num3 = this.j;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
    }
}
