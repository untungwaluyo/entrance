package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.p0  reason: case insensitive filesystem */
public final class C0593p0 extends C0555h2 {
    private static final C0593p0 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C0585n2 zzf = G2.f13244e;
    private boolean zzg;
    private C0617u0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C0593p0 p0Var = new C0593p0();
        zzl = p0Var;
        C0555h2.m(C0593p0.class, p0Var);
    }

    public static C0588o0 B() {
        return (C0588o0) zzl.h();
    }

    public final boolean A() {
        return this.zzk;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void D(int i6, C0602r0 r0Var) {
        C0585n2 n2Var = this.zzf;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzf = n2Var.t(size + size);
        }
        this.zzf.set(i6, r0Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C0602r0.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        } else if (i9 == 3) {
            return new C0593p0();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzl);
            }
            if (i9 == 5) {
                return zzl;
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

    public final String r() {
        return this.zze;
    }

    public final List s() {
        return this.zzf;
    }

    public final int t() {
        return this.zzf.size();
    }

    public final C0602r0 u(int i6) {
        return (C0602r0) this.zzf.get(i6);
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final C0617u0 w() {
        C0617u0 u0Var = this.zzh;
        if (u0Var == null) {
            return C0617u0.y();
        }
        return u0Var;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzj;
    }

    public final boolean z() {
        return (this.zzb & 64) != 0;
    }
}
