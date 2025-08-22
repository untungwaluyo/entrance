package b7;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import kotlin.jvm.internal.k;

/* renamed from: b7.a  reason: case insensitive filesystem */
public final class C0412a implements Parcelable {
    public static final Parcelable.Creator<C0412a> CREATOR = new C0362j(9);

    /* renamed from: a  reason: collision with root package name */
    public final String f8900a;

    /* renamed from: b  reason: collision with root package name */
    public final String f8901b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8902c;

    /* renamed from: d  reason: collision with root package name */
    public final String f8903d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f8904e;

    public C0412a(String str, String str2, String str3, String str4, boolean z9) {
        this.f8900a = str;
        this.f8901b = str2;
        this.f8902c = str3;
        this.f8903d = str4;
        this.f8904e = z9;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0412a)) {
            return false;
        }
        C0412a aVar = (C0412a) obj;
        if (k.a(this.f8900a, aVar.f8900a) && k.a(this.f8901b, aVar.f8901b) && k.a(this.f8902c, aVar.f8902c) && k.a(this.f8903d, aVar.f8903d) && this.f8904e == aVar.f8904e) {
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
        String str = this.f8900a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i13 = i6 * 31;
        String str2 = this.f8901b;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        String str3 = this.f8902c;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        int i15 = (i14 + i10) * 31;
        String str4 = this.f8903d;
        if (str4 != null) {
            i12 = str4.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        if (this.f8904e) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        return i16 + i11;
    }

    public final String toString() {
        return "LabelPresensi(labelText=" + this.f8900a + ", label=" + this.f8901b + ", tipeText=" + this.f8902c + ", tipe=" + this.f8903d + ", status=" + this.f8904e + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.f8900a);
        parcel.writeString(this.f8901b);
        parcel.writeString(this.f8902c);
        parcel.writeString(this.f8903d);
        parcel.writeInt(this.f8904e ? 1 : 0);
    }
}
