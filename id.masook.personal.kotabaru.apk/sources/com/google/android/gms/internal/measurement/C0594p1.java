package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.p1  reason: case insensitive filesystem */
public final class C0594p1 extends C0555h2 {
    private static final C0594p1 zzf;
    private int zzb;
    private int zzd;
    private C0580m2 zze = C0614t2.f13644e;

    static {
        C0594p1 p1Var = new C0594p1();
        zzf = p1Var;
        C0555h2.m(C0594p1.class, p1Var);
    }

    public static C0589o1 u() {
        return (C0589o1) zzf.h();
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        } else if (i9 == 3) {
            return new C0594p1();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzf);
            }
            if (i9 == 5) {
                return zzf;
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
        return ((C0614t2) this.zze).size();
    }

    public final long t(int i6) {
        return ((C0614t2) this.zze).f(i6);
    }

    public final /* synthetic */ void v(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    public final void w(List list) {
        C0580m2 m2Var = this.zze;
        if (!((T1) m2Var).f13344a) {
            C0614t2 t2Var = (C0614t2) m2Var;
            int i6 = t2Var.f13646c;
            this.zze = t2Var.t(i6 + i6);
        }
        S1.c(list, this.zze);
    }
}
