package N5;

import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a(2);
    @b("isShown")
    private boolean isShown;
    @b("tanggal")
    private String tanggal;

    public d(String str, boolean z9) {
        this.tanggal = str;
        this.isShown = z9;
    }

    public final boolean a() {
        return this.isShown;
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
        if (k.a(this.tanggal, dVar.tanggal) && this.isShown == dVar.isShown) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.tanggal;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.isShown ? 1231 : 1237);
    }

    public final String toString() {
        String str = this.tanggal;
        boolean z9 = this.isShown;
        return "ShowNotifikasiEnroll2D(tanggal=" + str + ", isShown=" + z9 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeString(this.tanggal);
        parcel.writeInt(this.isShown ? 1 : 0);
    }
}
