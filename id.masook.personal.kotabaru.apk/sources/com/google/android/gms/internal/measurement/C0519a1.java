package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a1  reason: case insensitive filesystem */
public final class C0519a1 extends C0555h2 {
    private static final C0519a1 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.a1, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzf = h2Var;
        C0555h2.m(C0519a1.class, h2Var);
    }

    public static Z0 t() {
        return (Z0) zzf.h();
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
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

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final int q() {
        return this.zzd;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final long s() {
        return this.zze;
    }

    public final /* synthetic */ void u(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    public final /* synthetic */ void v(long j) {
        this.zzb |= 2;
        this.zze = j;
    }
}
