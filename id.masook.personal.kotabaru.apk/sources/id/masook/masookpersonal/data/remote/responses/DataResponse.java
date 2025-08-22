package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import java.util.ArrayList;

public final class DataResponse {
    @b("is_jadwal_disable")
    private Integer isJadwalDisable = 0;
    @b("jadwal")
    private ArrayList<Jadwal> jadwal;
    @b("organisasi")
    private Organisasi organisasi;
    @b("users")
    private ArrayList<User> users;

    public final class Jadwal {
        @b("batas_akhir_jam_istirahat_mulai")
        private String batasAkhirJamIstirahatMulai;
        @b("batas_akhir_jam_istirahat_selesai")
        private String batasAkhirJamIstirahatSelesai;
        @b("batas_awal_jam_istirahat_mulai")
        private String batasAwalJamIstirahatMulai;
        @b("batas_awal_jam_istirahat_selesai")
        private String batasAwalJamIstirahatSelesai;
        @b("batas_jam_datang_akhir")
        private String batasJamDatangAkhir;
        @b("batas_jam_datang_mulai")
        private String batasJamDatangMulai;
        @b("batas_jam_pulang_akhir")
        private String batasJamPulangAkhir;
        @b("batas_jam_pulang_mulai")
        private String batasJamPulangMulai;
        @b("hari")
        private String hari;
        @b("is_radius")
        private Boolean isRadius;
        @b("jadwal_detail_id")
        private Long jadwalDetailId;
        @b("jam_datang")
        private String jamDatang;
        @b("jam_istirahat_mulai")
        private String jamIstirahatMulai;
        @b("jam_istirahat_selesai")
        private String jamIstirahatSelesai;
        @b("jam_pulang")
        private String jamPulang;
        @b("jam_toleransi_datang")
        private String jamToleransiDatang;
        @b("jam_toleransi_istirahat_mulai")
        private String jamToleransiIstirahatMulai;
        @b("jam_toleransi_istirahat_selesai")
        private String jamToleransiIstirahatSelesai;
        @b("jam_toleransi_pulang")
        private String jamToleransiPulang;
        @b("k_tipe_jadwal")
        private Integer kTipeJadwal;
        @b("konfigurasi_jadwal")
        private KonfigurasiJadwal konfigurasiJadwal;
        @b("konfigurasi_jadwal_id")
        private Long konfigurasiJadwalId;
        @b("latitude")
        private Double latitude;
        @b("longitude")
        private Double longitude;
        @b("radius")
        private Double radius;
        @b("toleransi_datang")
        private Integer toleransiDatang;
        @b("toleransi_istirahat_mulai")
        private Integer toleransiIstirahatMulai;
        @b("toleransi_istirahat_selesai")
        private Integer toleransiIstirahatSelesai;
        @b("toleransi_pulang")
        private Integer toleransiPulang;
        @b("user_id")
        private Long userId;

        public Jadwal() {
        }

        public final String getBatasAkhirJamIstirahatMulai() {
            return this.batasAkhirJamIstirahatMulai;
        }

        public final String getBatasAkhirJamIstirahatSelesai() {
            return this.batasAkhirJamIstirahatSelesai;
        }

        public final String getBatasAwalJamIstirahatMulai() {
            return this.batasAwalJamIstirahatMulai;
        }

        public final String getBatasAwalJamIstirahatSelesai() {
            return this.batasAwalJamIstirahatSelesai;
        }

        public final String getBatasJamDatangAkhir() {
            return this.batasJamDatangAkhir;
        }

        public final String getBatasJamDatangMulai() {
            return this.batasJamDatangMulai;
        }

        public final String getBatasJamPulangAkhir() {
            return this.batasJamPulangAkhir;
        }

        public final String getBatasJamPulangMulai() {
            return this.batasJamPulangMulai;
        }

        public final String getHari() {
            return this.hari;
        }

        public final Long getJadwalDetailId() {
            return this.jadwalDetailId;
        }

        public final String getJamDatang() {
            return this.jamDatang;
        }

        public final String getJamIstirahatMulai() {
            return this.jamIstirahatMulai;
        }

        public final String getJamIstirahatSelesai() {
            return this.jamIstirahatSelesai;
        }

        public final String getJamPulang() {
            return this.jamPulang;
        }

        public final String getJamToleransiDatang() {
            return this.jamToleransiDatang;
        }

        public final String getJamToleransiIstirahatMulai() {
            return this.jamToleransiIstirahatMulai;
        }

        public final String getJamToleransiIstirahatSelesai() {
            return this.jamToleransiIstirahatSelesai;
        }

        public final String getJamToleransiPulang() {
            return this.jamToleransiPulang;
        }

        public final Integer getKTipeJadwal() {
            return this.kTipeJadwal;
        }

        public final KonfigurasiJadwal getKonfigurasiJadwal() {
            return this.konfigurasiJadwal;
        }

        public final Long getKonfigurasiJadwalId() {
            return this.konfigurasiJadwalId;
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public final Double getRadius() {
            return this.radius;
        }

        public final Integer getToleransiDatang() {
            return this.toleransiDatang;
        }

        public final Integer getToleransiIstirahatMulai() {
            return this.toleransiIstirahatMulai;
        }

        public final Integer getToleransiIstirahatSelesai() {
            return this.toleransiIstirahatSelesai;
        }

        public final Integer getToleransiPulang() {
            return this.toleransiPulang;
        }

        public final Long getUserId() {
            return this.userId;
        }

        public final Boolean isRadius() {
            return this.isRadius;
        }

        public final void setBatasAkhirJamIstirahatMulai(String str) {
            this.batasAkhirJamIstirahatMulai = str;
        }

        public final void setBatasAkhirJamIstirahatSelesai(String str) {
            this.batasAkhirJamIstirahatSelesai = str;
        }

        public final void setBatasAwalJamIstirahatMulai(String str) {
            this.batasAwalJamIstirahatMulai = str;
        }

        public final void setBatasAwalJamIstirahatSelesai(String str) {
            this.batasAwalJamIstirahatSelesai = str;
        }

        public final void setBatasJamDatangAkhir(String str) {
            this.batasJamDatangAkhir = str;
        }

        public final void setBatasJamDatangMulai(String str) {
            this.batasJamDatangMulai = str;
        }

        public final void setBatasJamPulangAkhir(String str) {
            this.batasJamPulangAkhir = str;
        }

        public final void setBatasJamPulangMulai(String str) {
            this.batasJamPulangMulai = str;
        }

        public final void setHari(String str) {
            this.hari = str;
        }

        public final void setJadwalDetailId(Long l5) {
            this.jadwalDetailId = l5;
        }

        public final void setJamDatang(String str) {
            this.jamDatang = str;
        }

        public final void setJamIstirahatMulai(String str) {
            this.jamIstirahatMulai = str;
        }

        public final void setJamIstirahatSelesai(String str) {
            this.jamIstirahatSelesai = str;
        }

        public final void setJamPulang(String str) {
            this.jamPulang = str;
        }

        public final void setJamToleransiDatang(String str) {
            this.jamToleransiDatang = str;
        }

        public final void setJamToleransiIstirahatMulai(String str) {
            this.jamToleransiIstirahatMulai = str;
        }

        public final void setJamToleransiIstirahatSelesai(String str) {
            this.jamToleransiIstirahatSelesai = str;
        }

        public final void setJamToleransiPulang(String str) {
            this.jamToleransiPulang = str;
        }

        public final void setKTipeJadwal(Integer num) {
            this.kTipeJadwal = num;
        }

        public final void setKonfigurasiJadwal(KonfigurasiJadwal konfigurasiJadwal2) {
            this.konfigurasiJadwal = konfigurasiJadwal2;
        }

        public final void setKonfigurasiJadwalId(Long l5) {
            this.konfigurasiJadwalId = l5;
        }

        public final void setLatitude(Double d9) {
            this.latitude = d9;
        }

        public final void setLongitude(Double d9) {
            this.longitude = d9;
        }

        public final void setRadius(Boolean bool) {
            this.isRadius = bool;
        }

        public final void setToleransiDatang(Integer num) {
            this.toleransiDatang = num;
        }

        public final void setToleransiIstirahatMulai(Integer num) {
            this.toleransiIstirahatMulai = num;
        }

        public final void setToleransiIstirahatSelesai(Integer num) {
            this.toleransiIstirahatSelesai = num;
        }

        public final void setToleransiPulang(Integer num) {
            this.toleransiPulang = num;
        }

        public final void setUserId(Long l5) {
            this.userId = l5;
        }

        public final void setRadius(Double d9) {
            this.radius = d9;
        }
    }

    public final class KonfigurasiJadwal {
        @b("k_jenis_presensi")
        private Integer kJenisPresensi;
        @b("konfigurasi_jadwal_id")
        private Integer konfigurasiJadwalId;

        public KonfigurasiJadwal() {
        }

        public final Integer getKJenisPresensi() {
            return this.kJenisPresensi;
        }

        public final Integer getKonfigurasiJadwalId() {
            return this.konfigurasiJadwalId;
        }

        public final void setKJenisPresensi(Integer num) {
            this.kJenisPresensi = num;
        }

        public final void setKonfigurasiJadwalId(Integer num) {
            this.konfigurasiJadwalId = num;
        }
    }

    public final class User {
        @b("data_id")
        private String dataId;
        @b("email")
        private String email;
        @b("email_verified_at")
        private String emailVerifiedAt;
        @b("gender")
        private String gender;
        @b("hp_verified_at")
        private String hpVerifiedAt;
        @b("is_admin")
        private Integer isAdmin;
        @b("is_face_verified")
        private Integer isFaceVerified;
        @b("is_operator")
        private Integer isOperator;
        @b("is_super_admin")
        private Integer isSuperAdmin;
        @b("k_status")
        private Integer kStatus;
        @b("kode")
        private String kode;
        @b("last_email")
        private String lastEmail;
        @b("nama")
        private String nama;
        @b("no_hp")
        private String noHp;
        @b("user_id")
        private Integer userId;

        public User() {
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

        public final String getLastEmail() {
            return this.lastEmail;
        }

        public final String getNama() {
            return this.nama;
        }

        public final String getNoHp() {
            return this.noHp;
        }

        public final Integer getUserId() {
            return this.userId;
        }

        public final Integer isAdmin() {
            return this.isAdmin;
        }

        public final Integer isFaceVerified() {
            return this.isFaceVerified;
        }

        public final Integer isOperator() {
            return this.isOperator;
        }

        public final Integer isSuperAdmin() {
            return this.isSuperAdmin;
        }

        public final void setAdmin(Integer num) {
            this.isAdmin = num;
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

        public final void setFaceVerified(Integer num) {
            this.isFaceVerified = num;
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

        public final void setLastEmail(String str) {
            this.lastEmail = str;
        }

        public final void setNama(String str) {
            this.nama = str;
        }

        public final void setNoHp(String str) {
            this.noHp = str;
        }

        public final void setOperator(Integer num) {
            this.isOperator = num;
        }

        public final void setSuperAdmin(Integer num) {
            this.isSuperAdmin = num;
        }

        public final void setUserId(Integer num) {
            this.userId = num;
        }
    }

    public final ArrayList<Jadwal> getJadwal() {
        return this.jadwal;
    }

    public final Organisasi getOrganisasi() {
        return this.organisasi;
    }

    public final ArrayList<User> getUsers() {
        return this.users;
    }

    public final Integer isJadwalDisable() {
        return this.isJadwalDisable;
    }

    public final void setJadwal(ArrayList<Jadwal> arrayList) {
        this.jadwal = arrayList;
    }

    public final void setJadwalDisable(Integer num) {
        this.isJadwalDisable = num;
    }

    public final void setOrganisasi(Organisasi organisasi2) {
        this.organisasi = organisasi2;
    }

    public final void setUsers(ArrayList<User> arrayList) {
        this.users = arrayList;
    }
}
