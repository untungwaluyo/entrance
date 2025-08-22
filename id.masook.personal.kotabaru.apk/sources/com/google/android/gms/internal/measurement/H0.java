package com.google.android.gms.internal.measurement;

public final class H0 extends C0555h2 {
    private static final H0 zzd;
    private C0585n2 zzb = G2.f13244e;

    static {
        H0 h02 = new H0();
        zzd = h02;
        C0555h2.m(H0.class, h02);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        } else if (i9 == 3) {
            return new H0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzd);
            }
            if (i9 == 5) {
                return zzd;
            }
            throw null;
        }
    }
}
