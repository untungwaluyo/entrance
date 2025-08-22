package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g1  reason: case insensitive filesystem */
public final class C0549g1 extends C0555h2 {
    private static final C0549g1 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private Q0 zzf;

    static {
        C0549g1 g1Var = new C0549g1();
        zzg = g1Var;
        C0555h2.m(C0549g1.class, g1Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        } else if (i9 == 3) {
            return new C0549g1();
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
