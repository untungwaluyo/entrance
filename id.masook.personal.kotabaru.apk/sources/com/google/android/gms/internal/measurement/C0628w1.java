package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w1  reason: case insensitive filesystem */
public final class C0628w1 extends C0555h2 {
    private static final C0628w1 zzf;
    private int zzb;
    private C0585n2 zzd = G2.f13244e;
    private C0618u1 zze;

    static {
        C0628w1 w1Var = new C0628w1();
        zzf = w1Var;
        C0555h2.m(C0628w1.class, w1Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", C0633x1.class, "zze"});
        } else if (i9 == 3) {
            return new C0628w1();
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

    public final List p() {
        return this.zzd;
    }

    public final C0618u1 q() {
        C0618u1 u1Var = this.zze;
        if (u1Var == null) {
            return C0618u1.r();
        }
        return u1Var;
    }
}
