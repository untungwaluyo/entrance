package com.google.android.gms.internal.measurement;

import java.util.List;

public final class G0 extends C0555h2 {
    private static final G0 zzu;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private C0585n2 zzg;
    private C0585n2 zzh;
    private C0585n2 zzi;
    private String zzj;
    private boolean zzk;
    private C0585n2 zzl;
    private C0585n2 zzm;
    private String zzn;
    private String zzo;
    private B0 zzp;
    private I0 zzq;
    private L0 zzr;
    private J0 zzs;
    private H0 zzt;

    static {
        G0 g0 = new G0();
        zzu = g0;
        C0555h2.m(G0.class, g0);
    }

    public G0() {
        G2 g22 = G2.f13244e;
        this.zzg = g22;
        this.zzh = g22;
        this.zzi = g22;
        this.zzj = "";
        this.zzl = g22;
        this.zzm = g22;
        this.zzn = "";
        this.zzo = "";
    }

    public static F0 F() {
        return (F0) zzu.h();
    }

    public static G0 G() {
        return zzu;
    }

    public final String A() {
        return this.zzn;
    }

    public final boolean B() {
        return (this.zzb & 128) != 0;
    }

    public final B0 C() {
        B0 b02 = this.zzp;
        if (b02 == null) {
            return B0.v();
        }
        return b02;
    }

    public final boolean D() {
        return (this.zzb & 512) != 0;
    }

    public final L0 E() {
        L0 l02 = this.zzr;
        if (l02 == null) {
            return L0.r();
        }
        return l02;
    }

    public final void H(int i6, E0 e0) {
        C0585n2 n2Var = this.zzh;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzh = n2Var.t(size + size);
        }
        this.zzh.set(i6, e0);
    }

    public final void I() {
        this.zzi = G2.f13244e;
    }

    public final void J() {
        this.zzl = G2.f13244e;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", K0.class, "zzh", E0.class, "zzi", C0583n0.class, "zzj", "zzk", "zzl", C0628w1.class, "zzm", C0.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        } else if (i9 == 3) {
            return new G0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzu);
            }
            if (i9 == 5) {
                return zzu;
            }
            throw null;
        }
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final long q() {
        return this.zzd;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final String s() {
        return this.zze;
    }

    public final C0585n2 t() {
        return this.zzg;
    }

    public final int u() {
        return this.zzh.size();
    }

    public final E0 v(int i6) {
        return (E0) this.zzh.get(i6);
    }

    public final C0585n2 w() {
        return this.zzi;
    }

    public final C0585n2 x() {
        return this.zzl;
    }

    public final int y() {
        return this.zzl.size();
    }

    public final List z() {
        return this.zzm;
    }
}
