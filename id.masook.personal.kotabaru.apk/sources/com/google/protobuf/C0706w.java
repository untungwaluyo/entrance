package com.google.protobuf;

import A1.b;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.w  reason: case insensitive filesystem */
public abstract class C0706w extends C0676i {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f14577d = Logger.getLogger(C0706w.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f14578e = y1.f14592e;

    /* renamed from: c  reason: collision with root package name */
    public C0713z0 f14579c;

    public static int b0(int i6) {
        return t0(i6) + 1;
    }

    public static int c0(int i6, C0691o oVar) {
        return d0(oVar) + t0(i6);
    }

    public static int d0(C0691o oVar) {
        int size = oVar.size();
        return v0(size) + size;
    }

    public static int e0(int i6) {
        return t0(i6) + 8;
    }

    public static int f0(int i6, int i9) {
        return l0(i9) + t0(i6);
    }

    public static int g0(int i6) {
        return t0(i6) + 4;
    }

    public static int h0(int i6) {
        return t0(i6) + 8;
    }

    public static int i0(int i6) {
        return t0(i6) + 4;
    }

    public static int j0(int i6, G0 g0, Z0 z0) {
        return ((C0658c) g0).getSerializedSize(z0) + (t0(i6) * 2);
    }

    public static int k0(int i6, int i9) {
        return l0(i9) + t0(i6);
    }

    public static int l0(int i6) {
        if (i6 >= 0) {
            return v0(i6);
        }
        return 10;
    }

    public static int m0(int i6, long j) {
        return x0(j) + t0(i6);
    }

    public static int n0(int i6) {
        return t0(i6) + 4;
    }

    public static int o0(int i6) {
        return t0(i6) + 8;
    }

    public static int p0(int i6, int i9) {
        return v0((i9 >> 31) ^ (i9 << 1)) + t0(i6);
    }

    public static int q0(int i6, long j) {
        return x0((j >> 63) ^ (j << 1)) + t0(i6);
    }

    public static int r0(int i6, String str) {
        return s0(str) + t0(i6);
    }

    public static int s0(String str) {
        int i6;
        try {
            i6 = B1.b(str);
        } catch (A1 unused) {
            i6 = str.getBytes(C0690n0.f14517a).length;
        }
        return v0(i6) + i6;
    }

    public static int t0(int i6) {
        return v0(i6 << 3);
    }

    public static int u0(int i6, int i9) {
        return v0(i9) + t0(i6);
    }

    public static int v0(int i6) {
        if ((i6 & -128) == 0) {
            return 1;
        }
        if ((i6 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i6) == 0) {
            return 3;
        }
        return (i6 & -268435456) == 0 ? 4 : 5;
    }

    public static int w0(int i6, long j) {
        return x0(j) + t0(i6);
    }

    public static int x0(long j) {
        int i6;
        if ((-128 & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if ((-34359738368L & j) != 0) {
            j >>>= 28;
            i6 = 6;
        } else {
            i6 = 2;
        }
        if ((-2097152 & j) != 0) {
            i6 += 2;
            j >>>= 14;
        }
        return (j & -16384) != 0 ? i6 + 1 : i6;
    }

    public abstract void A0(int i6, boolean z9);

    public abstract void B0(byte[] bArr, int i6);

    public abstract void C0(int i6, C0691o oVar);

    public abstract void D0(C0691o oVar);

    public abstract void E0(int i6, int i9);

    public abstract void F0(int i6);

    public abstract void G0(int i6, long j);

    public abstract void H0(long j);

    public abstract void I0(int i6, int i9);

    public abstract void J0(int i6);

    public abstract void K0(int i6, G0 g0, Z0 z0);

    public abstract void L0(G0 g0);

    public abstract void M0(int i6, G0 g0);

    public abstract void N0(int i6, C0691o oVar);

    public abstract void O0(int i6, String str);

    public abstract void P0(String str);

    public abstract void Q0(int i6, int i9);

    public abstract void R0(int i6, int i9);

    public abstract void S0(int i6);

    public abstract void T0(int i6, long j);

    public abstract void U0(long j);

    public final void y0(String str, A1 a12) {
        f14577d.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", a12);
        byte[] bytes = str.getBytes(C0690n0.f14517a);
        try {
            S0(bytes.length);
            a0(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e9) {
            throw new b(e9);
        }
    }

    public abstract void z0(byte b9);
}
