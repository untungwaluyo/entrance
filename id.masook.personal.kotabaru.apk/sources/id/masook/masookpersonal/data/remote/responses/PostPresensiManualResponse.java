package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class PostPresensiManualResponse {
    @b("code")
    private Integer code;
    @b("data")
    private PresensiManual dataSuccessPresensiManual;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public final class PresensiManual {
        @b("presensi_manual_id")
        private Integer presensiManualId;
        @b("waktu_scan")
        private String waktuScanManual;

        public PresensiManual() {
        }

        public final Integer getPresensiManualId() {
            return this.presensiManualId;
        }

        public final String getWaktuScanManual() {
            return this.waktuScanManual;
        }

        public final void setPresensiManualId(Integer num) {
            this.presensiManualId = num;
        }

        public final void setWaktuScanManual(String str) {
            this.waktuScanManual = str;
        }
    }

    public final Integer getCode() {
        return this.code;
    }

    public final PresensiManual getDataSuccessPresensiManual() {
        return this.dataSuccessPresensiManual;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setDataSuccessPresensiManual(PresensiManual presensiManual) {
        this.dataSuccessPresensiManual = presensiManual;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
