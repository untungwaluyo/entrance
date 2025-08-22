package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u0  reason: case insensitive filesystem */
public final class C0617u0 extends C0555h2 {
    private static final C0617u0 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        C0617u0 u0Var = new C0617u0();
        zzi = u0Var;
        C0555h2.m(C0617u0.class, u0Var);
    }

    public static C0617u0 y() {
        return zzi;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", C0612t0.f13629b, "zze", "zzf", "zzg", "zzh"});
        } else if (i9 == 3) {
            return new C0617u0();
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

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final boolean r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final String t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final String v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 16) != 0;
    }

    public final String x() {
        return this.zzh;
    }

    public final int z() {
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
