package L5;

import A1.c;
import A3.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new m(29);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3810a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3811b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3812c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3813d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3814e;

    public l(Long l5, String str, String str2, String str3, String str4) {
        this.f3810a = l5;
        this.f3811b = str;
        this.f3812c = str2;
        this.f3813d = str3;
        this.f3814e = str4;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (k.a(this.f3810a, lVar.f3810a) && k.a(this.f3811b, lVar.f3811b) && k.a(this.f3812c, lVar.f3812c) && k.a(this.f3813d, lVar.f3813d) && k.a(this.f3814e, lVar.f3814e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        Long l5 = this.f3810a;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        int i13 = i6 * 31;
        String str = this.f3811b;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        String str2 = this.f3812c;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i15 = (i14 + i10) * 31;
        String str3 = this.f3813d;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i16 = (i15 + i11) * 31;
        String str4 = this.f3814e;
        if (str4 != null) {
            i12 = str4.hashCode();
        }
        return i16 + i12;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatPresensiToday(id=");
        sb.append(this.f3810a);
        sb.append(", userId=");
        sb.append(this.f3811b);
        sb.append(", organisasiId=");
        sb.append(this.f3812c);
        sb.append(", tanggal=");
        sb.append(this.f3813d);
        sb.append(", status=");
        return c.n(sb, this.f3814e, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Long l5 = this.f3810a;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l5.longValue());
        }
        parcel.writeString(this.f3811b);
        parcel.writeString(this.f3812c);
        parcel.writeString(this.f3813d);
        parcel.writeString(this.f3814e);
    }
}
