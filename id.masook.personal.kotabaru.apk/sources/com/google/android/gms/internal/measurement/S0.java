package com.google.android.gms.internal.measurement;

public final class S0 extends C0555h2 {
    private static final S0 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.S0, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzk = h2Var;
        C0555h2.m(S0.class, h2Var);
    }

    public static R0 w() {
        return (R0) zzk.h();
    }

    public static S0 x() {
        return zzk;
    }

    public final /* synthetic */ void A(boolean z9) {
        this.zzb |= 4;
        this.zzf = z9;
    }

    public final /* synthetic */ void B(boolean z9) {
        this.zzb |= 8;
        this.zzg = z9;
    }

    public final /* synthetic */ void C(boolean z9) {
        this.zzb |= 16;
        this.zzh = z9;
    }

    public final /* synthetic */ void D(boolean z9) {
        this.zzb |= 32;
        this.zzi = z9;
    }

    public final /* synthetic */ void E(boolean z9) {
        this.zzb |= 64;
        this.zzj = z9;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        } else if (i9 == 3) {
            return new C0555h2();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzk);
            }
            if (i9 == 5) {
                return zzk;
            }
            throw null;
        }
    }

    public final boolean p() {
        return this.zzd;
    }

    public final boolean q() {
        return this.zze;
    }

    public final boolean r() {
        return this.zzf;
    }

    public final boolean s() {
        return this.zzg;
    }

    public final boolean t() {
        return this.zzh;
    }

    public final boolean u() {
        return this.zzi;
    }

    public final boolean v() {
        return this.zzj;
    }

    public final /* synthetic */ void y(boolean z9) {
        this.zzb |= 1;
        this.zzd = z9;
    }

    public final /* synthetic */ void z(boolean z9) {
        this.zzb |= 2;
        this.zze = z9;
    }
}
