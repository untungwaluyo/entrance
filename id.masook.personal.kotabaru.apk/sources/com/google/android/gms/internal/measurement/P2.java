package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

public final class P2 extends Q2 {
    public P2(Unsafe unsafe) {
        super(unsafe);
    }

    public final void a(Object obj, long j, byte b9) {
        if (R2.f13340g) {
            R2.b(obj, j, b9);
        } else {
            R2.c(obj, j, b9);
        }
    }

    public final boolean b(long j, Object obj) {
        if (R2.f13340g) {
            return R2.s(j, obj);
        }
        return R2.t(j, obj);
    }

    public final void c(Object obj, long j, boolean z9) {
        if (R2.f13340g) {
            R2.b(obj, j, z9);
        } else {
            R2.c(obj, j, z9 ? (byte) 1 : 0);
        }
    }

    public final float d(long j, Object obj) {
        return Float.intBitsToFloat(this.f13326a.getInt(obj, j));
    }

    public final void e(Object obj, long j, float f9) {
        this.f13326a.putInt(obj, j, Float.floatToIntBits(f9));
    }

    public final double f(long j, Object obj) {
        return Double.longBitsToDouble(this.f13326a.getLong(obj, j));
    }

    public final void g(Object obj, long j, double d9) {
        this.f13326a.putLong(obj, j, Double.doubleToLongBits(d9));
    }
}
