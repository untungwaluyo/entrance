package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.i0;

/* renamed from: com.google.android.gms.internal.measurement.y0  reason: case insensitive filesystem */
public final class C0637y0 extends C0555h2 {
    private static final C0637y0 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.y0, com.google.android.gms.internal.measurement.h2] */
    static {
        ? h2Var = new C0555h2();
        zzg = h2Var;
        C0555h2.m(C0637y0.class, h2Var);
    }

    public final Object o(int i6) {
        int i9 = i6 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return new H2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C0612t0.f13632e, "zze", C0612t0.f13631d, "zzf", C0612t0.f13633f});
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
        int A9 = i0.A(this.zzd);
        if (A9 == 0) {
            return 1;
        }
        return A9;
    }

    public final int q() {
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

    public final int r() {
        int i6;
        int i9 = this.zzf;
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
}
