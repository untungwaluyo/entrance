package id.masook.masookpersonal.data.remote.models;

import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class KonfigNotifikasi implements Parcelable {
    public static final Parcelable.Creator<KonfigNotifikasi> CREATOR = new Creator();
    @b("is_enrol_2d")
    private boolean isEnroll2d;

    public static final class Creator implements Parcelable.Creator<KonfigNotifikasi> {
        public final KonfigNotifikasi createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new KonfigNotifikasi(parcel.readInt() != 0);
        }

        public final KonfigNotifikasi[] newArray(int i6) {
            return new KonfigNotifikasi[i6];
        }
    }

    public KonfigNotifikasi() {
        this(false, 1, (e) null);
    }

    public static /* synthetic */ KonfigNotifikasi copy$default(KonfigNotifikasi konfigNotifikasi, boolean z9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z9 = konfigNotifikasi.isEnroll2d;
        }
        return konfigNotifikasi.copy(z9);
    }

    public final boolean component1() {
        return this.isEnroll2d;
    }

    public final KonfigNotifikasi copy(boolean z9) {
        return new KonfigNotifikasi(z9);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KonfigNotifikasi) && this.isEnroll2d == ((KonfigNotifikasi) obj).isEnroll2d;
    }

    public int hashCode() {
        return this.isEnroll2d ? 1231 : 1237;
    }

    public final boolean isEnroll2d() {
        return this.isEnroll2d;
    }

    public final void setEnroll2d(boolean z9) {
        this.isEnroll2d = z9;
    }

    public String toString() {
        boolean z9 = this.isEnroll2d;
        return "KonfigNotifikasi(isEnroll2d=" + z9 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        parcel.writeInt(this.isEnroll2d ? 1 : 0);
    }

    public KonfigNotifikasi(boolean z9) {
        this.isEnroll2d = z9;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KonfigNotifikasi(boolean z9, int i6, e eVar) {
        this((i6 & 1) != 0 ? false : z9);
    }
}
