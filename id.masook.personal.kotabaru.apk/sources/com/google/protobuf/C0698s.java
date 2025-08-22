package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.google.protobuf.s  reason: case insensitive filesystem */
public final class C0698s extends C0700t {

    /* renamed from: c  reason: collision with root package name */
    public final ByteBuffer f14555c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14556d;

    /* renamed from: e  reason: collision with root package name */
    public long f14557e;

    /* renamed from: f  reason: collision with root package name */
    public long f14558f;

    /* renamed from: g  reason: collision with root package name */
    public final long f14559g;

    /* renamed from: h  reason: collision with root package name */
    public int f14560h;

    /* renamed from: i  reason: collision with root package name */
    public int f14561i;
    public int j = Integer.MAX_VALUE;

    public C0698s(ByteBuffer byteBuffer, boolean z9) {
        this.f14555c = byteBuffer;
        long j5 = y1.f14590c.j(y1.f14594g, byteBuffer);
        this.f14556d = j5;
        this.f14557e = ((long) byteBuffer.limit()) + j5;
        long position = j5 + ((long) byteBuffer.position());
        this.f14558f = position;
        this.f14559g = position;
    }

    public final int A() {
        return C0700t.c(w());
    }

    public final long B() {
        return C0700t.d(K());
    }

    public final String C() {
        int w7 = w();
        if (w7 > 0) {
            long j5 = this.f14557e;
            long j9 = this.f14558f;
            if (w7 <= ((int) (j5 - j9))) {
                byte[] bArr = new byte[w7];
                long j10 = (long) w7;
                y1.f14590c.c(j9, j10, bArr);
                String str = new String(bArr, C0690n0.f14517a);
                this.f14558f += j10;
                return str;
            }
        }
        if (w7 == 0) {
            return "";
        }
        if (w7 < 0) {
            throw C0694p0.e();
        }
        throw C0694p0.g();
    }

    public final String D() {
        String str;
        int w7 = w();
        if (w7 > 0) {
            long j5 = this.f14557e;
            long j9 = this.f14558f;
            if (w7 <= ((int) (j5 - j9))) {
                int i6 = (int) (j9 - this.f14556d);
                C0676i iVar = B1.f14347a;
                iVar.getClass();
                ByteBuffer byteBuffer = this.f14555c;
                if (byteBuffer.hasArray()) {
                    str = iVar.K(byteBuffer.array(), byteBuffer.arrayOffset() + i6, w7);
                } else if (byteBuffer.isDirect()) {
                    str = iVar.M(byteBuffer, i6, w7);
                } else {
                    str = C0676i.L(byteBuffer, i6, w7);
                }
                this.f14558f += (long) w7;
                return str;
            }
        }
        if (w7 == 0) {
            return "";
        }
        if (w7 <= 0) {
            throw C0694p0.e();
        }
        throw C0694p0.g();
    }

    public final int E() {
        if (g()) {
            this.f14561i = 0;
            return 0;
        }
        int w7 = w();
        this.f14561i = w7;
        if ((w7 >>> 3) != 0) {
            return w7;
        }
        throw C0694p0.a();
    }

    public final int F() {
        return w();
    }

    public final long G() {
        return K();
    }

    public final boolean H(int i6) {
        int E9;
        int i9 = i6 & 7;
        int i10 = 0;
        if (i9 == 0) {
            if (((int) (this.f14557e - this.f14558f)) >= 10) {
                while (i10 < 10) {
                    long j5 = this.f14558f;
                    this.f14558f = j5 + 1;
                    if (y1.f14590c.e(j5) < 0) {
                        i10++;
                    }
                }
                throw C0694p0.d();
            }
            while (i10 < 10) {
                long j9 = this.f14558f;
                if (j9 != this.f14557e) {
                    this.f14558f = j9 + 1;
                    if (y1.f14590c.e(j9) < 0) {
                        i10++;
                    }
                } else {
                    throw C0694p0.g();
                }
            }
            throw C0694p0.d();
            return true;
        } else if (i9 == 1) {
            N(8);
            return true;
        } else if (i9 == 2) {
            N(w());
            return true;
        } else if (i9 == 3) {
            do {
                E9 = E();
                if (E9 == 0 || !H(E9)) {
                    a(((i6 >>> 3) << 3) | 4);
                }
                E9 = E();
                break;
            } while (!H(E9));
            a(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i9 == 4) {
            return false;
        } else {
            if (i9 == 5) {
                N(4);
                return true;
            }
            throw C0694p0.c();
        }
    }

    public final int I() {
        long j5 = this.f14558f;
        if (this.f14557e - j5 >= 4) {
            this.f14558f = 4 + j5;
            x1 x1Var = y1.f14590c;
            return ((x1Var.e(j5 + 3) & 255) << 24) | (x1Var.e(j5) & 255) | ((x1Var.e(1 + j5) & 255) << 8) | ((x1Var.e(2 + j5) & 255) << 16);
        }
        throw C0694p0.g();
    }

    public final long J() {
        long j5 = this.f14558f;
        if (this.f14557e - j5 >= 8) {
            this.f14558f = 8 + j5;
            x1 x1Var = y1.f14590c;
            return ((((long) x1Var.e(j5 + 7)) & 255) << 56) | (((long) x1Var.e(j5)) & 255) | ((((long) x1Var.e(1 + j5)) & 255) << 8) | ((((long) x1Var.e(2 + j5)) & 255) << 16) | ((((long) x1Var.e(3 + j5)) & 255) << 24) | ((((long) x1Var.e(4 + j5)) & 255) << 32) | ((((long) x1Var.e(5 + j5)) & 255) << 40) | ((((long) x1Var.e(6 + j5)) & 255) << 48);
        }
        throw C0694p0.g();
    }

    public final long K() {
        long j5;
        long j9;
        long j10;
        byte b9;
        long j11 = this.f14558f;
        if (this.f14557e != j11) {
            long j12 = 1 + j11;
            x1 x1Var = y1.f14590c;
            byte e9 = x1Var.e(j11);
            if (e9 >= 0) {
                this.f14558f = j12;
                return (long) e9;
            } else if (this.f14557e - j12 >= 9) {
                long j13 = 2 + j11;
                byte e10 = (x1Var.e(j12) << 7) ^ e9;
                if (e10 < 0) {
                    b9 = e10 ^ Byte.MIN_VALUE;
                } else {
                    long j14 = 3 + j11;
                    byte e11 = e10 ^ (x1Var.e(j13) << 14);
                    if (e11 >= 0) {
                        j5 = (long) (e11 ^ 16256);
                    } else {
                        j13 = j11 + 4;
                        byte e12 = e11 ^ (x1Var.e(j14) << 21);
                        if (e12 < 0) {
                            b9 = -2080896 ^ e12;
                        } else {
                            j14 = 5 + j11;
                            long e13 = ((long) e12) ^ (((long) x1Var.e(j13)) << 28);
                            if (e13 >= 0) {
                                j10 = 266354560;
                            } else {
                                long j15 = 6 + j11;
                                long e14 = e13 ^ (((long) x1Var.e(j14)) << 35);
                                if (e14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    j14 = 7 + j11;
                                    e13 = e14 ^ (((long) x1Var.e(j15)) << 42);
                                    if (e13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        j15 = 8 + j11;
                                        e14 = e13 ^ (((long) x1Var.e(j14)) << 49);
                                        if (e14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            long j16 = j11 + 9;
                                            long e15 = (e14 ^ (((long) x1Var.e(j15)) << 56)) ^ 71499008037633920L;
                                            if (e15 < 0) {
                                                long j17 = j11 + 10;
                                                if (((long) x1Var.e(j16)) >= 0) {
                                                    j13 = j17;
                                                    j5 = e15;
                                                }
                                            } else {
                                                j5 = e15;
                                                j13 = j16;
                                            }
                                            this.f14558f = j13;
                                            return j5;
                                        }
                                    }
                                }
                                j5 = j9 ^ e14;
                                j13 = j15;
                                this.f14558f = j13;
                                return j5;
                            }
                            j5 = j10 ^ e13;
                        }
                    }
                    j13 = j14;
                    this.f14558f = j13;
                    return j5;
                }
                j5 = (long) b9;
                this.f14558f = j13;
                return j5;
            }
        }
        return L();
    }

    public final long L() {
        long j5 = 0;
        int i6 = 0;
        while (i6 < 64) {
            long j9 = this.f14558f;
            if (j9 != this.f14557e) {
                this.f14558f = 1 + j9;
                byte e9 = y1.f14590c.e(j9);
                j5 |= ((long) (e9 & Byte.MAX_VALUE)) << i6;
                if ((e9 & 128) == 0) {
                    return j5;
                }
                i6 += 7;
            } else {
                throw C0694p0.g();
            }
        }
        throw C0694p0.d();
    }

    public final void M() {
        long j5 = this.f14557e + ((long) this.f14560h);
        this.f14557e = j5;
        int i6 = (int) (j5 - this.f14559g);
        int i9 = this.j;
        if (i6 > i9) {
            int i10 = i6 - i9;
            this.f14560h = i10;
            this.f14557e = j5 - ((long) i10);
            return;
        }
        this.f14560h = 0;
    }

    public final void N(int i6) {
        if (i6 >= 0) {
            long j5 = this.f14557e;
            long j9 = this.f14558f;
            if (i6 <= ((int) (j5 - j9))) {
                this.f14558f = j9 + ((long) i6);
                return;
            }
        }
        if (i6 < 0) {
            throw C0694p0.e();
        }
        throw C0694p0.g();
    }

    public final void a(int i6) {
        if (this.f14561i != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int e() {
        int i6 = this.j;
        if (i6 == Integer.MAX_VALUE) {
            return -1;
        }
        return i6 - f();
    }

    public final int f() {
        return (int) (this.f14558f - this.f14559g);
    }

    public final boolean g() {
        if (this.f14558f == this.f14557e) {
            return true;
        }
        return false;
    }

    public final void j(int i6) {
        this.j = i6;
        M();
    }

    public final int k(int i6) {
        if (i6 >= 0) {
            int f9 = f() + i6;
            int i9 = this.j;
            if (f9 <= i9) {
                this.j = f9;
                M();
                return i9;
            }
            throw C0694p0.g();
        }
        throw C0694p0.e();
    }

    public final boolean l() {
        if (K() != 0) {
            return true;
        }
        return false;
    }

    public final C0689n m() {
        int w7 = w();
        if (w7 > 0) {
            long j5 = this.f14557e;
            long j9 = this.f14558f;
            if (w7 <= ((int) (j5 - j9))) {
                byte[] bArr = new byte[w7];
                long j10 = (long) w7;
                y1.f14590c.c(j9, j10, bArr);
                this.f14558f += j10;
                C0689n nVar = C0691o.f14519b;
                return new C0689n(bArr);
            }
        }
        if (w7 == 0) {
            return C0691o.f14519b;
        }
        if (w7 < 0) {
            throw C0694p0.e();
        }
        throw C0694p0.g();
    }

    public final double n() {
        return Double.longBitsToDouble(J());
    }

    public final int o() {
        return w();
    }

    public final int p() {
        return I();
    }

    public final long q() {
        return J();
    }

    public final float r() {
        return Float.intBitsToFloat(I());
    }

    public final void s(int i6, F0 f02, H h5) {
        b();
        this.f14563a++;
        f02.mergeFrom((C0700t) this, h5);
        a((i6 << 3) | 4);
        this.f14563a--;
    }

    public final int t() {
        return w();
    }

    public final long u() {
        return K();
    }

    public final void v(F0 f02, H h5) {
        int w7 = w();
        b();
        int k2 = k(w7);
        this.f14563a++;
        f02.mergeFrom((C0700t) this, h5);
        a(0);
        this.f14563a--;
        if (e() == 0) {
            j(k2);
            return;
        }
        throw C0694p0.g();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0091, code lost:
        if (r4.e(r8) < 0) goto L_0x0093;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int w() {
        /*
            r12 = this;
            long r0 = r12.f14558f
            long r2 = r12.f14557e
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L_0x000a
            goto L_0x0093
        L_0x000a:
            r2 = 1
            long r2 = r2 + r0
            com.google.protobuf.x1 r4 = com.google.protobuf.y1.f14590c
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L_0x0018
            r12.f14558f = r2
            return r5
        L_0x0018:
            long r6 = r12.f14557e
            long r6 = r6 - r2
            r8 = 9
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L_0x0023
            goto L_0x0093
        L_0x0023:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L_0x0033
            r0 = r2 ^ -128(0xffffffffffffff80, float:NaN)
            goto L_0x00a0
        L_0x0033:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L_0x0043
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L_0x0041:
            r6 = r10
            goto L_0x00a0
        L_0x0043:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L_0x0055
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L_0x00a0
        L_0x0055:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L_0x009e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L_0x0099
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L_0x009e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L_0x0099
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L_0x009b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L_0x0099
        L_0x0093:
            long r0 = r12.L()
            int r1 = (int) r0
            return r1
        L_0x0099:
            r0 = r2
            goto L_0x00a0
        L_0x009b:
            r0 = r2
            r6 = r8
            goto L_0x00a0
        L_0x009e:
            r0 = r2
            goto L_0x0041
        L_0x00a0:
            r12.f14558f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0698s.w():int");
    }

    public final int y() {
        return I();
    }

    public final long z() {
        return J();
    }
}
