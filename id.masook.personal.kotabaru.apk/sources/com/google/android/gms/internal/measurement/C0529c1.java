package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.c1  reason: case insensitive filesystem */
public final class C0529c1 extends C0555h2 {
    private static final C0529c1 zzi;
    private int zzb;
    private C0585n2 zzd = G2.f13244e;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;

    static {
        C0529c1 c1Var = new C0529c1();
        zzi = c1Var;
        C0555h2.m(C0529c1.class, c1Var);
    }

    public static C0524b1 z() {
        return (C0524b1) zzi.h();
    }

    public final /* synthetic */ void A(int i6, C0544f1 f1Var) {
        I();
        this.zzd.set(i6, f1Var);
    }

    public final /* synthetic */ void B(C0544f1 f1Var) {
        f1Var.getClass();
        I();
        this.zzd.add(f1Var);
    }

    public final /* synthetic */ void C(Iterable iterable) {
        I();
        S1.c(iterable, this.zzd);
    }

    public final void D() {
        this.zzd = G2.f13244e;
    }

    public final /* synthetic */ void E(int i6) {
        I();
        this.zzd.remove(i6);
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void H(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final void I() {
        C0585n2 n2Var = this.zzd;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzd = n2Var.t(size + size);
        }
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzb", "zzd", C0544f1.class, "zze", "zzf", "zzg", "zzh"});
        } else if (i9 == 3) {
            return new C0529c1();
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

    public final int q() {
        return this.zzd.size();
    }

    public final C0544f1 r(int i6) {
        return (C0544f1) this.zzd.get(i6);
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final long u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final long w() {
        return this.zzg;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final int y() {
        return this.zzh;
    }
}
