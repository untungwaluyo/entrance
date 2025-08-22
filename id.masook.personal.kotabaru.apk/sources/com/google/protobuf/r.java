package com.google.protobuf;

import A1.c;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class r extends C0700t {

    /* renamed from: c  reason: collision with root package name */
    public final InputStream f14546c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f14547d;

    /* renamed from: e  reason: collision with root package name */
    public int f14548e;

    /* renamed from: f  reason: collision with root package name */
    public int f14549f;

    /* renamed from: g  reason: collision with root package name */
    public int f14550g;

    /* renamed from: h  reason: collision with root package name */
    public int f14551h;

    /* renamed from: i  reason: collision with root package name */
    public int f14552i;
    public int j = Integer.MAX_VALUE;

    public r(InputStream inputStream) {
        C0690n0.a(inputStream, "input");
        this.f14546c = inputStream;
        this.f14547d = new byte[4096];
        this.f14548e = 0;
        this.f14550g = 0;
        this.f14552i = 0;
    }

    public final int A() {
        return C0700t.c(w());
    }

    public final long B() {
        return C0700t.d(N());
    }

    public final String C() {
        int w7 = w();
        byte[] bArr = this.f14547d;
        if (w7 > 0) {
            int i6 = this.f14548e;
            int i9 = this.f14550g;
            if (w7 <= i6 - i9) {
                String str = new String(bArr, i9, w7, C0690n0.f14517a);
                this.f14550g += w7;
                return str;
            }
        }
        if (w7 == 0) {
            return "";
        }
        if (w7 > this.f14548e) {
            return new String(I(w7), C0690n0.f14517a);
        }
        Q(w7);
        String str2 = new String(bArr, this.f14550g, w7, C0690n0.f14517a);
        this.f14550g += w7;
        return str2;
    }

    public final String D() {
        int w7 = w();
        int i6 = this.f14550g;
        int i9 = this.f14548e;
        int i10 = i9 - i6;
        byte[] bArr = this.f14547d;
        if (w7 <= i10 && w7 > 0) {
            this.f14550g = i6 + w7;
        } else if (w7 == 0) {
            return "";
        } else {
            i6 = 0;
            if (w7 <= i9) {
                Q(w7);
                this.f14550g = w7;
            } else {
                bArr = I(w7);
            }
        }
        return B1.f14347a.K(bArr, i6, w7);
    }

    public final int E() {
        if (g()) {
            this.f14551h = 0;
            return 0;
        }
        int w7 = w();
        this.f14551h = w7;
        if ((w7 >>> 3) != 0) {
            return w7;
        }
        throw C0694p0.a();
    }

    public final int F() {
        return w();
    }

    public final long G() {
        return N();
    }

    public final boolean H(int i6) {
        int E9;
        int i9 = i6 & 7;
        int i10 = 0;
        if (i9 == 0) {
            int i11 = this.f14548e - this.f14550g;
            byte[] bArr = this.f14547d;
            if (i11 >= 10) {
                while (i10 < 10) {
                    int i12 = this.f14550g;
                    this.f14550g = i12 + 1;
                    if (bArr[i12] < 0) {
                        i10++;
                    }
                }
                throw C0694p0.d();
            }
            while (i10 < 10) {
                if (this.f14550g == this.f14548e) {
                    Q(1);
                }
                int i13 = this.f14550g;
                this.f14550g = i13 + 1;
                if (bArr[i13] < 0) {
                    i10++;
                }
            }
            throw C0694p0.d();
            return true;
        } else if (i9 == 1) {
            R(8);
            return true;
        } else if (i9 == 2) {
            R(w());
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
                R(4);
                return true;
            }
            throw C0694p0.c();
        }
    }

    public final byte[] I(int i6) {
        byte[] J9 = J(i6);
        if (J9 != null) {
            return J9;
        }
        int i9 = this.f14550g;
        int i10 = this.f14548e;
        int i11 = i10 - i9;
        this.f14552i += i10;
        this.f14550g = 0;
        this.f14548e = 0;
        ArrayList K9 = K(i6 - i11);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f14547d, i9, bArr, 0, i11);
        Iterator it = K9.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] J(int i6) {
        if (i6 == 0) {
            return C0690n0.f14518b;
        }
        if (i6 >= 0) {
            int i9 = this.f14552i;
            int i10 = this.f14550g;
            int i11 = i9 + i10 + i6;
            if (i11 - Integer.MAX_VALUE <= 0) {
                int i12 = this.j;
                if (i11 <= i12) {
                    int i13 = this.f14548e - i10;
                    int i14 = i6 - i13;
                    InputStream inputStream = this.f14546c;
                    if (i14 >= 4096) {
                        try {
                            if (i14 > inputStream.available()) {
                                return null;
                            }
                        } catch (C0694p0 e9) {
                            e9.f14522a = true;
                            throw e9;
                        }
                    }
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f14547d, this.f14550g, bArr, 0, i13);
                    this.f14552i += this.f14548e;
                    this.f14550g = 0;
                    this.f14548e = 0;
                    while (i13 < i6) {
                        try {
                            int read = inputStream.read(bArr, i13, i6 - i13);
                            if (read != -1) {
                                this.f14552i += read;
                                i13 += read;
                            } else {
                                throw C0694p0.g();
                            }
                        } catch (C0694p0 e10) {
                            e10.f14522a = true;
                            throw e10;
                        }
                    }
                    return bArr;
                }
                R((i12 - i9) - i10);
                throw C0694p0.g();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw C0694p0.e();
    }

    public final ArrayList K(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i9 = 0;
            while (i9 < min) {
                int read = this.f14546c.read(bArr, i9, min - i9);
                if (read != -1) {
                    this.f14552i += read;
                    i9 += read;
                } else {
                    throw C0694p0.g();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int L() {
        int i6 = this.f14550g;
        if (this.f14548e - i6 < 4) {
            Q(4);
            i6 = this.f14550g;
        }
        this.f14550g = i6 + 4;
        byte[] bArr = this.f14547d;
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final long M() {
        int i6 = this.f14550g;
        if (this.f14548e - i6 < 8) {
            Q(8);
            i6 = this.f14550g;
        }
        this.f14550g = i6 + 8;
        byte[] bArr = this.f14547d;
        return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
    }

    public final long N() {
        long j5;
        long j9;
        long j10;
        long j11;
        int i6 = this.f14550g;
        int i9 = this.f14548e;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f14547d;
            byte b9 = bArr[i6];
            if (b9 >= 0) {
                this.f14550g = i10;
                return (long) b9;
            } else if (i9 - i10 >= 9) {
                int i11 = i6 + 2;
                byte b10 = (bArr[i10] << 7) ^ b9;
                if (b10 < 0) {
                    j5 = (long) (b10 ^ Byte.MIN_VALUE);
                } else {
                    int i12 = i6 + 3;
                    byte b11 = (bArr[i11] << 14) ^ b10;
                    if (b11 >= 0) {
                        j5 = (long) (b11 ^ 16256);
                        i11 = i12;
                    } else {
                        int i13 = i6 + 4;
                        byte b12 = b11 ^ (bArr[i12] << 21);
                        if (b12 < 0) {
                            j11 = (long) (-2080896 ^ b12);
                        } else {
                            long j12 = (long) b12;
                            int i14 = i6 + 5;
                            long j13 = j12 ^ (((long) bArr[i13]) << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                i13 = i6 + 6;
                                long j14 = j13 ^ (((long) bArr[i14]) << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i14 = i6 + 7;
                                    j13 = j14 ^ (((long) bArr[i13]) << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i13 = i6 + 8;
                                        j14 = j13 ^ (((long) bArr[i14]) << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i6 + 9;
                                            long j15 = (j14 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i15 = i6 + 10;
                                                if (((long) bArr[i11]) >= 0) {
                                                    i11 = i15;
                                                }
                                            }
                                            j5 = j15;
                                        }
                                    }
                                }
                                j11 = j9 ^ j14;
                            }
                            j5 = j10 ^ j13;
                        }
                        i11 = i13;
                        j5 = j11;
                    }
                }
                this.f14550g = i11;
                return j5;
            }
        }
        return O();
    }

    public final long O() {
        long j5 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f14550g == this.f14548e) {
                Q(1);
            }
            int i9 = this.f14550g;
            this.f14550g = i9 + 1;
            byte b9 = this.f14547d[i9];
            j5 |= ((long) (b9 & Byte.MAX_VALUE)) << i6;
            if ((b9 & 128) == 0) {
                return j5;
            }
        }
        throw C0694p0.d();
    }

    public final void P() {
        int i6 = this.f14548e + this.f14549f;
        this.f14548e = i6;
        int i9 = this.f14552i + i6;
        int i10 = this.j;
        if (i9 > i10) {
            int i11 = i9 - i10;
            this.f14549f = i11;
            this.f14548e = i6 - i11;
            return;
        }
        this.f14549f = 0;
    }

    public final void Q(int i6) {
        if (S(i6)) {
            return;
        }
        if (i6 > (Integer.MAX_VALUE - this.f14552i) - this.f14550g) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw C0694p0.g();
    }

    public final void R(int i6) {
        int i9 = this.f14548e;
        int i10 = this.f14550g;
        if (i6 > i9 - i10 || i6 < 0) {
            InputStream inputStream = this.f14546c;
            if (i6 >= 0) {
                int i11 = this.f14552i;
                int i12 = i11 + i10;
                int i13 = i12 + i6;
                int i14 = this.j;
                if (i13 <= i14) {
                    this.f14552i = i12;
                    int i15 = i9 - i10;
                    this.f14548e = 0;
                    this.f14550g = 0;
                    while (i15 < i6) {
                        long j5 = (long) (i6 - i15);
                        try {
                            long skip = inputStream.skip(j5);
                            int i16 = (skip > 0 ? 1 : (skip == 0 ? 0 : -1));
                            if (i16 < 0 || skip > j5) {
                                throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            } else if (i16 == 0) {
                                break;
                            } else {
                                i15 += (int) skip;
                            }
                        } catch (C0694p0 e9) {
                            e9.f14522a = true;
                            throw e9;
                        } catch (Throwable th) {
                            this.f14552i += i15;
                            P();
                            throw th;
                        }
                    }
                    this.f14552i += i15;
                    P();
                    if (i15 < i6) {
                        int i17 = this.f14548e;
                        int i18 = i17 - this.f14550g;
                        this.f14550g = i17;
                        Q(1);
                        while (true) {
                            int i19 = i6 - i18;
                            int i20 = this.f14548e;
                            if (i19 > i20) {
                                i18 += i20;
                                this.f14550g = i20;
                                Q(1);
                            } else {
                                this.f14550g = i19;
                                return;
                            }
                        }
                    }
                } else {
                    R((i14 - i11) - i10);
                    throw C0694p0.g();
                }
            } else {
                throw C0694p0.e();
            }
        } else {
            this.f14550g = i10 + i6;
        }
    }

    public final boolean S(int i6) {
        int i9 = this.f14550g;
        int i10 = i9 + i6;
        int i11 = this.f14548e;
        if (i10 > i11) {
            int i12 = this.f14552i;
            if (i6 > (Integer.MAX_VALUE - i12) - i9 || i12 + i9 + i6 > this.j) {
                return false;
            }
            byte[] bArr = this.f14547d;
            if (i9 > 0) {
                if (i11 > i9) {
                    System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
                }
                this.f14552i += i9;
                this.f14548e -= i9;
                this.f14550g = 0;
            }
            int i13 = this.f14548e;
            int min = Math.min(bArr.length - i13, (Integer.MAX_VALUE - this.f14552i) - i13);
            InputStream inputStream = this.f14546c;
            try {
                int read = inputStream.read(bArr, i13, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read <= 0) {
                    return false;
                } else {
                    this.f14548e += read;
                    P();
                    if (this.f14548e >= i6) {
                        return true;
                    }
                    return S(i6);
                }
            } catch (C0694p0 e9) {
                e9.f14522a = true;
                throw e9;
            }
        } else {
            throw new IllegalStateException(c.g(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
    }

    public final void a(int i6) {
        if (this.f14551h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int e() {
        int i6 = this.j;
        if (i6 == Integer.MAX_VALUE) {
            return -1;
        }
        return i6 - (this.f14552i + this.f14550g);
    }

    public final int f() {
        return this.f14552i + this.f14550g;
    }

    public final boolean g() {
        if (this.f14550g != this.f14548e || S(1)) {
            return false;
        }
        return true;
    }

    public final void j(int i6) {
        this.j = i6;
        P();
    }

    public final int k(int i6) {
        if (i6 >= 0) {
            int i9 = this.f14552i + this.f14550g + i6;
            int i10 = this.j;
            if (i9 <= i10) {
                this.j = i9;
                P();
                return i10;
            }
            throw C0694p0.g();
        }
        throw C0694p0.e();
    }

    public final boolean l() {
        if (N() != 0) {
            return true;
        }
        return false;
    }

    public final C0689n m() {
        int w7 = w();
        int i6 = this.f14548e;
        int i9 = this.f14550g;
        int i10 = i6 - i9;
        byte[] bArr = this.f14547d;
        if (w7 <= i10 && w7 > 0) {
            C0689n c9 = C0691o.c(bArr, i9, w7);
            this.f14550g += w7;
            return c9;
        } else if (w7 == 0) {
            return C0691o.f14519b;
        } else {
            byte[] J9 = J(w7);
            if (J9 != null) {
                return C0691o.c(J9, 0, J9.length);
            }
            int i11 = this.f14550g;
            int i12 = this.f14548e;
            int i13 = i12 - i11;
            this.f14552i += i12;
            this.f14550g = 0;
            this.f14548e = 0;
            ArrayList K9 = K(w7 - i13);
            byte[] bArr2 = new byte[w7];
            System.arraycopy(bArr, i11, bArr2, 0, i13);
            Iterator it = K9.iterator();
            while (it.hasNext()) {
                byte[] bArr3 = (byte[]) it.next();
                System.arraycopy(bArr3, 0, bArr2, i13, bArr3.length);
                i13 += bArr3.length;
            }
            C0689n nVar = C0691o.f14519b;
            return new C0689n(bArr2);
        }
    }

    public final double n() {
        return Double.longBitsToDouble(M());
    }

    public final int o() {
        return w();
    }

    public final int p() {
        return L();
    }

    public final long q() {
        return M();
    }

    public final float r() {
        return Float.intBitsToFloat(L());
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
        return N();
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
        int i6 = this.f14550g;
        int i9 = this.f14548e;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f14547d;
            byte b11 = bArr[i6];
            if (b11 >= 0) {
                this.f14550g = i10;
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
                this.f14550g = i11;
                return b9;
            }
        }
        return (int) O();
    }

    public final int y() {
        return L();
    }

    public final long z() {
        return M();
    }
}
