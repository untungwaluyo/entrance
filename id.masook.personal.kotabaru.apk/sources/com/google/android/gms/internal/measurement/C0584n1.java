package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.n1  reason: case insensitive filesystem */
public final class C0584n1 extends C0555h2 {
    private static final C0584n1 zzg;
    private C0580m2 zzb;
    private C0580m2 zzd;
    private C0585n2 zze;
    private C0585n2 zzf;

    static {
        C0584n1 n1Var = new C0584n1();
        zzg = n1Var;
        C0555h2.m(C0584n1.class, n1Var);
    }

    public C0584n1() {
        C0614t2 t2Var = C0614t2.f13644e;
        this.zzb = t2Var;
        this.zzd = t2Var;
        G2 g22 = G2.f13244e;
        this.zze = g22;
        this.zzf = g22;
    }

    public static C0579m1 x() {
        return (C0579m1) zzg.h();
    }

    public static C0584n1 y() {
        return zzg;
    }

    public final void A() {
        this.zzb = C0614t2.f13644e;
    }

    public final void B(List list) {
        C0580m2 m2Var = this.zzd;
        if (!((T1) m2Var).f13344a) {
            C0614t2 t2Var = (C0614t2) m2Var;
            int i6 = t2Var.f13646c;
            this.zzd = t2Var.t(i6 + i6);
        }
        S1.c(list, this.zzd);
    }

    public final void C() {
        this.zzd = C0614t2.f13644e;
    }

    public final void D(ArrayList arrayList) {
        C0585n2 n2Var = this.zze;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zze = n2Var.t(size + size);
        }
        S1.c(arrayList, this.zze);
    }

    public final void E() {
        this.zze = G2.f13244e;
    }

    public final void F(List list) {
        C0585n2 n2Var = this.zzf;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzf = n2Var.t(size + size);
        }
        S1.c(list, this.zzf);
    }

    public final void G() {
        this.zzf = G2.f13244e;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", C0519a1.class, "zzf", C0594p1.class});
        } else if (i9 == 3) {
            return new C0584n1();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzg);
            }
            if (i9 == 5) {
                return zzg;
            }
            throw null;
        }
    }

    public final List p() {
        return this.zzb;
    }

    public final int q() {
        return ((C0614t2) this.zzb).size();
    }

    public final List r() {
        return this.zzd;
    }

    public final int s() {
        return ((C0614t2) this.zzd).size();
    }

    public final C0585n2 t() {
        return this.zze;
    }

    public final int u() {
        return this.zze.size();
    }

    public final List v() {
        return this.zzf;
    }

    public final int w() {
        return this.zzf.size();
    }

    public final void z(List list) {
        C0580m2 m2Var = this.zzb;
        if (!((T1) m2Var).f13344a) {
            C0614t2 t2Var = (C0614t2) m2Var;
            int i6 = t2Var.f13646c;
            this.zzb = t2Var.t(i6 + i6);
        }
        S1.c(list, this.zzb);
    }
}
