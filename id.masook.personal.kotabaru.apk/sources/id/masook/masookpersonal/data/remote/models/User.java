package id.masook.masookpersonal.data.remote.models;

import A1.c;
import T4.b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class User implements Parcelable {
    public static final Parcelable.Creator<User> CREATOR = new Creator();
    @b("data_id")
    private String dataId;
    @b("email")
    private String email;
    @b("email_verified_at")
    private String emailVerifiedAt;
    @b("file_foto")
    private String fileFoto;
    @b("file_foto_tenant")
    private String fileFotoTenant;
    @b("gender")
    private String gender;
    @b("hp_verified_at")
    private String hpVerifiedAt;
    @b("is_2d_verified")
    private boolean is2dVerified;
    @b("is_admin")
    private Integer isAdmin;
    @b("is_ajuan_exist")
    private Boolean isAjuanExist;
    @b("is_aktif")
    private Integer isAktif;
    @b("is_enable_cuti")
    private Boolean isEnableCuti;
    @b("is_face_verified")
    private Integer isFaceVerified;
    @b("is_operator")
    private Integer isOperator;
    @b("is_petugas_approval")
    private Boolean isPetugasApproval;
    @b("is_super_admin")
    private Integer isSuperAdmin;
    @b("k_status")
    private Integer kStatus;
    @b("kode")
    private String kode;
    @b("kode_tenant")
    private String kodeTenant;
    @b("konfigurasi")
    private Konfigurasi konfigurasi;
    @b("kuesioner")
    private Kuesioner kuesioner;
    @b("last_email")
    private String lastEmail;
    @b("lokasi_presensis")
    private ArrayList<Lokasi> lokasiPresensis;
    @b("mobile_base_url")
    private String mobileBaseUrl;
    @b("nama")
    private String nama;
    @b("no_hp")
    private String noHp;
    @b("notifikasi")
    private KonfigNotifikasi notifikasi;
    @b("opsi_tipe_presensi")
    private boolean opsiTipePresensi;
    @b("presensi_biometrik")
    private boolean presensiBiometrik;
    @b("tipe_presensi")
    private List<TipePresensi> tipePresensi;
    @b("user_id")
    private Integer userId;

    public static final class Creator implements Parcelable.Creator<User> {
        public final User createFromParcel(Parcel parcel) {
            boolean z9;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Boolean bool;
            Boolean bool2;
            Boolean bool3;
            Parcel parcel2 = parcel;
            k.f(parcel2, "parcel");
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            Integer valueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString8 = parcel.readString();
            Integer valueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString9 = parcel.readString();
            Integer valueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer valueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString10 = parcel.readString();
            Integer valueOf6 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            Integer valueOf7 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Konfigurasi createFromParcel = parcel.readInt() == 0 ? null : Konfigurasi.CREATOR.createFromParcel(parcel2);
            boolean z10 = parcel.readInt() != 0;
            boolean z11 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                z9 = z10;
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(readInt);
                z9 = z10;
                int i6 = 0;
                while (i6 != readInt) {
                    arrayList4.add(TipePresensi.CREATOR.createFromParcel(parcel2));
                    i6++;
                    readInt = readInt;
                }
                arrayList = arrayList4;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = arrayList;
                arrayList3 = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(readInt2);
                arrayList2 = arrayList;
                int i9 = 0;
                while (i9 != readInt2) {
                    arrayList5.add(Lokasi.CREATOR.createFromParcel(parcel2));
                    i9++;
                    readInt2 = readInt2;
                }
                arrayList3 = arrayList5;
            }
            Kuesioner createFromParcel2 = parcel.readInt() == 0 ? null : Kuesioner.CREATOR.createFromParcel(parcel2);
            boolean z12 = parcel.readInt() != 0;
            KonfigNotifikasi createFromParcel3 = parcel.readInt() == 0 ? null : KonfigNotifikasi.CREATOR.createFromParcel(parcel2);
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool3 = null;
            } else {
                bool3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new User(valueOf, readString, readString2, readString3, readString4, readString5, readString6, readString7, valueOf2, readString8, valueOf3, readString9, valueOf4, valueOf5, readString10, valueOf6, readString11, readString12, valueOf7, createFromParcel, z9, z11, arrayList2, arrayList3, createFromParcel2, z12, createFromParcel3, bool, bool2, bool3, parcel.readString());
        }

        public final User[] newArray(int i6) {
            return new User[i6];
        }
    }

    public User(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, String str8, Integer num3, String str9, Integer num4, Integer num5, String str10, Integer num6, String str11, String str12, Integer num7, Konfigurasi konfigurasi2, boolean z9, boolean z10, List<TipePresensi> list, ArrayList<Lokasi> arrayList, Kuesioner kuesioner2, boolean z11, KonfigNotifikasi konfigNotifikasi, Boolean bool, Boolean bool2, Boolean bool3, String str13) {
        this.userId = num;
        this.nama = str;
        this.email = str2;
        this.lastEmail = str3;
        this.noHp = str4;
        this.emailVerifiedAt = str5;
        this.hpVerifiedAt = str6;
        this.gender = str7;
        this.isFaceVerified = num2;
        this.kode = str8;
        this.kStatus = num3;
        this.dataId = str9;
        this.isAdmin = num4;
        this.isSuperAdmin = num5;
        this.fileFoto = str10;
        this.isOperator = num6;
        this.kodeTenant = str11;
        this.fileFotoTenant = str12;
        this.isAktif = num7;
        this.konfigurasi = konfigurasi2;
        this.presensiBiometrik = z9;
        this.opsiTipePresensi = z10;
        this.tipePresensi = list;
        this.lokasiPresensis = arrayList;
        this.kuesioner = kuesioner2;
        this.is2dVerified = z11;
        this.notifikasi = konfigNotifikasi;
        this.isPetugasApproval = bool;
        this.isAjuanExist = bool2;
        this.isEnableCuti = bool3;
        this.mobileBaseUrl = str13;
    }

    public static /* synthetic */ User copy$default(User user, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, String str8, Integer num3, String str9, Integer num4, Integer num5, String str10, Integer num6, String str11, String str12, Integer num7, Konfigurasi konfigurasi2, boolean z9, boolean z10, List list, ArrayList arrayList, Kuesioner kuesioner2, boolean z11, KonfigNotifikasi konfigNotifikasi, Boolean bool, Boolean bool2, Boolean bool3, String str13, int i6, Object obj) {
        User user2 = user;
        int i9 = i6;
        return user.copy((i9 & 1) != 0 ? user2.userId : num, (i9 & 2) != 0 ? user2.nama : str, (i9 & 4) != 0 ? user2.email : str2, (i9 & 8) != 0 ? user2.lastEmail : str3, (i9 & 16) != 0 ? user2.noHp : str4, (i9 & 32) != 0 ? user2.emailVerifiedAt : str5, (i9 & 64) != 0 ? user2.hpVerifiedAt : str6, (i9 & 128) != 0 ? user2.gender : str7, (i9 & 256) != 0 ? user2.isFaceVerified : num2, (i9 & 512) != 0 ? user2.kode : str8, (i9 & 1024) != 0 ? user2.kStatus : num3, (i9 & 2048) != 0 ? user2.dataId : str9, (i9 & 4096) != 0 ? user2.isAdmin : num4, (i9 & 8192) != 0 ? user2.isSuperAdmin : num5, (i9 & 16384) != 0 ? user2.fileFoto : str10, (i9 & 32768) != 0 ? user2.isOperator : num6, (i9 & 65536) != 0 ? user2.kodeTenant : str11, (i9 & 131072) != 0 ? user2.fileFotoTenant : str12, (i9 & 262144) != 0 ? user2.isAktif : num7, (i9 & 524288) != 0 ? user2.konfigurasi : konfigurasi2, (i9 & 1048576) != 0 ? user2.presensiBiometrik : z9, (i9 & 2097152) != 0 ? user2.opsiTipePresensi : z10, (i9 & 4194304) != 0 ? user2.tipePresensi : list, (i9 & 8388608) != 0 ? user2.lokasiPresensis : arrayList, (i9 & 16777216) != 0 ? user2.kuesioner : kuesioner2, (i9 & 33554432) != 0 ? user2.is2dVerified : z11, (i9 & 67108864) != 0 ? user2.notifikasi : konfigNotifikasi, (i9 & 134217728) != 0 ? user2.isPetugasApproval : bool, (i9 & 268435456) != 0 ? user2.isAjuanExist : bool2, (i9 & 536870912) != 0 ? user2.isEnableCuti : bool3, (i9 & 1073741824) != 0 ? user2.mobileBaseUrl : str13);
    }

    public final Integer component1() {
        return this.userId;
    }

    public final String component10() {
        return this.kode;
    }

    public final Integer component11() {
        return this.kStatus;
    }

    public final String component12() {
        return this.dataId;
    }

    public final Integer component13() {
        return this.isAdmin;
    }

    public final Integer component14() {
        return this.isSuperAdmin;
    }

    public final String component15() {
        return this.fileFoto;
    }

    public final Integer component16() {
        return this.isOperator;
    }

    public final String component17() {
        return this.kodeTenant;
    }

    public final String component18() {
        return this.fileFotoTenant;
    }

    public final Integer component19() {
        return this.isAktif;
    }

    public final String component2() {
        return this.nama;
    }

    public final Konfigurasi component20() {
        return this.konfigurasi;
    }

    public final boolean component21() {
        return this.presensiBiometrik;
    }

    public final boolean component22() {
        return this.opsiTipePresensi;
    }

    public final List<TipePresensi> component23() {
        return this.tipePresensi;
    }

    public final ArrayList<Lokasi> component24() {
        return this.lokasiPresensis;
    }

    public final Kuesioner component25() {
        return this.kuesioner;
    }

    public final boolean component26() {
        return this.is2dVerified;
    }

    public final KonfigNotifikasi component27() {
        return this.notifikasi;
    }

    public final Boolean component28() {
        return this.isPetugasApproval;
    }

    public final Boolean component29() {
        return this.isAjuanExist;
    }

    public final String component3() {
        return this.email;
    }

    public final Boolean component30() {
        return this.isEnableCuti;
    }

    public final String component31() {
        return this.mobileBaseUrl;
    }

    public final String component4() {
        return this.lastEmail;
    }

    public final String component5() {
        return this.noHp;
    }

    public final String component6() {
        return this.emailVerifiedAt;
    }

    public final String component7() {
        return this.hpVerifiedAt;
    }

    public final String component8() {
        return this.gender;
    }

    public final Integer component9() {
        return this.isFaceVerified;
    }

    public final User copy(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, String str8, Integer num3, String str9, Integer num4, Integer num5, String str10, Integer num6, String str11, String str12, Integer num7, Konfigurasi konfigurasi2, boolean z9, boolean z10, List<TipePresensi> list, ArrayList<Lokasi> arrayList, Kuesioner kuesioner2, boolean z11, KonfigNotifikasi konfigNotifikasi, Boolean bool, Boolean bool2, Boolean bool3, String str13) {
        return new User(num, str, str2, str3, str4, str5, str6, str7, num2, str8, num3, str9, num4, num5, str10, num6, str11, str12, num7, konfigurasi2, z9, z10, list, arrayList, kuesioner2, z11, konfigNotifikasi, bool, bool2, bool3, str13);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        return k.a(this.userId, user.userId) && k.a(this.nama, user.nama) && k.a(this.email, user.email) && k.a(this.lastEmail, user.lastEmail) && k.a(this.noHp, user.noHp) && k.a(this.emailVerifiedAt, user.emailVerifiedAt) && k.a(this.hpVerifiedAt, user.hpVerifiedAt) && k.a(this.gender, user.gender) && k.a(this.isFaceVerified, user.isFaceVerified) && k.a(this.kode, user.kode) && k.a(this.kStatus, user.kStatus) && k.a(this.dataId, user.dataId) && k.a(this.isAdmin, user.isAdmin) && k.a(this.isSuperAdmin, user.isSuperAdmin) && k.a(this.fileFoto, user.fileFoto) && k.a(this.isOperator, user.isOperator) && k.a(this.kodeTenant, user.kodeTenant) && k.a(this.fileFotoTenant, user.fileFotoTenant) && k.a(this.isAktif, user.isAktif) && k.a(this.konfigurasi, user.konfigurasi) && this.presensiBiometrik == user.presensiBiometrik && this.opsiTipePresensi == user.opsiTipePresensi && k.a(this.tipePresensi, user.tipePresensi) && k.a(this.lokasiPresensis, user.lokasiPresensis) && k.a(this.kuesioner, user.kuesioner) && this.is2dVerified == user.is2dVerified && k.a(this.notifikasi, user.notifikasi) && k.a(this.isPetugasApproval, user.isPetugasApproval) && k.a(this.isAjuanExist, user.isAjuanExist) && k.a(this.isEnableCuti, user.isEnableCuti) && k.a(this.mobileBaseUrl, user.mobileBaseUrl);
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getEmailVerifiedAt() {
        return this.emailVerifiedAt;
    }

    public final String getFileFoto() {
        return this.fileFoto;
    }

    public final String getFileFotoTenant() {
        return this.fileFotoTenant;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getHpVerifiedAt() {
        return this.hpVerifiedAt;
    }

    public final Integer getKStatus() {
        return this.kStatus;
    }

    public final String getKode() {
        return this.kode;
    }

    public final String getKodeTenant() {
        return this.kodeTenant;
    }

    public final Konfigurasi getKonfigurasi() {
        return this.konfigurasi;
    }

    public final Kuesioner getKuesioner() {
        return this.kuesioner;
    }

    public final String getLastEmail() {
        return this.lastEmail;
    }

    public final ArrayList<Lokasi> getLokasiPresensis() {
        return this.lokasiPresensis;
    }

    public final String getMobileBaseUrl() {
        return this.mobileBaseUrl;
    }

    public final String getNama() {
        return this.nama;
    }

    public final String getNoHp() {
        return this.noHp;
    }

    public final KonfigNotifikasi getNotifikasi() {
        return this.notifikasi;
    }

    public final boolean getOpsiTipePresensi() {
        return this.opsiTipePresensi;
    }

    public final boolean getPresensiBiometrik() {
        return this.presensiBiometrik;
    }

    public final List<TipePresensi> getTipePresensi() {
        return this.tipePresensi;
    }

    public final Integer getUserId() {
        return this.userId;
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
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        Integer num = this.userId;
        int i37 = 0;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        int i38 = i6 * 31;
        String str = this.nama;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        int i39 = (i38 + i9) * 31;
        String str2 = this.email;
        if (str2 == null) {
            i10 = 0;
        } else {
            i10 = str2.hashCode();
        }
        int i40 = (i39 + i10) * 31;
        String str3 = this.lastEmail;
        if (str3 == null) {
            i11 = 0;
        } else {
            i11 = str3.hashCode();
        }
        int i41 = (i40 + i11) * 31;
        String str4 = this.noHp;
        if (str4 == null) {
            i12 = 0;
        } else {
            i12 = str4.hashCode();
        }
        int i42 = (i41 + i12) * 31;
        String str5 = this.emailVerifiedAt;
        if (str5 == null) {
            i13 = 0;
        } else {
            i13 = str5.hashCode();
        }
        int i43 = (i42 + i13) * 31;
        String str6 = this.hpVerifiedAt;
        if (str6 == null) {
            i14 = 0;
        } else {
            i14 = str6.hashCode();
        }
        int i44 = (i43 + i14) * 31;
        String str7 = this.gender;
        if (str7 == null) {
            i15 = 0;
        } else {
            i15 = str7.hashCode();
        }
        int i45 = (i44 + i15) * 31;
        Integer num2 = this.isFaceVerified;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i46 = (i45 + i16) * 31;
        String str8 = this.kode;
        if (str8 == null) {
            i17 = 0;
        } else {
            i17 = str8.hashCode();
        }
        int i47 = (i46 + i17) * 31;
        Integer num3 = this.kStatus;
        if (num3 == null) {
            i18 = 0;
        } else {
            i18 = num3.hashCode();
        }
        int i48 = (i47 + i18) * 31;
        String str9 = this.dataId;
        if (str9 == null) {
            i19 = 0;
        } else {
            i19 = str9.hashCode();
        }
        int i49 = (i48 + i19) * 31;
        Integer num4 = this.isAdmin;
        if (num4 == null) {
            i20 = 0;
        } else {
            i20 = num4.hashCode();
        }
        int i50 = (i49 + i20) * 31;
        Integer num5 = this.isSuperAdmin;
        if (num5 == null) {
            i21 = 0;
        } else {
            i21 = num5.hashCode();
        }
        int i51 = (i50 + i21) * 31;
        String str10 = this.fileFoto;
        if (str10 == null) {
            i22 = 0;
        } else {
            i22 = str10.hashCode();
        }
        int i52 = (i51 + i22) * 31;
        Integer num6 = this.isOperator;
        if (num6 == null) {
            i23 = 0;
        } else {
            i23 = num6.hashCode();
        }
        int i53 = (i52 + i23) * 31;
        String str11 = this.kodeTenant;
        if (str11 == null) {
            i24 = 0;
        } else {
            i24 = str11.hashCode();
        }
        int i54 = (i53 + i24) * 31;
        String str12 = this.fileFotoTenant;
        if (str12 == null) {
            i25 = 0;
        } else {
            i25 = str12.hashCode();
        }
        int i55 = (i54 + i25) * 31;
        Integer num7 = this.isAktif;
        if (num7 == null) {
            i26 = 0;
        } else {
            i26 = num7.hashCode();
        }
        int i56 = (i55 + i26) * 31;
        Konfigurasi konfigurasi2 = this.konfigurasi;
        if (konfigurasi2 == null) {
            i27 = 0;
        } else {
            i27 = konfigurasi2.hashCode();
        }
        int i57 = (i56 + i27) * 31;
        int i58 = 1237;
        if (this.presensiBiometrik) {
            i28 = 1231;
        } else {
            i28 = 1237;
        }
        int i59 = (i57 + i28) * 31;
        if (this.opsiTipePresensi) {
            i29 = 1231;
        } else {
            i29 = 1237;
        }
        int i60 = (i59 + i29) * 31;
        List<TipePresensi> list = this.tipePresensi;
        if (list == null) {
            i30 = 0;
        } else {
            i30 = list.hashCode();
        }
        int i61 = (i60 + i30) * 31;
        ArrayList<Lokasi> arrayList = this.lokasiPresensis;
        if (arrayList == null) {
            i31 = 0;
        } else {
            i31 = arrayList.hashCode();
        }
        int i62 = (i61 + i31) * 31;
        Kuesioner kuesioner2 = this.kuesioner;
        if (kuesioner2 == null) {
            i32 = 0;
        } else {
            i32 = kuesioner2.hashCode();
        }
        int i63 = (i62 + i32) * 31;
        if (this.is2dVerified) {
            i58 = 1231;
        }
        int i64 = (i63 + i58) * 31;
        KonfigNotifikasi konfigNotifikasi = this.notifikasi;
        if (konfigNotifikasi == null) {
            i33 = 0;
        } else {
            i33 = konfigNotifikasi.hashCode();
        }
        int i65 = (i64 + i33) * 31;
        Boolean bool = this.isPetugasApproval;
        if (bool == null) {
            i34 = 0;
        } else {
            i34 = bool.hashCode();
        }
        int i66 = (i65 + i34) * 31;
        Boolean bool2 = this.isAjuanExist;
        if (bool2 == null) {
            i35 = 0;
        } else {
            i35 = bool2.hashCode();
        }
        int i67 = (i66 + i35) * 31;
        Boolean bool3 = this.isEnableCuti;
        if (bool3 == null) {
            i36 = 0;
        } else {
            i36 = bool3.hashCode();
        }
        int i68 = (i67 + i36) * 31;
        String str13 = this.mobileBaseUrl;
        if (str13 != null) {
            i37 = str13.hashCode();
        }
        return i68 + i37;
    }

    public final boolean is2dVerified() {
        return this.is2dVerified;
    }

    public final Integer isAdmin() {
        return this.isAdmin;
    }

    public final Boolean isAjuanExist() {
        return this.isAjuanExist;
    }

    public final Integer isAktif() {
        return this.isAktif;
    }

    public final Boolean isEnableCuti() {
        return this.isEnableCuti;
    }

    public final Integer isFaceVerified() {
        return this.isFaceVerified;
    }

    public final Integer isOperator() {
        return this.isOperator;
    }

    public final Boolean isPetugasApproval() {
        return this.isPetugasApproval;
    }

    public final Integer isSuperAdmin() {
        return this.isSuperAdmin;
    }

    public final void set2dVerified(boolean z9) {
        this.is2dVerified = z9;
    }

    public final void setAdmin(Integer num) {
        this.isAdmin = num;
    }

    public final void setAjuanExist(Boolean bool) {
        this.isAjuanExist = bool;
    }

    public final void setAktif(Integer num) {
        this.isAktif = num;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setEmailVerifiedAt(String str) {
        this.emailVerifiedAt = str;
    }

    public final void setEnableCuti(Boolean bool) {
        this.isEnableCuti = bool;
    }

    public final void setFaceVerified(Integer num) {
        this.isFaceVerified = num;
    }

    public final void setFileFoto(String str) {
        this.fileFoto = str;
    }

    public final void setFileFotoTenant(String str) {
        this.fileFotoTenant = str;
    }

    public final void setGender(String str) {
        this.gender = str;
    }

    public final void setHpVerifiedAt(String str) {
        this.hpVerifiedAt = str;
    }

    public final void setKStatus(Integer num) {
        this.kStatus = num;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setKodeTenant(String str) {
        this.kodeTenant = str;
    }

    public final void setKonfigurasi(Konfigurasi konfigurasi2) {
        this.konfigurasi = konfigurasi2;
    }

    public final void setKuesioner(Kuesioner kuesioner2) {
        this.kuesioner = kuesioner2;
    }

    public final void setLastEmail(String str) {
        this.lastEmail = str;
    }

    public final void setLokasiPresensis(ArrayList<Lokasi> arrayList) {
        this.lokasiPresensis = arrayList;
    }

    public final void setMobileBaseUrl(String str) {
        this.mobileBaseUrl = str;
    }

    public final void setNama(String str) {
        this.nama = str;
    }

    public final void setNoHp(String str) {
        this.noHp = str;
    }

    public final void setNotifikasi(KonfigNotifikasi konfigNotifikasi) {
        this.notifikasi = konfigNotifikasi;
    }

    public final void setOperator(Integer num) {
        this.isOperator = num;
    }

    public final void setOpsiTipePresensi(boolean z9) {
        this.opsiTipePresensi = z9;
    }

    public final void setPetugasApproval(Boolean bool) {
        this.isPetugasApproval = bool;
    }

    public final void setPresensiBiometrik(boolean z9) {
        this.presensiBiometrik = z9;
    }

    public final void setSuperAdmin(Integer num) {
        this.isSuperAdmin = num;
    }

    public final void setTipePresensi(List<TipePresensi> list) {
        this.tipePresensi = list;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public String toString() {
        Integer num = this.userId;
        String str = this.nama;
        String str2 = this.email;
        String str3 = this.lastEmail;
        String str4 = this.noHp;
        String str5 = this.emailVerifiedAt;
        String str6 = this.hpVerifiedAt;
        String str7 = this.gender;
        Integer num2 = this.isFaceVerified;
        String str8 = this.kode;
        Integer num3 = this.kStatus;
        String str9 = this.dataId;
        Integer num4 = this.isAdmin;
        Integer num5 = this.isSuperAdmin;
        String str10 = this.fileFoto;
        Integer num6 = this.isOperator;
        String str11 = this.kodeTenant;
        String str12 = this.fileFotoTenant;
        Integer num7 = this.isAktif;
        Konfigurasi konfigurasi2 = this.konfigurasi;
        boolean z9 = this.presensiBiometrik;
        boolean z10 = this.opsiTipePresensi;
        List<TipePresensi> list = this.tipePresensi;
        ArrayList<Lokasi> arrayList = this.lokasiPresensis;
        Kuesioner kuesioner2 = this.kuesioner;
        boolean z11 = this.is2dVerified;
        KonfigNotifikasi konfigNotifikasi = this.notifikasi;
        Boolean bool = this.isPetugasApproval;
        Boolean bool2 = this.isAjuanExist;
        Boolean bool3 = this.isEnableCuti;
        StringBuilder sb = new StringBuilder("User(userId=");
        sb.append(num);
        sb.append(", nama=");
        sb.append(str);
        sb.append(", email=");
        c.p(sb, str2, ", lastEmail=", str3, ", noHp=");
        c.p(sb, str4, ", emailVerifiedAt=", str5, ", hpVerifiedAt=");
        c.p(sb, str6, ", gender=", str7, ", isFaceVerified=");
        sb.append(num2);
        sb.append(", kode=");
        sb.append(str8);
        sb.append(", kStatus=");
        sb.append(num3);
        sb.append(", dataId=");
        sb.append(str9);
        sb.append(", isAdmin=");
        sb.append(num4);
        sb.append(", isSuperAdmin=");
        sb.append(num5);
        sb.append(", fileFoto=");
        sb.append(str10);
        sb.append(", isOperator=");
        sb.append(num6);
        sb.append(", kodeTenant=");
        c.p(sb, str11, ", fileFotoTenant=", str12, ", isAktif=");
        sb.append(num7);
        sb.append(", konfigurasi=");
        sb.append(konfigurasi2);
        sb.append(", presensiBiometrik=");
        sb.append(z9);
        sb.append(", opsiTipePresensi=");
        sb.append(z10);
        sb.append(", tipePresensi=");
        sb.append(list);
        sb.append(", lokasiPresensis=");
        sb.append(arrayList);
        sb.append(", kuesioner=");
        sb.append(kuesioner2);
        sb.append(", is2dVerified=");
        sb.append(z11);
        sb.append(", notifikasi=");
        sb.append(konfigNotifikasi);
        sb.append(", isPetugasApproval=");
        sb.append(bool);
        sb.append(", isAjuanExist=");
        sb.append(bool2);
        sb.append(", isEnableCuti=");
        sb.append(bool3);
        sb.append(", mobileBaseUrl=");
        return c.n(sb, this.mobileBaseUrl, ")");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        k.f(parcel, "dest");
        Integer num = this.userId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num);
        }
        parcel.writeString(this.nama);
        parcel.writeString(this.email);
        parcel.writeString(this.lastEmail);
        parcel.writeString(this.noHp);
        parcel.writeString(this.emailVerifiedAt);
        parcel.writeString(this.hpVerifiedAt);
        parcel.writeString(this.gender);
        Integer num2 = this.isFaceVerified;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num2);
        }
        parcel.writeString(this.kode);
        Integer num3 = this.kStatus;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num3);
        }
        parcel.writeString(this.dataId);
        Integer num4 = this.isAdmin;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num4);
        }
        Integer num5 = this.isSuperAdmin;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num5);
        }
        parcel.writeString(this.fileFoto);
        Integer num6 = this.isOperator;
        if (num6 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num6);
        }
        parcel.writeString(this.kodeTenant);
        parcel.writeString(this.fileFotoTenant);
        Integer num7 = this.isAktif;
        if (num7 == null) {
            parcel.writeInt(0);
        } else {
            c.o(parcel, 1, num7);
        }
        Konfigurasi konfigurasi2 = this.konfigurasi;
        if (konfigurasi2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            konfigurasi2.writeToParcel(parcel, i6);
        }
        parcel.writeInt(this.presensiBiometrik ? 1 : 0);
        parcel.writeInt(this.opsiTipePresensi ? 1 : 0);
        List<TipePresensi> list = this.tipePresensi;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (TipePresensi writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i6);
            }
        }
        ArrayList<Lokasi> arrayList = this.lokasiPresensis;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(arrayList.size());
            Iterator<Lokasi> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i6);
            }
        }
        Kuesioner kuesioner2 = this.kuesioner;
        if (kuesioner2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            kuesioner2.writeToParcel(parcel, i6);
        }
        parcel.writeInt(this.is2dVerified ? 1 : 0);
        KonfigNotifikasi konfigNotifikasi = this.notifikasi;
        if (konfigNotifikasi == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            konfigNotifikasi.writeToParcel(parcel, i6);
        }
        Boolean bool = this.isPetugasApproval;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isAjuanExist;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isEnableCuti;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.mobileBaseUrl);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ User(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2, String str8, Integer num3, String str9, Integer num4, Integer num5, String str10, Integer num6, String str11, String str12, Integer num7, Konfigurasi konfigurasi2, boolean z9, boolean z10, List list, ArrayList arrayList, Kuesioner kuesioner2, boolean z11, KonfigNotifikasi konfigNotifikasi, Boolean bool, Boolean bool2, Boolean bool3, String str13, int i6, e eVar) {
        this(num, str, str2, str3, str4, str5, str6, str7, num2, str8, num3, str9, num4, num5, str10, num6, str11, str12, num7, konfigurasi2, (i6 & 1048576) != 0 ? false : z9, (i6 & 2097152) != 0 ? false : z10, list, arrayList, kuesioner2, (i6 & 33554432) != 0 ? false : z11, konfigNotifikasi, bool, bool2, bool3, str13);
    }
}
