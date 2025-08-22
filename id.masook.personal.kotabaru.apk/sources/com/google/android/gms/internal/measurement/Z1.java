package com.google.android.gms.internal.measurement;

import V3.b;
import android.support.v4.media.session.h;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Z1 extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f13399i = Logger.getLogger(Z1.class.getName());
    public static final boolean j = R2.f13338e;

    /* renamed from: e  reason: collision with root package name */
    public C0624v2 f13400e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f13401f;

    /* renamed from: g  reason: collision with root package name */
    public final int f13402g;

    /* renamed from: h  reason: collision with root package name */
    public int f13403h;

    public Z1(byte[] bArr, int i6) {
        int length = bArr.length;
        if (((length - i6) | i6) >= 0) {
            this.f13401f = bArr;
            this.f13403h = 0;
            this.f13402g = i6;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException(h.m(length, i6, "Array range is invalid. Buffer.length=", ", offset=0, length="));
    }

    public static int L(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    public static int M(String str) {
        int i6;
        try {
            i6 = T2.b(str);
        } catch (S2 unused) {
            i6 = str.getBytes(C0590o2.f13600a).length;
        }
        return e0(i6) + i6;
    }

    public static int N(S1 s12, I2 i22) {
        int b9 = s12.b(i22);
        return e0(b9) + b9;
    }

    public static int O(int i6, S1 s12, I2 i22) {
        int e0 = e0(i6 << 3);
        return s12.b(i22) + e0 + e0;
    }

    public static int e0(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public final void P(int i6, int i9) {
        Y((i6 << 3) | i9);
    }

    public final void Q(int i6, int i9) {
        Y(i6 << 3);
        X(i9);
    }

    public final void R(int i6, int i9) {
        Y(i6 << 3);
        Y(i9);
    }

    public final void S(int i6, int i9) {
        Y((i6 << 3) | 5);
        Z(i9);
    }

    public final void T(int i6, long j5) {
        Y(i6 << 3);
        a0(j5);
    }

    public final void U(int i6, long j5) {
        Y((i6 << 3) | 1);
        b0(j5);
    }

    public final void V(Y1 y12) {
        Y(y12.c());
        c0(y12.f13390b, y12.c());
    }

    public final void W(byte b9) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i6 = this.f13403h;
        try {
            int i9 = i6 + 1;
            try {
                this.f13401f[i6] = b9;
                this.f13403h = i9;
            } catch (IndexOutOfBoundsException e9) {
                indexOutOfBoundsException = e9;
                i6 = i9;
                throw new A1.b((long) i6, (long) this.f13402g, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
            throw new A1.b((long) i6, (long) this.f13402g, 1, indexOutOfBoundsException);
        }
    }

    public final void X(int i6) {
        if (i6 >= 0) {
            Y(i6);
        } else {
            a0((long) i6);
        }
    }

    public final void Y(int i6) {
        int i9;
        int i10 = this.f13403h;
        while (true) {
            int i11 = i6 & -128;
            byte[] bArr = this.f13401f;
            if (i11 == 0) {
                i9 = i10 + 1;
                try {
                    bArr[i10] = (byte) i6;
                    this.f13403h = i9;
                    return;
                } catch (IndexOutOfBoundsException e9) {
                    throw new A1.b((long) i9, (long) this.f13402g, 1, e9);
                }
            } else {
                i9 = i10 + 1;
                bArr[i10] = (byte) (i6 | 128);
                i6 >>>= 7;
                i10 = i9;
            }
        }
    }

    public final void Z(int i6) {
        int i9 = this.f13403h;
        try {
            byte[] bArr = this.f13401f;
            bArr[i9] = (byte) i6;
            bArr[i9 + 1] = (byte) (i6 >> 8);
            bArr[i9 + 2] = (byte) (i6 >> 16);
            bArr[i9 + 3] = (byte) (i6 >> 24);
            this.f13403h = i9 + 4;
        } catch (IndexOutOfBoundsException e9) {
            throw new A1.b((long) i9, (long) this.f13402g, 4, e9);
        }
    }

    public final void a0(long j5) {
        int i6;
        int i9 = this.f13403h;
        byte[] bArr = this.f13401f;
        boolean z9 = j;
        int i10 = this.f13402g;
        if (!z9 || i10 - i9 < 10) {
            long j9 = j5;
            while ((j9 & -128) != 0) {
                i6 = i9 + 1;
                bArr[i9] = (byte) (((int) j9) | 128);
                j9 >>>= 7;
                i9 = i6;
            }
            i6 = i9 + 1;
            try {
                bArr[i9] = (byte) ((int) j9);
            } catch (IndexOutOfBoundsException e9) {
                throw new A1.b((long) i6, (long) i10, 1, e9);
            }
        } else {
            long j10 = j5;
            while ((j10 & -128) != 0) {
                long j11 = R2.f13339f + ((long) i9);
                R2.f13336c.a(bArr, j11, (byte) (((int) j10) | 128));
                j10 >>>= 7;
                i9++;
            }
            i6 = i9 + 1;
            long j12 = R2.f13339f + ((long) i9);
            R2.f13336c.a(bArr, j12, (byte) ((int) j10));
        }
        this.f13403h = i6;
    }

    public final void b0(long j5) {
        int i6 = this.f13403h;
        try {
            byte[] bArr = this.f13401f;
            bArr[i6] = (byte) ((int) j5);
            bArr[i6 + 1] = (byte) ((int) (j5 >> 8));
            bArr[i6 + 2] = (byte) ((int) (j5 >> 16));
            bArr[i6 + 3] = (byte) ((int) (j5 >> 24));
            bArr[i6 + 4] = (byte) ((int) (j5 >> 32));
            bArr[i6 + 5] = (byte) ((int) (j5 >> 40));
            bArr[i6 + 6] = (byte) ((int) (j5 >> 48));
            bArr[i6 + 7] = (byte) ((int) (j5 >> 56));
            this.f13403h = i6 + 8;
        } catch (IndexOutOfBoundsException e9) {
            throw new A1.b((long) i6, (long) this.f13402g, 8, e9);
        }
    }

    public final void c0(byte[] bArr, int i6) {
        try {
            System.arraycopy(bArr, 0, this.f13401f, this.f13403h, i6);
            this.f13403h += i6;
        } catch (IndexOutOfBoundsException e9) {
            throw new A1.b((long) this.f13403h, (long) this.f13402g, i6, e9);
        }
    }

    public final void d0(String str) {
        int i6 = this.f13403h;
        try {
            int e0 = e0(str.length() * 3);
            int e02 = e0(str.length());
            byte[] bArr = this.f13401f;
            int i9 = this.f13402g;
            if (e02 == e0) {
                int i10 = i6 + e02;
                this.f13403h = i10;
                int c9 = T2.c(str, bArr, i10, i9 - i10);
                this.f13403h = i6;
                Y((c9 - i6) - e02);
                this.f13403h = c9;
                return;
            }
            Y(T2.b(str));
            int i11 = this.f13403h;
            this.f13403h = T2.c(str, bArr, i11, i9 - i11);
        } catch (S2 e9) {
            S2 s22 = e9;
            this.f13403h = i6;
            f13399i.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", s22);
            byte[] bytes = str.getBytes(C0590o2.f13600a);
            try {
                int length = bytes.length;
                Y(length);
                c0(bytes, length);
            } catch (IndexOutOfBoundsException e10) {
                throw new A1.b(e10);
            }
        } catch (IndexOutOfBoundsException e11) {
            throw new A1.b(e11);
        }
    }
}
