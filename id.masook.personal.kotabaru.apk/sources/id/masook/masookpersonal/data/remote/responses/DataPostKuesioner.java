package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class DataPostKuesioner {
    @b("kode")
    private String kode;
    @b("organisasi_id")
    private Integer organisasiId;
    @b("survei_id")
    private Integer surveiId;
    @b("user_id")
    private Integer userId;
    @b("waktu")
    private String waktu;

    public final String getKode() {
        return this.kode;
    }

    public final Integer getOrganisasiId() {
        return this.organisasiId;
    }

    public final Integer getSurveiId() {
        return this.surveiId;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final String getWaktu() {
        return this.waktu;
    }

    public final void setKode(String str) {
        this.kode = str;
    }

    public final void setOrganisasiId(Integer num) {
        this.organisasiId = num;
    }

    public final void setSurveiId(Integer num) {
        this.surveiId = num;
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public final void setWaktu(String str) {
        this.waktu = str;
    }
}
