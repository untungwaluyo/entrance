package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import z.e;

public final class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Reader f19494a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f19495b = false;

    /* renamed from: c  reason: collision with root package name */
    public final char[] f19496c = new char[1024];

    /* renamed from: d  reason: collision with root package name */
    public int f19497d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f19498e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f19499f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f19500g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f19501h = 0;

    /* renamed from: i  reason: collision with root package name */
    public long f19502i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public String f19503k;

    /* renamed from: l  reason: collision with root package name */
    public int[] f19504l;

    /* renamed from: m  reason: collision with root package name */
    public int f19505m;

    /* renamed from: n  reason: collision with root package name */
    public String[] f19506n;

    /* renamed from: o  reason: collision with root package name */
    public int[] f19507o;

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f19504l = iArr;
        this.f19505m = 1;
        iArr[0] = 6;
        this.f19506n = new String[32];
        this.f19507o = new int[32];
        this.f19494a = reader;
    }

    public final void A0(char c9) {
        do {
            int i6 = this.f19497d;
            int i9 = this.f19498e;
            while (i6 < i9) {
                int i10 = i6 + 1;
                char c10 = this.f19496c[i6];
                if (c10 == c9) {
                    this.f19497d = i10;
                    return;
                } else if (c10 == '\\') {
                    this.f19497d = i10;
                    z0();
                    i6 = this.f19497d;
                    i9 = this.f19498e;
                } else {
                    if (c10 == 10) {
                        this.f19499f++;
                        this.f19500g = i10;
                    }
                    i6 = i10;
                }
            }
            this.f19497d = i6;
        } while (u(1));
        C0("Unterminated string");
        throw null;
    }

    public final void B0() {
        char c9;
        do {
            if (this.f19497d < this.f19498e || u(1)) {
                int i6 = this.f19497d;
                int i9 = i6 + 1;
                this.f19497d = i9;
                c9 = this.f19496c[i6];
                if (c9 == 10) {
                    this.f19499f++;
                    this.f19500g = i9;
                    return;
                }
            } else {
                return;
            }
        } while (c9 != 13);
    }

    public final void C0(String str) {
        StringBuilder b9 = e.b(str);
        b9.append(x());
        throw new IOException(b9.toString());
    }

    public final void b() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 3) {
            y0(1);
            this.f19507o[this.f19505m - 1] = 0;
            this.f19501h = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + x0() + x());
    }

    public final void close() {
        this.f19501h = 0;
        this.f19504l[0] = 8;
        this.f19505m = 1;
        this.f19494a.close();
    }

    public final void e() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 1) {
            y0(3);
            this.f19501h = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + x0() + x());
    }

    public final void n() {
        if (!this.f19495b) {
            C0("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
    }

    public final double n0() {
        char c9;
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            this.f19501h = 0;
            int[] iArr = this.f19507o;
            int i9 = this.f19505m - 1;
            iArr[i9] = iArr[i9] + 1;
            return (double) this.f19502i;
        }
        if (i6 == 16) {
            this.f19503k = new String(this.f19496c, this.f19497d, this.j);
            this.f19497d += this.j;
        } else if (i6 == 8 || i6 == 9) {
            if (i6 == 8) {
                c9 = '\'';
            } else {
                c9 = '\"';
            }
            this.f19503k = u0(c9);
        } else if (i6 == 10) {
            this.f19503k = w0();
        } else if (i6 != 11) {
            throw new IllegalStateException("Expected a double but was " + x0() + x());
        }
        this.f19501h = 11;
        double parseDouble = Double.parseDouble(this.f19503k);
        if (this.f19495b || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.f19503k = null;
            this.f19501h = 0;
            int[] iArr2 = this.f19507o;
            int i10 = this.f19505m - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return parseDouble;
        }
        throw new IOException("JSON forbids NaN and infinities: " + parseDouble + x());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0198, code lost:
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0211, code lost:
        if (w(r1) != false) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0214, code lost:
        if (r8 != 2) goto L_0x0239;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0216, code lost:
        if (r11 == false) goto L_0x0221;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x021c, code lost:
        if (r14 != Long.MIN_VALUE) goto L_0x0223;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x021e, code lost:
        if (r16 == false) goto L_0x0221;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0221, code lost:
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0225, code lost:
        if (r14 != 0) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0227, code lost:
        if (r16 != false) goto L_0x0221;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0229, code lost:
        if (r16 == false) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x022c, code lost:
        r14 = -r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x022d, code lost:
        r0.f19502i = r14;
        r0.f19497d += r10;
        r10 = 15;
        r0.f19501h = 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0239, code lost:
        if (r8 == r1) goto L_0x0241;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x023c, code lost:
        if (r8 == 4) goto L_0x0241;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x023f, code lost:
        if (r8 != 7) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0241, code lost:
        r0.j = r10;
        r10 = 16;
        r0.f19501h = 16;
     */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x02c3  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0155 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0130  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int p() {
        /*
            r20 = this;
            r0 = r20
            int[] r1 = r0.f19504l
            int r2 = r0.f19505m
            r3 = 1
            int r2 = r2 - r3
            r4 = r1[r2]
            char[] r5 = r0.f19496c
            r6 = 0
            r11 = 39
            r12 = 6
            r13 = 3
            r14 = 93
            r15 = 59
            r7 = 44
            r10 = 4
            r8 = 2
            r9 = 5
            if (r4 != r3) goto L_0x0021
            r1[r2] = r8
        L_0x001e:
            r1 = 0
            goto L_0x00dc
        L_0x0021:
            if (r4 != r8) goto L_0x003a
            int r1 = r0.s0(r3)
            if (r1 == r7) goto L_0x001e
            if (r1 == r15) goto L_0x0036
            if (r1 != r14) goto L_0x0030
            r0.f19501h = r10
            return r10
        L_0x0030:
            java.lang.String r1 = "Unterminated array"
            r0.C0(r1)
            throw r6
        L_0x0036:
            r20.n()
            goto L_0x001e
        L_0x003a:
            r8 = 125(0x7d, float:1.75E-43)
            if (r4 == r13) goto L_0x0040
            if (r4 != r9) goto L_0x0043
        L_0x0040:
            r3 = 4
            goto L_0x02d0
        L_0x0043:
            if (r4 != r10) goto L_0x0074
            r1[r2] = r9
            int r1 = r0.s0(r3)
            r2 = 58
            if (r1 == r2) goto L_0x001e
            r2 = 61
            if (r1 != r2) goto L_0x006e
            r20.n()
            int r1 = r0.f19497d
            int r2 = r0.f19498e
            if (r1 < r2) goto L_0x0062
            boolean r1 = r0.u(r3)
            if (r1 == 0) goto L_0x001e
        L_0x0062:
            int r1 = r0.f19497d
            char r2 = r5[r1]
            r8 = 62
            if (r2 != r8) goto L_0x001e
            int r1 = r1 + r3
            r0.f19497d = r1
            goto L_0x001e
        L_0x006e:
            java.lang.String r1 = "Expected ':'"
            r0.C0(r1)
            throw r6
        L_0x0074:
            if (r4 != r12) goto L_0x00be
            boolean r1 = r0.f19495b
            if (r1 == 0) goto L_0x00b4
            r0.s0(r3)
            int r1 = r0.f19497d
            int r2 = r1 + -1
            r0.f19497d = r2
            int r6 = r1 + 4
            int r10 = r0.f19498e
            if (r6 <= r10) goto L_0x0090
            boolean r6 = r0.u(r9)
            if (r6 != 0) goto L_0x0090
            goto L_0x00b4
        L_0x0090:
            char r2 = r5[r2]
            r6 = 41
            if (r2 != r6) goto L_0x00b4
            char r2 = r5[r1]
            if (r2 != r14) goto L_0x00b4
            int r2 = r1 + 1
            char r2 = r5[r2]
            if (r2 != r8) goto L_0x00b4
            int r2 = r1 + 2
            char r2 = r5[r2]
            if (r2 != r11) goto L_0x00b4
            int r1 = r1 + 3
            char r1 = r5[r1]
            r2 = 10
            if (r1 == r2) goto L_0x00af
            goto L_0x00b4
        L_0x00af:
            int r1 = r0.f19497d
            int r1 = r1 + r9
            r0.f19497d = r1
        L_0x00b4:
            int[] r1 = r0.f19504l
            int r2 = r0.f19505m
            int r2 = r2 - r3
            r6 = 7
            r1[r2] = r6
            goto L_0x001e
        L_0x00be:
            r6 = 7
            if (r4 != r6) goto L_0x00d7
            r1 = 0
            int r2 = r0.s0(r1)
            r6 = -1
            if (r2 != r6) goto L_0x00ce
            r1 = 17
            r0.f19501h = r1
            return r1
        L_0x00ce:
            r20.n()
            int r2 = r0.f19497d
            int r2 = r2 - r3
            r0.f19497d = r2
            goto L_0x00dc
        L_0x00d7:
            r1 = 0
            r2 = 8
            if (r4 == r2) goto L_0x02c8
        L_0x00dc:
            int r2 = r0.s0(r3)
            r6 = 34
            if (r2 == r6) goto L_0x02c3
            if (r2 == r11) goto L_0x02bb
            if (r2 == r7) goto L_0x02a1
            if (r2 == r15) goto L_0x02a1
            r6 = 91
            if (r2 == r6) goto L_0x029e
            if (r2 == r14) goto L_0x0297
            r4 = 123(0x7b, float:1.72E-43)
            if (r2 == r4) goto L_0x0293
            int r2 = r0.f19497d
            int r2 = r2 - r3
            r0.f19497d = r2
            char r2 = r5[r2]
            r4 = 116(0x74, float:1.63E-43)
            if (r2 == r4) goto L_0x0124
            r4 = 84
            if (r2 != r4) goto L_0x0104
            goto L_0x0124
        L_0x0104:
            r4 = 102(0x66, float:1.43E-43)
            if (r2 == r4) goto L_0x011e
            r4 = 70
            if (r2 != r4) goto L_0x010d
            goto L_0x011e
        L_0x010d:
            r4 = 110(0x6e, float:1.54E-43)
            if (r2 == r4) goto L_0x0118
            r4 = 78
            if (r2 != r4) goto L_0x0116
            goto L_0x0118
        L_0x0116:
            r6 = 0
            goto L_0x0177
        L_0x0118:
            java.lang.String r2 = "null"
            java.lang.String r4 = "NULL"
            r6 = 7
            goto L_0x0129
        L_0x011e:
            java.lang.String r2 = "false"
            java.lang.String r4 = "FALSE"
            r6 = 6
            goto L_0x0129
        L_0x0124:
            java.lang.String r2 = "true"
            java.lang.String r4 = "TRUE"
            r6 = 5
        L_0x0129:
            int r7 = r2.length()
            r8 = 1
        L_0x012e:
            if (r8 >= r7) goto L_0x0155
            int r10 = r0.f19497d
            int r10 = r10 + r8
            int r11 = r0.f19498e
            if (r10 < r11) goto L_0x0140
            int r10 = r8 + 1
            boolean r10 = r0.u(r10)
            if (r10 != 0) goto L_0x0140
            goto L_0x0116
        L_0x0140:
            int r10 = r0.f19497d
            int r10 = r10 + r8
            char r10 = r5[r10]
            char r11 = r2.charAt(r8)
            if (r10 == r11) goto L_0x0152
            char r11 = r4.charAt(r8)
            if (r10 == r11) goto L_0x0152
            goto L_0x0116
        L_0x0152:
            int r8 = r8 + 1
            goto L_0x012e
        L_0x0155:
            int r2 = r0.f19497d
            int r2 = r2 + r7
            int r4 = r0.f19498e
            if (r2 < r4) goto L_0x0164
            int r2 = r7 + 1
            boolean r2 = r0.u(r2)
            if (r2 == 0) goto L_0x0170
        L_0x0164:
            int r2 = r0.f19497d
            int r2 = r2 + r7
            char r2 = r5[r2]
            boolean r2 = r0.w(r2)
            if (r2 == 0) goto L_0x0170
            goto L_0x0116
        L_0x0170:
            int r2 = r0.f19497d
            int r2 = r2 + r7
            r0.f19497d = r2
            r0.f19501h = r6
        L_0x0177:
            if (r6 == 0) goto L_0x017a
            return r6
        L_0x017a:
            int r2 = r0.f19497d
            int r4 = r0.f19498e
            r6 = 0
            r14 = r6
            r8 = 0
            r10 = 0
            r11 = 1
            r16 = 0
        L_0x0186:
            int r1 = r2 + r10
            if (r1 != r4) goto L_0x01a1
            int r1 = r5.length
            if (r10 != r1) goto L_0x0190
        L_0x018d:
            r10 = 0
            goto L_0x0277
        L_0x0190:
            int r1 = r10 + 1
            boolean r1 = r0.u(r1)
            if (r1 != 0) goto L_0x019b
        L_0x0198:
            r1 = 2
            goto L_0x0214
        L_0x019b:
            int r1 = r0.f19497d
            int r2 = r0.f19498e
            r4 = r2
            r2 = r1
        L_0x01a1:
            int r1 = r2 + r10
            char r1 = r5[r1]
            r12 = 43
            if (r1 == r12) goto L_0x0269
            r12 = 69
            if (r1 == r12) goto L_0x025e
            r12 = 101(0x65, float:1.42E-43)
            if (r1 == r12) goto L_0x025e
            r12 = 45
            if (r1 == r12) goto L_0x0250
            r12 = 46
            if (r1 == r12) goto L_0x0248
            r12 = 48
            if (r1 < r12) goto L_0x020d
            r12 = 57
            if (r1 <= r12) goto L_0x01c2
            goto L_0x020d
        L_0x01c2:
            if (r8 == r3) goto L_0x01c6
            if (r8 != 0) goto L_0x01ca
        L_0x01c6:
            r17 = r4
            r3 = 6
            goto L_0x0206
        L_0x01ca:
            r12 = 2
            if (r8 != r12) goto L_0x01f6
            int r12 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r12 != 0) goto L_0x01d2
            goto L_0x018d
        L_0x01d2:
            r18 = 10
            long r18 = r18 * r14
            int r1 = r1 + -48
            r17 = r4
            long r3 = (long) r1
            long r18 = r18 - r3
            r3 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r1 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x01ef
            if (r1 != 0) goto L_0x01ed
            int r1 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            if (r1 >= 0) goto L_0x01ed
            goto L_0x01ef
        L_0x01ed:
            r1 = 0
            goto L_0x01f0
        L_0x01ef:
            r1 = 1
        L_0x01f0:
            r11 = r11 & r1
            r14 = r18
            r3 = 6
            goto L_0x026f
        L_0x01f6:
            r17 = r4
            if (r8 != r13) goto L_0x01fe
            r3 = 6
            r8 = 4
            goto L_0x026f
        L_0x01fe:
            r3 = 6
            if (r8 == r9) goto L_0x0203
            if (r8 != r3) goto L_0x026f
        L_0x0203:
            r8 = 7
            goto L_0x026f
        L_0x0206:
            int r1 = r1 + -48
            int r1 = -r1
            long r14 = (long) r1
            r8 = 2
            goto L_0x026f
        L_0x020d:
            boolean r1 = r0.w(r1)
            if (r1 != 0) goto L_0x018d
            goto L_0x0198
        L_0x0214:
            if (r8 != r1) goto L_0x0239
            if (r11 == 0) goto L_0x0221
            r1 = -9223372036854775808
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x0223
            if (r16 == 0) goto L_0x0221
            goto L_0x0223
        L_0x0221:
            r1 = 2
            goto L_0x0239
        L_0x0223:
            int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x0229
            if (r16 != 0) goto L_0x0221
        L_0x0229:
            if (r16 == 0) goto L_0x022c
            goto L_0x022d
        L_0x022c:
            long r14 = -r14
        L_0x022d:
            r0.f19502i = r14
            int r1 = r0.f19497d
            int r1 = r1 + r10
            r0.f19497d = r1
            r10 = 15
            r0.f19501h = r10
            goto L_0x0277
        L_0x0239:
            if (r8 == r1) goto L_0x0241
            r1 = 4
            if (r8 == r1) goto L_0x0241
            r1 = 7
            if (r8 != r1) goto L_0x018d
        L_0x0241:
            r0.j = r10
            r10 = 16
            r0.f19501h = r10
            goto L_0x0277
        L_0x0248:
            r17 = r4
            r1 = 2
            r3 = 6
            if (r8 != r1) goto L_0x018d
            r8 = 3
            goto L_0x026f
        L_0x0250:
            r17 = r4
            r1 = 2
            r3 = 6
            if (r8 != 0) goto L_0x025a
            r8 = 1
            r16 = 1
            goto L_0x026f
        L_0x025a:
            if (r8 != r9) goto L_0x018d
        L_0x025c:
            r8 = 6
            goto L_0x026f
        L_0x025e:
            r17 = r4
            r1 = 2
            r3 = 6
            if (r8 == r1) goto L_0x0267
            r1 = 4
            if (r8 != r1) goto L_0x018d
        L_0x0267:
            r8 = 5
            goto L_0x026f
        L_0x0269:
            r17 = r4
            r3 = 6
            if (r8 != r9) goto L_0x018d
            goto L_0x025c
        L_0x026f:
            int r10 = r10 + 1
            r4 = r17
            r3 = 1
            r12 = 6
            goto L_0x0186
        L_0x0277:
            if (r10 == 0) goto L_0x027a
            return r10
        L_0x027a:
            int r1 = r0.f19497d
            char r1 = r5[r1]
            boolean r1 = r0.w(r1)
            if (r1 == 0) goto L_0x028c
            r20.n()
            r1 = 10
            r0.f19501h = r1
            return r1
        L_0x028c:
            java.lang.String r1 = "Expected value"
            r0.C0(r1)
            r1 = 0
            throw r1
        L_0x0293:
            r1 = 1
            r0.f19501h = r1
            return r1
        L_0x0297:
            r1 = 1
            if (r4 != r1) goto L_0x02a2
            r2 = 4
            r0.f19501h = r2
            return r2
        L_0x029e:
            r0.f19501h = r13
            return r13
        L_0x02a1:
            r1 = 1
        L_0x02a2:
            if (r4 == r1) goto L_0x02af
            r2 = 2
            if (r4 != r2) goto L_0x02a8
            goto L_0x02af
        L_0x02a8:
            java.lang.String r1 = "Unexpected value"
            r0.C0(r1)
            r1 = 0
            throw r1
        L_0x02af:
            r20.n()
            int r2 = r0.f19497d
            int r2 = r2 - r1
            r0.f19497d = r2
            r1 = 7
            r0.f19501h = r1
            return r1
        L_0x02bb:
            r20.n()
            r1 = 8
            r0.f19501h = r1
            return r1
        L_0x02c3:
            r1 = 9
            r0.f19501h = r1
            return r1
        L_0x02c8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "JsonReader is closed"
            r1.<init>(r2)
            throw r1
        L_0x02d0:
            r1[r2] = r3
            if (r4 != r9) goto L_0x02ed
            r1 = 1
            int r2 = r0.s0(r1)
            if (r2 == r7) goto L_0x02ed
            if (r2 == r15) goto L_0x02ea
            if (r2 != r8) goto L_0x02e3
            r1 = 2
            r0.f19501h = r1
            return r1
        L_0x02e3:
            java.lang.String r1 = "Unterminated object"
            r0.C0(r1)
            r1 = 0
            throw r1
        L_0x02ea:
            r20.n()
        L_0x02ed:
            r1 = 1
            int r2 = r0.s0(r1)
            r3 = 34
            if (r2 == r3) goto L_0x0328
            if (r2 == r11) goto L_0x0320
            java.lang.String r3 = "Expected name"
            if (r2 == r8) goto L_0x0315
            r20.n()
            int r4 = r0.f19497d
            int r4 = r4 - r1
            r0.f19497d = r4
            char r1 = (char) r2
            boolean r1 = r0.w(r1)
            if (r1 == 0) goto L_0x0310
            r1 = 14
            r0.f19501h = r1
            return r1
        L_0x0310:
            r0.C0(r3)
            r1 = 0
            throw r1
        L_0x0315:
            r1 = 0
            if (r4 == r9) goto L_0x031c
            r2 = 2
            r0.f19501h = r2
            return r2
        L_0x031c:
            r0.C0(r3)
            throw r1
        L_0x0320:
            r20.n()
            r1 = 12
            r0.f19501h = r1
            return r1
        L_0x0328:
            r1 = 13
            r0.f19501h = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.p():int");
    }

    public final int p0() {
        char c9;
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            long j5 = this.f19502i;
            int i9 = (int) j5;
            if (j5 == ((long) i9)) {
                this.f19501h = 0;
                int[] iArr = this.f19507o;
                int i10 = this.f19505m - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new NumberFormatException("Expected an int but was " + this.f19502i + x());
        }
        if (i6 == 16) {
            this.f19503k = new String(this.f19496c, this.f19497d, this.j);
            this.f19497d += this.j;
        } else if (i6 == 8 || i6 == 9 || i6 == 10) {
            if (i6 == 10) {
                this.f19503k = w0();
            } else {
                if (i6 == 8) {
                    c9 = '\'';
                } else {
                    c9 = '\"';
                }
                this.f19503k = u0(c9);
            }
            try {
                int parseInt = Integer.parseInt(this.f19503k);
                this.f19501h = 0;
                int[] iArr2 = this.f19507o;
                int i11 = this.f19505m - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + x0() + x());
        }
        this.f19501h = 11;
        double parseDouble = Double.parseDouble(this.f19503k);
        int i12 = (int) parseDouble;
        if (((double) i12) == parseDouble) {
            this.f19503k = null;
            this.f19501h = 0;
            int[] iArr3 = this.f19507o;
            int i13 = this.f19505m - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return i12;
        }
        throw new NumberFormatException("Expected an int but was " + this.f19503k + x());
    }

    public final long q0() {
        char c9;
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            this.f19501h = 0;
            int[] iArr = this.f19507o;
            int i9 = this.f19505m - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f19502i;
        }
        if (i6 == 16) {
            this.f19503k = new String(this.f19496c, this.f19497d, this.j);
            this.f19497d += this.j;
        } else if (i6 == 8 || i6 == 9 || i6 == 10) {
            if (i6 == 10) {
                this.f19503k = w0();
            } else {
                if (i6 == 8) {
                    c9 = '\'';
                } else {
                    c9 = '\"';
                }
                this.f19503k = u0(c9);
            }
            try {
                long parseLong = Long.parseLong(this.f19503k);
                this.f19501h = 0;
                int[] iArr2 = this.f19507o;
                int i10 = this.f19505m - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + x0() + x());
        }
        this.f19501h = 11;
        double parseDouble = Double.parseDouble(this.f19503k);
        long j5 = (long) parseDouble;
        if (((double) j5) == parseDouble) {
            this.f19503k = null;
            this.f19501h = 0;
            int[] iArr3 = this.f19507o;
            int i11 = this.f19505m - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return j5;
        }
        throw new NumberFormatException("Expected a long but was " + this.f19503k + x());
    }

    public final void r() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 4) {
            int i9 = this.f19505m;
            this.f19505m = i9 - 1;
            int[] iArr = this.f19507o;
            int i10 = i9 - 2;
            iArr[i10] = iArr[i10] + 1;
            this.f19501h = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + x0() + x());
    }

    public final String r0() {
        String str;
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 14) {
            str = w0();
        } else if (i6 == 12) {
            str = u0('\'');
        } else if (i6 == 13) {
            str = u0('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + x0() + x());
        }
        this.f19501h = 0;
        this.f19506n[this.f19505m - 1] = str;
        return str;
    }

    public final int s0(boolean z9) {
        int i6 = this.f19497d;
        int i9 = this.f19498e;
        while (true) {
            if (i6 == i9) {
                this.f19497d = i6;
                if (u(1)) {
                    i6 = this.f19497d;
                    i9 = this.f19498e;
                } else if (!z9) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + x());
                }
            }
            int i10 = i6 + 1;
            char[] cArr = this.f19496c;
            char c9 = cArr[i6];
            if (c9 == 10) {
                this.f19499f++;
                this.f19500g = i10;
            } else if (!(c9 == ' ' || c9 == 13 || c9 == 9)) {
                if (c9 == '/') {
                    this.f19497d = i10;
                    if (i10 == i9) {
                        this.f19497d = i6;
                        boolean u9 = u(2);
                        this.f19497d++;
                        if (!u9) {
                            return c9;
                        }
                    }
                    n();
                    int i11 = this.f19497d;
                    char c10 = cArr[i11];
                    if (c10 == '*') {
                        this.f19497d = i11 + 1;
                        while (true) {
                            if (this.f19497d + 2 <= this.f19498e || u(2)) {
                                int i12 = this.f19497d;
                                if (cArr[i12] != 10) {
                                    int i13 = 0;
                                    while (i13 < 2) {
                                        if (cArr[this.f19497d + i13] == "*/".charAt(i13)) {
                                            i13++;
                                        }
                                    }
                                    i6 = this.f19497d + 2;
                                    i9 = this.f19498e;
                                    break;
                                }
                                this.f19499f++;
                                this.f19500g = i12 + 1;
                                this.f19497d++;
                            } else {
                                C0("Unterminated comment");
                                throw null;
                            }
                        }
                    } else if (c10 != '/') {
                        return c9;
                    } else {
                        this.f19497d = i11 + 1;
                        B0();
                        i6 = this.f19497d;
                        i9 = this.f19498e;
                    }
                } else if (c9 == '#') {
                    this.f19497d = i10;
                    n();
                    B0();
                    i6 = this.f19497d;
                    i9 = this.f19498e;
                } else {
                    this.f19497d = i10;
                    return c9;
                }
            }
            i6 = i10;
        }
    }

    public final void t() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 2) {
            int i9 = this.f19505m;
            int i10 = i9 - 1;
            this.f19505m = i10;
            this.f19506n[i10] = null;
            int[] iArr = this.f19507o;
            int i11 = i9 - 2;
            iArr[i11] = iArr[i11] + 1;
            this.f19501h = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + x0() + x());
    }

    public final void t0() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 7) {
            this.f19501h = 0;
            int[] iArr = this.f19507o;
            int i9 = this.f19505m - 1;
            iArr[i9] = iArr[i9] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + x0() + x());
    }

    public final String toString() {
        return a.class.getSimpleName() + x();
    }

    public final boolean u(int i6) {
        int i9;
        int i10;
        int i11 = this.f19500g;
        int i12 = this.f19497d;
        this.f19500g = i11 - i12;
        int i13 = this.f19498e;
        char[] cArr = this.f19496c;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f19498e = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f19498e = 0;
        }
        this.f19497d = 0;
        do {
            int i15 = this.f19498e;
            int read = this.f19494a.read(cArr, i15, cArr.length - i15);
            if (read == -1) {
                return false;
            }
            i9 = this.f19498e + read;
            this.f19498e = i9;
            if (this.f19499f == 0 && (i10 = this.f19500g) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f19497d++;
                this.f19500g = i10 + 1;
                i6++;
                continue;
            }
        } while (i9 < i6);
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        r10.f19497d = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0032, code lost:
        if (r1 != null) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r1 != null) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005d, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        r1.append(r5, r3, r2 - r3);
        r10.f19497d = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String u0(char r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            int r2 = r10.f19497d
            int r3 = r10.f19498e
        L_0x0006:
            r4 = r3
            r3 = r2
        L_0x0008:
            char[] r5 = r10.f19496c
            r6 = 1
            r7 = 16
            if (r2 >= r4) goto L_0x005b
            int r8 = r2 + 1
            char r2 = r5[r2]
            if (r2 != r11) goto L_0x0029
            r10.f19497d = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L_0x0021
            java.lang.String r11 = new java.lang.String
            r11.<init>(r5, r3, r8)
            return r11
        L_0x0021:
            r1.append(r5, r3, r8)
            java.lang.String r11 = r1.toString()
            return r11
        L_0x0029:
            r9 = 92
            if (r2 != r9) goto L_0x004e
            r10.f19497d = r8
            int r8 = r8 - r3
            int r2 = r8 + -1
            if (r1 != 0) goto L_0x003f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r7)
            r1.<init>(r4)
        L_0x003f:
            r1.append(r5, r3, r2)
            char r2 = r10.z0()
            r1.append(r2)
            int r2 = r10.f19497d
            int r3 = r10.f19498e
            goto L_0x0006
        L_0x004e:
            r5 = 10
            if (r2 != r5) goto L_0x0059
            int r2 = r10.f19499f
            int r2 = r2 + r6
            r10.f19499f = r2
            r10.f19500g = r8
        L_0x0059:
            r2 = r8
            goto L_0x0008
        L_0x005b:
            if (r1 != 0) goto L_0x006b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r7)
            r4.<init>(r1)
            r1 = r4
        L_0x006b:
            int r4 = r2 - r3
            r1.append(r5, r3, r4)
            r10.f19497d = r2
            boolean r2 = r10.u(r6)
            if (r2 == 0) goto L_0x0079
            goto L_0x0002
        L_0x0079:
            java.lang.String r11 = "Unterminated string"
            r10.C0(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.u0(char):java.lang.String");
    }

    public final String v0() {
        String str;
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 10) {
            str = w0();
        } else if (i6 == 8) {
            str = u0('\'');
        } else if (i6 == 9) {
            str = u0('\"');
        } else if (i6 == 11) {
            str = this.f19503k;
            this.f19503k = null;
        } else if (i6 == 15) {
            str = Long.toString(this.f19502i);
        } else if (i6 == 16) {
            str = new String(this.f19496c, this.f19497d, this.j);
            this.f19497d += this.j;
        } else {
            throw new IllegalStateException("Expected a string but was " + x0() + x());
        }
        this.f19501h = 0;
        int[] iArr = this.f19507o;
        int i9 = this.f19505m - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    public final boolean w(char c9) {
        if (c9 == 9 || c9 == 10 || c9 == 12 || c9 == 13 || c9 == ' ') {
            return false;
        }
        if (c9 != '#') {
            if (c9 == ',') {
                return false;
            }
            if (!(c9 == '/' || c9 == '=')) {
                if (c9 == '{' || c9 == '}' || c9 == ':') {
                    return false;
                }
                if (c9 != ';') {
                    switch (c9) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        n();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x004a, code lost:
        n();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String w0() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = 0
        L_0x0003:
            int r3 = r7.f19497d
            int r4 = r3 + r2
            int r5 = r7.f19498e
            char[] r6 = r7.f19496c
            if (r4 >= r5) goto L_0x004e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L_0x005a
            r4 = 10
            if (r3 == r4) goto L_0x005a
            r4 = 12
            if (r3 == r4) goto L_0x005a
            r4 = 13
            if (r3 == r4) goto L_0x005a
            r4 = 32
            if (r3 == r4) goto L_0x005a
            r4 = 35
            if (r3 == r4) goto L_0x004a
            r4 = 44
            if (r3 == r4) goto L_0x005a
            r4 = 47
            if (r3 == r4) goto L_0x004a
            r4 = 61
            if (r3 == r4) goto L_0x004a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L_0x005a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L_0x005a
            r4 = 58
            if (r3 == r4) goto L_0x005a
            r4 = 59
            if (r3 == r4) goto L_0x004a
            switch(r3) {
                case 91: goto L_0x005a;
                case 92: goto L_0x004a;
                case 93: goto L_0x005a;
                default: goto L_0x0047;
            }
        L_0x0047:
            int r2 = r2 + 1
            goto L_0x0003
        L_0x004a:
            r7.n()
            goto L_0x005a
        L_0x004e:
            int r3 = r6.length
            if (r2 >= r3) goto L_0x005c
            int r3 = r2 + 1
            boolean r3 = r7.u(r3)
            if (r3 == 0) goto L_0x005a
            goto L_0x0003
        L_0x005a:
            r1 = r2
            goto L_0x007a
        L_0x005c:
            if (r0 != 0) goto L_0x0069
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L_0x0069:
            int r3 = r7.f19497d
            r0.append(r6, r3, r2)
            int r3 = r7.f19497d
            int r3 = r3 + r2
            r7.f19497d = r3
            r2 = 1
            boolean r2 = r7.u(r2)
            if (r2 != 0) goto L_0x0002
        L_0x007a:
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f19497d
            r0.<init>(r6, r2, r1)
            goto L_0x008d
        L_0x0084:
            int r2 = r7.f19497d
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L_0x008d:
            int r2 = r7.f19497d
            int r2 = r2 + r1
            r7.f19497d = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.a.w0():java.lang.String");
    }

    public final String x() {
        StringBuilder sb = new StringBuilder(" at line ");
        sb.append(this.f19499f + 1);
        sb.append(" column ");
        sb.append((this.f19497d - this.f19500g) + 1);
        sb.append(" path ");
        StringBuilder sb2 = new StringBuilder("$");
        int i6 = this.f19505m;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f19504l[i9];
            if (i10 == 1 || i10 == 2) {
                sb2.append('[');
                sb2.append(this.f19507o[i9]);
                sb2.append(']');
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                sb2.append('.');
                String str = this.f19506n[i9];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        sb.append(sb2.toString());
        return sb.toString();
    }

    public final b x0() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        switch (i6) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final boolean y() {
        int i6 = this.f19501h;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 5) {
            this.f19501h = 0;
            int[] iArr = this.f19507o;
            int i9 = this.f19505m - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        } else if (i6 == 6) {
            this.f19501h = 0;
            int[] iArr2 = this.f19507o;
            int i10 = this.f19505m - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        } else {
            throw new IllegalStateException("Expected a boolean but was " + x0() + x());
        }
    }

    public final void y0(int i6) {
        int i9 = this.f19505m;
        int[] iArr = this.f19504l;
        if (i9 == iArr.length) {
            int i10 = i9 * 2;
            this.f19504l = Arrays.copyOf(iArr, i10);
            this.f19507o = Arrays.copyOf(this.f19507o, i10);
            this.f19506n = (String[]) Arrays.copyOf(this.f19506n, i10);
        }
        int[] iArr2 = this.f19504l;
        int i11 = this.f19505m;
        this.f19505m = i11 + 1;
        iArr2[i11] = i6;
    }

    public final char z0() {
        int i6;
        if (this.f19497d != this.f19498e || u(1)) {
            int i9 = this.f19497d;
            int i10 = i9 + 1;
            this.f19497d = i10;
            char[] cArr = this.f19496c;
            char c9 = cArr[i9];
            if (c9 == 10) {
                this.f19499f++;
                this.f19500g = i10;
            } else if (!(c9 == '\"' || c9 == '\'' || c9 == '/' || c9 == '\\')) {
                if (c9 == 'b') {
                    return 8;
                }
                if (c9 == 'f') {
                    return 12;
                }
                if (c9 == 'n') {
                    return 10;
                }
                if (c9 == 'r') {
                    return 13;
                }
                if (c9 == 't') {
                    return 9;
                }
                if (c9 != 'u') {
                    C0("Invalid escape sequence");
                    throw null;
                } else if (i9 + 5 <= this.f19498e || u(4)) {
                    int i11 = this.f19497d;
                    int i12 = i11 + 4;
                    char c10 = 0;
                    while (i11 < i12) {
                        char c11 = cArr[i11];
                        char c12 = (char) (c10 << 4);
                        if (c11 >= '0' && c11 <= '9') {
                            i6 = c11 - '0';
                        } else if (c11 >= 'a' && c11 <= 'f') {
                            i6 = c11 - 'W';
                        } else if (c11 < 'A' || c11 > 'F') {
                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f19497d, 4)));
                        } else {
                            i6 = c11 - '7';
                        }
                        c10 = (char) (i6 + c12);
                        i11++;
                    }
                    this.f19497d += 4;
                    return c10;
                } else {
                    C0("Unterminated escape sequence");
                    throw null;
                }
            }
            return c9;
        }
        C0("Unterminated escape sequence");
        throw null;
    }
}
