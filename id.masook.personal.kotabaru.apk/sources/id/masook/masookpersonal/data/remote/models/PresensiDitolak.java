package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class PresensiDitolak implements Parcelable {
    public static final Parcelable.Creator<PresensiDitolak> CREATOR = new Creator();
    @b("alamat")
    private final String alamat;
    @b("keterangan")
    private final String keterangan;
    @b("latitude")
    private final String latitude;
    @b("longitude")
    private final String longitude;
    @b("nama_lokasi")
    private final String nama_lokasi;
    @b("presensi_manual_id")
    private final Integer presensiManualId;
    @b("waktu_scan")
    private final String waktuScan;

    public static final class Creator implements Parcelable.Creator<PresensiDitolak> {
        public final PresensiDitolak createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new PresensiDitolak(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        public final PresensiDitolak[] newArray(int i6) {
            return new PresensiDitolak[i6];
        }
    }

    public PresensiDitolak(Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        this.presensiManualId = num;
        this.waktuScan = str;
        this.nama_lokasi = str2;
        this.alamat = str3;
        this.latitude = str4;
        this.longitude = str5;
        this.keterangan = str6;
    }

    public static /* synthetic */ PresensiDitolak copy$default(PresensiDitolak presensiDitolak, Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            num = presensiDitolak.presensiManualId;
        }
        if ((i6 & 2) != 0) {
            str = presensiDitolak.waktuScan;
        }
        String str7 = str;
        if ((i6 & 4) != 0) {
            str2 = presensiDitolak.nama_lokasi;
        }
        String str8 = str2;
        if ((i6 & 8) != 0) {
            str3 = presensiDitolak.alamat;
        }
        String str9 = str3;
        if ((i6 & 16) != 0) {
            str4 = presensiDitolak.latitude;
        }
        String str10 = str4;
        if ((i6 & 32) != 0) {
            str5 = presensiDitolak.longitude;
        }
        String str11 = str5;
        if ((i6 & 64) != 0) {
            str6 = presensiDitolak.keterangan;
        }
        return presensiDitolak.copy(num, str7, str8, str9, str10, str11, str6);
    }

    public final Integer component1() {
        return this.presensiManualId;
    }

    public final String component2() {
        return this.waktuScan;
    }

    public final String component3() {
        return this.nama_lokasi;
    }

    public final String component4() {
        return this.alamat;
    }

    public final String component5() {
        return this.latitude;
    }

    public final String component6() {
        return this.longitude;
    }

    public final String component7() {
        return this.keterangan;
    }

    public final PresensiDitolak copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        return new PresensiDitolak(num, str, str2, str3, str4, str5, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresensiDitolak)) {
            return false;
        }
        PresensiDitolak presensiDitolak = (PresensiDitolak) obj;
        return k.a(this.presensiManualId, presensiDitolak.presensiManualId) && k.a(this.waktuScan, presensiDitolak.waktuScan) && k.a(this.nama_lokasi, presensiDitolak.nama_lokasi) && k.a(this.alamat, presensiDitolak.alamat) && k.a(this.latitude, presensiDitolak.latitude) && k.a(this.longitude, presensiDitolak.longitude) && k.a(this.keterangan, presensiDitolak.keterangan);
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public final String getKeterangan() {
        return this.keterangan;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final String getNama_lokasi() {
        return this.nama_lokasi;
    }

    public final Integer getPresensiManualId() {
        return this.presensiManualId;
    }

    public final String getWaktuScan() {
        return this.waktuScan;
    }

    public int hashCode() {
        Integer num = this.presensiManualId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.waktuScan;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nama_lokasi;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.alamat;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.latitude;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.longitude;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.keterangan;
        if (str6 != null) {
            i6 = str6.hashCode();
        }
        return hashCode6 + i6;
    }

    public String toString() {
        Integer num = this.presensiManualId;
        String str = this.waktuScan;
        String str2 = this.nama_lokasi;
        String str3 = this.alamat;
        String str4 = this.latitude;
        String str5 = this.longitude;
        String str6 = this.keterangan;
        StringBuilder sb = new StringBuilder("PresensiDitolak(presensiManualId=");
        sb.append(num);
        sb.append(", waktuScan=");
        sb.append(str);
        sb.append(", nama_lokasi=");
        c.p(sb, str2, ", alamat=", str3, ", latitude=");
        c.p(sb, str4, ", longitude=", str5, ", keterangan=");
        return c.n(sb, str6, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.presensiManualId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.waktuScan);
        parcel.writeString(this.nama_lokasi);
        parcel.writeString(this.alamat);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeString(this.keterangan);
    }
}
