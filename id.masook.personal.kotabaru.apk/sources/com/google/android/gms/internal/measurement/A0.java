package com.google.android.gms.internal.measurement;

public final class A0 extends C0555h2 {
    private static final A0 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        A0 a02 = new A0();
        zzf = a02;
        C0555h2.m(A0.class, a02);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        } else if (i9 == 3) {
            return new A0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzf);
            }
            if (i9 == 5) {
                return zzf;
            }
            throw null;
        }
    }

    public final String p() {
        return this.zzd;
    }
}
