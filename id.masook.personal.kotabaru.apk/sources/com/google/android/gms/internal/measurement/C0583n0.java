package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.n0  reason: case insensitive filesystem */
public final class C0583n0 extends C0555h2 {
    private static final C0583n0 zzi;
    private int zzb;
    private int zzd;
    private C0585n2 zze;
    private C0585n2 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        C0583n0 n0Var = new C0583n0();
        zzi = n0Var;
        C0555h2.m(C0583n0.class, n0Var);
    }

    public C0583n0() {
        G2 g22 = G2.f13244e;
        this.zze = g22;
        this.zzf = g22;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", C0627w0.class, "zzf", C0593p0.class, "zzg", "zzh"});
        } else if (i9 == 3) {
            return new C0583n0();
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

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final int q() {
        return this.zzd;
    }

    public final List r() {
        return this.zze;
    }

    public final int s() {
        return this.zze.size();
    }

    public final C0627w0 t(int i6) {
        return (C0627w0) this.zze.get(i6);
    }

    public final C0585n2 u() {
        return this.zzf;
    }

    public final int v() {
        return this.zzf.size();
    }

    public final C0593p0 w(int i6) {
        return (C0593p0) this.zzf.get(i6);
    }

    public final void x(int i6, C0627w0 w0Var) {
        C0585n2 n2Var = this.zze;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zze = n2Var.t(size + size);
        }
        this.zze.set(i6, w0Var);
    }

    public final void y(int i6, C0593p0 p0Var) {
        C0585n2 n2Var = this.zzf;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzf = n2Var.t(size + size);
        }
        this.zzf.set(i6, p0Var);
    }
}
