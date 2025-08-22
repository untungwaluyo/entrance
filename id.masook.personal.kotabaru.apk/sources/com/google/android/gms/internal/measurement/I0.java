package com.google.android.gms.internal.measurement;

public final class I0 extends C0555h2 {
    private static final I0 zzg;
    private int zzb;
    private int zzd = 14;
    private int zze = 11;
    private int zzf = 60;

    static {
        I0 i02 = new I0();
        zzg = i02;
        C0555h2.m(I0.class, i02);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        } else if (i9 == 3) {
            return new I0();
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
}
