package I8;

import I7.m;
import J8.a;
import android.support.v4.media.session.h;
import com.bumptech.glide.c;
import d8.C0857a;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

/* renamed from: I8.i  reason: case insensitive filesystem */
public final class C0109i implements k, C0110j, Cloneable, ByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public C f2892a;

    /* renamed from: b  reason: collision with root package name */
    public long f2893b;

    public final String A0() {
        return z0(this.f2893b, C0857a.f15772a);
    }

    public final int B0() {
        byte b9;
        int i6;
        byte b10;
        if (this.f2893b != 0) {
            byte t2 = t(0);
            int i9 = 1;
            if ((t2 & 128) == 0) {
                b10 = t2 & Byte.MAX_VALUE;
                i6 = 1;
                b9 = 0;
            } else if ((t2 & 224) == 192) {
                b10 = t2 & 31;
                i6 = 2;
                b9 = 128;
            } else if ((t2 & 240) == 224) {
                b10 = t2 & 15;
                i6 = 3;
                b9 = 2048;
            } else if ((t2 & 248) == 240) {
                b10 = t2 & 7;
                i6 = 4;
                b9 = 65536;
            } else {
                C0(1);
                return 65533;
            }
            long j = (long) i6;
            if (this.f2893b >= j) {
                while (i9 < i6) {
                    long j5 = (long) i9;
                    byte t4 = t(j5);
                    if ((t4 & 192) == 128) {
                        b10 = (b10 << 6) | (t4 & 63);
                        i9++;
                    } else {
                        C0(j5);
                        return 65533;
                    }
                }
                C0(j);
                if (b10 > 1114111) {
                    return 65533;
                }
                if ((55296 > b10 || b10 >= 57344) && b10 >= b9) {
                    return b10;
                }
                return 65533;
            }
            StringBuilder r7 = h.r(i6, "size < ", ": ");
            r7.append(this.f2893b);
            r7.append(" (to read code point prefixed 0x");
            r7.append(c.q(t2));
            r7.append(')');
            throw new EOFException(r7.toString());
        }
        throw new EOFException();
    }

    public final void C0(long j) {
        while (j > 0) {
            C c9 = this.f2892a;
            if (c9 != null) {
                int min = (int) Math.min(j, (long) (c9.f2855c - c9.f2854b));
                long j5 = (long) min;
                this.f2893b -= j5;
                j -= j5;
                int i6 = c9.f2854b + min;
                c9.f2854b = i6;
                if (i6 == c9.f2855c) {
                    this.f2892a = c9.a();
                    D.a(c9);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final l D0(int i6) {
        if (i6 == 0) {
            return l.f2894d;
        }
        c.d(this.f2893b, 0, (long) i6);
        C c9 = this.f2892a;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i6) {
            k.c(c9);
            int i12 = c9.f2855c;
            int i13 = c9.f2854b;
            if (i12 != i13) {
                i10 += i12 - i13;
                i11++;
                c9 = c9.f2858f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i11][];
        int[] iArr = new int[(i11 * 2)];
        C c10 = this.f2892a;
        int i14 = 0;
        while (i9 < i6) {
            k.c(c10);
            bArr[i14] = c10.f2853a;
            i9 += c10.f2855c - c10.f2854b;
            iArr[i14] = Math.min(i9, i6);
            iArr[i14 + i11] = c10.f2854b;
            c10.f2856d = true;
            i14++;
            c10 = c10.f2858f;
        }
        return new E(bArr, iArr);
    }

    public final C E0(int i6) {
        if (i6 < 1 || i6 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C c9 = this.f2892a;
        if (c9 == null) {
            C b9 = D.b();
            this.f2892a = b9;
            b9.f2859g = b9;
            b9.f2858f = b9;
            return b9;
        }
        C c10 = c9.f2859g;
        k.c(c10);
        if (c10.f2855c + i6 <= 8192 && c10.f2857e) {
            return c10;
        }
        C b10 = D.b();
        c10.b(b10);
        return b10;
    }

    public final void F0(l lVar) {
        k.f(lVar, "byteString");
        lVar.s(this, lVar.d());
    }

    public final I G() {
        return I.f2865d;
    }

    public final void G0(byte[] bArr, int i6, int i9) {
        k.f(bArr, "source");
        long j = (long) i9;
        c.d((long) bArr.length, (long) i6, j);
        int i10 = i9 + i6;
        while (i6 < i10) {
            C E02 = E0(1);
            int min = Math.min(i10 - i6, 8192 - E02.f2855c);
            int i11 = i6 + min;
            m.a0(bArr, E02.f2855c, E02.f2853a, i6, i11);
            E02.f2855c += min;
            i6 = i11;
        }
        this.f2893b += j;
    }

    public final void H0(int i6) {
        C E02 = E0(1);
        int i9 = E02.f2855c;
        E02.f2855c = i9 + 1;
        E02.f2853a[i9] = (byte) i6;
        this.f2893b++;
    }

    public final void I0(long j) {
        boolean z9;
        byte[] bArr;
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 == 0) {
            H0(48);
            return;
        }
        int i9 = 0;
        if (i6 < 0) {
            j = -j;
            if (j < 0) {
                L0("-9223372036854775808");
                return;
            }
            z9 = true;
        } else {
            z9 = false;
        }
        byte[] bArr2 = a.f3222a;
        int numberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        if (j > a.f3223b[numberOfLeadingZeros]) {
            i9 = 1;
        }
        int i10 = numberOfLeadingZeros + i9;
        if (z9) {
            i10++;
        }
        C E02 = E0(i10);
        int i11 = E02.f2855c + i10;
        while (true) {
            bArr = E02.f2853a;
            if (j == 0) {
                break;
            }
            long j5 = (long) 10;
            i11--;
            bArr[i11] = a.f3222a[(int) (j % j5)];
            j /= j5;
        }
        if (z9) {
            bArr[i11 - 1] = Framer.STDIN_FRAME_PREFIX;
        }
        E02.f2855c += i10;
        this.f2893b += (long) i10;
    }

    public final l J() {
        return t0(this.f2893b);
    }

    public final void J0(long j) {
        if (j == 0) {
            H0(48);
            return;
        }
        long j5 = (j >>> 1) | j;
        long j9 = j5 | (j5 >>> 2);
        long j10 = j9 | (j9 >>> 4);
        long j11 = j10 | (j10 >>> 8);
        long j12 = j11 | (j11 >>> 16);
        long j13 = j12 | (j12 >>> 32);
        long j14 = j13 - ((j13 >>> 1) & 6148914691236517205L);
        long j15 = ((j14 >>> 2) & 3689348814741910323L) + (j14 & 3689348814741910323L);
        long j16 = ((j15 >>> 4) + j15) & 1085102592571150095L;
        long j17 = j16 + (j16 >>> 8);
        long j18 = j17 + (j17 >>> 16);
        int i6 = (int) ((((j18 & 63) + ((j18 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C E02 = E0(i6);
        int i9 = E02.f2855c;
        for (int i10 = (i9 + i6) - 1; i10 >= i9; i10--) {
            E02.f2853a[i10] = a.f3222a[(int) (15 & j)];
            j >>>= 4;
        }
        E02.f2855c += i6;
        this.f2893b += (long) i6;
    }

    public final void K0(int i6) {
        C E02 = E0(4);
        int i9 = E02.f2855c;
        byte[] bArr = E02.f2853a;
        bArr[i9] = (byte) ((i6 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((i6 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((i6 >>> 8) & 255);
        bArr[i9 + 3] = (byte) (i6 & 255);
        E02.f2855c = i9 + 4;
        this.f2893b += 4;
    }

    public final boolean L(long j) {
        if (this.f2893b >= j) {
            return true;
        }
        return false;
    }

    public final void L0(String str) {
        k.f(str, "string");
        M0(str, 0, str.length());
    }

    public final void M0(String str, int i6, int i9) {
        char c9;
        char charAt;
        k.f(str, "string");
        if (i6 < 0) {
            throw new IllegalArgumentException(j.e(i6, "beginIndex < 0: ").toString());
        } else if (i9 < i6) {
            throw new IllegalArgumentException(h.m(i9, i6, "endIndex < beginIndex: ", " < ").toString());
        } else if (i9 <= str.length()) {
            while (i6 < i9) {
                char charAt2 = str.charAt(i6);
                if (charAt2 < 128) {
                    C E02 = E0(1);
                    int i10 = E02.f2855c - i6;
                    int min = Math.min(i9, 8192 - i10);
                    int i11 = i6 + 1;
                    byte[] bArr = E02.f2853a;
                    bArr[i6 + i10] = (byte) charAt2;
                    while (true) {
                        i6 = i11;
                        if (i6 >= min || (charAt = str.charAt(i6)) >= 128) {
                            int i12 = E02.f2855c;
                            int i13 = (i10 + i6) - i12;
                            E02.f2855c = i12 + i13;
                            this.f2893b += (long) i13;
                        } else {
                            i11 = i6 + 1;
                            bArr[i6 + i10] = (byte) charAt;
                        }
                    }
                    int i122 = E02.f2855c;
                    int i132 = (i10 + i6) - i122;
                    E02.f2855c = i122 + i132;
                    this.f2893b += (long) i132;
                } else {
                    if (charAt2 < 2048) {
                        C E03 = E0(2);
                        int i14 = E03.f2855c;
                        byte[] bArr2 = E03.f2853a;
                        bArr2[i14] = (byte) ((charAt2 >> 6) | 192);
                        bArr2[i14 + 1] = (byte) ((charAt2 & '?') | 128);
                        E03.f2855c = i14 + 2;
                        this.f2893b += 2;
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        C E04 = E0(3);
                        int i15 = E04.f2855c;
                        byte[] bArr3 = E04.f2853a;
                        bArr3[i15] = (byte) ((charAt2 >> 12) | 224);
                        bArr3[i15 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                        bArr3[i15 + 2] = (byte) ((charAt2 & '?') | 128);
                        E04.f2855c = i15 + 3;
                        this.f2893b += 3;
                    } else {
                        int i16 = i6 + 1;
                        if (i16 < i9) {
                            c9 = str.charAt(i16);
                        } else {
                            c9 = 0;
                        }
                        if (charAt2 > 56319 || 56320 > c9 || c9 >= 57344) {
                            H0(63);
                            i6 = i16;
                        } else {
                            int i17 = (((charAt2 & 1023) << 10) | (c9 & 1023)) + 0;
                            C E05 = E0(4);
                            int i18 = E05.f2855c;
                            byte[] bArr4 = E05.f2853a;
                            bArr4[i18] = (byte) ((i17 >> 18) | 240);
                            bArr4[i18 + 1] = (byte) (((i17 >> 12) & 63) | 128);
                            bArr4[i18 + 2] = (byte) (((i17 >> 6) & 63) | 128);
                            bArr4[i18 + 3] = (byte) ((i17 & 63) | 128);
                            E05.f2855c = i18 + 4;
                            this.f2893b += 4;
                            i6 += 2;
                        }
                    }
                    i6++;
                }
            }
        } else {
            StringBuilder r7 = h.r(i9, "endIndex > string.length: ", " > ");
            r7.append(str.length());
            throw new IllegalArgumentException(r7.toString().toString());
        }
    }

    public final void N0(int i6) {
        if (i6 < 128) {
            H0(i6);
        } else if (i6 < 2048) {
            C E02 = E0(2);
            int i9 = E02.f2855c;
            byte[] bArr = E02.f2853a;
            bArr[i9] = (byte) ((i6 >> 6) | 192);
            bArr[i9 + 1] = (byte) ((i6 & 63) | 128);
            E02.f2855c = i9 + 2;
            this.f2893b += 2;
        } else if (55296 <= i6 && i6 < 57344) {
            H0(63);
        } else if (i6 < 65536) {
            C E03 = E0(3);
            int i10 = E03.f2855c;
            byte[] bArr2 = E03.f2853a;
            bArr2[i10] = (byte) ((i6 >> 12) | 224);
            bArr2[i10 + 1] = (byte) (((i6 >> 6) & 63) | 128);
            bArr2[i10 + 2] = (byte) ((i6 & 63) | 128);
            E03.f2855c = i10 + 3;
            this.f2893b += 3;
        } else if (i6 <= 1114111) {
            C E04 = E0(4);
            int i11 = E04.f2855c;
            byte[] bArr3 = E04.f2853a;
            bArr3[i11] = (byte) ((i6 >> 18) | 240);
            bArr3[i11 + 1] = (byte) (((i6 >> 12) & 63) | 128);
            bArr3[i11 + 2] = (byte) (((i6 >> 6) & 63) | 128);
            bArr3[i11 + 3] = (byte) ((i6 & 63) | 128);
            E04.f2855c = i11 + 4;
            this.f2893b += 4;
        } else {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(c.r(i6)));
        }
    }

    public final long O(G g5) {
        k.f(g5, "source");
        long j = 0;
        while (true) {
            long h5 = g5.h(this, 8192);
            if (h5 == -1) {
                return j;
            }
            j += h5;
        }
    }

    public final byte[] P() {
        return s0(this.f2893b);
    }

    public final long R(C0109i iVar) {
        long j = this.f2893b;
        if (j > 0) {
            iVar.U(this, j);
        }
        return j;
    }

    public final /* bridge */ /* synthetic */ C0110j S(int i6) {
        H0(i6);
        return this;
    }

    public final void U(C0109i iVar, long j) {
        C c9;
        C c10;
        int i6;
        k.f(iVar, "source");
        if (iVar != this) {
            c.d(iVar.f2893b, 0, j);
            while (j > 0) {
                C c11 = iVar.f2892a;
                k.c(c11);
                int i9 = c11.f2855c;
                C c12 = iVar.f2892a;
                k.c(c12);
                int i10 = 0;
                if (j < ((long) (i9 - c12.f2854b))) {
                    C c13 = this.f2892a;
                    if (c13 != null) {
                        c9 = c13.f2859g;
                    } else {
                        c9 = null;
                    }
                    if (c9 != null && c9.f2857e) {
                        long j5 = ((long) c9.f2855c) + j;
                        if (c9.f2856d) {
                            i6 = 0;
                        } else {
                            i6 = c9.f2854b;
                        }
                        if (j5 - ((long) i6) <= 8192) {
                            C c14 = iVar.f2892a;
                            k.c(c14);
                            c14.d(c9, (int) j);
                            iVar.f2893b -= j;
                            this.f2893b += j;
                            return;
                        }
                    }
                    C c15 = iVar.f2892a;
                    k.c(c15);
                    int i11 = (int) j;
                    if (i11 <= 0 || i11 > c15.f2855c - c15.f2854b) {
                        throw new IllegalArgumentException("byteCount out of range");
                    }
                    if (i11 >= 1024) {
                        c10 = c15.c();
                    } else {
                        c10 = D.b();
                        int i12 = c15.f2854b;
                        m.a0(c15.f2853a, 0, c10.f2853a, i12, i12 + i11);
                    }
                    c10.f2855c = c10.f2854b + i11;
                    c15.f2854b += i11;
                    C c16 = c15.f2859g;
                    k.c(c16);
                    c16.b(c10);
                    iVar.f2892a = c10;
                }
                C c17 = iVar.f2892a;
                k.c(c17);
                long j9 = (long) (c17.f2855c - c17.f2854b);
                iVar.f2892a = c17.a();
                C c18 = this.f2892a;
                if (c18 == null) {
                    this.f2892a = c17;
                    c17.f2859g = c17;
                    c17.f2858f = c17;
                } else {
                    C c19 = c18.f2859g;
                    k.c(c19);
                    c19.b(c17);
                    C c20 = c17.f2859g;
                    if (c20 != c17) {
                        k.c(c20);
                        if (c20.f2857e) {
                            int i13 = c17.f2855c - c17.f2854b;
                            C c21 = c17.f2859g;
                            k.c(c21);
                            int i14 = 8192 - c21.f2855c;
                            C c22 = c17.f2859g;
                            k.c(c22);
                            if (!c22.f2856d) {
                                C c23 = c17.f2859g;
                                k.c(c23);
                                i10 = c23.f2854b;
                            }
                            if (i13 <= i14 + i10) {
                                C c24 = c17.f2859g;
                                k.c(c24);
                                c17.d(c24, i13);
                                c17.a();
                                D.a(c17);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact");
                    }
                }
                iVar.f2893b -= j9;
                this.f2893b += j9;
                j -= j9;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public final /* bridge */ /* synthetic */ C0110j V(l lVar) {
        F0(lVar);
        return this;
    }

    public final C0110j W(byte[] bArr) {
        k.f(bArr, "source");
        G0(bArr, 0, bArr.length);
        return this;
    }

    public final int X(x xVar) {
        k.f(xVar, "options");
        int d9 = a.d(this, xVar, false);
        if (d9 == -1) {
            return -1;
        }
        C0((long) xVar.f2922a[d9].d());
        return d9;
    }

    public final void b() {
        C0(this.f2893b);
    }

    public final /* bridge */ /* synthetic */ C0110j c0(byte[] bArr, int i6) {
        G0(bArr, 0, i6);
        return this;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [I8.i, java.lang.Object] */
    /* renamed from: e */
    public final C0109i clone() {
        ? obj = new Object();
        if (this.f2893b != 0) {
            C c9 = this.f2892a;
            k.c(c9);
            C c10 = c9.c();
            obj.f2892a = c10;
            c10.f2859g = c10;
            c10.f2858f = c10;
            for (C c11 = c9.f2858f; c11 != c9; c11 = c11.f2858f) {
                C c12 = c10.f2859g;
                k.c(c12);
                k.c(c11);
                c12.b(c11.c());
            }
            obj.f2893b = this.f2893b;
        }
        return obj;
    }

    /* JADX WARNING: type inference failed for: r19v0, types: [java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            if (r0 != r1) goto L_0x0009
        L_0x0006:
            r2 = 1
            goto L_0x0078
        L_0x0009:
            boolean r3 = r1 instanceof I8.C0109i
            if (r3 != 0) goto L_0x0010
        L_0x000d:
            r2 = 0
            goto L_0x0078
        L_0x0010:
            long r5 = r0.f2893b
            I8.i r1 = (I8.C0109i) r1
            long r7 = r1.f2893b
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x001b
            goto L_0x000d
        L_0x001b:
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0022
            goto L_0x0006
        L_0x0022:
            I8.C r3 = r0.f2892a
            kotlin.jvm.internal.k.c(r3)
            I8.C r1 = r1.f2892a
            kotlin.jvm.internal.k.c(r1)
            int r5 = r3.f2854b
            int r6 = r1.f2854b
            r9 = r7
        L_0x0031:
            long r11 = r0.f2893b
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x0006
            int r11 = r3.f2855c
            int r11 = r11 - r5
            int r12 = r1.f2855c
            int r12 = r12 - r6
            int r11 = java.lang.Math.min(r11, r12)
            long r11 = (long) r11
            r13 = r7
        L_0x0043:
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L_0x005d
            int r15 = r5 + 1
            byte[] r2 = r3.f2853a
            byte r2 = r2[r5]
            int r5 = r6 + 1
            byte[] r4 = r1.f2853a
            byte r4 = r4[r6]
            if (r2 == r4) goto L_0x0056
            goto L_0x000d
        L_0x0056:
            r16 = 1
            long r13 = r13 + r16
            r6 = r5
            r5 = r15
            goto L_0x0043
        L_0x005d:
            int r2 = r3.f2855c
            if (r5 != r2) goto L_0x006a
            I8.C r2 = r3.f2858f
            kotlin.jvm.internal.k.c(r2)
            int r3 = r2.f2854b
            r5 = r3
            r3 = r2
        L_0x006a:
            int r2 = r1.f2855c
            if (r6 != r2) goto L_0x0076
            I8.C r1 = r1.f2858f
            kotlin.jvm.internal.k.c(r1)
            int r2 = r1.f2854b
            r6 = r2
        L_0x0076:
            long r9 = r9 + r11
            goto L_0x0031
        L_0x0078:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.C0109i.equals(java.lang.Object):boolean");
    }

    public final /* bridge */ /* synthetic */ C0110j f0(String str) {
        L0(str);
        return this;
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        if (j >= 0) {
            long j5 = this.f2893b;
            if (j5 == 0) {
                return -1;
            }
            if (j > j5) {
                j = j5;
            }
            iVar.U(this, j);
            return j;
        }
        throw new IllegalArgumentException(A1.c.h(j, "byteCount < 0: ").toString());
    }

    public final /* bridge */ /* synthetic */ C0110j h0(long j) {
        I0(j);
        return this;
    }

    public final int hashCode() {
        C c9 = this.f2892a;
        if (c9 == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i9 = c9.f2855c;
            for (int i10 = c9.f2854b; i10 < i9; i10++) {
                i6 = (i6 * 31) + c9.f2853a[i10];
            }
            c9 = c9.f2858f;
            k.c(c9);
        } while (c9 != this.f2892a);
        return i6;
    }

    public final boolean isOpen() {
        return true;
    }

    public final OutputStream k0() {
        return new C0108h(this, 0);
    }

    public final String l0(Charset charset) {
        k.f(charset, "charset");
        return z0(this.f2893b, charset);
    }

    public final InputStream m0() {
        return new C0107g(this, 0);
    }

    public final long n() {
        long j = this.f2893b;
        if (j == 0) {
            return 0;
        }
        C c9 = this.f2892a;
        k.c(c9);
        C c10 = c9.f2859g;
        k.c(c10);
        int i6 = c10.f2855c;
        if (i6 < 8192 && c10.f2857e) {
            j -= (long) (i6 - c10.f2854b);
        }
        return j;
    }

    public final void o(C0109i iVar, long j, long j5) {
        k.f(iVar, "out");
        c.d(this.f2893b, j, j5);
        if (j5 != 0) {
            iVar.f2893b += j5;
            C c9 = this.f2892a;
            while (true) {
                k.c(c9);
                long j9 = (long) (c9.f2855c - c9.f2854b);
                if (j < j9) {
                    break;
                }
                j -= j9;
                c9 = c9.f2858f;
            }
            while (j5 > 0) {
                k.c(c9);
                C c10 = c9.c();
                int i6 = c10.f2854b + ((int) j);
                c10.f2854b = i6;
                c10.f2855c = Math.min(i6 + ((int) j5), c10.f2855c);
                C c11 = iVar.f2892a;
                if (c11 == null) {
                    c10.f2859g = c10;
                    c10.f2858f = c10;
                    iVar.f2892a = c10;
                } else {
                    C c12 = c11.f2859g;
                    k.c(c12);
                    c12.b(c10);
                }
                j5 -= (long) (c10.f2855c - c10.f2854b);
                c9 = c9.f2858f;
                j = 0;
            }
        }
    }

    public final boolean p() {
        if (this.f2893b == 0) {
            return true;
        }
        return false;
    }

    public final boolean p0(long j, l lVar, int i6) {
        k.f(lVar, "bytes");
        if (i6 < 0 || j < 0 || ((long) i6) + j > this.f2893b || i6 > lVar.f2895a.length) {
            return false;
        }
        if (i6 != 0) {
            if (a.a(this, lVar, j, j + 1, i6) != -1) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int q0(byte[] bArr, int i6, int i9) {
        c.d((long) bArr.length, (long) i6, (long) i9);
        C c9 = this.f2892a;
        if (c9 == null) {
            return -1;
        }
        int min = Math.min(i9, c9.f2855c - c9.f2854b);
        int i10 = c9.f2854b;
        m.a0(c9.f2853a, i6, bArr, i10, i10 + min);
        int i11 = c9.f2854b + min;
        c9.f2854b = i11;
        this.f2893b -= (long) min;
        if (i11 == c9.f2855c) {
            this.f2892a = c9.a();
            D.a(c9);
        }
        return min;
    }

    public final byte r0() {
        if (this.f2893b != 0) {
            C c9 = this.f2892a;
            k.c(c9);
            int i6 = c9.f2854b;
            int i9 = c9.f2855c;
            int i10 = i6 + 1;
            byte b9 = c9.f2853a[i6];
            this.f2893b--;
            if (i10 == i9) {
                this.f2892a = c9.a();
                D.a(c9);
            } else {
                c9.f2854b = i10;
            }
            return b9;
        }
        throw new EOFException();
    }

    public final int read(ByteBuffer byteBuffer) {
        k.f(byteBuffer, "sink");
        C c9 = this.f2892a;
        if (c9 == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), c9.f2855c - c9.f2854b);
        byteBuffer.put(c9.f2853a, c9.f2854b, min);
        int i6 = c9.f2854b + min;
        c9.f2854b = i6;
        this.f2893b -= (long) min;
        if (i6 == c9.f2855c) {
            this.f2892a = c9.a();
            D.a(c9);
        }
        return min;
    }

    public final byte[] s0(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(A1.c.h(j, "byteCount: ").toString());
        } else if (this.f2893b >= j) {
            int i6 = (int) j;
            byte[] bArr = new byte[i6];
            int i9 = 0;
            while (i9 < i6) {
                int q02 = q0(bArr, i9, i6 - i9);
                if (q02 != -1) {
                    i9 += q02;
                } else {
                    throw new EOFException();
                }
            }
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    public final byte t(long j) {
        c.d(this.f2893b, j, 1);
        C c9 = this.f2892a;
        if (c9 != null) {
            long j5 = this.f2893b;
            if (j5 - j < j) {
                while (j5 > j) {
                    c9 = c9.f2859g;
                    k.c(c9);
                    j5 -= (long) (c9.f2855c - c9.f2854b);
                }
                return c9.f2853a[(int) ((((long) c9.f2854b) + j) - j5)];
            }
            long j9 = 0;
            while (true) {
                int i6 = c9.f2855c;
                int i9 = c9.f2854b;
                long j10 = ((long) (i6 - i9)) + j9;
                if (j10 <= j) {
                    c9 = c9.f2858f;
                    k.c(c9);
                    j9 = j10;
                } else {
                    return c9.f2853a[(int) ((((long) i9) + j) - j9)];
                }
            }
        } else {
            k.c((Object) null);
            throw null;
        }
    }

    public final l t0(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(A1.c.h(j, "byteCount: ").toString());
        } else if (this.f2893b < j) {
            throw new EOFException();
        } else if (j < 4096) {
            return new l(s0(j));
        } else {
            l D02 = D0((int) j);
            C0(j);
            return D02;
        }
    }

    public final String toString() {
        long j = this.f2893b;
        if (j <= 2147483647L) {
            return D0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f2893b).toString());
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0093, code lost:
        if (r2 == false) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0095, code lost:
        r13 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0096, code lost:
        if (r1 >= r13) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009c, code lost:
        if (r3 == 0) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009e, code lost:
        if (r2 == false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a0, code lost:
        r1 = "Expected a digit";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a3, code lost:
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a5, code lost:
        r1 = z.e.c(r1, " but was 0x");
        r1.append(com.bumptech.glide.c.q(t(0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00bf, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c5, code lost:
        throw new java.io.EOFException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c6, code lost:
        if (r2 == false) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        return -r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long u0() {
        /*
            r18 = this;
            r0 = r18
            long r1 = r0.f2893b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00cb
            r1 = 0
            r5 = -7
            r8 = r3
            r6 = r5
            r2 = 0
            r5 = 0
        L_0x0011:
            I8.C r10 = r0.f2892a
            kotlin.jvm.internal.k.c(r10)
            int r11 = r10.f2854b
            int r12 = r10.f2855c
        L_0x001a:
            r13 = 1
            if (r11 >= r12) goto L_0x0075
            byte[] r14 = r10.f2853a
            byte r14 = r14[r11]
            r15 = 48
            if (r14 < r15) goto L_0x0063
            r15 = 57
            if (r14 > r15) goto L_0x0063
            int r13 = 48 - r14
            r15 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r17 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r17 < 0) goto L_0x0043
            if (r17 != 0) goto L_0x003c
            long r3 = (long) r13
            int r17 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r17 >= 0) goto L_0x003c
            goto L_0x0043
        L_0x003c:
            r3 = 10
            long r8 = r8 * r3
            long r3 = (long) r13
            long r8 = r8 + r3
            goto L_0x006d
        L_0x0043:
            I8.i r1 = new I8.i
            r1.<init>()
            r1.I0(r8)
            r1.H0(r14)
            if (r2 != 0) goto L_0x0053
            r1.r0()
        L_0x0053:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r1 = r1.A0()
            java.lang.String r3 = "Number too large: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L_0x0063:
            r3 = 45
            if (r14 != r3) goto L_0x0074
            if (r1 != 0) goto L_0x0074
            r2 = 1
            long r6 = r6 - r2
            r2 = 1
        L_0x006d:
            int r11 = r11 + 1
            int r1 = r1 + 1
            r3 = 0
            goto L_0x001a
        L_0x0074:
            r5 = 1
        L_0x0075:
            if (r11 != r12) goto L_0x0081
            I8.C r3 = r10.a()
            r0.f2892a = r3
            I8.D.a(r10)
            goto L_0x0083
        L_0x0081:
            r10.f2854b = r11
        L_0x0083:
            if (r5 != 0) goto L_0x008d
            I8.C r3 = r0.f2892a
            if (r3 != 0) goto L_0x008a
            goto L_0x008d
        L_0x008a:
            r3 = 0
            goto L_0x0011
        L_0x008d:
            long r3 = r0.f2893b
            long r5 = (long) r1
            long r3 = r3 - r5
            r0.f2893b = r3
            if (r2 == 0) goto L_0x0096
            r13 = 2
        L_0x0096:
            if (r1 >= r13) goto L_0x00c6
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x00c0
            if (r2 == 0) goto L_0x00a3
            java.lang.String r1 = "Expected a digit"
            goto L_0x00a5
        L_0x00a3:
            java.lang.String r1 = "Expected a digit or '-'"
        L_0x00a5:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r3 = " but was 0x"
            java.lang.StringBuilder r1 = z.e.c(r1, r3)
            byte r3 = r0.t(r5)
            java.lang.String r3 = com.bumptech.glide.c.q(r3)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x00c0:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L_0x00c6:
            if (r2 == 0) goto L_0x00c9
            goto L_0x00ca
        L_0x00c9:
            long r8 = -r8
        L_0x00ca:
            return r8
        L_0x00cb:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.C0109i.u0():long");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0079, code lost:
        if (r7 != r8) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007b, code lost:
        r14.f2892a = r6.a();
        I8.D.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0085, code lost:
        r6.f2854b = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0087, code lost:
        if (r1 != false) goto L_0x008d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0069 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long v0() {
        /*
            r14 = this;
            long r0 = r14.f2893b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0094
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            I8.C r6 = r14.f2892a
            kotlin.jvm.internal.k.c(r6)
            int r7 = r6.f2854b
            int r8 = r6.f2855c
        L_0x0014:
            if (r7 >= r8) goto L_0x0079
            byte[] r9 = r6.f2853a
            byte r9 = r9[r7]
            r10 = 48
            if (r9 < r10) goto L_0x0025
            r10 = 57
            if (r9 > r10) goto L_0x0025
            int r10 = r9 + -48
            goto L_0x003a
        L_0x0025:
            r10 = 97
            if (r9 < r10) goto L_0x0030
            r10 = 102(0x66, float:1.43E-43)
            if (r9 > r10) goto L_0x0030
            int r10 = r9 + -87
            goto L_0x003a
        L_0x0030:
            r10 = 65
            if (r9 < r10) goto L_0x0065
            r10 = 70
            if (r9 > r10) goto L_0x0065
            int r10 = r9 + -55
        L_0x003a:
            r11 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r11 = r11 & r4
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x004a
            r9 = 4
            long r4 = r4 << r9
            long r9 = (long) r10
            long r4 = r4 | r9
            int r7 = r7 + 1
            int r0 = r0 + 1
            goto L_0x0014
        L_0x004a:
            I8.i r0 = new I8.i
            r0.<init>()
            r0.J0(r4)
            r0.H0(r9)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.A0()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x0065:
            if (r0 == 0) goto L_0x0069
            r1 = 1
            goto L_0x0079
        L_0x0069:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = com.bumptech.glide.c.q(r9)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0079:
            if (r7 != r8) goto L_0x0085
            I8.C r7 = r6.a()
            r14.f2892a = r7
            I8.D.a(r6)
            goto L_0x0087
        L_0x0085:
            r6.f2854b = r7
        L_0x0087:
            if (r1 != 0) goto L_0x008d
            I8.C r6 = r14.f2892a
            if (r6 != 0) goto L_0x000b
        L_0x008d:
            long r1 = r14.f2893b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.f2893b = r1
            return r4
        L_0x0094:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.C0109i.v0():long");
    }

    public final long w(l lVar) {
        k.f(lVar, "targetBytes");
        return y(lVar, 0);
    }

    public final int w0() {
        if (this.f2893b >= 4) {
            C c9 = this.f2892a;
            k.c(c9);
            int i6 = c9.f2854b;
            int i9 = c9.f2855c;
            if (((long) (i9 - i6)) < 4) {
                return ((r0() & 255) << 24) | ((r0() & 255) << 16) | ((r0() & 255) << 8) | (r0() & 255);
            }
            byte[] bArr = c9.f2853a;
            byte b9 = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24);
            int i10 = i6 + 3;
            int i11 = i6 + 4;
            byte b10 = b9 | ((bArr[i6 + 2] & 255) << 8) | (bArr[i10] & 255);
            this.f2893b -= 4;
            if (i11 == i9) {
                this.f2892a = c9.a();
                D.a(c9);
            } else {
                c9.f2854b = i11;
            }
            return b10;
        }
        throw new EOFException();
    }

    public final int write(ByteBuffer byteBuffer) {
        k.f(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i6 = remaining;
        while (i6 > 0) {
            C E02 = E0(1);
            int min = Math.min(i6, 8192 - E02.f2855c);
            byteBuffer.get(E02.f2853a, E02.f2855c, min);
            i6 -= min;
            E02.f2855c += min;
        }
        this.f2893b += (long) remaining;
        return remaining;
    }

    public final short x0() {
        if (this.f2893b >= 2) {
            C c9 = this.f2892a;
            k.c(c9);
            int i6 = c9.f2854b;
            int i9 = c9.f2855c;
            if (i9 - i6 < 2) {
                return (short) (((r0() & 255) << 8) | (r0() & 255));
            }
            int i10 = i6 + 1;
            byte[] bArr = c9.f2853a;
            int i11 = i6 + 2;
            byte b9 = (bArr[i10] & 255) | ((bArr[i6] & 255) << 8);
            this.f2893b -= 2;
            if (i11 == i9) {
                this.f2892a = c9.a();
                D.a(c9);
            } else {
                c9.f2854b = i11;
            }
            return (short) b9;
        }
        throw new EOFException();
    }

    public final long y(l lVar, long j) {
        int i6;
        int i9;
        int i10;
        int i11;
        l lVar2 = lVar;
        long j5 = j;
        k.f(lVar2, "targetBytes");
        long j9 = 0;
        if (j5 >= 0) {
            C c9 = this.f2892a;
            if (c9 == null) {
                return -1;
            }
            long j10 = this.f2893b;
            byte[] bArr = lVar2.f2895a;
            if (j10 - j5 < j5) {
                while (j10 > j5) {
                    c9 = c9.f2859g;
                    k.c(c9);
                    j10 -= (long) (c9.f2855c - c9.f2854b);
                }
                if (bArr.length == 2) {
                    byte b9 = bArr[0];
                    byte b10 = bArr[1];
                    while (j10 < this.f2893b) {
                        i10 = (int) ((((long) c9.f2854b) + j5) - j10);
                        int i12 = c9.f2855c;
                        while (i10 < i12) {
                            byte b11 = c9.f2853a[i10];
                            if (b11 == b9 || b11 == b10) {
                                i11 = c9.f2854b;
                            } else {
                                i10++;
                            }
                        }
                        j10 += (long) (c9.f2855c - c9.f2854b);
                        c9 = c9.f2858f;
                        k.c(c9);
                        j5 = j10;
                    }
                    return -1;
                }
                while (j10 < this.f2893b) {
                    int i13 = (int) ((((long) c9.f2854b) + j5) - j10);
                    int i14 = c9.f2855c;
                    while (i10 < i14) {
                        byte b12 = c9.f2853a[i10];
                        int length = bArr.length;
                        int i15 = 0;
                        while (i15 < length) {
                            if (b12 == bArr[i15]) {
                                i11 = c9.f2854b;
                            } else {
                                i15++;
                            }
                        }
                        i13 = i10 + 1;
                    }
                    j10 += (long) (c9.f2855c - c9.f2854b);
                    c9 = c9.f2858f;
                    k.c(c9);
                    j5 = j10;
                }
                return -1;
                return ((long) (i10 - i11)) + j10;
            }
            while (true) {
                long j11 = ((long) (c9.f2855c - c9.f2854b)) + j9;
                if (j11 > j5) {
                    break;
                }
                c9 = c9.f2858f;
                k.c(c9);
                j9 = j11;
            }
            if (bArr.length == 2) {
                byte b13 = bArr[0];
                byte b14 = bArr[1];
                while (j9 < this.f2893b) {
                    i6 = (int) ((((long) c9.f2854b) + j5) - j9);
                    int i16 = c9.f2855c;
                    while (i6 < i16) {
                        byte b15 = c9.f2853a[i6];
                        if (b15 == b13 || b15 == b14) {
                            i9 = c9.f2854b;
                        } else {
                            i6++;
                        }
                    }
                    j9 += (long) (c9.f2855c - c9.f2854b);
                    c9 = c9.f2858f;
                    k.c(c9);
                    j5 = j9;
                }
                return -1;
            }
            while (j9 < this.f2893b) {
                int i17 = (int) ((((long) c9.f2854b) + j5) - j9);
                int i18 = c9.f2855c;
                while (i6 < i18) {
                    byte b16 = c9.f2853a[i6];
                    int length2 = bArr.length;
                    int i19 = 0;
                    while (i19 < length2) {
                        if (b16 == bArr[i19]) {
                            i9 = c9.f2854b;
                        } else {
                            i19++;
                        }
                    }
                    i17 = i6 + 1;
                }
                j9 += (long) (c9.f2855c - c9.f2854b);
                c9 = c9.f2858f;
                k.c(c9);
                j5 = j9;
            }
            return -1;
            return ((long) (i6 - i9)) + j9;
        }
        throw new IllegalArgumentException(A1.c.h(j5, "fromIndex < 0: ").toString());
    }

    public final short y0() {
        short x02 = x0();
        return (short) (((x02 & 255) << 8) | ((65280 & x02) >>> 8));
    }

    public final String z0(long j, Charset charset) {
        k.f(charset, "charset");
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(A1.c.h(j, "byteCount: ").toString());
        } else if (this.f2893b < j) {
            throw new EOFException();
        } else if (i6 == 0) {
            return "";
        } else {
            C c9 = this.f2892a;
            k.c(c9);
            int i9 = c9.f2854b;
            if (((long) i9) + j > ((long) c9.f2855c)) {
                return new String(s0(j), charset);
            }
            int i10 = (int) j;
            String str = new String(c9.f2853a, i9, i10, charset);
            int i11 = c9.f2854b + i10;
            c9.f2854b = i11;
            this.f2893b -= j;
            if (i11 == c9.f2855c) {
                this.f2892a = c9.a();
                D.a(c9);
            }
            return str;
        }
    }

    public final C0109i F() {
        return this;
    }

    public final void close() {
    }

    public final void flush() {
    }
}
