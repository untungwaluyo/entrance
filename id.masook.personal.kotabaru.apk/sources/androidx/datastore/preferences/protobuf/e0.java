package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

public final class e0 extends g0 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f7423b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Unsafe unsafe, int i6) {
        super(unsafe);
        this.f7423b = i6;
    }

    public final boolean c(long j, Object obj) {
        switch (this.f7423b) {
            case 0:
                if (h0.f7444g) {
                    return h0.b(j, obj);
                }
                return h0.c(j, obj);
            default:
                if (h0.f7444g) {
                    return h0.b(j, obj);
                }
                return h0.c(j, obj);
        }
    }

    public final double d(long j, Object obj) {
        switch (this.f7423b) {
            case 0:
                return Double.longBitsToDouble(g(j, obj));
            default:
                return Double.longBitsToDouble(g(j, obj));
        }
    }

    public final float e(long j, Object obj) {
        switch (this.f7423b) {
            case 0:
                return Float.intBitsToFloat(f(j, obj));
            default:
                return Float.intBitsToFloat(f(j, obj));
        }
    }

    public final void j(Object obj, long j, boolean z9) {
        switch (this.f7423b) {
            case 0:
                if (h0.f7444g) {
                    h0.k(obj, j, z9 ? (byte) 1 : 0);
                    return;
                } else {
                    h0.l(obj, j, z9 ? (byte) 1 : 0);
                    return;
                }
            default:
                if (h0.f7444g) {
                    h0.k(obj, j, z9 ? (byte) 1 : 0);
                    return;
                } else {
                    h0.l(obj, j, z9 ? (byte) 1 : 0);
                    return;
                }
        }
    }

    public final void k(Object obj, long j, byte b9) {
        switch (this.f7423b) {
            case 0:
                if (h0.f7444g) {
                    h0.k(obj, j, b9);
                    return;
                } else {
                    h0.l(obj, j, b9);
                    return;
                }
            default:
                if (h0.f7444g) {
                    h0.k(obj, j, b9);
                    return;
                } else {
                    h0.l(obj, j, b9);
                    return;
                }
        }
    }

    public final void l(Object obj, long j, double d9) {
        switch (this.f7423b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d9));
                return;
            default:
                o(obj, j, Double.doubleToLongBits(d9));
                return;
        }
    }

    public final void m(Object obj, long j, float f9) {
        switch (this.f7423b) {
            case 0:
                n(obj, j, Float.floatToIntBits(f9));
                return;
            default:
                n(obj, j, Float.floatToIntBits(f9));
                return;
        }
    }

    public final boolean r() {
        switch (this.f7423b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}
