package com.google.android.gms.internal.measurement;

public final class Q0 extends C0555h2 {
    private static final Q0 zzk;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        Q0 q02 = new Q0();
        zzk = q02;
        C0555h2.m(Q0.class, q02);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        } else if (i9 == 3) {
            return new Q0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzk);
            }
            if (i9 == 5) {
                return zzk;
            }
            throw null;
        }
    }
}
