package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.h;

/* renamed from: com.google.android.gms.internal.measurement.r1  reason: case insensitive filesystem */
public final class C0603r1 extends C0555h2 {
    private static final C0603r1 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.r1, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzg = h2Var;
        C0555h2.m(C0603r1.class, h2Var);
    }

    public static C0599q1 q() {
        return (C0599q1) zzg.h();
    }

    public static C0603r1 r() {
        return zzg;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C0612t0.f13640n, "zze", C0612t0.f13638l, "zzf", C0612t0.f13639m});
        } else if (i9 == 3) {
            return new C0555h2();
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

    public final int p() {
        int d9 = h.d(this.zze);
        if (d9 == 0) {
            return 1;
        }
        return d9;
    }

    public final void s(int i6) {
        this.zze = h.f(i6);
        this.zzb |= 2;
    }

    public final int t() {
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

    public final int u() {
        int i6;
        int i9 = this.zzf;
        if (i9 != 0) {
            i6 = 2;
            if (i9 != 1) {
                if (i9 != 2) {
                    i6 = 4;
                    if (i9 != 3) {
                        i6 = i9 != 4 ? i9 != 5 ? 0 : 6 : 5;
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

    public final /* synthetic */ void v(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void w(int i6) {
        this.zzf = i6 - 1;
        this.zzb |= 4;
    }
}
