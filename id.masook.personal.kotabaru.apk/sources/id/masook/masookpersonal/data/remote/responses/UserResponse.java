package id.masook.masookpersonal.data.remote.responses;

import T4.b;
import id.masook.masookpersonal.data.remote.models.User;

public final class UserResponse {
    @b("code")
    private Integer code;
    @b("message")
    private String message;
    @b("status")
    private Boolean status;
    @b("data")
    private User user;

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final User getUser() {
        return this.user;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }

    public final void setUser(User user2) {
        this.user = user2;
    }
}
