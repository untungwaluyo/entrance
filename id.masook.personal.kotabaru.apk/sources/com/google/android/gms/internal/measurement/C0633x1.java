package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.x1  reason: case insensitive filesystem */
public final class C0633x1 extends C0555h2 {
    private static final C0633x1 zzj;
    private int zzb;
    private int zzd;
    private C0585n2 zze = G2.f13244e;
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        C0633x1 x1Var = new C0633x1();
        zzj = x1Var;
        C0555h2.m(C0633x1.class, x1Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C0612t0.f13641o, "zze", C0633x1.class, "zzf", "zzg", "zzh", "zzi"});
        } else if (i9 == 3) {
            return new C0633x1();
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

    public final List p() {
        return this.zze;
    }

    public final String q() {
        return this.zzf;
    }

    public final boolean r() {
        return (this.zzb & 4) != 0;
    }

    public final String s() {
        return this.zzg;
    }

    public final boolean t() {
        return (this.zzb & 8) != 0;
    }

    public final boolean u() {
        return this.zzh;
    }

    public final boolean v() {
        return (this.zzb & 16) != 0;
    }

    public final double w() {
        return this.zzi;
    }

    public final int x() {
        int i6;
        int i9 = this.zzd;
        if (i9 != 0) {
            i6 = 2;
            if (i9 != 1) {
                if (i9 != 2) {
                    i6 = 4;
                    if (i9 != 3) {
                        i6 = i9 != 4 ? 0 : 5;
                    }
                } else {
                    i6 = 3;
                }
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }
}
