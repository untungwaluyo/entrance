package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.u1  reason: case insensitive filesystem */
public final class C0618u1 extends C0555h2 {
    private static final C0618u1 zzd;
    private C0585n2 zzb = G2.f13244e;

    static {
        C0618u1 u1Var = new C0618u1();
        zzd = u1Var;
        C0555h2.m(C0618u1.class, u1Var);
    }

    public static C0618u1 r() {
        return zzd;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C0623v1.class});
        } else if (i9 == 3) {
            return new C0618u1();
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

    public final List p() {
        return this.zzb;
    }

    public final int q() {
        return this.zzb.size();
    }
}
