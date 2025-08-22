package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class LicenseTextData {
    @b("key")
    private String key;
    @b("tgl_expired")
    private String tglExpired;

    public final String getKey() {
        return this.key;
    }

    public final String getTglExpired() {
        return this.tglExpired;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setTglExpired(String str) {
        this.tglExpired = str;
    }
}
