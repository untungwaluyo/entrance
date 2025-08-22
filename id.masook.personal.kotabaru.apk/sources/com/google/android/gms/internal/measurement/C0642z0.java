package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.i0;

/* renamed from: com.google.android.gms.internal.measurement.z0  reason: case insensitive filesystem */
public final class C0642z0 extends C0555h2 {
    private static final C0642z0 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.z0, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzf = h2Var;
        C0555h2.m(C0642z0.class, h2Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            C0612t0 t0Var = C0612t0.f13632e;
            return new H2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", t0Var, "zze", t0Var});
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

    public final int p() {
        int A9 = i0.A(this.zzd);
        if (A9 == 0) {
            return 1;
        }
        return A9;
    }

    public final int q() {
        int A9 = i0.A(this.zze);
        if (A9 == 0) {
            return 1;
        }
        return A9;
    }
}
