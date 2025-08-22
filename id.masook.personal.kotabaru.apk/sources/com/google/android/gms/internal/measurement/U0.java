package com.google.android.gms.internal.measurement;

public final class U0 extends C0555h2 {
    private static final U0 zzh;
    private int zzb;
    private int zzd;
    private C0584n1 zze;
    private C0584n1 zzf;
    private boolean zzg;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.U0, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzh = h2Var;
        C0555h2.m(U0.class, h2Var);
    }

    public static T0 w() {
        return (T0) zzh.h();
    }

    public final /* synthetic */ void A(boolean z9) {
        this.zzb |= 8;
        this.zzg = z9;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        } else if (i9 == 3) {
            return new C0555h2();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzh);
            }
            if (i9 == 5) {
                return zzh;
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

    public final C0584n1 r() {
        C0584n1 n1Var = this.zze;
        if (n1Var == null) {
            return C0584n1.y();
        }
        return n1Var;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final C0584n1 t() {
        C0584n1 n1Var = this.zzf;
        if (n1Var == null) {
            return C0584n1.y();
        }
        return n1Var;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final boolean v() {
        return this.zzg;
    }

    public final /* synthetic */ void x(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    public final /* synthetic */ void y(C0584n1 n1Var) {
        this.zze = n1Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void z(C0584n1 n1Var) {
        this.zzf = n1Var;
        this.zzb |= 4;
    }
}
