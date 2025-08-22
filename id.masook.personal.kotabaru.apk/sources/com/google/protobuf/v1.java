package com.google.protobuf;

import sun.misc.Unsafe;

public final class v1 extends x1 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f14576b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1(Unsafe unsafe, int i6) {
        super(unsafe);
        this.f14576b = i6;
    }

    public final void c(long j, long j5, byte[] bArr) {
        switch (this.f14576b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0027 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0011 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(long r4, java.lang.Object r6) {
        /*
            r3 = this;
            int r0 = r3.f14576b
            switch(r0) {
                case 0: goto L_0x001b;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r0 = com.google.protobuf.y1.f14595h
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0013
            byte r4 = com.google.protobuf.y1.h(r4, r6)
            if (r4 == 0) goto L_0x001a
        L_0x0011:
            r1 = 1
            goto L_0x001a
        L_0x0013:
            byte r4 = com.google.protobuf.y1.i(r4, r6)
            if (r4 == 0) goto L_0x001a
            goto L_0x0011
        L_0x001a:
            return r1
        L_0x001b:
            boolean r0 = com.google.protobuf.y1.f14595h
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0029
            byte r4 = com.google.protobuf.y1.h(r4, r6)
            if (r4 == 0) goto L_0x0030
        L_0x0027:
            r1 = 1
            goto L_0x0030
        L_0x0029:
            byte r4 = com.google.protobuf.y1.i(r4, r6)
            if (r4 == 0) goto L_0x0030
            goto L_0x0027
        L_0x0030:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.v1.d(long, java.lang.Object):boolean");
    }

    public final byte e(long j) {
        switch (this.f14576b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final byte f(long j, Object obj) {
        switch (this.f14576b) {
            case 0:
                if (y1.f14595h) {
                    return y1.h(j, obj);
                }
                return y1.i(j, obj);
            default:
                if (y1.f14595h) {
                    return y1.h(j, obj);
                }
                return y1.i(j, obj);
        }
    }

    public final double g(long j, Object obj) {
        switch (this.f14576b) {
            case 0:
                return Double.longBitsToDouble(j(j, obj));
            default:
                return Double.longBitsToDouble(j(j, obj));
        }
    }

    public final float h(long j, Object obj) {
        switch (this.f14576b) {
            case 0:
                return Float.intBitsToFloat(i(j, obj));
            default:
                return Float.intBitsToFloat(i(j, obj));
        }
    }

    public final void m(Object obj, long j, boolean z9) {
        switch (this.f14576b) {
            case 0:
                if (y1.f14595h) {
                    y1.m(obj, j, z9 ? (byte) 1 : 0);
                    return;
                } else {
                    y1.n(obj, j, z9 ? (byte) 1 : 0);
                    return;
                }
            default:
                if (y1.f14595h) {
                    y1.m(obj, j, z9 ? (byte) 1 : 0);
                    return;
                } else {
                    y1.n(obj, j, z9 ? (byte) 1 : 0);
                    return;
                }
        }
    }

    public final void n(Object obj, long j, byte b9) {
        switch (this.f14576b) {
            case 0:
                if (y1.f14595h) {
                    y1.m(obj, j, b9);
                    return;
                } else {
                    y1.n(obj, j, b9);
                    return;
                }
            default:
                if (y1.f14595h) {
                    y1.m(obj, j, b9);
                    return;
                } else {
                    y1.n(obj, j, b9);
                    return;
                }
        }
    }

    public final void o(Object obj, long j, double d9) {
        switch (this.f14576b) {
            case 0:
                r(obj, j, Double.doubleToLongBits(d9));
                return;
            default:
                r(obj, j, Double.doubleToLongBits(d9));
                return;
        }
    }

    public final void p(Object obj, long j, float f9) {
        switch (this.f14576b) {
            case 0:
                q(obj, j, Float.floatToIntBits(f9));
                return;
            default:
                q(obj, j, Float.floatToIntBits(f9));
                return;
        }
    }

    public final boolean u() {
        switch (this.f14576b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}
