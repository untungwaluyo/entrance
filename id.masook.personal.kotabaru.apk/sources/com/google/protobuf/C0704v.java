package com.google.protobuf;

import A1.b;
import java.io.OutputStream;

/* renamed from: com.google.protobuf.v  reason: case insensitive filesystem */
public final class C0704v extends C0706w {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f14570f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14571g;

    /* renamed from: h  reason: collision with root package name */
    public int f14572h;

    /* renamed from: i  reason: collision with root package name */
    public final OutputStream f14573i;

    public C0704v(OutputStream outputStream, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f14570f = new byte[max];
            this.f14571g = max;
            if (outputStream != null) {
                this.f14573i = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public final void A0(int i6, boolean z9) {
        b1(11);
        X0(i6, 0);
        byte b9 = z9 ? (byte) 1 : 0;
        int i9 = this.f14572h;
        this.f14572h = i9 + 1;
        this.f14570f[i9] = b9;
    }

    public final void B0(byte[] bArr, int i6) {
        S0(i6);
        c1(bArr, 0, i6);
    }

    public final void C0(int i6, C0691o oVar) {
        Q0(i6, 2);
        D0(oVar);
    }

    public final void D0(C0691o oVar) {
        S0(oVar.size());
        oVar.q(this);
    }

    public final void E0(int i6, int i9) {
        b1(14);
        X0(i6, 5);
        V0(i9);
    }

    public final void F0(int i6) {
        b1(4);
        V0(i6);
    }

    public final void G0(int i6, long j) {
        b1(18);
        X0(i6, 1);
        W0(j);
    }

    public final void H0(long j) {
        b1(8);
        W0(j);
    }

    public final void I0(int i6, int i9) {
        b1(20);
        X0(i6, 0);
        if (i9 >= 0) {
            Y0(i9);
        } else {
            Z0((long) i9);
        }
    }

    public final void J0(int i6) {
        if (i6 >= 0) {
            S0(i6);
        } else {
            U0((long) i6);
        }
    }

    public final void K0(int i6, G0 g0, Z0 z0) {
        Q0(i6, 2);
        S0(((C0658c) g0).getSerializedSize(z0));
        z0.e(g0, this.f14579c);
    }

    public final void L0(G0 g0) {
        S0(g0.getSerializedSize());
        g0.writeTo(this);
    }

    public final void M0(int i6, G0 g0) {
        Q0(1, 3);
        R0(2, i6);
        Q0(3, 2);
        L0(g0);
        Q0(1, 4);
    }

    public final void N0(int i6, C0691o oVar) {
        Q0(1, 3);
        R0(2, i6);
        C0(3, oVar);
        Q0(1, 4);
    }

    public final void O0(int i6, String str) {
        Q0(i6, 2);
        P0(str);
    }

    public final void P0(String str) {
        int i6;
        try {
            int length = str.length() * 3;
            int v0 = C0706w.v0(length);
            int i9 = v0 + length;
            int i10 = this.f14571g;
            if (i9 > i10) {
                byte[] bArr = new byte[length];
                int S9 = B1.f14347a.S(str, bArr, 0, length);
                S0(S9);
                c1(bArr, 0, S9);
                return;
            }
            if (i9 > i10 - this.f14572h) {
                a1();
            }
            int v02 = C0706w.v0(str.length());
            i6 = this.f14572h;
            byte[] bArr2 = this.f14570f;
            if (v02 == v0) {
                int i11 = i6 + v02;
                this.f14572h = i11;
                int S10 = B1.f14347a.S(str, bArr2, i11, i10 - i11);
                this.f14572h = i6;
                Y0((S10 - i6) - v02);
                this.f14572h = S10;
                return;
            }
            int b9 = B1.b(str);
            Y0(b9);
            this.f14572h = B1.f14347a.S(str, bArr2, this.f14572h, b9);
        } catch (A1 e9) {
            this.f14572h = i6;
            throw e9;
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new b(e10);
        } catch (A1 e11) {
            y0(str, e11);
        }
    }

    public final void Q0(int i6, int i9) {
        S0((i6 << 3) | i9);
    }

    public final void R0(int i6, int i9) {
        b1(20);
        X0(i6, 0);
        Y0(i9);
    }

    public final void S0(int i6) {
        b1(5);
        Y0(i6);
    }

    public final void T0(int i6, long j) {
        b1(20);
        X0(i6, 0);
        Z0(j);
    }

    public final void U0(long j) {
        b1(10);
        Z0(j);
    }

    public final void V0(int i6) {
        int i9 = this.f14572h;
        int i10 = i9 + 1;
        this.f14572h = i10;
        byte[] bArr = this.f14570f;
        bArr[i9] = (byte) (i6 & 255);
        int i11 = i9 + 2;
        this.f14572h = i11;
        bArr[i10] = (byte) ((i6 >> 8) & 255);
        int i12 = i9 + 3;
        this.f14572h = i12;
        bArr[i11] = (byte) ((i6 >> 16) & 255);
        this.f14572h = i9 + 4;
        bArr[i12] = (byte) ((i6 >> 24) & 255);
    }

    public final void W0(long j) {
        int i6 = this.f14572h;
        int i9 = i6 + 1;
        this.f14572h = i9;
        byte[] bArr = this.f14570f;
        bArr[i6] = (byte) ((int) (j & 255));
        int i10 = i6 + 2;
        this.f14572h = i10;
        bArr[i9] = (byte) ((int) ((j >> 8) & 255));
        int i11 = i6 + 3;
        this.f14572h = i11;
        bArr[i10] = (byte) ((int) ((j >> 16) & 255));
        int i12 = i6 + 4;
        this.f14572h = i12;
        bArr[i11] = (byte) ((int) (255 & (j >> 24)));
        int i13 = i6 + 5;
        this.f14572h = i13;
        bArr[i12] = (byte) (((int) (j >> 32)) & 255);
        int i14 = i6 + 6;
        this.f14572h = i14;
        bArr[i13] = (byte) (((int) (j >> 40)) & 255);
        int i15 = i6 + 7;
        this.f14572h = i15;
        bArr[i14] = (byte) (((int) (j >> 48)) & 255);
        this.f14572h = i6 + 8;
        bArr[i15] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void X0(int i6, int i9) {
        Y0((i6 << 3) | i9);
    }

    public final void Y0(int i6) {
        boolean z9 = C0706w.f14578e;
        byte[] bArr = this.f14570f;
        if (z9) {
            while ((i6 & -128) != 0) {
                int i9 = this.f14572h;
                this.f14572h = i9 + 1;
                y1.l(bArr, (long) i9, (byte) ((i6 & 127) | 128));
                i6 >>>= 7;
            }
            int i10 = this.f14572h;
            this.f14572h = i10 + 1;
            y1.l(bArr, (long) i10, (byte) i6);
            return;
        }
        while ((i6 & -128) != 0) {
            int i11 = this.f14572h;
            this.f14572h = i11 + 1;
            bArr[i11] = (byte) ((i6 & 127) | 128);
            i6 >>>= 7;
        }
        int i12 = this.f14572h;
        this.f14572h = i12 + 1;
        bArr[i12] = (byte) i6;
    }

    public final void Z0(long j) {
        boolean z9 = C0706w.f14578e;
        byte[] bArr = this.f14570f;
        if (z9) {
            while ((j & -128) != 0) {
                int i6 = this.f14572h;
                this.f14572h = i6 + 1;
                y1.l(bArr, (long) i6, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i9 = this.f14572h;
            this.f14572h = i9 + 1;
            y1.l(bArr, (long) i9, (byte) ((int) j));
            return;
        }
        while ((j & -128) != 0) {
            int i10 = this.f14572h;
            this.f14572h = i10 + 1;
            bArr[i10] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i11 = this.f14572h;
        this.f14572h = i11 + 1;
        bArr[i11] = (byte) ((int) j);
    }

    public final void a0(byte[] bArr, int i6, int i9) {
        c1(bArr, i6, i9);
    }

    public final void a1() {
        this.f14573i.write(this.f14570f, 0, this.f14572h);
        this.f14572h = 0;
    }

    public final void b1(int i6) {
        if (this.f14571g - this.f14572h < i6) {
            a1();
        }
    }

    public final void c1(byte[] bArr, int i6, int i9) {
        int i10 = this.f14572h;
        int i11 = this.f14571g;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f14570f;
        if (i12 >= i9) {
            System.arraycopy(bArr, i6, bArr2, i10, i9);
            this.f14572h += i9;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i10, i12);
        int i13 = i6 + i12;
        int i14 = i9 - i12;
        this.f14572h = i11;
        a1();
        if (i14 <= i11) {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.f14572h = i14;
            return;
        }
        this.f14573i.write(bArr, i13, i14);
    }

    public final void z0(byte b9) {
        if (this.f14572h == this.f14571g) {
            a1();
        }
        int i6 = this.f14572h;
        this.f14572h = i6 + 1;
        this.f14570f[i6] = b9;
    }
}
