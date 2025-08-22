package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.f1  reason: case insensitive filesystem */
public final class C0544f1 extends C0555h2 {
    private static final C0544f1 zzj;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private float zzg;
    private double zzh;
    private C0585n2 zzi = G2.f13244e;

    static {
        C0544f1 f1Var = new C0544f1();
        zzj = f1Var;
        C0555h2.m(C0544f1.class, f1Var);
    }

    public static C0539e1 B() {
        return (C0539e1) zzj.h();
    }

    public final int A() {
        return this.zzi.size();
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void E() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void G() {
        this.zzb &= -5;
        this.zzf = 0;
    }

    public final /* synthetic */ void H(double d9) {
        this.zzb |= 16;
        this.zzh = d9;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void J(C0544f1 f1Var) {
        C0585n2 n2Var = this.zzi;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzi = n2Var.t(size + size);
        }
        this.zzi.add(f1Var);
    }

    public final void K(ArrayList arrayList) {
        C0585n2 n2Var = this.zzi;
        if (!((T1) n2Var).f13344a) {
            int size = n2Var.size();
            this.zzi = n2Var.t(size + size);
        }
        S1.c(arrayList, this.zzi);
    }

    public final void L() {
        this.zzi = G2.f13244e;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", C0544f1.class});
        } else if (i9 == 3) {
            return new C0544f1();
        } else {
            if (i9 == 4) {
                return new C0550g2(zzj);
            }
            if (i9 == 5) {
                return zzj;
            }
            throw null;
        }
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final String q() {
        return this.zzd;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 4) != 0;
    }

    public final long u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final float w() {
        return this.zzg;
    }

    public final boolean x() {
        return (this.zzb & 16) != 0;
    }

    public final double y() {
        return this.zzh;
    }

    public final List z() {
        return this.zzi;
    }
}
