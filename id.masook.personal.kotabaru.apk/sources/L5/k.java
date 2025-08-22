package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;

public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new m(28);

    /* renamed from: a  reason: collision with root package name */
    public final Integer f3801a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f3802b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f3803c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3804d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3805e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3806f;

    /* renamed from: g  reason: collision with root package name */
    public final String f3807g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f3808h;

    /* renamed from: i  reason: collision with root package name */
    public final Integer f3809i;
    public final Integer j;

    public k(Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, Integer num4, Integer num5, Integer num6) {
        this.f3801a = num;
        this.f3802b = num2;
        this.f3803c = num3;
        this.f3804d = str;
        this.f3805e = str2;
        this.f3806f = str3;
        this.f3807g = str4;
        this.f3808h = num4;
        this.f3809i = num5;
        this.j = num6;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (kotlin.jvm.internal.k.a(this.f3801a, kVar.f3801a) && kotlin.jvm.internal.k.a(this.f3802b, kVar.f3802b) && kotlin.jvm.internal.k.a(this.f3803c, kVar.f3803c) && kotlin.jvm.internal.k.a(this.f3804d, kVar.f3804d) && kotlin.jvm.internal.k.a(this.f3805e, kVar.f3805e) && kotlin.jvm.internal.k.a(this.f3806f, kVar.f3806f) && kotlin.jvm.internal.k.a(this.f3807g, kVar.f3807g) && kotlin.jvm.internal.k.a(this.f3808h, kVar.f3808h) && kotlin.jvm.internal.k.a(this.f3809i, kVar.f3809i) && kotlin.jvm.internal.k.a(this.j, kVar.j)) {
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
        Integer num = this.f3801a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i18 = i6 * 31;
        Integer num2 = this.f3802b;
        if (num2 == null) {
            i9 = 0;
        } else {
            i9 = num2.hashCode();
        }
        int i19 = (i18 + i9) * 31;
        Integer num3 = this.f3803c;
        if (num3 == null) {
            i10 = 0;
        } else {
            i10 = num3.hashCode();
        }
        int i20 = (i19 + i10) * 31;
        String str = this.f3804d;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i21 = (i20 + i11) * 31;
        String str2 = this.f3805e;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        String str3 = this.f3806f;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str4 = this.f3807g;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        Integer num4 = this.f3808h;
        if (num4 == null) {
            i15 = 0;
        } else {
            i15 = num4.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        Integer num5 = this.f3809i;
        if (num5 == null) {
            i16 = 0;
        } else {
            i16 = num5.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        Integer num6 = this.j;
        if (num6 != null) {
            i17 = num6.hashCode();
        }
        return i26 + i17;
    }

    public final String toString() {
        return "SaldoCutiVo(cutiKategoriId=" + this.f3801a + ", sisa=" + this.f3802b + ", total=" + this.f3803c + ", nama=" + this.f3804d + ", singkat=" + this.f3805e + ", tglMulai=" + this.f3806f + ", tglSelesai=" + this.f3807g + ", digunakan=" + this.f3808h + ", maksAjuan=" + this.f3809i + ", isSaldo=" + this.j + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        kotlin.jvm.internal.k.f(parcel, "dest");
        Integer num = this.f3801a;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        Integer num2 = this.f3802b;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        Integer num3 = this.f3803c;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        parcel.writeString(this.f3804d);
        parcel.writeString(this.f3805e);
        parcel.writeString(this.f3806f);
        parcel.writeString(this.f3807g);
        Integer num4 = this.f3808h;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num4);
        }
        Integer num5 = this.f3809i;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num5);
        }
        Integer num6 = this.j;
        if (num6 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num6);
        }
    }
}
