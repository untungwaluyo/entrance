package com.google.android.gms.internal.measurement;

import java.util.List;

public final class B0 extends C0555h2 {
    private static final B0 zzi;
    private int zzb;
    private C0585n2 zzd;
    private C0585n2 zze;
    private C0585n2 zzf;
    private boolean zzg;
    private C0585n2 zzh;

    static {
        B0 b02 = new B0();
        zzi = b02;
        C0555h2.m(B0.class, b02);
    }

    public B0() {
        G2 g22 = G2.f13244e;
        this.zzd = g22;
        this.zze = g22;
        this.zzf = g22;
        this.zzh = g22;
    }

    public static B0 v() {
        return zzi;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            Class<C0637y0> cls = C0637y0.class;
            return new H2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", cls, "zze", C0642z0.class, "zzf", A0.class, "zzg", "zzh", cls});
        } else if (i9 == 3) {
            return new B0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzi);
            }
            if (i9 == 5) {
                return zzi;
            }
            throw null;
        }
    }

    public final List p() {
        return this.zzd;
    }

    public final List q() {
        return this.zze;
    }

    public final List r() {
        return this.zzf;
    }

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final boolean t() {
        return this.zzg;
    }

    public final C0585n2 u() {
        return this.zzh;
    }
}
