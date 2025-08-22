package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class ServerInfoResponse {
    @b("app")
    private String app;
    @b("time")
    private String time;

    public final String getApp() {
        return this.app;
    }

    public final String getTime() {
        return this.time;
    }

    public final void setApp(String str) {
        this.app = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }
}
