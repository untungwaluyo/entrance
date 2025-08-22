package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class GetNotifikasiJumlahPresensiPegawaiResponse {
    @b("code")
    private Integer code;
    @b("data")
    private DataNotifikasiJumlahPresensiPegawai data;
    @b("message")
    private Boolean message;
    @b("status")
    private Boolean status;

    public final Integer getCode() {
        return this.code;
    }

    public final DataNotifikasiJumlahPresensiPegawai getData() {
        return this.data;
    }

    public final Boolean getMessage() {
        return this.message;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(DataNotifikasiJumlahPresensiPegawai dataNotifikasiJumlahPresensiPegawai) {
        this.data = dataNotifikasiJumlahPresensiPegawai;
    }

    public final void setMessage(Boolean bool) {
        this.message = bool;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
