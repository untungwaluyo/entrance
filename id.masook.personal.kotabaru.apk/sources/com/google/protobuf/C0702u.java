package com.google.protobuf;

import A1.b;

/* renamed from: com.google.protobuf.u  reason: case insensitive filesystem */
public final class C0702u extends C0706w {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f14567f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14568g;

    /* renamed from: h  reason: collision with root package name */
    public int f14569h;

    public C0702u(byte[] bArr, int i6) {
        if (((bArr.length - i6) | i6) >= 0) {
            this.f14567f = bArr;
            this.f14569h = 0;
            this.f14568g = i6;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i6)}));
    }

    public final void A0(int i6, boolean z9) {
        Q0(i6, 0);
        z0(z9 ? (byte) 1 : 0);
    }

    public final void B0(byte[] bArr, int i6) {
        S0(i6);
        W0(bArr, 0, i6);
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
        Q0(i6, 5);
        F0(i9);
    }

    public final void F0(int i6) {
        try {
            byte[] bArr = this.f14567f;
            int i9 = this.f14569h;
            int i10 = i9 + 1;
            this.f14569h = i10;
            bArr[i9] = (byte) (i6 & 255);
            int i11 = i9 + 2;
            this.f14569h = i11;
            bArr[i10] = (byte) ((i6 >> 8) & 255);
            int i12 = i9 + 3;
            this.f14569h = i12;
            bArr[i11] = (byte) ((i6 >> 16) & 255);
            this.f14569h = i9 + 4;
            bArr[i12] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), 1}), e9);
        }
    }

    public final void G0(int i6, long j) {
        Q0(i6, 1);
        H0(j);
    }

    public final void H0(long j) {
        try {
            byte[] bArr = this.f14567f;
            int i6 = this.f14569h;
            int i9 = i6 + 1;
            this.f14569h = i9;
            bArr[i6] = (byte) (((int) j) & 255);
            int i10 = i6 + 2;
            this.f14569h = i10;
            bArr[i9] = (byte) (((int) (j >> 8)) & 255);
            int i11 = i6 + 3;
            this.f14569h = i11;
            bArr[i10] = (byte) (((int) (j >> 16)) & 255);
            int i12 = i6 + 4;
            this.f14569h = i12;
            bArr[i11] = (byte) (((int) (j >> 24)) & 255);
            int i13 = i6 + 5;
            this.f14569h = i13;
            bArr[i12] = (byte) (((int) (j >> 32)) & 255);
            int i14 = i6 + 6;
            this.f14569h = i14;
            bArr[i13] = (byte) (((int) (j >> 40)) & 255);
            int i15 = i6 + 7;
            this.f14569h = i15;
            bArr[i14] = (byte) (((int) (j >> 48)) & 255);
            this.f14569h = i6 + 8;
            bArr[i15] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), 1}), e9);
        }
    }

    public final void I0(int i6, int i9) {
        Q0(i6, 0);
        J0(i9);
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
        int i6 = this.f14569h;
        try {
            int v0 = C0706w.v0(str.length() * 3);
            int v02 = C0706w.v0(str.length());
            byte[] bArr = this.f14567f;
            if (v02 == v0) {
                int i9 = i6 + v02;
                this.f14569h = i9;
                int S9 = B1.f14347a.S(str, bArr, i9, V0());
                this.f14569h = i6;
                S0((S9 - i6) - v02);
                this.f14569h = S9;
                return;
            }
            S0(B1.b(str));
            this.f14569h = B1.f14347a.S(str, bArr, this.f14569h, V0());
        } catch (A1 e9) {
            this.f14569h = i6;
            y0(str, e9);
        } catch (IndexOutOfBoundsException e10) {
            throw new b(e10);
        }
    }

    public final void Q0(int i6, int i9) {
        S0((i6 << 3) | i9);
    }

    public final void R0(int i6, int i9) {
        Q0(i6, 0);
        S0(i9);
    }

    public final void S0(int i6) {
        while (true) {
            int i9 = i6 & -128;
            byte[] bArr = this.f14567f;
            if (i9 == 0) {
                try {
                    int i10 = this.f14569h;
                    this.f14569h = i10 + 1;
                    bArr[i10] = (byte) i6;
                    return;
                } catch (IndexOutOfBoundsException e9) {
                    throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), 1}), e9);
                }
            } else {
                int i11 = this.f14569h;
                this.f14569h = i11 + 1;
                bArr[i11] = (byte) ((i6 & 127) | 128);
                i6 >>>= 7;
            }
        }
    }

    public final void T0(int i6, long j) {
        Q0(i6, 0);
        U0(j);
    }

    public final void U0(long j) {
        byte[] bArr = this.f14567f;
        if (!C0706w.f14578e || V0() < 10) {
            while ((j & -128) != 0) {
                int i6 = this.f14569h;
                this.f14569h = i6 + 1;
                bArr[i6] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            }
            try {
                int i9 = this.f14569h;
                this.f14569h = i9 + 1;
                bArr[i9] = (byte) ((int) j);
            } catch (IndexOutOfBoundsException e9) {
                throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), 1}), e9);
            }
        } else {
            while ((j & -128) != 0) {
                int i10 = this.f14569h;
                this.f14569h = i10 + 1;
                y1.l(bArr, (long) i10, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i11 = this.f14569h;
            this.f14569h = 1 + i11;
            y1.l(bArr, (long) i11, (byte) ((int) j));
        }
    }

    public final int V0() {
        return this.f14568g - this.f14569h;
    }

    public final void W0(byte[] bArr, int i6, int i9) {
        try {
            System.arraycopy(bArr, i6, this.f14567f, this.f14569h, i9);
            this.f14569h += i9;
        } catch (IndexOutOfBoundsException e9) {
            throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), Integer.valueOf(i9)}), e9);
        }
    }

    public final void a0(byte[] bArr, int i6, int i9) {
        W0(bArr, i6, i9);
    }

    public final void z0(byte b9) {
        try {
            byte[] bArr = this.f14567f;
            int i6 = this.f14569h;
            this.f14569h = i6 + 1;
            bArr[i6] = b9;
        } catch (IndexOutOfBoundsException e9) {
            throw new b(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f14569h), Integer.valueOf(this.f14568g), 1}), e9);
        }
    }
}
