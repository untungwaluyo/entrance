package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;

public final class Lokasi implements Parcelable {
    public static final Parcelable.Creator<Lokasi> CREATOR = new Creator();
    @b("alamat")
    private String alamat;
    @b("area")
    private String area;
    @b("latitude")
    private String latitude;
    @b("lokasi_presensi_id")
    private Integer lokasiPresensiId;
    @b("longitude")
    private String longitude;
    @b("nama")
    private String nama;
    @b("organisasi_id")
    private String organisasiId;
    @b("radius")
    private String radius;

    public static final class Creator implements Parcelable.Creator<Lokasi> {
        public final Lokasi createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new Lokasi(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        public final Lokasi[] newArray(int i6) {
            return new Lokasi[i6];
        }
    }

    public Lokasi(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.lokasiPresensiId = num;
        this.nama = str;
        this.alamat = str2;
        this.organisasiId = str3;
        this.radius = str4;
        this.latitude = str5;
        this.longitude = str6;
        this.area = str7;
    }

    public static /* synthetic */ Lokasi copy$default(Lokasi lokasi, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i6, Object obj) {
        Lokasi lokasi2 = lokasi;
        int i9 = i6;
        return lokasi.copy((i9 & 1) != 0 ? lokasi2.lokasiPresensiId : num, (i9 & 2) != 0 ? lokasi2.nama : str, (i9 & 4) != 0 ? lokasi2.alamat : str2, (i9 & 8) != 0 ? lokasi2.organisasiId : str3, (i9 & 16) != 0 ? lokasi2.radius : str4, (i9 & 32) != 0 ? lokasi2.latitude : str5, (i9 & 64) != 0 ? lokasi2.longitude : str6, (i9 & 128) != 0 ? lokasi2.area : str7);
    }

    public final Integer component1() {
        return this.lokasiPresensiId;
    }

    public final String component2() {
        return this.nama;
    }

    public final String component3() {
        return this.alamat;
    }

    public final String component4() {
        return this.organisasiId;
    }

    public final String component5() {
        return this.radius;
    }

    public final String component6() {
        return this.latitude;
    }

    public final String component7() {
        return this.longitude;
    }

    public final String component8() {
        return this.area;
    }

    public final Lokasi copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new Lokasi(num, str, str2, str3, str4, str5, str6, str7);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lokasi)) {
            return false;
        }
        Lokasi lokasi = (Lokasi) obj;
        return k.a(this.lokasiPresensiId, lokasi.lokasiPresensiId) && k.a(this.nama, lokasi.nama) && k.a(this.alamat, lokasi.alamat) && k.a(this.organisasiId, lokasi.organisasiId) && k.a(this.radius, lokasi.radius) && k.a(this.latitude, lokasi.latitude) && k.a(this.longitude, lokasi.longitude) && k.a(this.area, lokasi.area);
    }

    public final String getAlamat() {
        return this.alamat;
    }

    public final String getArea() {
        return this.area;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final Integer getLokasiPresensiId() {
        return this.lokasiPresensiId;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getOrganisasiId() {
        return this.organisasiId;
    }

    public final String getRadius() {
        return this.radius;
    }

    public int hashCode() {
        Integer num = this.lokasiPresensiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.nama;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.alamat;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.organisasiId;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.radius;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.latitude;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.longitude;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.area;
        if (str7 != null) {
            i6 = str7.hashCode();
        }
        return hashCode7 + i6;
    }

    public final void setAlamat(String str) {
        this.alamat = str;
    }

    public final void setArea(String str) {
        this.area = str;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLokasiPresensiId(Integer num) {
        this.lokasiPresensiId = num;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public final void setNama(String str) {
        this.nama = str;
    }

    public final void setOrganisasiId(String str) {
        this.organisasiId = str;
    }

    public final void setRadius(String str) {
        this.radius = str;
    }

    public String toString() {
        Integer num = this.lokasiPresensiId;
        String str = this.nama;
        String str2 = this.alamat;
        String str3 = this.organisasiId;
        String str4 = this.radius;
        String str5 = this.latitude;
        String str6 = this.longitude;
        String str7 = this.area;
        StringBuilder sb = new StringBuilder("Lokasi(lokasiPresensiId=");
        sb.append(num);
        sb.append(", nama=");
        sb.append(str);
        sb.append(", alamat=");
        c.p(sb, str2, ", organisasiId=", str3, ", radius=");
        c.p(sb, str4, ", latitude=", str5, ", longitude=");
        sb.append(str6);
        sb.append(", area=");
        sb.append(str7);
        sb.append(")");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.lokasiPresensiId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.nama);
        parcel.writeString(this.alamat);
        parcel.writeString(this.organisasiId);
        parcel.writeString(this.radius);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeString(this.area);
    }
}
