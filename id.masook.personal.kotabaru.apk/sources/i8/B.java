package I8;

import A1.c;
import J8.a;
import d8.C0857a;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.k;

public final class B implements k {

    /* renamed from: a  reason: collision with root package name */
    public final G f2850a;

    /* renamed from: b  reason: collision with root package name */
    public final C0109i f2851b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public boolean f2852c;

    /* JADX WARNING: type inference failed for: r2v1, types: [I8.i, java.lang.Object] */
    public B(G g5) {
        k.f(g5, "source");
        this.f2850a = g5;
    }

    public final C0109i F() {
        return this.f2851b;
    }

    public final I G() {
        return this.f2850a.G();
    }

    public final l J() {
        G g5 = this.f2850a;
        C0109i iVar = this.f2851b;
        iVar.O(g5);
        return iVar.t0(iVar.f2893b);
    }

    public final boolean L(long j) {
        C0109i iVar;
        if (j < 0) {
            throw new IllegalArgumentException(c.h(j, "byteCount < 0: ").toString());
        } else if (!this.f2852c) {
            do {
                iVar = this.f2851b;
                if (iVar.f2893b >= j) {
                    return true;
                }
            } while (this.f2850a.h(iVar, 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final byte[] P() {
        G g5 = this.f2850a;
        C0109i iVar = this.f2851b;
        iVar.O(g5);
        return iVar.s0(iVar.f2893b);
    }

    public final long R(C0109i iVar) {
        C0109i iVar2;
        long j = 0;
        while (true) {
            iVar2 = this.f2851b;
            if (this.f2850a.h(iVar2, 8192) == -1) {
                break;
            }
            long n5 = iVar2.n();
            if (n5 > 0) {
                j += n5;
                iVar.U(iVar2, n5);
            }
        }
        long j5 = iVar2.f2893b;
        if (j5 <= 0) {
            return j;
        }
        long j9 = j + j5;
        iVar.U(iVar2, j5);
        return j9;
    }

    public final int X(x xVar) {
        k.f(xVar, "options");
        if (!this.f2852c) {
            while (true) {
                C0109i iVar = this.f2851b;
                int d9 = a.d(iVar, xVar, true);
                if (d9 == -2) {
                    if (this.f2850a.h(iVar, 8192) == -1) {
                        break;
                    }
                } else if (d9 != -1) {
                    iVar.C0((long) xVar.f2922a[d9].d());
                    return d9;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    public final boolean b() {
        if (!this.f2852c) {
            C0109i iVar = this.f2851b;
            if (!iVar.p() || this.f2850a.h(iVar, 8192) != -1) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0136, code lost:
        throw new java.lang.IllegalArgumentException(("size=" + r8.f2893b + " fromIndex=" + r4 + " toIndex=" + r2).toString());
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00e9 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long c(byte r22, long r23, long r25) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r25
            boolean r4 = r0.f2852c
            if (r4 != 0) goto L_0x014c
            r4 = 0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x013b
        L_0x0010:
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 >= 0) goto L_0x0137
            I8.i r8 = r0.f2851b
            r8.getClass()
            r9 = 0
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x010b
            int r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r11 > 0) goto L_0x010b
            long r11 = r8.f2893b
            int r13 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r13 <= 0) goto L_0x002b
            r13 = r11
            goto L_0x002c
        L_0x002b:
            r13 = r2
        L_0x002c:
            int r17 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r17 != 0) goto L_0x0038
        L_0x0030:
            r19 = r4
        L_0x0032:
            r2 = -1
            r15 = -1
            goto L_0x00e5
        L_0x0038:
            I8.C r9 = r8.f2892a
            if (r9 != 0) goto L_0x003d
            goto L_0x0030
        L_0x003d:
            long r17 = r11 - r4
            int r10 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r10 >= 0) goto L_0x0096
        L_0x0043:
            int r10 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x0054
            I8.C r9 = r9.f2859g
            kotlin.jvm.internal.k.c(r9)
            int r10 = r9.f2855c
            int r15 = r9.f2854b
            int r10 = r10 - r15
            long r6 = (long) r10
            long r11 = r11 - r6
            goto L_0x0043
        L_0x0054:
            r6 = r4
        L_0x0055:
            int r10 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r10 >= 0) goto L_0x0030
            int r10 = r9.f2855c
            long r2 = (long) r10
            int r10 = r9.f2854b
            r19 = r4
            long r4 = (long) r10
            long r4 = r4 + r13
            long r4 = r4 - r11
            long r2 = java.lang.Math.min(r2, r4)
            int r3 = (int) r2
            int r2 = r9.f2854b
            long r4 = (long) r2
            long r4 = r4 + r6
            long r4 = r4 - r11
            int r2 = (int) r4
        L_0x006e:
            if (r2 >= r3) goto L_0x0083
            byte[] r4 = r9.f2853a
            byte r4 = r4[r2]
            if (r4 != r1) goto L_0x0080
            int r3 = r9.f2854b
            int r2 = r2 - r3
            long r2 = (long) r2
            long r2 = r2 + r11
        L_0x007b:
            r15 = r2
            r2 = -1
            goto L_0x00e5
        L_0x0080:
            int r2 = r2 + 1
            goto L_0x006e
        L_0x0083:
            int r2 = r9.f2855c
            int r3 = r9.f2854b
            int r2 = r2 - r3
            long r2 = (long) r2
            long r6 = r11 + r2
            I8.C r9 = r9.f2858f
            kotlin.jvm.internal.k.c(r9)
            r2 = r25
            r11 = r6
            r4 = r19
            goto L_0x0055
        L_0x0096:
            r19 = r4
            r2 = r9
            r9 = 0
        L_0x009b:
            int r3 = r2.f2855c
            int r4 = r2.f2854b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r9
            int r5 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r5 > 0) goto L_0x00ad
            I8.C r2 = r2.f2858f
            kotlin.jvm.internal.k.c(r2)
            r9 = r3
            goto L_0x009b
        L_0x00ad:
            r3 = r19
        L_0x00af:
            int r5 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r5 >= 0) goto L_0x0032
            int r5 = r2.f2855c
            long r5 = (long) r5
            int r7 = r2.f2854b
            long r11 = (long) r7
            long r11 = r11 + r13
            long r11 = r11 - r9
            long r5 = java.lang.Math.min(r5, r11)
            int r6 = (int) r5
            int r5 = r2.f2854b
            long r11 = (long) r5
            long r11 = r11 + r3
            long r11 = r11 - r9
            int r3 = (int) r11
        L_0x00c6:
            if (r3 >= r6) goto L_0x00d7
            byte[] r4 = r2.f2853a
            byte r4 = r4[r3]
            if (r4 != r1) goto L_0x00d4
            int r2 = r2.f2854b
            int r3 = r3 - r2
            long r2 = (long) r3
            long r2 = r2 + r9
            goto L_0x007b
        L_0x00d4:
            int r3 = r3 + 1
            goto L_0x00c6
        L_0x00d7:
            int r3 = r2.f2855c
            int r4 = r2.f2854b
            int r3 = r3 - r4
            long r3 = (long) r3
            long r3 = r3 + r9
            I8.C r2 = r2.f2858f
            kotlin.jvm.internal.k.c(r2)
            r9 = r3
            goto L_0x00af
        L_0x00e5:
            int r4 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00eb
            r6 = r15
            goto L_0x013a
        L_0x00eb:
            long r4 = r8.f2893b
            r6 = r25
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L_0x0109
            I8.G r9 = r0.f2850a
            r10 = 8192(0x2000, double:4.0474E-320)
            long r8 = r9.h(r8, r10)
            int r10 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r10 != 0) goto L_0x0100
            goto L_0x0109
        L_0x0100:
            r9 = r19
            long r4 = java.lang.Math.max(r9, r4)
            r2 = r6
            goto L_0x0010
        L_0x0109:
            r6 = r2
            goto L_0x013a
        L_0x010b:
            r6 = r2
            r9 = r4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "size="
            r1.<init>(r2)
            long r2 = r8.f2893b
            r1.append(r2)
            java.lang.String r2 = " fromIndex="
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = " toIndex="
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x0137:
            r2 = -1
            goto L_0x0109
        L_0x013a:
            return r6
        L_0x013b:
            r6 = r2
            java.lang.String r1 = "fromIndex=0 toIndex="
            java.lang.String r1 = A1.c.h(r6, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x014c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.B.c(byte, long, long):long");
    }

    public final void close() {
        if (!this.f2852c) {
            this.f2852c = true;
            this.f2850a.close();
            this.f2851b.b();
        }
    }

    public final long d(l lVar) {
        k.f(lVar, "targetBytes");
        if (!this.f2852c) {
            long j = 0;
            while (true) {
                C0109i iVar = this.f2851b;
                long y8 = iVar.y(lVar, j);
                if (y8 != -1) {
                    return y8;
                }
                long j5 = iVar.f2893b;
                if (this.f2850a.h(iVar, 8192) == -1) {
                    return -1;
                }
                j = Math.max(j, j5);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final byte e() {
        n0(1);
        return this.f2851b.r0();
    }

    public final long h(C0109i iVar, long j) {
        k.f(iVar, "sink");
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 < 0) {
            throw new IllegalArgumentException(c.h(j, "byteCount < 0: ").toString());
        } else if (!this.f2852c) {
            C0109i iVar2 = this.f2851b;
            if (iVar2.f2893b == 0) {
                if (i6 == 0) {
                    return 0;
                }
                if (this.f2850a.h(iVar2, 8192) == -1) {
                    return -1;
                }
            }
            return iVar2.h(iVar, Math.min(j, iVar2.f2893b));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final boolean isOpen() {
        return !this.f2852c;
    }

    public final String l0(Charset charset) {
        k.f(charset, "charset");
        G g5 = this.f2850a;
        C0109i iVar = this.f2851b;
        iVar.O(g5);
        return iVar.l0(charset);
    }

    public final InputStream m0() {
        return new C0107g(this, 1);
    }

    public final l n(long j) {
        n0(j);
        return this.f2851b.t0(j);
    }

    public final void n0(long j) {
        if (!L(j)) {
            throw new EOFException();
        }
    }

    public final int p() {
        n0(4);
        return this.f2851b.w0();
    }

    public final void p0(long j) {
        if (!this.f2852c) {
            while (j > 0) {
                C0109i iVar = this.f2851b;
                if (iVar.f2893b == 0 && this.f2850a.h(iVar, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, iVar.f2893b);
                iVar.C0(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final int r() {
        n0(4);
        int w02 = this.f2851b.w0();
        return ((w02 & 255) << 24) | ((-16777216 & w02) >>> 24) | ((16711680 & w02) >>> 8) | ((65280 & w02) << 8);
    }

    public final int read(ByteBuffer byteBuffer) {
        k.f(byteBuffer, "sink");
        C0109i iVar = this.f2851b;
        if (iVar.f2893b == 0 && this.f2850a.h(iVar, 8192) == -1) {
            return -1;
        }
        return iVar.read(byteBuffer);
    }

    public final long t() {
        long j;
        n0(8);
        C0109i iVar = this.f2851b;
        if (iVar.f2893b >= 8) {
            C c9 = iVar.f2892a;
            k.c(c9);
            int i6 = c9.f2854b;
            int i9 = c9.f2855c;
            if (((long) (i9 - i6)) < 8) {
                j = ((((long) iVar.w0()) & 4294967295L) << 32) | (4294967295L & ((long) iVar.w0()));
            } else {
                byte[] bArr = c9.f2853a;
                long j5 = ((((long) bArr[i6]) & 255) << 56) | ((((long) bArr[i6 + 1]) & 255) << 48) | ((((long) bArr[i6 + 2]) & 255) << 40);
                int i10 = i6 + 7;
                int i11 = i6 + 8;
                long j9 = j5 | ((((long) bArr[i6 + 3]) & 255) << 32) | ((((long) bArr[i6 + 4]) & 255) << 24) | ((((long) bArr[i6 + 5]) & 255) << 16) | ((((long) bArr[i6 + 6]) & 255) << 8) | (((long) bArr[i10]) & 255);
                iVar.f2893b -= 8;
                if (i11 == i9) {
                    iVar.f2892a = c9.a();
                    D.a(c9);
                } else {
                    c9.f2854b = i11;
                }
                j = j9;
            }
            return ((j & 255) << 56) | ((-72057594037927936L & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
        }
        throw new EOFException();
    }

    public final String toString() {
        return "buffer(" + this.f2850a + ')';
    }

    public final short u() {
        n0(2);
        return this.f2851b.x0();
    }

    public final short w() {
        n0(2);
        return this.f2851b.y0();
    }

    public final String x(long j) {
        n0(j);
        C0109i iVar = this.f2851b;
        iVar.getClass();
        return iVar.z0(j, C0857a.f15772a);
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [I8.i, java.lang.Object] */
    public final String y(long j) {
        long j5;
        long j9 = j;
        if (j9 >= 0) {
            if (j9 == Long.MAX_VALUE) {
                j5 = Long.MAX_VALUE;
            } else {
                j5 = j9 + 1;
            }
            long c9 = c((byte) 10, 0, j5);
            C0109i iVar = this.f2851b;
            if (c9 != -1) {
                return a.c(iVar, c9);
            }
            if (j5 < Long.MAX_VALUE && L(j5) && iVar.t(j5 - 1) == 13 && L(1 + j5) && iVar.t(j5) == 10) {
                return a.c(iVar, j5);
            }
            ? obj = new Object();
            iVar.o(obj, 0, Math.min((long) 32, iVar.f2893b));
            throw new EOFException("\\n not found: limit=" + Math.min(iVar.f2893b, j9) + " content=" + obj.t0(obj.f2893b).e() + 8230);
        }
        throw new IllegalArgumentException(c.h(j9, "limit < 0: ").toString());
    }
}
