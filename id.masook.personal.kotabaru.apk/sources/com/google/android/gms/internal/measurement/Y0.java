package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

public final class Y0 extends C0555h2 {
    private static final Y0 zzd;
    private C0585n2 zzb = G2.f13244e;

    static {
        Y0 y02 = new Y0();
        zzd = y02;
        C0555h2.m(Y0.class, y02);
    }

    public static V0 q() {
        return (V0) zzd.h();
    }

    public static Y0 r() {
        return zzd;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", X0.class});
        } else if (i9 == 3) {
            return new Y0();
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

    public final void s(ArrayList arrayList) {
        C0585n2 n2Var = this.zzb;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzb = n2Var.t(size + size);
        }
        S1.c(arrayList, this.zzb);
    }
}
