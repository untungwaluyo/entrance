package N5;

import A1.c;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a(0);
    @T4.b("isWfo")
    private final boolean isWfo;
    @T4.b("lokasiPresensi")
    private final String lokasiPresensi;
    @T4.b("tipePresensi")
    private final String tipePresensi;

    public b(String str, String str2, boolean z9) {
        k.f(str, "tipePresensi");
        k.f(str2, "lokasiPresensi");
        this.tipePresensi = str;
        this.lokasiPresensi = str2;
        this.isWfo = z9;
    }

    public final String a() {
        return this.lokasiPresensi;
    }

    public final String b() {
        return this.tipePresensi;
    }

    public final boolean c() {
        return this.isWfo;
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
        if (k.a(this.tipePresensi, bVar.tipePresensi) && k.a(this.lokasiPresensi, bVar.lokasiPresensi) && this.isWfo == bVar.isWfo) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int d9 = c.d(this.lokasiPresensi, this.tipePresensi.hashCode() * 31, 31);
        if (this.isWfo) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return d9 + i6;
    }

    public final String toString() {
        String str = this.tipePresensi;
        String str2 = this.lokasiPresensi;
        boolean z9 = this.isWfo;
        return "DataRiwayatPresensi(tipePresensi=" + str + ", lokasiPresensi=" + str2 + ", isWfo=" + z9 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.tipePresensi);
        parcel.writeString(this.lokasiPresensi);
        parcel.writeInt(this.isWfo ? 1 : 0);
    }
}
