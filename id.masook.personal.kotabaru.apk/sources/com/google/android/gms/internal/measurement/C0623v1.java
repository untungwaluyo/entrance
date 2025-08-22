package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.v1  reason: case insensitive filesystem */
public final class C0623v1 extends C0555h2 {
    private static final C0623v1 zzf;
    private int zzb;
    private String zzd = "";
    private C0585n2 zze = G2.f13244e;

    static {
        C0623v1 v1Var = new C0623v1();
        zzf = v1Var;
        C0555h2.m(C0623v1.class, v1Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", C0633x1.class});
        } else if (i9 == 3) {
            return new C0623v1();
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

    public final List q() {
        return this.zze;
    }
}
