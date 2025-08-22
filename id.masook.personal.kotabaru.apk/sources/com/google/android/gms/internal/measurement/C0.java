package com.google.android.gms.internal.measurement;

public final class C0 extends C0555h2 {
    private static final C0 zzg;
    private int zzb;
    private String zzd = "";
    private C0585n2 zze = G2.f13244e;
    private boolean zzf;

    static {
        C0 c02 = new C0();
        zzg = c02;
        C0555h2.m(C0.class, c02);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", J0.class, "zzf"});
        } else if (i9 == 3) {
            return new C0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzg);
            }
            if (i9 == 5) {
                return zzg;
            }
            throw null;
        }
    }

    public final String p() {
        return this.zzd;
    }
}
