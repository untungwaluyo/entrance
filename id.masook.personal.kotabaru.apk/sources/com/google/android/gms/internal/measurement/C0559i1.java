package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.i1  reason: case insensitive filesystem */
public final class C0559i1 extends C0555h2 {
    private static final C0559i1 zzh;
    private int zzb;
    private C0585n2 zzd = G2.f13244e;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        C0559i1 i1Var = new C0559i1();
        zzh = i1Var;
        C0555h2.m(C0559i1.class, i1Var);
    }

    public static C0554h1 w() {
        return (C0554h1) zzh.h();
    }

    public static C0554h1 x(C0559i1 i1Var) {
        C0550g2 h5 = zzh.h();
        h5.f(i1Var);
        return (C0554h1) h5;
    }

    public final /* synthetic */ void A(ArrayList arrayList) {
        E();
        S1.c(arrayList, this.zzd);
    }

    public final void B() {
        this.zzd = G2.f13244e;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void E() {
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
            return new H2(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", C0569k1.class, "zze", "zzf", "zzg", C0612t0.j});
        } else if (i9 == 3) {
            return new C0559i1();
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

    public final List p() {
        return this.zzd;
    }

    public final int q() {
        return this.zzd.size();
    }

    public final C0569k1 r(int i6) {
        return (C0569k1) this.zzd.get(i6);
    }

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final String t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zzf;
    }

    public final /* synthetic */ void y(int i6, C0569k1 k1Var) {
        E();
        this.zzd.set(i6, k1Var);
    }

    public final /* synthetic */ void z(C0569k1 k1Var) {
        E();
        this.zzd.add(k1Var);
    }
}
