package N5;

import L5.f;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a(1);
    @b("infoJadwal")
    private final f infoJadwal;
    @b("kPelanggan")
    private final int kPelanggan;
    @b("statAbsen")
    private final e statAbsen;

    public c(f fVar, e eVar, int i6) {
        k.f(eVar, "statAbsen");
        this.infoJadwal = fVar;
        this.statAbsen = eVar;
        this.kPelanggan = i6;
    }

    public final f a() {
        return this.infoJadwal;
    }

    public final int b() {
        return this.kPelanggan;
    }

    public final e c() {
        return this.statAbsen;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (k.a(this.infoJadwal, cVar.infoJadwal) && k.a(this.statAbsen, cVar.statAbsen) && this.kPelanggan == cVar.kPelanggan) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        f fVar = this.infoJadwal;
        if (fVar == null) {
            i6 = 0;
        } else {
            i6 = fVar.hashCode();
        }
        return ((this.statAbsen.hashCode() + (i6 * 31)) * 31) + this.kPelanggan;
    }

    public final String toString() {
        f fVar = this.infoJadwal;
        e eVar = this.statAbsen;
        int i6 = this.kPelanggan;
        StringBuilder sb = new StringBuilder("JadwalSessionPair(infoJadwal=");
        sb.append(fVar);
        sb.append(", statAbsen=");
        sb.append(eVar);
        sb.append(", kPelanggan=");
        return A1.c.l(sb, i6, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeParcelable(this.infoJadwal, i6);
        this.statAbsen.writeToParcel(parcel, i6);
        parcel.writeInt(this.kPelanggan);
    }
}
