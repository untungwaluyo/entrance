package com.google.android.gms.internal.measurement;

public final class X0 extends C0555h2 {
    private static final X0 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.X0, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzf = h2Var;
        C0555h2.m(X0.class, h2Var);
    }

    public static W0 p() {
        return (W0) zzf.h();
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C0612t0.f13635h, "zze", C0612t0.f13636i});
        } else if (i9 == 3) {
            return new C0555h2();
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

    public final int q() {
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

    public final int r() {
        int i6;
        int i9 = this.zze;
        if (i9 != 0) {
            i6 = 2;
            if (i9 != 1) {
                i6 = i9 != 2 ? 0 : 3;
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }

    public final /* synthetic */ void s(int i6) {
        this.zzd = i6 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void t(int i6) {
        this.zze = i6 - 1;
        this.zzb |= 2;
    }
}
