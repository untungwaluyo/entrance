package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class FetchJadwalResponse {
    @b("code")
    private Integer code;
    @b("data")
    private DataResponse data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public final Integer getCode() {
        return this.code;
    }

    public final DataResponse getData() {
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

    public final void setData(DataResponse dataResponse) {
        this.data = dataResponse;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
