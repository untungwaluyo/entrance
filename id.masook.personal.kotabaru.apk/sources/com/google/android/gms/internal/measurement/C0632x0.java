package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x0  reason: case insensitive filesystem */
public final class C0632x0 extends C0555h2 {
    private static final C0632x0 zzh;
    private int zzb;
    private int zzd;
    private String zze = "";
    private boolean zzf;
    private C0585n2 zzg = G2.f13244e;

    static {
        C0632x0 x0Var = new C0632x0();
        zzh = x0Var;
        C0555h2.m(C0632x0.class, x0Var);
    }

    public static C0632x0 w() {
        return zzh;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", C0612t0.f13630c, "zze", "zzf", "zzg"});
        } else if (i9 == 3) {
            return new C0632x0();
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

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final String r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final boolean t() {
        return this.zzf;
    }

    public final C0585n2 u() {
        return this.zzg;
    }

    public final int v() {
        return this.zzg.size();
    }

    public final int x() {
        int i6;
        switch (this.zzd) {
            case 0:
                i6 = 1;
                break;
            case 1:
                i6 = 2;
                break;
            case 2:
                i6 = 3;
                break;
            case 3:
                i6 = 4;
                break;
            case 4:
                i6 = 5;
                break;
            case 5:
                i6 = 6;
                break;
            case 6:
                i6 = 7;
                break;
            default:
                i6 = 0;
                break;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }
}
