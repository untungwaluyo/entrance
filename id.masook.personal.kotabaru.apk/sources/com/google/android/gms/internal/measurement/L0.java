package com.google.android.gms.internal.measurement;

public final class L0 extends C0555h2 {
    private static final L0 zzi;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private int zzg;
    private String zzh = "";

    static {
        L0 l02 = new L0();
        zzi = l02;
        C0555h2.m(L0.class, l02);
    }

    public static L0 r() {
        return zzi;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (i9 == 3) {
            return new L0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzi);
            }
            if (i9 == 5) {
                return zzi;
            }
            throw null;
        }
    }

    public final int p() {
        return this.zzg;
    }

    public final String q() {
        return this.zzh;
    }
}
