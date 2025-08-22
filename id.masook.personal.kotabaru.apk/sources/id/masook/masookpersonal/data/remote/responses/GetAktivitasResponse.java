package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class GetAktivitasResponse {
    @b("code")
    private Integer code;
    @b("data")
    private List data;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;

    public final Integer getCode() {
        return this.code;
    }

    public final List getData() {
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

    public final void setData(List list) {
        this.data = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
