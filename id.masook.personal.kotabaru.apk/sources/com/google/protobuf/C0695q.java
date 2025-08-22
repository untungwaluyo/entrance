package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.protobuf.q  reason: case insensitive filesystem */
public final class C0695q extends C0700t {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f14529c;

    /* renamed from: d  reason: collision with root package name */
    public int f14530d;

    /* renamed from: e  reason: collision with root package name */
    public int f14531e;

    /* renamed from: f  reason: collision with root package name */
    public int f14532f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14533g;

    /* renamed from: h  reason: collision with root package name */
    public int f14534h;

    /* renamed from: i  reason: collision with root package name */
    public int f14535i = Integer.MAX_VALUE;

    public C0695q(byte[] bArr, int i6, int i9, boolean z9) {
        this.f14529c = bArr;
        this.f14530d = i9 + i6;
        this.f14532f = i6;
        this.f14533g = i6;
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
            int i6 = this.f14530d;
            int i9 = this.f14532f;
            if (w7 <= i6 - i9) {
                String str = new String(this.f14529c, i9, w7, C0690n0.f14517a);
                this.f14532f += w7;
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
        int w7 = w();
        if (w7 > 0) {
            int i6 = this.f14530d;
            int i9 = this.f14532f;
            if (w7 <= i6 - i9) {
                String K9 = B1.f14347a.K(this.f14529c, i9, w7);
                this.f14532f += w7;
                return K9;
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
            this.f14534h = 0;
            return 0;
        }
        int w7 = w();
        this.f14534h = w7;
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
            int i11 = this.f14530d - this.f14532f;
            byte[] bArr = this.f14529c;
            if (i11 >= 10) {
                while (i10 < 10) {
                    int i12 = this.f14532f;
                    this.f14532f = i12 + 1;
                    if (bArr[i12] < 0) {
                        i10++;
                    }
                }
                throw C0694p0.d();
            }
            while (i10 < 10) {
                int i13 = this.f14532f;
                if (i13 != this.f14530d) {
                    this.f14532f = i13 + 1;
                    if (bArr[i13] < 0) {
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
        int i6 = this.f14532f;
        if (this.f14530d - i6 >= 4) {
            this.f14532f = i6 + 4;
            byte[] bArr = this.f14529c;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw C0694p0.g();
    }

    public final long J() {
        int i6 = this.f14532f;
        if (this.f14530d - i6 >= 8) {
            this.f14532f = i6 + 8;
            byte[] bArr = this.f14529c;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }
        throw C0694p0.g();
    }

    public final long K() {
        long j;
        long j5;
        long j9;
        long j10;
        int i6 = this.f14532f;
        int i9 = this.f14530d;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f14529c;
            byte b9 = bArr[i6];
            if (b9 >= 0) {
                this.f14532f = i10;
                return (long) b9;
            } else if (i9 - i10 >= 9) {
                int i11 = i6 + 2;
                byte b10 = (bArr[i10] << 7) ^ b9;
                if (b10 < 0) {
                    j = (long) (b10 ^ Byte.MIN_VALUE);
                } else {
                    int i12 = i6 + 3;
                    byte b11 = (bArr[i11] << 14) ^ b10;
                    if (b11 >= 0) {
                        j = (long) (b11 ^ 16256);
                        i11 = i12;
                    } else {
                        int i13 = i6 + 4;
                        byte b12 = b11 ^ (bArr[i12] << 21);
                        if (b12 < 0) {
                            j10 = (long) (-2080896 ^ b12);
                        } else {
                            long j11 = (long) b12;
                            int i14 = i6 + 5;
                            long j12 = j11 ^ (((long) bArr[i13]) << 28);
                            if (j12 >= 0) {
                                j9 = 266354560;
                            } else {
                                i13 = i6 + 6;
                                long j13 = j12 ^ (((long) bArr[i14]) << 35);
                                if (j13 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i14 = i6 + 7;
                                    j12 = j13 ^ (((long) bArr[i13]) << 42);
                                    if (j12 >= 0) {
                                        j9 = 4363953127296L;
                                    } else {
                                        i13 = i6 + 8;
                                        j13 = j12 ^ (((long) bArr[i14]) << 49);
                                        if (j13 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i11 = i6 + 9;
                                            long j14 = (j13 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            if (j14 < 0) {
                                                int i15 = i6 + 10;
                                                if (((long) bArr[i11]) >= 0) {
                                                    i11 = i15;
                                                }
                                            }
                                            j = j14;
                                        }
                                    }
                                }
                                j10 = j5 ^ j13;
                            }
                            j = j9 ^ j12;
                        }
                        i11 = i13;
                        j = j10;
                    }
                }
                this.f14532f = i11;
                return j;
            }
        }
        return L();
    }

    public final long L() {
        long j = 0;
        int i6 = 0;
        while (i6 < 64) {
            int i9 = this.f14532f;
            if (i9 != this.f14530d) {
                this.f14532f = i9 + 1;
                byte b9 = this.f14529c[i9];
                j |= ((long) (b9 & Byte.MAX_VALUE)) << i6;
                if ((b9 & 128) == 0) {
                    return j;
                }
                i6 += 7;
            } else {
                throw C0694p0.g();
            }
        }
        throw C0694p0.d();
    }

    public final void M() {
        int i6 = this.f14530d + this.f14531e;
        this.f14530d = i6;
        int i9 = i6 - this.f14533g;
        int i10 = this.f14535i;
        if (i9 > i10) {
            int i11 = i9 - i10;
            this.f14531e = i11;
            this.f14530d = i6 - i11;
            return;
        }
        this.f14531e = 0;
    }

    public final void N(int i6) {
        if (i6 >= 0) {
            int i9 = this.f14530d;
            int i10 = this.f14532f;
            if (i6 <= i9 - i10) {
                this.f14532f = i10 + i6;
                return;
            }
        }
        if (i6 < 0) {
            throw C0694p0.e();
        }
        throw C0694p0.g();
    }

    public final void a(int i6) {
        if (this.f14534h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int e() {
        int i6 = this.f14535i;
        if (i6 == Integer.MAX_VALUE) {
            return -1;
        }
        return i6 - f();
    }

    public final int f() {
        return this.f14532f - this.f14533g;
    }

    public final boolean g() {
        if (this.f14532f == this.f14530d) {
            return true;
        }
        return false;
    }

    public final void j(int i6) {
        this.f14535i = i6;
        M();
    }

    public final int k(int i6) {
        if (i6 >= 0) {
            int f9 = f() + i6;
            if (f9 >= 0) {
                int i9 = this.f14535i;
                if (f9 <= i9) {
                    this.f14535i = f9;
                    M();
                    return i9;
                }
                throw C0694p0.g();
            }
            throw C0694p0.f();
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
        byte[] bArr;
        int w7 = w();
        byte[] bArr2 = this.f14529c;
        if (w7 > 0) {
            int i6 = this.f14530d;
            int i9 = this.f14532f;
            if (w7 <= i6 - i9) {
                C0689n c9 = C0691o.c(bArr2, i9, w7);
                this.f14532f += w7;
                return c9;
            }
        }
        if (w7 == 0) {
            return C0691o.f14519b;
        }
        if (w7 > 0) {
            int i10 = this.f14530d;
            int i11 = this.f14532f;
            if (w7 <= i10 - i11) {
                int i12 = w7 + i11;
                this.f14532f = i12;
                bArr = Arrays.copyOfRange(bArr2, i11, i12);
                C0689n nVar = C0691o.f14519b;
                return new C0689n(bArr);
            }
        }
        if (w7 > 0) {
            throw C0694p0.g();
        } else if (w7 == 0) {
            bArr = C0690n0.f14518b;
            C0689n nVar2 = C0691o.f14519b;
            return new C0689n(bArr);
        } else {
            throw C0694p0.e();
        }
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

    public final int w() {
        byte b9;
        byte b10;
        int i6 = this.f14532f;
        int i9 = this.f14530d;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f14529c;
            byte b11 = bArr[i6];
            if (b11 >= 0) {
                this.f14532f = i10;
                return b11;
            } else if (i9 - i10 >= 9) {
                int i11 = i6 + 2;
                byte b12 = (bArr[i10] << 7) ^ b11;
                if (b12 < 0) {
                    b9 = b12 ^ Byte.MIN_VALUE;
                } else {
                    int i12 = i6 + 3;
                    byte b13 = (bArr[i11] << 14) ^ b12;
                    if (b13 >= 0) {
                        b10 = b13 ^ 16256;
                    } else {
                        int i13 = i6 + 4;
                        byte b14 = b13 ^ (bArr[i12] << 21);
                        if (b14 < 0) {
                            b9 = -2080896 ^ b14;
                        } else {
                            i12 = i6 + 5;
                            byte b15 = bArr[i13];
                            byte b16 = (b14 ^ (b15 << 28)) ^ 266354560;
                            if (b15 < 0) {
                                i13 = i6 + 6;
                                if (bArr[i12] < 0) {
                                    i12 = i6 + 7;
                                    if (bArr[i13] < 0) {
                                        i13 = i6 + 8;
                                        if (bArr[i12] < 0) {
                                            i12 = i6 + 9;
                                            if (bArr[i13] < 0) {
                                                int i14 = i6 + 10;
                                                if (bArr[i12] >= 0) {
                                                    byte b17 = b16;
                                                    i11 = i14;
                                                    b9 = b17;
                                                }
                                            }
                                        }
                                    }
                                }
                                b9 = b16;
                            }
                            b10 = b16;
                        }
                        i11 = i13;
                    }
                    i11 = i12;
                }
                this.f14532f = i11;
                return b9;
            }
        }
        return (int) L();
    }

    public final int y() {
        return I();
    }

    public final long z() {
        return J();
    }
}
