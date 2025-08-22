package androidx.datastore.preferences.protobuf;

import A1.c;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.datastore.preferences.protobuf.i  reason: case insensitive filesystem */
public final class C0285i extends C0286j {

    /* renamed from: c  reason: collision with root package name */
    public final InputStream f7445c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f7446d;

    /* renamed from: e  reason: collision with root package name */
    public int f7447e;

    /* renamed from: f  reason: collision with root package name */
    public int f7448f;

    /* renamed from: g  reason: collision with root package name */
    public int f7449g;

    /* renamed from: h  reason: collision with root package name */
    public int f7450h;

    /* renamed from: i  reason: collision with root package name */
    public int f7451i;
    public int j = Integer.MAX_VALUE;

    public C0285i(InputStream inputStream) {
        Charset charset = C0298w.f7495a;
        this.f7445c = inputStream;
        this.f7446d = new byte[4096];
        this.f7447e = 0;
        this.f7449g = 0;
        this.f7451i = 0;
    }

    public final byte[] A(int i6) {
        if (i6 == 0) {
            return C0298w.f7496b;
        }
        if (i6 >= 0) {
            int i9 = this.f7451i;
            int i10 = this.f7449g;
            int i11 = i9 + i10 + i6;
            if (i11 - Integer.MAX_VALUE <= 0) {
                int i12 = this.j;
                if (i11 <= i12) {
                    int i13 = this.f7447e - i10;
                    int i14 = i6 - i13;
                    InputStream inputStream = this.f7445c;
                    if (i14 >= 4096) {
                        try {
                            if (i14 > inputStream.available()) {
                                return null;
                            }
                        } catch (C0300y e9) {
                            e9.f7497a = true;
                            throw e9;
                        }
                    }
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f7446d, this.f7449g, bArr, 0, i13);
                    this.f7451i += this.f7447e;
                    this.f7449g = 0;
                    this.f7447e = 0;
                    while (i13 < i6) {
                        try {
                            int read = inputStream.read(bArr, i13, i6 - i13);
                            if (read != -1) {
                                this.f7451i += read;
                                i13 += read;
                            } else {
                                throw C0300y.e();
                            }
                        } catch (C0300y e10) {
                            e10.f7497a = true;
                            throw e10;
                        }
                    }
                    return bArr;
                }
                J((i12 - i9) - i10);
                throw C0300y.e();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw C0300y.d();
    }

    public final ArrayList B(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i9 = 0;
            while (i9 < min) {
                int read = this.f7445c.read(bArr, i9, min - i9);
                if (read != -1) {
                    this.f7451i += read;
                    i9 += read;
                } else {
                    throw C0300y.e();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int C() {
        int i6 = this.f7449g;
        if (this.f7447e - i6 < 4) {
            I(4);
            i6 = this.f7449g;
        }
        this.f7449g = i6 + 4;
        byte[] bArr = this.f7446d;
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final long D() {
        int i6 = this.f7449g;
        if (this.f7447e - i6 < 8) {
            I(8);
            i6 = this.f7449g;
        }
        this.f7449g = i6 + 8;
        byte[] bArr = this.f7446d;
        return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
    }

    public final int E() {
        byte b9;
        byte b10;
        int i6 = this.f7449g;
        int i9 = this.f7447e;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f7446d;
            byte b11 = bArr[i6];
            if (b11 >= 0) {
                this.f7449g = i10;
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
                this.f7449g = i11;
                return b9;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j5;
        long j9;
        long j10;
        long j11;
        int i6 = this.f7449g;
        int i9 = this.f7447e;
        if (i9 != i6) {
            int i10 = i6 + 1;
            byte[] bArr = this.f7446d;
            byte b9 = bArr[i6];
            if (b9 >= 0) {
                this.f7449g = i10;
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
                this.f7449g = i11;
                return j5;
            }
        }
        return G();
    }

    public final long G() {
        long j5 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f7449g == this.f7447e) {
                I(1);
            }
            int i9 = this.f7449g;
            this.f7449g = i9 + 1;
            byte b9 = this.f7446d[i9];
            j5 |= ((long) (b9 & Byte.MAX_VALUE)) << i6;
            if ((b9 & 128) == 0) {
                return j5;
            }
        }
        throw C0300y.c();
    }

    public final void H() {
        int i6 = this.f7447e + this.f7448f;
        this.f7447e = i6;
        int i9 = this.f7451i + i6;
        int i10 = this.j;
        if (i9 > i10) {
            int i11 = i9 - i10;
            this.f7448f = i11;
            this.f7447e = i6 - i11;
            return;
        }
        this.f7448f = 0;
    }

    public final void I(int i6) {
        if (K(i6)) {
            return;
        }
        if (i6 > (Integer.MAX_VALUE - this.f7451i) - this.f7449g) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw C0300y.e();
    }

    public final void J(int i6) {
        int i9 = this.f7447e;
        int i10 = this.f7449g;
        if (i6 > i9 - i10 || i6 < 0) {
            InputStream inputStream = this.f7445c;
            if (i6 >= 0) {
                int i11 = this.f7451i;
                int i12 = i11 + i10;
                int i13 = i12 + i6;
                int i14 = this.j;
                if (i13 <= i14) {
                    this.f7451i = i12;
                    int i15 = i9 - i10;
                    this.f7447e = 0;
                    this.f7449g = 0;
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
                        } catch (C0300y e9) {
                            e9.f7497a = true;
                            throw e9;
                        } catch (Throwable th) {
                            this.f7451i += i15;
                            H();
                            throw th;
                        }
                    }
                    this.f7451i += i15;
                    H();
                    if (i15 < i6) {
                        int i17 = this.f7447e;
                        int i18 = i17 - this.f7449g;
                        this.f7449g = i17;
                        I(1);
                        while (true) {
                            int i19 = i6 - i18;
                            int i20 = this.f7447e;
                            if (i19 > i20) {
                                i18 += i20;
                                this.f7449g = i20;
                                I(1);
                            } else {
                                this.f7449g = i19;
                                return;
                            }
                        }
                    }
                } else {
                    J((i14 - i11) - i10);
                    throw C0300y.e();
                }
            } else {
                throw C0300y.d();
            }
        } else {
            this.f7449g = i10 + i6;
        }
    }

    public final boolean K(int i6) {
        int i9 = this.f7449g;
        int i10 = i9 + i6;
        int i11 = this.f7447e;
        if (i10 > i11) {
            int i12 = this.f7451i;
            if (i6 > (Integer.MAX_VALUE - i12) - i9 || i12 + i9 + i6 > this.j) {
                return false;
            }
            byte[] bArr = this.f7446d;
            if (i9 > 0) {
                if (i11 > i9) {
                    System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
                }
                this.f7451i += i9;
                this.f7447e -= i9;
                this.f7449g = 0;
            }
            int i13 = this.f7447e;
            int min = Math.min(bArr.length - i13, (Integer.MAX_VALUE - this.f7451i) - i13);
            InputStream inputStream = this.f7445c;
            try {
                int read = inputStream.read(bArr, i13, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read <= 0) {
                    return false;
                } else {
                    this.f7447e += read;
                    H();
                    if (this.f7447e >= i6) {
                        return true;
                    }
                    return K(i6);
                }
            } catch (C0300y e9) {
                e9.f7497a = true;
                throw e9;
            }
        } else {
            throw new IllegalStateException(c.g(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
    }

    public final void a(int i6) {
        if (this.f7450h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int b() {
        return this.f7451i + this.f7449g;
    }

    public final boolean c() {
        if (this.f7449g != this.f7447e || K(1)) {
            return false;
        }
        return true;
    }

    public final void d(int i6) {
        this.j = i6;
        H();
    }

    public final int e(int i6) {
        if (i6 >= 0) {
            int i9 = this.f7451i + this.f7449g + i6;
            if (i9 >= 0) {
                int i10 = this.j;
                if (i9 <= i10) {
                    this.j = i9;
                    H();
                    return i10;
                }
                throw C0300y.e();
            }
            throw new IOException("Failed to parse the message.");
        }
        throw C0300y.d();
    }

    public final boolean f() {
        if (F() != 0) {
            return true;
        }
        return false;
    }

    public final C0283g g() {
        int E9 = E();
        int i6 = this.f7447e;
        int i9 = this.f7449g;
        int i10 = i6 - i9;
        byte[] bArr = this.f7446d;
        if (E9 <= i10 && E9 > 0) {
            C0283g c9 = C0283g.c(bArr, i9, E9);
            this.f7449g += E9;
            return c9;
        } else if (E9 == 0) {
            return C0283g.f7426c;
        } else {
            if (E9 >= 0) {
                byte[] A9 = A(E9);
                if (A9 != null) {
                    return C0283g.c(A9, 0, A9.length);
                }
                int i11 = this.f7449g;
                int i12 = this.f7447e;
                int i13 = i12 - i11;
                this.f7451i += i12;
                this.f7449g = 0;
                this.f7447e = 0;
                ArrayList B9 = B(E9 - i13);
                byte[] bArr2 = new byte[E9];
                System.arraycopy(bArr, i11, bArr2, 0, i13);
                Iterator it = B9.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i13, bArr3.length);
                    i13 += bArr3.length;
                }
                C0283g gVar = C0283g.f7426c;
                return new C0283g(bArr2);
            }
            throw C0300y.d();
        }
    }

    public final double h() {
        return Double.longBitsToDouble(D());
    }

    public final int i() {
        return E();
    }

    public final int j() {
        return C();
    }

    public final long k() {
        return D();
    }

    public final float l() {
        return Float.intBitsToFloat(C());
    }

    public final int m() {
        return E();
    }

    public final long n() {
        return F();
    }

    public final int o() {
        return C();
    }

    public final long p() {
        return D();
    }

    public final int q() {
        int E9 = E();
        return (-(E9 & 1)) ^ (E9 >>> 1);
    }

    public final long r() {
        long F4 = F();
        return (-(F4 & 1)) ^ (F4 >>> 1);
    }

    public final String s() {
        int E9 = E();
        byte[] bArr = this.f7446d;
        if (E9 > 0) {
            int i6 = this.f7447e;
            int i9 = this.f7449g;
            if (E9 <= i6 - i9) {
                String str = new String(bArr, i9, E9, C0298w.f7495a);
                this.f7449g += E9;
                return str;
            }
        }
        if (E9 == 0) {
            return "";
        }
        if (E9 < 0) {
            throw C0300y.d();
        } else if (E9 > this.f7447e) {
            return new String(z(E9), C0298w.f7495a);
        } else {
            I(E9);
            String str2 = new String(bArr, this.f7449g, E9, C0298w.f7495a);
            this.f7449g += E9;
            return str2;
        }
    }

    public final String t() {
        int E9 = E();
        int i6 = this.f7449g;
        int i9 = this.f7447e;
        int i10 = i9 - i6;
        byte[] bArr = this.f7446d;
        if (E9 <= i10 && E9 > 0) {
            this.f7449g = i6 + E9;
        } else if (E9 == 0) {
            return "";
        } else {
            if (E9 >= 0) {
                i6 = 0;
                if (E9 <= i9) {
                    I(E9);
                    this.f7449g = E9;
                } else {
                    bArr = z(E9);
                }
            } else {
                throw C0300y.d();
            }
        }
        return k0.f7462a.e(bArr, i6, E9);
    }

    public final int u() {
        if (c()) {
            this.f7450h = 0;
            return 0;
        }
        int E9 = E();
        this.f7450h = E9;
        if ((E9 >>> 3) != 0) {
            return E9;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int v() {
        return E();
    }

    public final long w() {
        return F();
    }

    public final boolean x(int i6) {
        int i9 = i6 & 7;
        int i10 = 0;
        if (i9 == 0) {
            int i11 = this.f7447e - this.f7449g;
            byte[] bArr = this.f7446d;
            if (i11 >= 10) {
                while (i10 < 10) {
                    int i12 = this.f7449g;
                    this.f7449g = i12 + 1;
                    if (bArr[i12] < 0) {
                        i10++;
                    }
                }
                throw C0300y.c();
            }
            while (i10 < 10) {
                if (this.f7449g == this.f7447e) {
                    I(1);
                }
                int i13 = this.f7449g;
                this.f7449g = i13 + 1;
                if (bArr[i13] < 0) {
                    i10++;
                }
            }
            throw C0300y.c();
            return true;
        } else if (i9 == 1) {
            J(8);
            return true;
        } else if (i9 == 2) {
            J(E());
            return true;
        } else if (i9 == 3) {
            y();
            a(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i9 == 4) {
            return false;
        } else {
            if (i9 == 5) {
                J(4);
                return true;
            }
            throw C0300y.b();
        }
    }

    public final byte[] z(int i6) {
        byte[] A9 = A(i6);
        if (A9 != null) {
            return A9;
        }
        int i9 = this.f7449g;
        int i10 = this.f7447e;
        int i11 = i10 - i9;
        this.f7451i += i10;
        this.f7449g = 0;
        this.f7447e = 0;
        ArrayList B9 = B(i6 - i11);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f7446d, i9, bArr, 0, i11);
        Iterator it = B9.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }
}
