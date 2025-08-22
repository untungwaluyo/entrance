package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class GetSessionTokenResponse {
    @b("code")
    private Integer code;
    @b("data")
    private String data;
    @b("message")
    private Boolean message;
    @b("status")
    private Boolean status;

    public final Integer getCode() {
        return this.code;
    }

    public final String getData() {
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

    public final void setData(String str) {
        this.data = str;
    }

    public final void setMessage(Boolean bool) {
        this.message = bool;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }
}
