package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.r0  reason: case insensitive filesystem */
public final class C0602r0 extends C0555h2 {
    private static final C0602r0 zzh;
    private int zzb;
    private C0632x0 zzd;
    private C0617u0 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        C0602r0 r0Var = new C0602r0();
        zzh = r0Var;
        C0555h2.m(C0602r0.class, r0Var);
    }

    public static C0602r0 x() {
        return zzh;
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        } else if (i9 == 3) {
            return new C0602r0();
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

    public final C0632x0 q() {
        C0632x0 x0Var = this.zzd;
        if (x0Var == null) {
            return C0632x0.w();
        }
        return x0Var;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final C0617u0 s() {
        C0617u0 u0Var = this.zze;
        if (u0Var == null) {
            return C0617u0.y();
        }
        return u0Var;
    }

    public final boolean t() {
        return (this.zzb & 4) != 0;
    }

    public final boolean u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final String w() {
        return this.zzg;
    }

    public final /* synthetic */ void y(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
