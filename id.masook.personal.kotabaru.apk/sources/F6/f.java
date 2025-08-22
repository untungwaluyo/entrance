package F6;

import A3.m;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new m(6);
    @b("tgl_akhir")
    private final String tglAkhir;
    @b("tgl_awal")
    private final String tglAwal;

    public f(String str, String str2) {
        k.f(str, "tglAwal");
        k.f(str2, "tglAkhir");
        this.tglAwal = str;
        this.tglAkhir = str2;
    }

    public final String a() {
        return this.tglAkhir;
    }

    public final String b() {
        return this.tglAwal;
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
        if (k.a(this.tglAwal, fVar.tglAwal) && k.a(this.tglAkhir, fVar.tglAkhir)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.tglAkhir.hashCode() + (this.tglAwal.hashCode() * 31);
    }

    public final String toString() {
        String str = this.tglAwal;
        String str2 = this.tglAkhir;
        return "FilterTanggal(tglAwal=" + str + ", tglAkhir=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.tglAwal);
        parcel.writeString(this.tglAkhir);
    }
}
