package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w0  reason: case insensitive filesystem */
public final class C0627w0 extends C0555h2 {
    private static final C0627w0 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C0602r0 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        C0627w0 w0Var = new C0627w0();
        zzj = w0Var;
        C0555h2.m(C0627w0.class, w0Var);
    }

    public static C0622v0 x() {
        return (C0622v0) zzj.h();
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (i9 == 3) {
            return new C0627w0();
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

    public final int q() {
        return this.zzd;
    }

    public final String r() {
        return this.zze;
    }

    public final C0602r0 s() {
        C0602r0 r0Var = this.zzf;
        if (r0Var == null) {
            return C0602r0.x();
        }
        return r0Var;
    }

    public final boolean t() {
        return this.zzg;
    }

    public final boolean u() {
        return this.zzh;
    }

    public final boolean v() {
        return (this.zzb & 32) != 0;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final /* synthetic */ void y(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
