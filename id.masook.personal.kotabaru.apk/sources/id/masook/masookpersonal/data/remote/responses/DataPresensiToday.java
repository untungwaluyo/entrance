package id.masook.masookpersonal.data.remote.responses;

import T4.b;

public final class DataPresensiToday {
    @b("waktu_scan")
    private String waktuScan;

    public final String getWaktuScan() {
        return this.waktuScan;
    }

    public final void setWaktuScan(String str) {
        this.waktuScan = str;
    }
}
