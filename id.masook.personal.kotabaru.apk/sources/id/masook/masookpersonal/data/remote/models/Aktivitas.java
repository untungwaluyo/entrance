package id.masook.masookpersonal.data.remote.models;

import T4.b;

public final class Aktivitas {
    @b("aktivitas")
    private String aktivitas;
    @b("aktivitas_id")
    private Integer aktivitasId;
    @b("lokasi_presensi")
    private Lokasi lokasiPresensi;
    @b("tanggal")
    private String tanggal;
    @b("user_id")
    private Integer userId;
    @b("waktu")
    private String waktu;

    public final String getAktivitas() {
        return this.aktivitas;
    }

    public final Integer getAktivitasId() {
        return this.aktivitasId;
    }

    public final Lokasi getLokasiPresensi() {
        return this.lokasiPresensi;
    }

    public final String getTanggal() {
        return this.tanggal;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final String getWaktu() {
        return this.waktu;
    }

    public final void setAktivitas(String str) {
        this.aktivitas = str;
    }

    public final void setAktivitasId(Integer num) {
        this.aktivitasId = num;
    }

    public final void setLokasiPresensi(Lokasi lokasi) {
        this.lokasiPresensi = lokasi;
    }

    public final void setTanggal(String str) {
        this.tanggal = str;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public final void setWaktu(String str) {
        this.waktu = str;
    }
}
