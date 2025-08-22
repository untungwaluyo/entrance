package id.masook.masookpersonal.data.remote.responses;

import S4.t;
import T4.b;
import java.util.List;

public final class PostPresensiResponse {
    @b("code")
    private Integer code;
    @b("data")
    private Data data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public final class Data {
        @b("attributes")
        private List<t> attributes;
        @b("jadwal_detail_id")
        private Integer jadwalDetailId;
        @b("label")
        private String label;
        @b("latitude")
        private String latitude;
        @b("longitude")
        private String longitude;
        @b("nama")
        private String nama;
        @b("presensi_id")
        private Integer presensiId;
        @b("tipe")
        private String tipe;
        @b("user_id")
        private Integer userId;
        @b("waktu_scan")
        private String waktuScan;

        public Data() {
        }

        public final List<t> getAttributes() {
            return this.attributes;
        }

        public final Integer getJadwalDetailId() {
            return this.jadwalDetailId;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLatitude() {
            return this.latitude;
        }

        public final String getLongitude() {
            return this.longitude;
        }

        public final String getNama() {
            return this.nama;
        }

        public final Integer getPresensiId() {
            return this.presensiId;
        }

        public final String getTipe() {
            return this.tipe;
        }

        public final Integer getUserId() {
            return this.userId;
        }

        public final String getWaktuScan() {
            return this.waktuScan;
        }

        public final void setAttributes(List<t> list) {
            this.attributes = list;
        }

        public final void setJadwalDetailId(Integer num) {
            this.jadwalDetailId = num;
        }

        public final void setLabel(String str) {
            this.label = str;
        }

        public final void setLatitude(String str) {
            this.latitude = str;
        }

        public final void setLongitude(String str) {
            this.longitude = str;
        }

        public final void setNama(String str) {
            this.nama = str;
        }

        public final void setPresensiId(Integer num) {
            this.presensiId = num;
        }

        public final void setTipe(String str) {
            this.tipe = str;
        }

        public final void setUserId(Integer num) {
            this.userId = num;
        }

        public final void setWaktuScan(String str) {
            this.waktuScan = str;
        }
    }

    public final Integer getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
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

    public final void setData(Data data2) {
        this.data = data2;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
