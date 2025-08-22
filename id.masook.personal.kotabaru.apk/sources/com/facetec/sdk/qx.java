package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.EOFException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

public final class qx implements qy, ra, Cloneable, ByteChannel {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char[] f12935a;

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f12936c = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: e  reason: collision with root package name */
    private static long f12937e;

    /* renamed from: b  reason: collision with root package name */
    long f12938b;

    /* renamed from: d  reason: collision with root package name */
    rj f12939d;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = r8 + 107
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L_0x0017
            r4 = r8
            r3 = 0
            r8 = r7
            goto L_0x002d
        L_0x0017:
            r3 = 0
        L_0x0018:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L_0x0026
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0026:
            byte r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x002d:
            int r7 = r7 + 1
            int r4 = -r4
            int r8 = r8 + r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qx.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        t();
    }

    public static void init$0() {
        $$a = new byte[]{71, -103, 78, 36};
        $$b = 5;
    }

    private String n(long j) {
        return e(j, rp.f13049a);
    }

    private static void r(int i6, char c9, int i9, Object[] objArr) {
        Class<Object> cls;
        int i10 = i6;
        gx gxVar = new gx();
        long[] jArr = new long[i10];
        gxVar.f11764b = 0;
        while (true) {
            int i11 = gxVar.f11764b;
            cls = Object.class;
            if (i11 >= i10) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(f12935a[i9 + i11])};
                Object c10 = jf.c(-1537301439);
                if (c10 == null) {
                    byte b9 = (byte) ($$b - 5);
                    byte b10 = (byte) b9;
                    c10 = jf.c(Color.green(0) + 24, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 854 - MotionEvent.axisFromString(""), 1959125103, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                }
                Long l5 = (Long) ((Method) c10).invoke((Object) null, objArr2);
                l5.longValue();
                long j = (long) i11;
                long j5 = f12937e;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c9);
                objArr3[2] = Long.valueOf(j5);
                objArr3[1] = Long.valueOf(j);
                objArr3[0] = l5;
                Object c11 = jf.c(-1648189374);
                if (c11 == null) {
                    int i12 = 24 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char defaultSize = (char) View.getDefaultSize(0, 0);
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1900;
                    int i13 = $$b;
                    byte b11 = (byte) (i13 - 5);
                    String $$c = $$c(b11, (byte) b11, (byte) i13);
                    Class cls2 = Long.TYPE;
                    c11 = jf.c(i12, defaultSize, keyRepeatTimeout, 1297736812, false, $$c, new Class[]{cls2, cls2, cls2, Integer.TYPE});
                }
                jArr[i11] = ((Long) ((Method) c11).invoke((Object) null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[1] = gxVar;
                objArr4[0] = gxVar;
                Object c12 = jf.c(-16574455);
                if (c12 == null) {
                    int i14 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24;
                    char c13 = (char) (44502 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)));
                    int i15 = 1663 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1));
                    byte b12 = (byte) ($$b - 5);
                    byte b13 = (byte) b12;
                    c12 = jf.c(i14, c13, i15, 798514215, false, $$c(b12, b13, (byte) (b13 | 9)), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr = new char[i10];
        gxVar.f11764b = 0;
        while (true) {
            int i16 = gxVar.f11764b;
            if (i16 < i10) {
                cArr[i16] = (char) ((int) jArr[i16]);
                Object[] objArr5 = new Object[2];
                objArr5[1] = gxVar;
                objArr5[0] = gxVar;
                Object c14 = jf.c(-16574455);
                if (c14 == null) {
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24;
                    char size = (char) (View.MeasureSpec.getSize(0) + 44502);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1662;
                    byte b14 = (byte) ($$b - 5);
                    byte b15 = (byte) b14;
                    c14 = jf.c(scrollBarFadeDuration, size, maximumFlingVelocity, 798514215, false, $$c(b14, b15, (byte) (b15 | 9)), new Class[]{cls, cls});
                }
                ((Method) c14).invoke((Object) null, objArr5);
            } else {
                objArr[0] = new String(cArr);
                return;
            }
        }
    }

    public static void t() {
        f12935a = new char[]{46696, 15084, 44906, 5070, 33808, 2213, 64825, 24965, 53789, 18219, 52167, 48222, 8389, 38197, 6581, 35342, 39438, 5778, 33539, 16291, 43050, 9415, 53594, 19958, 65134};
        f12937e = 4815662793524853389L;
    }

    public final long b() {
        long j = this.f12938b;
        if (j == 0) {
            return 0;
        }
        rj rjVar = this.f12939d.f13024g;
        int i6 = rjVar.f13022d;
        return (i6 >= 8192 || !rjVar.f13020b) ? j : j - ((long) (i6 - rjVar.f13021c));
    }

    public final qx c() {
        return this;
    }

    public final /* synthetic */ Object clone() {
        qx qxVar = new qx();
        if (this.f12938b == 0) {
            return qxVar;
        }
        rj e9 = this.f12939d.e();
        qxVar.f12939d = e9;
        e9.f13024g = e9;
        e9.j = e9;
        rj rjVar = this.f12939d;
        while (true) {
            rjVar = rjVar.j;
            if (rjVar != this.f12939d) {
                qxVar.f12939d.f13024g.a(rjVar.e());
            } else {
                qxVar.f12938b = this.f12938b;
                return qxVar;
            }
        }
    }

    public final void close() {
    }

    public final long e() {
        return this.f12938b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx)) {
            return false;
        }
        qx qxVar = (qx) obj;
        long j = this.f12938b;
        if (j != qxVar.f12938b) {
            return false;
        }
        long j5 = 0;
        if (j == 0) {
            return true;
        }
        rj rjVar = this.f12939d;
        rj rjVar2 = qxVar.f12939d;
        int i6 = rjVar.f13021c;
        int i9 = rjVar2.f13021c;
        while (j5 < this.f12938b) {
            long min = (long) Math.min(rjVar.f13022d - i6, rjVar2.f13022d - i9);
            int i10 = 0;
            while (((long) i10) < min) {
                int i11 = i6 + 1;
                int i12 = i9 + 1;
                if (rjVar.f13023e[i6] != rjVar2.f13023e[i9]) {
                    return false;
                }
                i10++;
                i6 = i11;
                i9 = i12;
            }
            if (i6 == rjVar.f13022d) {
                rjVar = rjVar.j;
                i6 = rjVar.f13021c;
            }
            if (i9 == rjVar2.f13022d) {
                rjVar2 = rjVar2.j;
                i9 = rjVar2.f13021c;
            }
            j5 += min;
        }
        return true;
    }

    public final byte f() {
        long j = this.f12938b;
        if (j != 0) {
            rj rjVar = this.f12939d;
            int i6 = rjVar.f13021c;
            int i9 = rjVar.f13022d;
            int i10 = i6 + 1;
            byte b9 = rjVar.f13023e[i6];
            this.f12938b = j - 1;
            if (i10 == i9) {
                this.f12939d = rjVar.d();
                ri.c(rjVar);
            } else {
                rjVar.f13021c = i10;
            }
            return b9;
        }
        throw new IllegalStateException("size == 0");
    }

    public final void flush() {
    }

    public final int hashCode() {
        rj rjVar = this.f12939d;
        if (rjVar == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i9 = rjVar.f13022d;
            for (int i10 = rjVar.f13021c; i10 < i9; i10++) {
                i6 = (i6 * 31) + rjVar.f13023e[i10];
            }
            rjVar = rjVar.j;
        } while (rjVar != this.f12939d);
        return i6;
    }

    public final short i() {
        long j = this.f12938b;
        if (j >= 2) {
            rj rjVar = this.f12939d;
            int i6 = rjVar.f13021c;
            int i9 = rjVar.f13022d;
            if (i9 - i6 < 2) {
                return (short) (((f() & 255) << 8) | (f() & 255));
            }
            byte[] bArr = rjVar.f13023e;
            int i10 = i6 + 1;
            int i11 = i6 + 2;
            byte b9 = (bArr[i10] & 255) | ((bArr[i6] & 255) << 8);
            this.f12938b = j - 2;
            if (i11 == i9) {
                this.f12939d = rjVar.d();
                ri.c(rjVar);
            } else {
                rjVar.f13021c = i11;
            }
            return (short) b9;
        }
        StringBuilder sb = new StringBuilder("size < 2: ");
        sb.append(this.f12938b);
        throw new IllegalStateException(sb.toString());
    }

    public final boolean isOpen() {
        return true;
    }

    public final String k() {
        return a(Long.MAX_VALUE);
    }

    public final String l() {
        try {
            return e(this.f12938b, rp.f13049a);
        } catch (EOFException e9) {
            throw new AssertionError(e9);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0088, code lost:
        if (r8 != r9) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008a, code lost:
        r15.f12939d = r6.d();
        com.facetec.sdk.ri.c(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0094, code lost:
        r6.f13021c = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0096, code lost:
        if (r1 != false) goto L_0x009c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0070 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long o() {
        /*
            r15 = this;
            long r0 = r15.f12938b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00a3
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            com.facetec.sdk.rj r6 = r15.f12939d
            byte[] r7 = r6.f13023e
            int r8 = r6.f13021c
            int r9 = r6.f13022d
        L_0x0013:
            if (r8 >= r9) goto L_0x0088
            byte r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + -48
            goto L_0x0037
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002d
            int r11 = r10 + -87
            goto L_0x0037
        L_0x002d:
            r11 = 65
            if (r10 < r11) goto L_0x006c
            r11 = 70
            if (r10 > r11) goto L_0x006c
            int r11 = r10 + -55
        L_0x0037:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x0047
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L_0x0013
        L_0x0047:
            com.facetec.sdk.qx r0 = new com.facetec.sdk.qx
            r0.<init>()
            com.facetec.sdk.qx r0 = r0.h(r4)
            com.facetec.sdk.qx r0 = r0.h((int) r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Number too large: "
            r2.<init>(r3)
            java.lang.String r0 = r0.l()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x006c:
            if (r0 == 0) goto L_0x0070
            r1 = 1
            goto L_0x0088
        L_0x0070:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0088:
            if (r8 != r9) goto L_0x0094
            com.facetec.sdk.rj r7 = r6.d()
            r15.f12939d = r7
            com.facetec.sdk.ri.c(r6)
            goto L_0x0096
        L_0x0094:
            r6.f13021c = r8
        L_0x0096:
            if (r1 != 0) goto L_0x009c
            com.facetec.sdk.rj r6 = r15.f12939d
            if (r6 != 0) goto L_0x000b
        L_0x009c:
            long r1 = r15.f12938b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.f12938b = r1
            return r4
        L_0x00a3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qx.o():long");
    }

    public final void p() {
        try {
            g(this.f12938b);
        } catch (EOFException e9) {
            throw new AssertionError(e9);
        }
    }

    public final /* bridge */ /* synthetic */ ra q() {
        return this;
    }

    public final int read(ByteBuffer byteBuffer) {
        rj rjVar = this.f12939d;
        if (rjVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), rjVar.f13022d - rjVar.f13021c);
        byteBuffer.put(rjVar.f13023e, rjVar.f13021c, min);
        int i6 = rjVar.f13021c + min;
        rjVar.f13021c = i6;
        this.f12938b -= (long) min;
        if (i6 == rjVar.f13022d) {
            this.f12939d = rjVar.d();
            ri.c(rjVar);
        }
        return min;
    }

    public final long s() {
        return d((byte) 0, 0, Long.MAX_VALUE);
    }

    public final String toString() {
        qz qzVar;
        long j = this.f12938b;
        if (j <= 2147483647L) {
            int i6 = (int) j;
            if (i6 == 0) {
                qzVar = qz.f12941d;
            } else {
                qzVar = new rm(this, i6);
            }
            return qzVar.toString();
        }
        StringBuilder sb = new StringBuilder("size > Integer.MAX_VALUE: ");
        sb.append(this.f12938b);
        throw new IllegalArgumentException(sb.toString());
    }

    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i6 = remaining;
            while (i6 > 0) {
                rj e9 = e(1);
                int min = Math.min(i6, 8192 - e9.f13022d);
                byteBuffer.get(e9.f13023e, e9.f13022d, min);
                i6 -= min;
                e9.f13022d += min;
            }
            this.f12938b += (long) remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    private String e(long j, Charset charset) {
        rp.d(this.f12938b, 0, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        } else if (j == 0) {
            return "";
        } else {
            rj rjVar = this.f12939d;
            int i6 = rjVar.f13021c;
            if (((long) i6) + j > ((long) rjVar.f13022d)) {
                return new String(i(j), charset);
            }
            String str = new String(rjVar.f13023e, i6, (int) j, charset);
            int i9 = (int) (((long) rjVar.f13021c) + j);
            rjVar.f13021c = i9;
            this.f12938b -= j;
            if (i9 == rjVar.f13022d) {
                this.f12939d = rjVar.d();
                ri.c(rjVar);
            }
            return str;
        }
    }

    public final boolean a() {
        return this.f12938b == 0;
    }

    public final int g() {
        long j = this.f12938b;
        if (j >= 4) {
            rj rjVar = this.f12939d;
            int i6 = rjVar.f13021c;
            int i9 = rjVar.f13022d;
            if (i9 - i6 < 4) {
                return ((f() & 255) << 24) | ((f() & 255) << 16) | ((f() & 255) << 8) | (f() & 255);
            }
            byte[] bArr = rjVar.f13023e;
            byte b9 = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24);
            int i10 = i6 + 3;
            int i11 = i6 + 4;
            byte b10 = (bArr[i10] & 255) | b9 | ((bArr[i6 + 2] & 255) << 8);
            this.f12938b = j - 4;
            if (i11 == i9) {
                this.f12939d = rjVar.d();
                ri.c(rjVar);
            } else {
                rjVar.f13021c = i11;
            }
            return b10;
        }
        StringBuilder sb = new StringBuilder("size < 4: ");
        sb.append(this.f12938b);
        throw new IllegalStateException(sb.toString());
    }

    public final int j() {
        return rp.e(g());
    }

    public final qz m() {
        return new qz(n());
    }

    public final byte[] n() {
        try {
            return i(this.f12938b);
        } catch (EOFException e9) {
            throw new AssertionError(e9);
        }
    }

    public final String a(long j) {
        if (j >= 0) {
            long j5 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j5 = j + 1;
            }
            long d9 = d((byte) 10, 0, j5);
            if (d9 != -1) {
                return e(d9);
            }
            if (j5 < e() && b(j5 - 1) == 13 && b(j5) == 10) {
                return e(j5);
            }
            qx qxVar = new qx();
            d(qxVar, 0, Math.min(32, e()));
            StringBuilder sb = new StringBuilder("\\n not found: limit=");
            sb.append(Math.min(e(), j));
            sb.append(" content=");
            sb.append(qxVar.m().c());
            sb.append(8230);
            throw new EOFException(sb.toString());
        }
        throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
    }

    public final qz c(long j) {
        return new qz(i(j));
    }

    public final void d(long j) {
        if (this.f12938b < j) {
            throw new EOFException();
        }
    }

    public final short h() {
        return rp.e(i());
    }

    /* renamed from: j */
    public final qx m(long j) {
        boolean z9;
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i6 == 0) {
            return h(48);
        }
        int i9 = 1;
        if (i6 < 0) {
            j = -j;
            if (j < 0) {
                return c("-9223372036854775808");
            }
            z9 = true;
        } else {
            z9 = false;
        }
        if (j >= 100000000) {
            i9 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i9 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i9 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i9 = 2;
        }
        if (z9) {
            i9++;
        }
        rj e9 = e(i9);
        byte[] bArr = e9.f13023e;
        int i10 = e9.f13022d + i9;
        while (j != 0) {
            i10--;
            bArr[i10] = f12936c[(int) (j % 10)];
            j /= 10;
        }
        if (z9) {
            bArr[i10 - 1] = Framer.STDIN_FRAME_PREFIX;
        }
        e9.f13022d += i9;
        this.f12938b += (long) i9;
        return this;
    }

    public final String c(Charset charset) {
        try {
            return e(this.f12938b, charset);
        } catch (EOFException e9) {
            throw new AssertionError(e9);
        }
    }

    public final qx d(qx qxVar, long j, long j5) {
        if (qxVar != null) {
            rp.d(this.f12938b, j, j5);
            if (j5 == 0) {
                return this;
            }
            qxVar.f12938b += j5;
            rj rjVar = this.f12939d;
            while (true) {
                int i6 = rjVar.f13022d;
                int i9 = rjVar.f13021c;
                if (j < ((long) (i6 - i9))) {
                    break;
                }
                j -= (long) (i6 - i9);
                rjVar = rjVar.j;
            }
            while (j5 > 0) {
                rj e9 = rjVar.e();
                int i10 = (int) (((long) e9.f13021c) + j);
                e9.f13021c = i10;
                e9.f13022d = Math.min(i10 + ((int) j5), e9.f13022d);
                rj rjVar2 = qxVar.f12939d;
                if (rjVar2 == null) {
                    e9.f13024g = e9;
                    e9.j = e9;
                    qxVar.f12939d = e9;
                } else {
                    rjVar2.f13024g.a(e9);
                }
                j5 -= (long) (e9.f13022d - e9.f13021c);
                rjVar = rjVar.j;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public final byte b(long j) {
        int i6;
        rp.d(this.f12938b, j, 1);
        long j5 = this.f12938b;
        if (j5 - j > j) {
            rj rjVar = this.f12939d;
            while (true) {
                int i9 = rjVar.f13022d;
                int i10 = rjVar.f13021c;
                long j9 = (long) (i9 - i10);
                if (j < j9) {
                    return rjVar.f13023e[i10 + ((int) j)];
                }
                j -= j9;
                rjVar = rjVar.j;
            }
        } else {
            long j10 = j - j5;
            rj rjVar2 = this.f12939d;
            do {
                rjVar2 = rjVar2.f13024g;
                int i11 = rjVar2.f13022d;
                i6 = rjVar2.f13021c;
                j10 += (long) (i11 - i6);
            } while (j10 < 0);
            return rjVar2.f13023e[i6 + ((int) j10)];
        }
    }

    /* renamed from: c */
    public final qx d(qz qzVar) {
        if (qzVar != null) {
            qzVar.e(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public final qx c(int i6) {
        if (i6 < 128) {
            h(i6);
        } else if (i6 < 2048) {
            h((i6 >> 6) | 192);
            h((i6 & 63) | 128);
        } else if (i6 < 65536) {
            if (i6 < 55296 || i6 > 57343) {
                h((i6 >> 12) | 224);
                h(((i6 >> 6) & 63) | 128);
                h((i6 & 63) | 128);
            } else {
                h(63);
            }
        } else if (i6 <= 1114111) {
            h((i6 >> 18) | 240);
            h(((i6 >> 12) & 63) | 128);
            h(((i6 >> 6) & 63) | 128);
            h((i6 & 63) | 128);
        } else {
            StringBuilder sb = new StringBuilder("Unexpected code point: ");
            sb.append(Integer.toHexString(i6));
            throw new IllegalArgumentException(sb.toString());
        }
        return this;
    }

    /* renamed from: f */
    public final qx h(long j) {
        if (j == 0) {
            return h(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        rj e9 = e(numberOfTrailingZeros);
        byte[] bArr = e9.f13023e;
        int i6 = e9.f13022d;
        for (int i9 = (i6 + numberOfTrailingZeros) - 1; i9 >= i6; i9--) {
            bArr[i9] = f12936c[(int) (15 & j)];
            j >>>= 4;
        }
        e9.f13022d += numberOfTrailingZeros;
        this.f12938b += (long) numberOfTrailingZeros;
        return this;
    }

    public final void a(byte[] bArr) {
        int i6 = 0;
        while (i6 < bArr.length) {
            int b9 = b(bArr, i6, bArr.length - i6);
            if (b9 != -1) {
                i6 += b9;
            } else {
                throw new EOFException();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int b(byte[] r18, int r19, int r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r20
            r5 = 2
            r6 = 3
            r7 = 4
            r8 = 5
            java.lang.String r9 = ""
            int r10 = r0.length
            long r11 = (long) r10
            r10 = r19
            long r13 = (long) r10
            long r3 = (long) r2
            r15 = r3
            com.facetec.sdk.rp.d(r11, r13, r15)
            com.facetec.sdk.rj r3 = r1.f12939d
            if (r3 != 0) goto L_0x001c
            r0 = -1
            return r0
        L_0x001c:
            int r4 = r3.f13022d
            int r11 = r3.f13021c
            int r4 = r4 - r11
            int r2 = java.lang.Math.min(r2, r4)
            byte[] r4 = r3.f13023e
            int r11 = r3.f13021c
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x00bb }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00bb }
            r12[r7] = r13     // Catch:{ all -> 0x00bb }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r19)     // Catch:{ all -> 0x00bb }
            r12[r6] = r10     // Catch:{ all -> 0x00bb }
            r12[r5] = r0     // Catch:{ all -> 0x00bb }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x00bb }
            r10 = 1
            r12[r10] = r0     // Catch:{ all -> 0x00bb }
            r0 = 0
            r12[r0] = r4     // Catch:{ all -> 0x00bb }
            int r4 = android.text.TextUtils.indexOf(r9, r9, r0, r0)     // Catch:{ all -> 0x00bb }
            int r4 = 16 - r4
            int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x00bb }
            int r9 = r9 >> 16
            char r9 = (char) r9     // Catch:{ all -> 0x00bb }
            int r10 = android.graphics.Color.rgb(r0, r0, r0)     // Catch:{ all -> 0x00bb }
            r11 = 16777216(0x1000000, float:2.3509887E-38)
            int r10 = r10 + r11
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x00bb }
            r(r4, r9, r10, r13)     // Catch:{ all -> 0x00bb }
            r4 = r13[r0]     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x00bb }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x00bb }
            int r9 = android.view.Gravity.getAbsoluteGravity(r0, r0)     // Catch:{ all -> 0x00bb }
            int r9 = r9 + 9
            long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r0)     // Catch:{ all -> 0x00bb }
            r13 = 0
            int r15 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            int r10 = 11373 - r15
            char r10 = (char) r10     // Catch:{ all -> 0x00bb }
            float r11 = android.util.TypedValue.complexToFloat(r0)     // Catch:{ all -> 0x00bb }
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = r11 + 16
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x00bb }
            r(r9, r10, r11, r14)     // Catch:{ all -> 0x00bb }
            r9 = r14[r0]     // Catch:{ all -> 0x00bb }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x00bb }
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x00bb }
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            r8[r0] = r10     // Catch:{ all -> 0x00bb }
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00bb }
            r11 = 1
            r8[r11] = r0     // Catch:{ all -> 0x00bb }
            r8[r5] = r10     // Catch:{ all -> 0x00bb }
            r8[r6] = r0     // Catch:{ all -> 0x00bb }
            r8[r7] = r0     // Catch:{ all -> 0x00bb }
            java.lang.reflect.Method r0 = r4.getMethod(r9, r8)     // Catch:{ all -> 0x00bb }
            r4 = 0
            r0.invoke(r4, r12)     // Catch:{ all -> 0x00bb }
            int r0 = r3.f13021c
            int r0 = r0 + r2
            r3.f13021c = r0
            long r4 = r1.f12938b
            long r6 = (long) r2
            long r4 = r4 - r6
            r1.f12938b = r4
            int r4 = r3.f13022d
            if (r0 != r4) goto L_0x00ba
            com.facetec.sdk.rj r0 = r3.d()
            r1.f12939d = r0
            com.facetec.sdk.ri.c(r3)
        L_0x00ba:
            return r2
        L_0x00bb:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00c3
            throw r2
        L_0x00c3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qx.b(byte[], int, int):int");
    }

    public final byte[] i(long j) {
        rp.d(this.f12938b, 0, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[((int) j)];
            a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public final String e(long j) {
        if (j > 0) {
            long j5 = j - 1;
            if (b(j5) == 13) {
                String n5 = n(j5);
                g(2);
                return n5;
            }
        }
        String n9 = n(j);
        g(1);
        return n9;
    }

    /* renamed from: a */
    public final qx g(int i6) {
        rj e9 = e(4);
        byte[] bArr = e9.f13023e;
        int i9 = e9.f13022d;
        bArr[i9] = (byte) (i6 >>> 24);
        bArr[i9 + 1] = (byte) (i6 >>> 16);
        bArr[i9 + 2] = (byte) (i6 >>> 8);
        bArr[i9 + 3] = (byte) i6;
        e9.f13022d = i9 + 4;
        this.f12938b += 4;
        return this;
    }

    public final qx d(String str, int i6, int i9) {
        char charAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i6 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i6)));
        } else if (i9 < i6) {
            StringBuilder sb = new StringBuilder("endIndex < beginIndex: ");
            sb.append(i9);
            sb.append(" < ");
            sb.append(i6);
            throw new IllegalArgumentException(sb.toString());
        } else if (i9 <= str.length()) {
            while (i6 < i9) {
                char charAt2 = str.charAt(i6);
                if (charAt2 < 128) {
                    rj e9 = e(1);
                    byte[] bArr = e9.f13023e;
                    int i10 = e9.f13022d - i6;
                    int min = Math.min(i9, 8192 - i10);
                    int i11 = i6 + 1;
                    bArr[i6 + i10] = (byte) charAt2;
                    while (true) {
                        i6 = i11;
                        if (i6 >= min || (charAt = str.charAt(i6)) >= 128) {
                            int i12 = e9.f13022d;
                            int i13 = (i10 + i6) - i12;
                            e9.f13022d = i12 + i13;
                            this.f12938b += (long) i13;
                        } else {
                            i11 = i6 + 1;
                            bArr[i6 + i10] = (byte) charAt;
                        }
                    }
                    int i122 = e9.f13022d;
                    int i132 = (i10 + i6) - i122;
                    e9.f13022d = i122 + i132;
                    this.f12938b += (long) i132;
                } else {
                    if (charAt2 < 2048) {
                        h((charAt2 >> 6) | 192);
                        h((int) (charAt2 & '?') | 128);
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        h((charAt2 >> 12) | 224);
                        h(((charAt2 >> 6) & 63) | 128);
                        h((int) (charAt2 & '?') | 128);
                    } else {
                        int i14 = i6 + 1;
                        char charAt3 = i14 < i9 ? str.charAt(i14) : 0;
                        if (charAt2 > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            h(63);
                            i6 = i14;
                        } else {
                            int i15 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 0;
                            h((i15 >> 18) | 240);
                            h(((i15 >> 12) & 63) | 128);
                            h(((i15 >> 6) & 63) | 128);
                            h((i15 & 63) | 128);
                            i6 += 2;
                        }
                    }
                    i6++;
                }
            }
            return this;
        } else {
            StringBuilder r7 = h.r(i9, "endIndex > string.length: ", " > ");
            r7.append(str.length());
            throw new IllegalArgumentException(r7.toString());
        }
    }

    public final void g(long j) {
        while (j > 0) {
            rj rjVar = this.f12939d;
            if (rjVar != null) {
                int min = (int) Math.min(j, (long) (rjVar.f13022d - rjVar.f13021c));
                long j5 = (long) min;
                this.f12938b -= j5;
                j -= j5;
                rj rjVar2 = this.f12939d;
                int i6 = rjVar2.f13021c + min;
                rjVar2.f13021c = i6;
                if (i6 == rjVar2.f13022d) {
                    this.f12939d = rjVar2.d();
                    ri.c(rjVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final long e(rq rqVar) {
        if (rqVar != null) {
            long j = 0;
            while (true) {
                long a3 = rqVar.a(this, 8192);
                if (a3 == -1) {
                    return j;
                }
                j += a3;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facetec.sdk.qx a(byte[] r22, int r23, int r24) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            r3 = r24
            r6 = 3
            r7 = 4
            r8 = 5
            r9 = 1
            java.lang.String r10 = ""
            if (r0 == 0) goto L_0x00c5
            int r11 = r0.length
            long r12 = (long) r11
            long r14 = (long) r2
            long r4 = (long) r3
            r16 = r4
            com.facetec.sdk.rp.d(r12, r14, r16)
            int r3 = r3 + r2
        L_0x001a:
            if (r2 >= r3) goto L_0x00bf
            com.facetec.sdk.rj r12 = r1.e((int) r9)
            int r13 = r3 - r2
            int r14 = r12.f13022d
            int r14 = 8192 - r14
            int r13 = java.lang.Math.min(r13, r14)
            byte[] r14 = r12.f13023e
            int r15 = r12.f13022d
            java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x00b6 }
            java.lang.Integer r17 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x00b6 }
            r11[r7] = r17     // Catch:{ all -> 0x00b6 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x00b6 }
            r11[r6] = r15     // Catch:{ all -> 0x00b6 }
            r15 = 2
            r11[r15] = r14     // Catch:{ all -> 0x00b6 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00b6 }
            r11[r9] = r14     // Catch:{ all -> 0x00b6 }
            r14 = 0
            r11[r14] = r0     // Catch:{ all -> 0x00b6 }
            int r15 = android.text.TextUtils.indexOf(r10, r10, r14, r14)     // Catch:{ all -> 0x00b6 }
            int r15 = 16 - r15
            int r7 = android.view.View.MeasureSpec.getMode(r14)     // Catch:{ all -> 0x00b6 }
            char r7 = (char) r7     // Catch:{ all -> 0x00b6 }
            r14 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r10, r14)     // Catch:{ all -> 0x00b6 }
            int r14 = -1 - r14
            java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ all -> 0x00b6 }
            r(r15, r7, r14, r6)     // Catch:{ all -> 0x00b6 }
            r7 = 0
            r6 = r6[r7]     // Catch:{ all -> 0x00b6 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00b6 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x00b6 }
            float r14 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x00b6 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = 10 - r14
            r7 = 0
            int r15 = android.view.View.combineMeasuredStates(r7, r7)     // Catch:{ all -> 0x00b6 }
            int r15 = 11373 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x00b6 }
            int r19 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x00b6 }
            int r19 = r19 >> 16
            int r7 = r19 + 16
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x00b6 }
            r(r14, r15, r7, r8)     // Catch:{ all -> 0x00b6 }
            r7 = 0
            r8 = r8[r7]     // Catch:{ all -> 0x00b6 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00b6 }
            r14 = 5
            java.lang.Class[] r15 = new java.lang.Class[r14]     // Catch:{ all -> 0x00b6 }
            java.lang.Class<java.lang.Object> r19 = java.lang.Object.class
            r15[r7] = r19     // Catch:{ all -> 0x00b6 }
            java.lang.Class r20 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00b6 }
            r15[r9] = r20     // Catch:{ all -> 0x00b6 }
            r18 = 2
            r15[r18] = r19     // Catch:{ all -> 0x00b6 }
            r17 = 3
            r15[r17] = r20     // Catch:{ all -> 0x00b6 }
            r16 = 4
            r15[r16] = r20     // Catch:{ all -> 0x00b6 }
            java.lang.reflect.Method r6 = r6.getMethod(r8, r15)     // Catch:{ all -> 0x00b6 }
            r8 = 0
            r6.invoke(r8, r11)     // Catch:{ all -> 0x00b6 }
            int r2 = r2 + r13
            int r6 = r12.f13022d
            int r6 = r6 + r13
            r12.f13022d = r6
            r6 = 3
            r7 = 4
            r8 = 5
            goto L_0x001a
        L_0x00b6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00be
            throw r2
        L_0x00be:
            throw r0
        L_0x00bf:
            long r2 = r1.f12938b
            long r2 = r2 + r4
            r1.f12938b = r2
            return r1
        L_0x00c5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "source == null"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qx.a(byte[], int, int):com.facetec.sdk.qx");
    }

    public final rj e(int i6) {
        if (i6 <= 0 || i6 > 8192) {
            throw new IllegalArgumentException();
        }
        rj rjVar = this.f12939d;
        if (rjVar == null) {
            rj d9 = ri.d();
            this.f12939d = d9;
            d9.f13024g = d9;
            d9.j = d9;
            return d9;
        }
        rj rjVar2 = rjVar.f13024g;
        return (rjVar2.f13022d + i6 > 8192 || !rjVar2.f13020b) ? rjVar2.a(ri.d()) : rjVar2;
    }

    /* renamed from: b */
    public final qx c(String str) {
        return d(str, 0, str.length());
    }

    public final long a(qx qxVar, long j) {
        if (qxVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j5 = this.f12938b;
            if (j5 == 0) {
                return -1;
            }
            if (j > j5) {
                j = j5;
            }
            qxVar.d(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
    }

    /* renamed from: b */
    public final qx d(byte[] bArr) {
        if (bArr != null) {
            return a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: b */
    public final qx h(int i6) {
        rj e9 = e(1);
        byte[] bArr = e9.f13023e;
        int i9 = e9.f13022d;
        e9.f13022d = i9 + 1;
        bArr[i9] = (byte) i6;
        this.f12938b++;
        return this;
    }

    public final boolean e(qz qzVar) {
        int i6 = qzVar.i();
        if (i6 < 0 || this.f12938b < ((long) i6) || qzVar.i() < i6) {
            return false;
        }
        for (int i9 = 0; i9 < i6; i9++) {
            if (b((long) i9) != qzVar.a(i9)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final qx j(int i6) {
        rj e9 = e(2);
        byte[] bArr = e9.f13023e;
        int i9 = e9.f13022d;
        bArr[i9] = (byte) (i6 >>> 8);
        bArr[i9 + 1] = (byte) i6;
        e9.f13022d = i9 + 2;
        this.f12938b += 2;
        return this;
    }

    public final void d(qx qxVar, long j) {
        String str;
        rj rjVar;
        int i6;
        qx qxVar2 = qxVar;
        char c9 = 3;
        char c10 = 4;
        int i9 = 5;
        String str2 = "";
        if (qxVar2 == null) {
            throw new IllegalArgumentException("source == null");
        } else if (qxVar2 != this) {
            rp.d(qxVar2.f12938b, 0, j);
            long j5 = j;
            while (j5 > 0) {
                rj rjVar2 = qxVar2.f12939d;
                int i10 = rjVar2.f13022d;
                int i11 = rjVar2.f13021c;
                if (j5 < ((long) (i10 - i11))) {
                    rj rjVar3 = this.f12939d;
                    rj rjVar4 = rjVar3 != null ? rjVar3.f13024g : null;
                    if (rjVar4 == null || !rjVar4.f13020b) {
                        str = str2;
                    } else {
                        long j9 = ((long) rjVar4.f13022d) + j5;
                        if (rjVar4.f13019a) {
                            str = str2;
                            i6 = 0;
                        } else {
                            i6 = rjVar4.f13021c;
                            str = str2;
                        }
                        if (j9 - ((long) i6) <= 8192) {
                            rjVar2.d(rjVar4, (int) j5);
                            qxVar2.f12938b -= j5;
                            this.f12938b += j5;
                            return;
                        }
                    }
                    int i12 = (int) j5;
                    if (i12 <= 0 || i12 > i10 - i11) {
                        throw new IllegalArgumentException();
                    }
                    if (i12 >= 1024) {
                        rjVar = rjVar2.e();
                        str2 = str;
                    } else {
                        rjVar = ri.d();
                        Object obj = rjVar2.f13023e;
                        int i13 = rjVar2.f13021c;
                        Object obj2 = rjVar.f13023e;
                        try {
                            Object[] objArr = new Object[i9];
                            objArr[c10] = Integer.valueOf(i12);
                            objArr[c9] = 0;
                            objArr[2] = obj2;
                            objArr[1] = Integer.valueOf(i13);
                            objArr[0] = obj;
                            Object[] objArr2 = new Object[1];
                            r(17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), (char) (1 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))), Process.myTid() >> 22, objArr2);
                            Class<?> cls = Class.forName((String) objArr2[0]);
                            str2 = str;
                            Object[] objArr3 = new Object[1];
                            r(9 - TextUtils.indexOf(str2, str2, 0, 0), (char) (11373 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), Color.alpha(0) + 16, objArr3);
                            Class<Object> cls2 = Object.class;
                            Class cls3 = Integer.TYPE;
                            cls.getMethod((String) objArr3[0], new Class[]{cls2, cls3, cls2, cls3, cls3}).invoke((Object) null, objArr);
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    }
                    rjVar.f13022d = rjVar.f13021c + i12;
                    rjVar2.f13021c += i12;
                    rjVar2.f13024g.a(rjVar);
                    qxVar2.f12939d = rjVar;
                }
                rj rjVar5 = qxVar2.f12939d;
                long j10 = (long) (rjVar5.f13022d - rjVar5.f13021c);
                qxVar2.f12939d = rjVar5.d();
                rj rjVar6 = this.f12939d;
                if (rjVar6 == null) {
                    this.f12939d = rjVar5;
                    rjVar5.f13024g = rjVar5;
                    rjVar5.j = rjVar5;
                } else {
                    rj a3 = rjVar6.f13024g.a(rjVar5);
                    rj rjVar7 = a3.f13024g;
                    if (rjVar7 == a3) {
                        throw new IllegalStateException();
                    } else if (rjVar7.f13020b) {
                        int i14 = a3.f13022d - a3.f13021c;
                        if (i14 <= (8192 - rjVar7.f13022d) + (rjVar7.f13019a ? 0 : rjVar7.f13021c)) {
                            a3.d(rjVar7, i14);
                            a3.d();
                            ri.c(a3);
                        }
                    }
                }
                qxVar2.f12938b -= j10;
                this.f12938b += j10;
                j5 -= j10;
                c9 = 3;
                c10 = 4;
                i9 = 5;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    public final long d(byte b9, long j, long j5) {
        rj rjVar;
        long j9 = j;
        long j10 = j5;
        long j11 = 0;
        if (j9 < 0 || j10 < j9) {
            long j12 = this.f12938b;
            throw new IllegalArgumentException("size=" + j12 + " fromIndex=" + j9 + " toIndex=" + j10);
        }
        long j13 = this.f12938b;
        if (j10 > j13) {
            j10 = j13;
        }
        if (j9 == j10 || (rjVar = this.f12939d) == null) {
            return -1;
        }
        if (j13 - j9 < j9) {
            while (j13 > j9) {
                rjVar = rjVar.f13024g;
                j13 -= (long) (rjVar.f13022d - rjVar.f13021c);
            }
        } else {
            while (true) {
                long j14 = ((long) (rjVar.f13022d - rjVar.f13021c)) + j11;
                if (j14 >= j9) {
                    break;
                }
                rjVar = rjVar.j;
                j11 = j14;
            }
            j13 = j11;
        }
        while (j13 < j10) {
            byte[] bArr = rjVar.f13023e;
            int min = (int) Math.min((long) rjVar.f13022d, (((long) rjVar.f13021c) + j10) - j13);
            for (int i6 = (int) ((((long) rjVar.f13021c) + j9) - j13); i6 < min; i6++) {
                if (bArr[i6] == b9) {
                    return ((long) (i6 - rjVar.f13021c)) + j13;
                }
            }
            byte b10 = b9;
            j13 += (long) (rjVar.f13022d - rjVar.f13021c);
            rjVar = rjVar.j;
            j9 = j13;
        }
        return -1;
    }

    public final rn d() {
        return rn.f13044a;
    }
}
