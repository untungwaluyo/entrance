package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.h  reason: case insensitive filesystem */
public final class C0284h extends C0286j {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f7431c;

    /* renamed from: d  reason: collision with root package name */
    public int f7432d;

    /* renamed from: e  reason: collision with root package name */
    public int f7433e;

    /* renamed from: f  reason: collision with root package name */
    public int f7434f;

    /* renamed from: g  reason: collision with root package name */
    public final int f7435g;

    /* renamed from: h  reason: collision with root package name */
    public int f7436h;

    /* renamed from: i  reason: collision with root package name */
    public int f7437i = Integer.MAX_VALUE;

    public C0284h(byte[] bArr, int i6, int i9, boolean z9) {
        this.f7431c = bArr;
        this.f7432d = i9 + i6;
        this.f7434f = i6;
        this.f7435g = i6;
    }

    public final long A() {
        int i6 = this.f7434f;
        if (this.f7432d - i6 >= 8) {
            this.f7434f = i6 + 8;
            byte[] bArr = this.f7431c;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }
        throw C0300y.e();
    }

    public final int B() {
        byte b9;
        byte b10;
        int i6 = this.f7434f;
        int i9 = this.f7432d;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f7431c;
            byte b11 = bArr[i6];
            if (b11 >= 0) {
                this.f7434f = i10;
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
                this.f7434f = i11;
                return b9;
            }
        }
        return (int) D();
    }

    public final long C() {
        long j;
        long j5;
        long j9;
        long j10;
        int i6 = this.f7434f;
        int i9 = this.f7432d;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f7431c;
            byte b9 = bArr[i6];
            if (b9 >= 0) {
                this.f7434f = i10;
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
                this.f7434f = i11;
                return j;
            }
        }
        return D();
    }

    public final long D() {
        long j = 0;
        int i6 = 0;
        while (i6 < 64) {
            int i9 = this.f7434f;
            if (i9 != this.f7432d) {
                this.f7434f = i9 + 1;
                byte b9 = this.f7431c[i9];
                j |= ((long) (b9 & Byte.MAX_VALUE)) << i6;
                if ((b9 & 128) == 0) {
                    return j;
                }
                i6 += 7;
            } else {
                throw C0300y.e();
            }
        }
        throw C0300y.c();
    }

    public final void E() {
        int i6 = this.f7432d + this.f7433e;
        this.f7432d = i6;
        int i9 = i6 - this.f7435g;
        int i10 = this.f7437i;
        if (i9 > i10) {
            int i11 = i9 - i10;
            this.f7433e = i11;
            this.f7432d = i6 - i11;
            return;
        }
        this.f7433e = 0;
    }

    public final void F(int i6) {
        if (i6 >= 0) {
            int i9 = this.f7432d;
            int i10 = this.f7434f;
            if (i6 <= i9 - i10) {
                this.f7434f = i10 + i6;
                return;
            }
        }
        if (i6 < 0) {
            throw C0300y.d();
        }
        throw C0300y.e();
    }

    public final void a(int i6) {
        if (this.f7436h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        return this.f7434f - this.f7435g;
    }

    public final boolean c() {
        if (this.f7434f == this.f7432d) {
            return true;
        }
        return false;
    }

    public final void d(int i6) {
        this.f7437i = i6;
        E();
    }

    public final int e(int i6) {
        if (i6 >= 0) {
            int b9 = b() + i6;
            if (b9 >= 0) {
                int i9 = this.f7437i;
                if (b9 <= i9) {
                    this.f7437i = b9;
                    E();
                    return i9;
                }
                throw C0300y.e();
            }
            throw new IOException("Failed to parse the message.");
        }
        throw C0300y.d();
    }

    public final boolean f() {
        if (C() != 0) {
            return true;
        }
        return false;
    }

    public final C0283g g() {
        byte[] bArr;
        int B9 = B();
        byte[] bArr2 = this.f7431c;
        if (B9 > 0) {
            int i6 = this.f7432d;
            int i9 = this.f7434f;
            if (B9 <= i6 - i9) {
                C0283g c9 = C0283g.c(bArr2, i9, B9);
                this.f7434f += B9;
                return c9;
            }
        }
        if (B9 == 0) {
            return C0283g.f7426c;
        }
        if (B9 > 0) {
            int i10 = this.f7432d;
            int i11 = this.f7434f;
            if (B9 <= i10 - i11) {
                int i12 = B9 + i11;
                this.f7434f = i12;
                bArr = Arrays.copyOfRange(bArr2, i11, i12);
                C0283g gVar = C0283g.f7426c;
                return new C0283g(bArr);
            }
        }
        if (B9 > 0) {
            throw C0300y.e();
        } else if (B9 == 0) {
            bArr = C0298w.f7496b;
            C0283g gVar2 = C0283g.f7426c;
            return new C0283g(bArr);
        } else {
            throw C0300y.d();
        }
    }

    public final double h() {
        return Double.longBitsToDouble(A());
    }

    public final int i() {
        return B();
    }

    public final int j() {
        return z();
    }

    public final long k() {
        return A();
    }

    public final float l() {
        return Float.intBitsToFloat(z());
    }

    public final int m() {
        return B();
    }

    public final long n() {
        return C();
    }

    public final int o() {
        return z();
    }

    public final long p() {
        return A();
    }

    public final int q() {
        int B9 = B();
        return (-(B9 & 1)) ^ (B9 >>> 1);
    }

    public final long r() {
        long C2 = C();
        return (-(C2 & 1)) ^ (C2 >>> 1);
    }

    public final String s() {
        int B9 = B();
        if (B9 > 0) {
            int i6 = this.f7432d;
            int i9 = this.f7434f;
            if (B9 <= i6 - i9) {
                String str = new String(this.f7431c, i9, B9, C0298w.f7495a);
                this.f7434f += B9;
                return str;
            }
        }
        if (B9 == 0) {
            return "";
        }
        if (B9 < 0) {
            throw C0300y.d();
        }
        throw C0300y.e();
    }

    public final String t() {
        int B9 = B();
        if (B9 > 0) {
            int i6 = this.f7432d;
            int i9 = this.f7434f;
            if (B9 <= i6 - i9) {
                String e9 = k0.f7462a.e(this.f7431c, i9, B9);
                this.f7434f += B9;
                return e9;
            }
        }
        if (B9 == 0) {
            return "";
        }
        if (B9 <= 0) {
            throw C0300y.d();
        }
        throw C0300y.e();
    }

    public final int u() {
        if (c()) {
            this.f7436h = 0;
            return 0;
        }
        int B9 = B();
        this.f7436h = B9;
        if ((B9 >>> 3) != 0) {
            return B9;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int v() {
        return B();
    }

    public final long w() {
        return C();
    }

    public final boolean x(int i6) {
        int i9 = i6 & 7;
        int i10 = 0;
        if (i9 == 0) {
            int i11 = this.f7432d - this.f7434f;
            byte[] bArr = this.f7431c;
            if (i11 >= 10) {
                while (i10 < 10) {
                    int i12 = this.f7434f;
                    this.f7434f = i12 + 1;
                    if (bArr[i12] < 0) {
                        i10++;
                    }
                }
                throw C0300y.c();
            }
            while (i10 < 10) {
                int i13 = this.f7434f;
                if (i13 != this.f7432d) {
                    this.f7434f = i13 + 1;
                    if (bArr[i13] < 0) {
                        i10++;
                    }
                } else {
                    throw C0300y.e();
                }
            }
            throw C0300y.c();
            return true;
        } else if (i9 == 1) {
            F(8);
            return true;
        } else if (i9 == 2) {
            F(B());
            return true;
        } else if (i9 == 3) {
            y();
            a(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i9 == 4) {
            return false;
        } else {
            if (i9 == 5) {
                F(4);
                return true;
            }
            throw C0300y.b();
        }
    }

    public final int z() {
        int i6 = this.f7434f;
        if (this.f7432d - i6 >= 4) {
            this.f7434f = i6 + 4;
            byte[] bArr = this.f7431c;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw C0300y.e();
    }
}
