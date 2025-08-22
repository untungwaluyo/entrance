package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import d8.l;
import kotlin.jvm.internal.k;

public final class Organisasi implements Parcelable {
    public static final Parcelable.Creator<Organisasi> CREATOR = new Creator();
    @b("is_langganan")
    private final Boolean is_langganan;
    @b("k_pelanggan")
    private final Integer k_pelanggan;
    @b("file_foto")
    private final String organisasiFoto;
    @b("organisasi_id")
    private final Integer organisasiId;
    @b("no_reg")
    private final String organisasiKode;
    @b("nama")
    private final String organisasiNama;
    @b("tgl_berlaku_akhir")
    private final String tgl_berlaku_akhir;
    @b("tgl_berlaku_awal")
    private final String tgl_berlaku_awal;

    public static final class Creator implements Parcelable.Creator<Organisasi> {
        public final Organisasi createFromParcel(Parcel parcel) {
            Boolean bool;
            k.f(parcel, "parcel");
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Organisasi(valueOf, readString, readString2, readString3, readString4, readString5, bool, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        public final Organisasi[] newArray(int i6) {
            return new Organisasi[i6];
        }
    }

    public Organisasi(Integer num, String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num2) {
        this.organisasiId = num;
        this.organisasiNama = str;
        this.organisasiFoto = str2;
        this.organisasiKode = str3;
        this.tgl_berlaku_awal = str4;
        this.tgl_berlaku_akhir = str5;
        this.is_langganan = bool;
        this.k_pelanggan = num2;
    }

    public static /* synthetic */ Organisasi copy$default(Organisasi organisasi, Integer num, String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num2, int i6, Object obj) {
        Organisasi organisasi2 = organisasi;
        int i9 = i6;
        return organisasi.copy((i9 & 1) != 0 ? organisasi2.organisasiId : num, (i9 & 2) != 0 ? organisasi2.organisasiNama : str, (i9 & 4) != 0 ? organisasi2.organisasiFoto : str2, (i9 & 8) != 0 ? organisasi2.organisasiKode : str3, (i9 & 16) != 0 ? organisasi2.tgl_berlaku_awal : str4, (i9 & 32) != 0 ? organisasi2.tgl_berlaku_akhir : str5, (i9 & 64) != 0 ? organisasi2.is_langganan : bool, (i9 & 128) != 0 ? organisasi2.k_pelanggan : num2);
    }

    public final Integer component1() {
        return this.organisasiId;
    }

    public final String component2() {
        return this.organisasiNama;
    }

    public final String component3() {
        return this.organisasiFoto;
    }

    public final String component4() {
        return this.organisasiKode;
    }

    public final String component5() {
        return this.tgl_berlaku_awal;
    }

    public final String component6() {
        return this.tgl_berlaku_akhir;
    }

    public final Boolean component7() {
        return this.is_langganan;
    }

    public final Integer component8() {
        return this.k_pelanggan;
    }

    public final Organisasi copy(Integer num, String str, String str2, String str3, String str4, String str5, Boolean bool, Integer num2) {
        return new Organisasi(num, str, str2, str3, str4, str5, bool, num2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Organisasi)) {
            return false;
        }
        Organisasi organisasi = (Organisasi) obj;
        return k.a(this.organisasiId, organisasi.organisasiId) && k.a(this.organisasiNama, organisasi.organisasiNama) && k.a(this.organisasiFoto, organisasi.organisasiFoto) && k.a(this.organisasiKode, organisasi.organisasiKode) && k.a(this.tgl_berlaku_awal, organisasi.tgl_berlaku_awal) && k.a(this.tgl_berlaku_akhir, organisasi.tgl_berlaku_akhir) && k.a(this.is_langganan, organisasi.is_langganan) && k.a(this.k_pelanggan, organisasi.k_pelanggan);
    }

    public final Integer getK_pelanggan() {
        return this.k_pelanggan;
    }

    public final String getOrganisasiFoto() {
        return this.organisasiFoto;
    }

    public final Integer getOrganisasiId() {
        return this.organisasiId;
    }

    public final String getOrganisasiKode() {
        return this.organisasiKode;
    }

    public final String getOrganisasiNama() {
        return this.organisasiNama;
    }

    public final String getTgl_berlaku_akhir() {
        return this.tgl_berlaku_akhir;
    }

    public final String getTgl_berlaku_awal() {
        return this.tgl_berlaku_awal;
    }

    public int hashCode() {
        Integer num = this.organisasiId;
        int i6 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.organisasiNama;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.organisasiFoto;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.organisasiKode;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tgl_berlaku_awal;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tgl_berlaku_akhir;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.is_langganan;
        int hashCode7 = (hashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.k_pelanggan;
        if (num2 != null) {
            i6 = num2.hashCode();
        }
        return hashCode7 + i6;
    }

    public final Boolean is_langganan() {
        return this.is_langganan;
    }

    public String toString() {
        String str = this.organisasiNama;
        if (str == null || l.N(str)) {
            return super.toString();
        }
        return this.organisasiNama;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.organisasiId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.organisasiNama);
        parcel.writeString(this.organisasiFoto);
        parcel.writeString(this.organisasiKode);
        parcel.writeString(this.tgl_berlaku_awal);
        parcel.writeString(this.tgl_berlaku_akhir);
        Boolean bool = this.is_langganan;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.k_pelanggan;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
    }
}
