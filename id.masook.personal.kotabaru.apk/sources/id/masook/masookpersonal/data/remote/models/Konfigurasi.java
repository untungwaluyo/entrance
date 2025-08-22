package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class Konfigurasi implements Parcelable {
    public static final Parcelable.Creator<Konfigurasi> CREATOR = new Creator();
    @b("aturan_presensi_2x")
    private boolean aturanPresensi2x;
    @b("gawai_pribadi")
    private boolean gawaiPribadi;
    @b("hari_liburs")
    private List<Integer> hariLiburs;
    @b("is_activity")
    private boolean isActivity;
    @b("is_jadwal_disable")
    private boolean isJadwalDisable;
    @b("is_kuesioner")
    private Boolean isKuesioner;
    @b("is_mobile_instansi")
    private boolean isMobileInstansi;
    @b("is_multi_perangkat_instansi")
    private boolean isMultiPerangkatInstansi;
    @b("is_qrcode")
    private boolean isQrcode;
    @b("is_radius")
    private boolean isRadius;
    @b("is_sequential_activity")
    private boolean isSequentialActivity;
    @b("is_validate_unique_coordinate")
    private boolean isValidateUniqueCoordinate;
    @b("kode_organisasi")
    private String kodeOrganisasi;
    @b("laporan_grup")
    private boolean laporanGrup;
    @b("laporan_status_hadir")
    private boolean laporanStatusHadir;
    @b("maks_ubah_presensi")
    private String maksUbahPresensi;
    @b("notifikasi_ketidakhadiran")
    private boolean notifikasiKetidakhadiran;
    @b("pengaturan_id")
    private Integer pengaturanId;
    @b("remote_enrolled")
    private boolean remoteEnrolled;
    @b("tanggal_batas_ubah")
    private String tanggalBatasUbah;
    @b("tgl_batas_approval_swafoto")
    private String tglBatasApprovalSwafoto;
    @b("timezone")
    private String timezone;
    @b("toleransi_keluar")
    private Integer toleransiKeluar;
    @b("toleransi_masuk")
    private Integer toleransiMasuk;

    public static final class Creator implements Parcelable.Creator<Konfigurasi> {
        public final Konfigurasi createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean bool;
            k.f(parcel, "parcel");
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer valueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString = parcel.readString();
            Integer valueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString2 = parcel.readString();
            boolean z9 = parcel.readInt() != 0;
            boolean z10 = parcel.readInt() != 0;
            boolean z11 = parcel.readInt() != 0;
            boolean z12 = parcel.readInt() != 0;
            boolean z13 = parcel.readInt() != 0;
            boolean z14 = parcel.readInt() != 0;
            boolean z15 = parcel.readInt() != 0;
            String readString3 = parcel.readString();
            boolean z16 = parcel.readInt() != 0;
            boolean z17 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                int i6 = 0;
                while (i6 != readInt) {
                    arrayList2.add(Integer.valueOf(parcel.readInt()));
                    i6++;
                    Parcel parcel2 = parcel;
                }
                arrayList = arrayList2;
            }
            boolean z18 = parcel.readInt() != 0;
            String readString4 = parcel.readString();
            boolean z19 = parcel.readInt() != 0;
            boolean z20 = parcel.readInt() != 0;
            boolean z21 = parcel.readInt() != 0;
            String readString5 = parcel.readString();
            boolean z22 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new Konfigurasi(valueOf, valueOf2, readString, valueOf3, readString2, z9, z10, z11, z12, z13, z14, z15, readString3, z16, z17, arrayList, z18, readString4, z19, z20, z21, readString5, z22, bool);
        }

        public final Konfigurasi[] newArray(int i6) {
            return new Konfigurasi[i6];
        }
    }

    public Konfigurasi(Integer num, Integer num2, String str, Integer num3, String str2, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str3, boolean z16, boolean z17, List<Integer> list, boolean z18, String str4, boolean z19, boolean z20, boolean z21, String str5, boolean z22, Boolean bool) {
        this.pengaturanId = num;
        this.toleransiMasuk = num2;
        this.tanggalBatasUbah = str;
        this.toleransiKeluar = num3;
        this.timezone = str2;
        this.gawaiPribadi = z9;
        this.remoteEnrolled = z10;
        this.isJadwalDisable = z11;
        this.isQrcode = z12;
        this.isActivity = z13;
        this.isSequentialActivity = z14;
        this.notifikasiKetidakhadiran = z15;
        this.kodeOrganisasi = str3;
        this.laporanStatusHadir = z16;
        this.aturanPresensi2x = z17;
        this.hariLiburs = list;
        this.laporanGrup = z18;
        this.maksUbahPresensi = str4;
        this.isMobileInstansi = z19;
        this.isMultiPerangkatInstansi = z20;
        this.isRadius = z21;
        this.tglBatasApprovalSwafoto = str5;
        this.isValidateUniqueCoordinate = z22;
        this.isKuesioner = bool;
    }

    public static /* synthetic */ Konfigurasi copy$default(Konfigurasi konfigurasi, Integer num, Integer num2, String str, Integer num3, String str2, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str3, boolean z16, boolean z17, List list, boolean z18, String str4, boolean z19, boolean z20, boolean z21, String str5, boolean z22, Boolean bool, int i6, Object obj) {
        Konfigurasi konfigurasi2 = konfigurasi;
        int i9 = i6;
        return konfigurasi.copy((i9 & 1) != 0 ? konfigurasi2.pengaturanId : num, (i9 & 2) != 0 ? konfigurasi2.toleransiMasuk : num2, (i9 & 4) != 0 ? konfigurasi2.tanggalBatasUbah : str, (i9 & 8) != 0 ? konfigurasi2.toleransiKeluar : num3, (i9 & 16) != 0 ? konfigurasi2.timezone : str2, (i9 & 32) != 0 ? konfigurasi2.gawaiPribadi : z9, (i9 & 64) != 0 ? konfigurasi2.remoteEnrolled : z10, (i9 & 128) != 0 ? konfigurasi2.isJadwalDisable : z11, (i9 & 256) != 0 ? konfigurasi2.isQrcode : z12, (i9 & 512) != 0 ? konfigurasi2.isActivity : z13, (i9 & 1024) != 0 ? konfigurasi2.isSequentialActivity : z14, (i9 & 2048) != 0 ? konfigurasi2.notifikasiKetidakhadiran : z15, (i9 & 4096) != 0 ? konfigurasi2.kodeOrganisasi : str3, (i9 & 8192) != 0 ? konfigurasi2.laporanStatusHadir : z16, (i9 & 16384) != 0 ? konfigurasi2.aturanPresensi2x : z17, (i9 & 32768) != 0 ? konfigurasi2.hariLiburs : list, (i9 & 65536) != 0 ? konfigurasi2.laporanGrup : z18, (i9 & 131072) != 0 ? konfigurasi2.maksUbahPresensi : str4, (i9 & 262144) != 0 ? konfigurasi2.isMobileInstansi : z19, (i9 & 524288) != 0 ? konfigurasi2.isMultiPerangkatInstansi : z20, (i9 & 1048576) != 0 ? konfigurasi2.isRadius : z21, (i9 & 2097152) != 0 ? konfigurasi2.tglBatasApprovalSwafoto : str5, (i9 & 4194304) != 0 ? konfigurasi2.isValidateUniqueCoordinate : z22, (i9 & 8388608) != 0 ? konfigurasi2.isKuesioner : bool);
    }

    public final Integer component1() {
        return this.pengaturanId;
    }

    public final boolean component10() {
        return this.isActivity;
    }

    public final boolean component11() {
        return this.isSequentialActivity;
    }

    public final boolean component12() {
        return this.notifikasiKetidakhadiran;
    }

    public final String component13() {
        return this.kodeOrganisasi;
    }

    public final boolean component14() {
        return this.laporanStatusHadir;
    }

    public final boolean component15() {
        return this.aturanPresensi2x;
    }

    public final List<Integer> component16() {
        return this.hariLiburs;
    }

    public final boolean component17() {
        return this.laporanGrup;
    }

    public final String component18() {
        return this.maksUbahPresensi;
    }

    public final boolean component19() {
        return this.isMobileInstansi;
    }

    public final Integer component2() {
        return this.toleransiMasuk;
    }

    public final boolean component20() {
        return this.isMultiPerangkatInstansi;
    }

    public final boolean component21() {
        return this.isRadius;
    }

    public final String component22() {
        return this.tglBatasApprovalSwafoto;
    }

    public final boolean component23() {
        return this.isValidateUniqueCoordinate;
    }

    public final Boolean component24() {
        return this.isKuesioner;
    }

    public final String component3() {
        return this.tanggalBatasUbah;
    }

    public final Integer component4() {
        return this.toleransiKeluar;
    }

    public final String component5() {
        return this.timezone;
    }

    public final boolean component6() {
        return this.gawaiPribadi;
    }

    public final boolean component7() {
        return this.remoteEnrolled;
    }

    public final boolean component8() {
        return this.isJadwalDisable;
    }

    public final boolean component9() {
        return this.isQrcode;
    }

    public final Konfigurasi copy(Integer num, Integer num2, String str, Integer num3, String str2, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str3, boolean z16, boolean z17, List<Integer> list, boolean z18, String str4, boolean z19, boolean z20, boolean z21, String str5, boolean z22, Boolean bool) {
        return new Konfigurasi(num, num2, str, num3, str2, z9, z10, z11, z12, z13, z14, z15, str3, z16, z17, list, z18, str4, z19, z20, z21, str5, z22, bool);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Konfigurasi)) {
            return false;
        }
        Konfigurasi konfigurasi = (Konfigurasi) obj;
        return k.a(this.pengaturanId, konfigurasi.pengaturanId) && k.a(this.toleransiMasuk, konfigurasi.toleransiMasuk) && k.a(this.tanggalBatasUbah, konfigurasi.tanggalBatasUbah) && k.a(this.toleransiKeluar, konfigurasi.toleransiKeluar) && k.a(this.timezone, konfigurasi.timezone) && this.gawaiPribadi == konfigurasi.gawaiPribadi && this.remoteEnrolled == konfigurasi.remoteEnrolled && this.isJadwalDisable == konfigurasi.isJadwalDisable && this.isQrcode == konfigurasi.isQrcode && this.isActivity == konfigurasi.isActivity && this.isSequentialActivity == konfigurasi.isSequentialActivity && this.notifikasiKetidakhadiran == konfigurasi.notifikasiKetidakhadiran && k.a(this.kodeOrganisasi, konfigurasi.kodeOrganisasi) && this.laporanStatusHadir == konfigurasi.laporanStatusHadir && this.aturanPresensi2x == konfigurasi.aturanPresensi2x && k.a(this.hariLiburs, konfigurasi.hariLiburs) && this.laporanGrup == konfigurasi.laporanGrup && k.a(this.maksUbahPresensi, konfigurasi.maksUbahPresensi) && this.isMobileInstansi == konfigurasi.isMobileInstansi && this.isMultiPerangkatInstansi == konfigurasi.isMultiPerangkatInstansi && this.isRadius == konfigurasi.isRadius && k.a(this.tglBatasApprovalSwafoto, konfigurasi.tglBatasApprovalSwafoto) && this.isValidateUniqueCoordinate == konfigurasi.isValidateUniqueCoordinate && k.a(this.isKuesioner, konfigurasi.isKuesioner);
    }

    public final boolean getAturanPresensi2x() {
        return this.aturanPresensi2x;
    }

    public final boolean getGawaiPribadi() {
        return this.gawaiPribadi;
    }

    public final List<Integer> getHariLiburs() {
        return this.hariLiburs;
    }

    public final String getKodeOrganisasi() {
        return this.kodeOrganisasi;
    }

    public final boolean getLaporanGrup() {
        return this.laporanGrup;
    }

    public final boolean getLaporanStatusHadir() {
        return this.laporanStatusHadir;
    }

    public final String getMaksUbahPresensi() {
        return this.maksUbahPresensi;
    }

    public final boolean getNotifikasiKetidakhadiran() {
        return this.notifikasiKetidakhadiran;
    }

    public final Integer getPengaturanId() {
        return this.pengaturanId;
    }

    public final boolean getRemoteEnrolled() {
        return this.remoteEnrolled;
    }

    public final String getTanggalBatasUbah() {
        return this.tanggalBatasUbah;
    }

    public final String getTglBatasApprovalSwafoto() {
        return this.tglBatasApprovalSwafoto;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final Integer getToleransiKeluar() {
        return this.toleransiKeluar;
    }

    public final Integer getToleransiMasuk() {
        return this.toleransiMasuk;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Integer num = this.pengaturanId;
        int i30 = 0;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i31 = i6 * 31;
        Integer num2 = this.toleransiMasuk;
        if (num2 == null) {
            i9 = 0;
        } else {
            i9 = num2.hashCode();
        }
        int i32 = (i31 + i9) * 31;
        String str = this.tanggalBatasUbah;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int i33 = (i32 + i10) * 31;
        Integer num3 = this.toleransiKeluar;
        if (num3 == null) {
            i11 = 0;
        } else {
            i11 = num3.hashCode();
        }
        int i34 = (i33 + i11) * 31;
        String str2 = this.timezone;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i35 = (i34 + i12) * 31;
        int i36 = 1237;
        if (this.gawaiPribadi) {
            i13 = 1231;
        } else {
            i13 = 1237;
        }
        int i37 = (i35 + i13) * 31;
        if (this.remoteEnrolled) {
            i14 = 1231;
        } else {
            i14 = 1237;
        }
        int i38 = (i37 + i14) * 31;
        if (this.isJadwalDisable) {
            i15 = 1231;
        } else {
            i15 = 1237;
        }
        int i39 = (i38 + i15) * 31;
        if (this.isQrcode) {
            i16 = 1231;
        } else {
            i16 = 1237;
        }
        int i40 = (i39 + i16) * 31;
        if (this.isActivity) {
            i17 = 1231;
        } else {
            i17 = 1237;
        }
        int i41 = (i40 + i17) * 31;
        if (this.isSequentialActivity) {
            i18 = 1231;
        } else {
            i18 = 1237;
        }
        int i42 = (i41 + i18) * 31;
        if (this.notifikasiKetidakhadiran) {
            i19 = 1231;
        } else {
            i19 = 1237;
        }
        int i43 = (i42 + i19) * 31;
        String str3 = this.kodeOrganisasi;
        if (str3 == null) {
            i20 = 0;
        } else {
            i20 = str3.hashCode();
        }
        int i44 = (i43 + i20) * 31;
        if (this.laporanStatusHadir) {
            i21 = 1231;
        } else {
            i21 = 1237;
        }
        int i45 = (i44 + i21) * 31;
        if (this.aturanPresensi2x) {
            i22 = 1231;
        } else {
            i22 = 1237;
        }
        int i46 = (i45 + i22) * 31;
        List<Integer> list = this.hariLiburs;
        if (list == null) {
            i23 = 0;
        } else {
            i23 = list.hashCode();
        }
        int i47 = (i46 + i23) * 31;
        if (this.laporanGrup) {
            i24 = 1231;
        } else {
            i24 = 1237;
        }
        int i48 = (i47 + i24) * 31;
        String str4 = this.maksUbahPresensi;
        if (str4 == null) {
            i25 = 0;
        } else {
            i25 = str4.hashCode();
        }
        int i49 = (i48 + i25) * 31;
        if (this.isMobileInstansi) {
            i26 = 1231;
        } else {
            i26 = 1237;
        }
        int i50 = (i49 + i26) * 31;
        if (this.isMultiPerangkatInstansi) {
            i27 = 1231;
        } else {
            i27 = 1237;
        }
        int i51 = (i50 + i27) * 31;
        if (this.isRadius) {
            i28 = 1231;
        } else {
            i28 = 1237;
        }
        int i52 = (i51 + i28) * 31;
        String str5 = this.tglBatasApprovalSwafoto;
        if (str5 == null) {
            i29 = 0;
        } else {
            i29 = str5.hashCode();
        }
        int i53 = (i52 + i29) * 31;
        if (this.isValidateUniqueCoordinate) {
            i36 = 1231;
        }
        int i54 = (i53 + i36) * 31;
        Boolean bool = this.isKuesioner;
        if (bool != null) {
            i30 = bool.hashCode();
        }
        return i54 + i30;
    }

    public final boolean isActivity() {
        return this.isActivity;
    }

    public final boolean isJadwalDisable() {
        return this.isJadwalDisable;
    }

    public final Boolean isKuesioner() {
        return this.isKuesioner;
    }

    public final boolean isMobileInstansi() {
        return this.isMobileInstansi;
    }

    public final boolean isMultiPerangkatInstansi() {
        return this.isMultiPerangkatInstansi;
    }

    public final boolean isQrcode() {
        return this.isQrcode;
    }

    public final boolean isRadius() {
        return this.isRadius;
    }

    public final boolean isSequentialActivity() {
        return this.isSequentialActivity;
    }

    public final boolean isValidateUniqueCoordinate() {
        return this.isValidateUniqueCoordinate;
    }

    public final void setActivity(boolean z9) {
        this.isActivity = z9;
    }

    public final void setAturanPresensi2x(boolean z9) {
        this.aturanPresensi2x = z9;
    }

    public final void setGawaiPribadi(boolean z9) {
        this.gawaiPribadi = z9;
    }

    public final void setHariLiburs(List<Integer> list) {
        this.hariLiburs = list;
    }

    public final void setJadwalDisable(boolean z9) {
        this.isJadwalDisable = z9;
    }

    public final void setKodeOrganisasi(String str) {
        this.kodeOrganisasi = str;
    }

    public final void setKuesioner(Boolean bool) {
        this.isKuesioner = bool;
    }

    public final void setLaporanGrup(boolean z9) {
        this.laporanGrup = z9;
    }

    public final void setLaporanStatusHadir(boolean z9) {
        this.laporanStatusHadir = z9;
    }

    public final void setMaksUbahPresensi(String str) {
        this.maksUbahPresensi = str;
    }

    public final void setMobileInstansi(boolean z9) {
        this.isMobileInstansi = z9;
    }

    public final void setMultiPerangkatInstansi(boolean z9) {
        this.isMultiPerangkatInstansi = z9;
    }

    public final void setNotifikasiKetidakhadiran(boolean z9) {
        this.notifikasiKetidakhadiran = z9;
    }

    public final void setPengaturanId(Integer num) {
        this.pengaturanId = num;
    }

    public final void setQrcode(boolean z9) {
        this.isQrcode = z9;
    }

    public final void setRadius(boolean z9) {
        this.isRadius = z9;
    }

    public final void setRemoteEnrolled(boolean z9) {
        this.remoteEnrolled = z9;
    }

    public final void setSequentialActivity(boolean z9) {
        this.isSequentialActivity = z9;
    }

    public final void setTanggalBatasUbah(String str) {
        this.tanggalBatasUbah = str;
    }

    public final void setTglBatasApprovalSwafoto(String str) {
        this.tglBatasApprovalSwafoto = str;
    }

    public final void setTimezone(String str) {
        this.timezone = str;
    }

    public final void setToleransiKeluar(Integer num) {
        this.toleransiKeluar = num;
    }

    public final void setToleransiMasuk(Integer num) {
        this.toleransiMasuk = num;
    }

    public final void setValidateUniqueCoordinate(boolean z9) {
        this.isValidateUniqueCoordinate = z9;
    }

    public String toString() {
        Integer num = this.pengaturanId;
        Integer num2 = this.toleransiMasuk;
        String str = this.tanggalBatasUbah;
        Integer num3 = this.toleransiKeluar;
        String str2 = this.timezone;
        boolean z9 = this.gawaiPribadi;
        boolean z10 = this.remoteEnrolled;
        boolean z11 = this.isJadwalDisable;
        boolean z12 = this.isQrcode;
        boolean z13 = this.isActivity;
        boolean z14 = this.isSequentialActivity;
        boolean z15 = this.notifikasiKetidakhadiran;
        String str3 = this.kodeOrganisasi;
        boolean z16 = this.laporanStatusHadir;
        boolean z17 = this.aturanPresensi2x;
        List<Integer> list = this.hariLiburs;
        boolean z18 = this.laporanGrup;
        String str4 = this.maksUbahPresensi;
        boolean z19 = this.isMobileInstansi;
        boolean z20 = this.isMultiPerangkatInstansi;
        boolean z21 = this.isRadius;
        String str5 = this.tglBatasApprovalSwafoto;
        boolean z22 = this.isValidateUniqueCoordinate;
        return "Konfigurasi(pengaturanId=" + num + ", toleransiMasuk=" + num2 + ", tanggalBatasUbah=" + str + ", toleransiKeluar=" + num3 + ", timezone=" + str2 + ", gawaiPribadi=" + z9 + ", remoteEnrolled=" + z10 + ", isJadwalDisable=" + z11 + ", isQrcode=" + z12 + ", isActivity=" + z13 + ", isSequentialActivity=" + z14 + ", notifikasiKetidakhadiran=" + z15 + ", kodeOrganisasi=" + str3 + ", laporanStatusHadir=" + z16 + ", aturanPresensi2x=" + z17 + ", hariLiburs=" + list + ", laporanGrup=" + z18 + ", maksUbahPresensi=" + str4 + ", isMobileInstansi=" + z19 + ", isMultiPerangkatInstansi=" + z20 + ", isRadius=" + z21 + ", tglBatasApprovalSwafoto=" + str5 + ", isValidateUniqueCoordinate=" + z22 + ", isKuesioner=" + this.isKuesioner + ")";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.pengaturanId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        Integer num2 = this.toleransiMasuk;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        parcel.writeString(this.tanggalBatasUbah);
        Integer num3 = this.toleransiKeluar;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        parcel.writeString(this.timezone);
        parcel.writeInt(this.gawaiPribadi ? 1 : 0);
        parcel.writeInt(this.remoteEnrolled ? 1 : 0);
        parcel.writeInt(this.isJadwalDisable ? 1 : 0);
        parcel.writeInt(this.isQrcode ? 1 : 0);
        parcel.writeInt(this.isActivity ? 1 : 0);
        parcel.writeInt(this.isSequentialActivity ? 1 : 0);
        parcel.writeInt(this.notifikasiKetidakhadiran ? 1 : 0);
        parcel.writeString(this.kodeOrganisasi);
        parcel.writeInt(this.laporanStatusHadir ? 1 : 0);
        parcel.writeInt(this.aturanPresensi2x ? 1 : 0);
        List<Integer> list = this.hariLiburs;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Integer intValue : list) {
                parcel.writeInt(intValue.intValue());
            }
        }
        parcel.writeInt(this.laporanGrup ? 1 : 0);
        parcel.writeString(this.maksUbahPresensi);
        parcel.writeInt(this.isMobileInstansi ? 1 : 0);
        parcel.writeInt(this.isMultiPerangkatInstansi ? 1 : 0);
        parcel.writeInt(this.isRadius ? 1 : 0);
        parcel.writeString(this.tglBatasApprovalSwafoto);
        parcel.writeInt(this.isValidateUniqueCoordinate ? 1 : 0);
        Boolean bool = this.isKuesioner;
        if (bool == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Konfigurasi(java.lang.Integer r28, java.lang.Integer r29, java.lang.String r30, java.lang.Integer r31, java.lang.String r32, boolean r33, boolean r34, boolean r35, boolean r36, boolean r37, boolean r38, boolean r39, java.lang.String r40, boolean r41, boolean r42, java.util.List r43, boolean r44, java.lang.String r45, boolean r46, boolean r47, boolean r48, java.lang.String r49, boolean r50, java.lang.Boolean r51, int r52, kotlin.jvm.internal.e r53) {
        /*
            r27 = this;
            r0 = r52
            r1 = r0 & 16
            if (r1 == 0) goto L_0x000a
            java.lang.String r1 = "Asia/Jakarta"
            r7 = r1
            goto L_0x000c
        L_0x000a:
            r7 = r32
        L_0x000c:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0013
            r8 = 0
            goto L_0x0015
        L_0x0013:
            r8 = r33
        L_0x0015:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x001b
            r9 = 0
            goto L_0x001d
        L_0x001b:
            r9 = r34
        L_0x001d:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0023
            r10 = 0
            goto L_0x0025
        L_0x0023:
            r10 = r35
        L_0x0025:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x002b
            r11 = 0
            goto L_0x002d
        L_0x002b:
            r11 = r36
        L_0x002d:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0033
            r12 = 0
            goto L_0x0035
        L_0x0033:
            r12 = r37
        L_0x0035:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x003b
            r13 = 0
            goto L_0x003d
        L_0x003b:
            r13 = r38
        L_0x003d:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0043
            r14 = 0
            goto L_0x0045
        L_0x0043:
            r14 = r39
        L_0x0045:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x004c
            r16 = 0
            goto L_0x004e
        L_0x004c:
            r16 = r41
        L_0x004e:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0055
            r17 = 0
            goto L_0x0057
        L_0x0055:
            r17 = r42
        L_0x0057:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x005f
            r19 = 0
            goto L_0x0061
        L_0x005f:
            r19 = r44
        L_0x0061:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0069
            r21 = 0
            goto L_0x006b
        L_0x0069:
            r21 = r46
        L_0x006b:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0073
            r22 = 0
            goto L_0x0075
        L_0x0073:
            r22 = r47
        L_0x0075:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x007d
            r23 = 0
            goto L_0x007f
        L_0x007d:
            r23 = r48
        L_0x007f:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0087
            r25 = 0
            goto L_0x0089
        L_0x0087:
            r25 = r50
        L_0x0089:
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r15 = r40
            r18 = r43
            r20 = r45
            r24 = r49
            r26 = r51
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.data.remote.models.Konfigurasi.<init>(java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, boolean, boolean, boolean, boolean, boolean, boolean, boolean, java.lang.String, boolean, boolean, java.util.List, boolean, java.lang.String, boolean, boolean, boolean, java.lang.String, boolean, java.lang.Boolean, int, kotlin.jvm.internal.e):void");
    }
}
