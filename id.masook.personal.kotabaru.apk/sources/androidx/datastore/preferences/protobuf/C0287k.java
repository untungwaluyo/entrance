package androidx.datastore.preferences.protobuf;

import A1.b;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import v7.C1806a;

/* renamed from: androidx.datastore.preferences.protobuf.k  reason: case insensitive filesystem */
public final class C0287k extends C1806a {

    /* renamed from: f  reason: collision with root package name */
    public static final Logger f7455f = Logger.getLogger(C0287k.class.getName());

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f7456g = h0.f7442e;

    /* renamed from: a  reason: collision with root package name */
    public D f7457a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f7458b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7459c;

    /* renamed from: d  reason: collision with root package name */
    public int f7460d;

    /* renamed from: e  reason: collision with root package name */
    public final OutputStream f7461e;

    public C0287k(OutputStream outputStream, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f7458b = new byte[max];
            this.f7459c = max;
            if (outputStream != null) {
                this.f7461e = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public static int A(int i6) {
        return L(i6) + 8;
    }

    public static int B(int i6) {
        return L(i6) + 4;
    }

    public static int C(int i6, C0277a aVar, U u9) {
        return aVar.a(u9) + (L(i6) * 2);
    }

    public static int D(int i6, int i9) {
        return P((long) i9) + L(i6);
    }

    public static int E(int i6, long j) {
        return P(j) + L(i6);
    }

    public static int F(int i6) {
        return L(i6) + 4;
    }

    public static int G(int i6) {
        return L(i6) + 8;
    }

    public static int H(int i6, int i9) {
        return N((i9 >> 31) ^ (i9 << 1)) + L(i6);
    }

    public static int I(int i6, long j) {
        return P((j >> 63) ^ (j << 1)) + L(i6);
    }

    public static int J(int i6, String str) {
        return K(str) + L(i6);
    }

    public static int K(String str) {
        int i6;
        try {
            i6 = k0.a(str);
        } catch (j0 unused) {
            i6 = str.getBytes(C0298w.f7495a).length;
        }
        return N(i6) + i6;
    }

    public static int L(int i6) {
        return N(i6 << 3);
    }

    public static int M(int i6, int i9) {
        return N(i9) + L(i6);
    }

    public static int N(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int O(int i6, long j) {
        return P(j) + L(i6);
    }

    public static int P(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int v(int i6) {
        return L(i6) + 1;
    }

    public static int w(int i6, C0283g gVar) {
        int L9 = L(i6);
        int size = gVar.size();
        return N(size) + size + L9;
    }

    public static int x(int i6) {
        return L(i6) + 8;
    }

    public static int y(int i6, int i9) {
        return P((long) i9) + L(i6);
    }

    public static int z(int i6) {
        return L(i6) + 4;
    }

    public final void Q() {
        this.f7461e.write(this.f7458b, 0, this.f7460d);
        this.f7460d = 0;
    }

    public final void R(int i6) {
        if (this.f7459c - this.f7460d < i6) {
            Q();
        }
    }

    public final void S(byte b9) {
        if (this.f7460d == this.f7459c) {
            Q();
        }
        int i6 = this.f7460d;
        this.f7460d = i6 + 1;
        this.f7458b[i6] = b9;
    }

    public final void T(byte[] bArr, int i6, int i9) {
        int i10 = this.f7460d;
        int i11 = this.f7459c;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f7458b;
        if (i12 >= i9) {
            System.arraycopy(bArr, i6, bArr2, i10, i9);
            this.f7460d += i9;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i10, i12);
        int i13 = i6 + i12;
        int i14 = i9 - i12;
        this.f7460d = i11;
        Q();
        if (i14 <= i11) {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.f7460d = i14;
            return;
        }
        this.f7461e.write(bArr, i13, i14);
    }

    public final void U(int i6, boolean z9) {
        R(11);
        s(i6, 0);
        byte b9 = z9 ? (byte) 1 : 0;
        int i9 = this.f7460d;
        this.f7460d = i9 + 1;
        this.f7458b[i9] = b9;
    }

    public final void V(int i6, C0283g gVar) {
        f0(i6, 2);
        W(gVar);
    }

    public final void W(C0283g gVar) {
        h0(gVar.size());
        n(gVar.f7429b, gVar.g(), gVar.size());
    }

    public final void X(int i6, int i9) {
        R(14);
        s(i6, 5);
        q(i9);
    }

    public final void Y(int i6) {
        R(4);
        q(i6);
    }

    public final void Z(int i6, long j) {
        R(18);
        s(i6, 1);
        r(j);
    }

    public final void a0(long j) {
        R(8);
        r(j);
    }

    public final void b0(int i6, int i9) {
        R(20);
        s(i6, 0);
        if (i9 >= 0) {
            t(i9);
        } else {
            u((long) i9);
        }
    }

    public final void c0(int i6) {
        if (i6 >= 0) {
            h0(i6);
        } else {
            j0((long) i6);
        }
    }

    public final void d0(int i6, String str) {
        f0(i6, 2);
        e0(str);
    }

    public final void e0(String str) {
        int i6;
        try {
            int length = str.length() * 3;
            int N9 = N(length);
            int i9 = N9 + length;
            int i10 = this.f7459c;
            if (i9 > i10) {
                byte[] bArr = new byte[length];
                int g5 = k0.f7462a.g(str, bArr, 0, length);
                h0(g5);
                T(bArr, 0, g5);
                return;
            }
            if (i9 > i10 - this.f7460d) {
                Q();
            }
            int N10 = N(str.length());
            i6 = this.f7460d;
            byte[] bArr2 = this.f7458b;
            if (N10 == N9) {
                int i11 = i6 + N10;
                this.f7460d = i11;
                int g9 = k0.f7462a.g(str, bArr2, i11, i10 - i11);
                this.f7460d = i6;
                t((g9 - i6) - N10);
                this.f7460d = g9;
                return;
            }
            int a3 = k0.a(str);
            t(a3);
            this.f7460d = k0.f7462a.g(str, bArr2, this.f7460d, a3);
        } catch (j0 e9) {
            this.f7460d = i6;
            throw e9;
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new b(e10);
        } catch (j0 e11) {
            f7455f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", e11);
            byte[] bytes = str.getBytes(C0298w.f7495a);
            try {
                h0(bytes.length);
                n(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e12) {
                throw new b(e12);
            }
        }
    }

    public final void f0(int i6, int i9) {
        h0((i6 << 3) | i9);
    }

    public final void g0(int i6, int i9) {
        R(20);
        s(i6, 0);
        t(i9);
    }

    public final void h0(int i6) {
        R(5);
        t(i6);
    }

    public final void i0(int i6, long j) {
        R(20);
        s(i6, 0);
        u(j);
    }

    public final void j0(long j) {
        R(10);
        u(j);
    }

    public final void n(byte[] bArr, int i6, int i9) {
        T(bArr, i6, i9);
    }

    public final void q(int i6) {
        int i9 = this.f7460d;
        int i10 = i9 + 1;
        this.f7460d = i10;
        byte[] bArr = this.f7458b;
        bArr[i9] = (byte) (i6 & 255);
        int i11 = i9 + 2;
        this.f7460d = i11;
        bArr[i10] = (byte) ((i6 >> 8) & 255);
        int i12 = i9 + 3;
        this.f7460d = i12;
        bArr[i11] = (byte) ((i6 >> 16) & 255);
        this.f7460d = i9 + 4;
        bArr[i12] = (byte) ((i6 >> 24) & 255);
    }

    public final void r(long j) {
        int i6 = this.f7460d;
        int i9 = i6 + 1;
        this.f7460d = i9;
        byte[] bArr = this.f7458b;
        bArr[i6] = (byte) ((int) (j & 255));
        int i10 = i6 + 2;
        this.f7460d = i10;
        bArr[i9] = (byte) ((int) ((j >> 8) & 255));
        int i11 = i6 + 3;
        this.f7460d = i11;
        bArr[i10] = (byte) ((int) ((j >> 16) & 255));
        int i12 = i6 + 4;
        this.f7460d = i12;
        bArr[i11] = (byte) ((int) (255 & (j >> 24)));
        int i13 = i6 + 5;
        this.f7460d = i13;
        bArr[i12] = (byte) (((int) (j >> 32)) & 255);
        int i14 = i6 + 6;
        this.f7460d = i14;
        bArr[i13] = (byte) (((int) (j >> 40)) & 255);
        int i15 = i6 + 7;
        this.f7460d = i15;
        bArr[i14] = (byte) (((int) (j >> 48)) & 255);
        this.f7460d = i6 + 8;
        bArr[i15] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void s(int i6, int i9) {
        t((i6 << 3) | i9);
    }

    public final void t(int i6) {
        boolean z9 = f7456g;
        byte[] bArr = this.f7458b;
        if (z9) {
            while ((i6 & -128) != 0) {
                int i9 = this.f7460d;
                this.f7460d = i9 + 1;
                h0.j(bArr, (long) i9, (byte) ((i6 | 128) & 255));
                i6 >>>= 7;
            }
            int i10 = this.f7460d;
            this.f7460d = i10 + 1;
            h0.j(bArr, (long) i10, (byte) i6);
            return;
        }
        while ((i6 & -128) != 0) {
            int i11 = this.f7460d;
            this.f7460d = i11 + 1;
            bArr[i11] = (byte) ((i6 | 128) & 255);
            i6 >>>= 7;
        }
        int i12 = this.f7460d;
        this.f7460d = i12 + 1;
        bArr[i12] = (byte) i6;
    }

    public final void u(long j) {
        boolean z9 = f7456g;
        byte[] bArr = this.f7458b;
        if (z9) {
            while ((j & -128) != 0) {
                int i6 = this.f7460d;
                this.f7460d = i6 + 1;
                h0.j(bArr, (long) i6, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i9 = this.f7460d;
            this.f7460d = i9 + 1;
            h0.j(bArr, (long) i9, (byte) ((int) j));
            return;
        }
        while ((j & -128) != 0) {
            int i10 = this.f7460d;
            this.f7460d = i10 + 1;
            bArr[i10] = (byte) ((((int) j) | 128) & 255);
            j >>>= 7;
        }
        int i11 = this.f7460d;
        this.f7460d = i11 + 1;
        bArr[i11] = (byte) ((int) j);
    }
}
