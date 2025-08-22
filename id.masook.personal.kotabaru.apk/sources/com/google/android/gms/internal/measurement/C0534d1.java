package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d1  reason: case insensitive filesystem */
public final class C0534d1 extends C0555h2 {
    private static final C0534d1 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C0534d1 d1Var = new C0534d1();
        zzf = d1Var;
        C0555h2.m(C0534d1.class, d1Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        } else if (i9 == 3) {
            return new C0534d1();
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
}
