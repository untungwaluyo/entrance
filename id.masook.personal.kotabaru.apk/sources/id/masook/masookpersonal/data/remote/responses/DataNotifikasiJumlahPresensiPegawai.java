package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class DataNotifikasiJumlahPresensiPegawai {
    @b("batas_tanggal")
    private Integer batasTanggal;
    @b("is_notifikasi_absen")
    private Boolean isNotifikasiAbsen;
    @b("jumlah_absen")
    private Integer jumlahAbsen;
    @b("last_month_periode")
    private Boolean lastMonthPeriode;

    public final Integer getBatasTanggal() {
        return this.batasTanggal;
    }

    public final Integer getJumlahAbsen() {
        return this.jumlahAbsen;
    }

    public final Boolean getLastMonthPeriode() {
        return this.lastMonthPeriode;
    }

    public final Boolean isNotifikasiAbsen() {
        return this.isNotifikasiAbsen;
    }

    public final void setBatasTanggal(Integer num) {
        this.batasTanggal = num;
    }

    public final void setJumlahAbsen(Integer num) {
        this.jumlahAbsen = num;
    }

    public final void setLastMonthPeriode(Boolean bool) {
        this.lastMonthPeriode = bool;
    }

    public final void setNotifikasiAbsen(Boolean bool) {
        this.isNotifikasiAbsen = bool;
    }
}
