package A1;

import I8.B;
import I8.C0109i;
import I8.l;
import I8.x;
import d8.C0857a;
import io.sentry.hints.i;
import io.sentry.internal.debugmeta.c;
import java.io.EOFException;
import java.io.IOException;

public final class e extends d {

    /* renamed from: l  reason: collision with root package name */
    public static final l f18l = i.u("'\\");

    /* renamed from: m  reason: collision with root package name */
    public static final l f19m = i.u("\"\\");

    /* renamed from: n  reason: collision with root package name */
    public static final l f20n = i.u("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: f  reason: collision with root package name */
    public final B f21f;

    /* renamed from: g  reason: collision with root package name */
    public final C0109i f22g;

    /* renamed from: h  reason: collision with root package name */
    public int f23h = 0;

    /* renamed from: i  reason: collision with root package name */
    public long f24i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public String f25k;

    static {
        l lVar = l.f2894d;
        i.u("\n\r");
        i.u("*/");
    }

    public e(B b9) {
        this.f15b = new int[32];
        this.f16c = new String[32];
        this.f17d = new int[32];
        this.f21f = b9;
        this.f22g = b9.f2851b;
        p0(6);
    }

    public final String A0(l lVar) {
        StringBuilder sb = null;
        while (true) {
            long d9 = this.f21f.d(lVar);
            if (d9 != -1) {
                C0109i iVar = this.f22g;
                if (iVar.t(d9) == 92) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(iVar.z0(d9, C0857a.f15772a));
                    iVar.r0();
                    sb.append(C0());
                } else if (sb == null) {
                    String z0 = iVar.z0(d9, C0857a.f15772a);
                    iVar.r0();
                    return z0;
                } else {
                    sb.append(iVar.z0(d9, C0857a.f15772a));
                    iVar.r0();
                    return sb.toString();
                }
            } else {
                t0("Unterminated string");
                throw null;
            }
        }
    }

    public final String B0() {
        long d9 = this.f21f.d(f20n);
        C0109i iVar = this.f22g;
        if (d9 == -1) {
            return iVar.A0();
        }
        iVar.getClass();
        return iVar.z0(d9, C0857a.f15772a);
    }

    public final char C0() {
        int i6;
        B b9 = this.f21f;
        if (b9.L(1)) {
            C0109i iVar = this.f22g;
            byte r02 = iVar.r0();
            if (r02 == 10 || r02 == 34 || r02 == 39 || r02 == 47 || r02 == 92) {
                return (char) r02;
            }
            if (r02 == 98) {
                return 8;
            }
            if (r02 == 102) {
                return 12;
            }
            if (r02 == 110) {
                return 10;
            }
            if (r02 == 114) {
                return 13;
            }
            if (r02 == 116) {
                return 9;
            }
            if (r02 != 117) {
                t0("Invalid escape sequence: \\" + ((char) r02));
                throw null;
            } else if (b9.L(4)) {
                char c9 = 0;
                for (int i9 = 0; i9 < 4; i9++) {
                    byte t2 = iVar.t((long) i9);
                    char c10 = (char) (c9 << 4);
                    if (t2 >= 48 && t2 <= 57) {
                        i6 = t2 - 48;
                    } else if (t2 >= 97 && t2 <= 102) {
                        i6 = t2 - 87;
                    } else if (t2 < 65 || t2 > 70) {
                        t0("\\u".concat(iVar.z0(4, C0857a.f15772a)));
                        throw null;
                    } else {
                        i6 = t2 - 55;
                    }
                    c9 = (char) (i6 + c10);
                }
                iVar.C0(4);
                return c9;
            } else {
                throw new EOFException("Unterminated escape sequence at path " + r());
            }
        } else {
            t0("Unterminated escape sequence");
            throw null;
        }
    }

    public final void D0(l lVar) {
        while (true) {
            long d9 = this.f21f.d(lVar);
            if (d9 != -1) {
                C0109i iVar = this.f22g;
                if (iVar.t(d9) == 92) {
                    iVar.C0(d9 + 1);
                    C0();
                } else {
                    iVar.C0(d9 + 1);
                    return;
                }
            } else {
                t0("Unterminated string");
                throw null;
            }
        }
    }

    public final void b() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 3) {
            p0(1);
            this.f17d[this.f14a - 1] = 0;
            this.f23h = 0;
            return;
        }
        throw new RuntimeException("Expected BEGIN_ARRAY but was " + c.r(n0()) + " at path " + r());
    }

    public final void close() {
        this.f23h = 0;
        this.f15b[0] = 8;
        this.f14a = 1;
        this.f22g.b();
        this.f21f.close();
    }

    public final void e() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 1) {
            p0(3);
            this.f23h = 0;
            return;
        }
        throw new RuntimeException("Expected BEGIN_OBJECT but was " + c.r(n0()) + " at path " + r());
    }

    public final void n() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 4) {
            int i9 = this.f14a;
            this.f14a = i9 - 1;
            int[] iArr = this.f17d;
            int i10 = i9 - 2;
            iArr[i10] = iArr[i10] + 1;
            this.f23h = 0;
            return;
        }
        throw new RuntimeException("Expected END_ARRAY but was " + c.r(n0()) + " at path " + r());
    }

    public final int n0() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        switch (i6) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    public final void p() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 2) {
            int i9 = this.f14a;
            int i10 = i9 - 1;
            this.f14a = i10;
            this.f16c[i10] = null;
            int[] iArr = this.f17d;
            int i11 = i9 - 2;
            iArr[i11] = iArr[i11] + 1;
            this.f23h = 0;
            return;
        }
        throw new RuntimeException("Expected END_OBJECT but was " + c.r(n0()) + " at path " + r());
    }

    public final int q0(c cVar) {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 < 12 || i6 > 15) {
            return -1;
        }
        if (i6 == 15) {
            return w0(this.f25k, cVar);
        }
        int X2 = this.f21f.X((x) cVar.f18996c);
        if (X2 != -1) {
            this.f23h = 0;
            this.f16c[this.f14a - 1] = ((String[]) cVar.f18995b)[X2];
            return X2;
        }
        String str = this.f16c[this.f14a - 1];
        String y02 = y0();
        int w02 = w0(y02, cVar);
        if (w02 == -1) {
            this.f23h = 15;
            this.f25k = y02;
            this.f16c[this.f14a - 1] = str;
        }
        return w02;
    }

    public final void r0() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 14) {
            long d9 = this.f21f.d(f20n);
            C0109i iVar = this.f22g;
            if (d9 == -1) {
                d9 = iVar.f2893b;
            }
            iVar.C0(d9);
        } else if (i6 == 13) {
            D0(f19m);
        } else if (i6 == 12) {
            D0(f18l);
        } else if (i6 != 15) {
            throw new RuntimeException("Expected a name but was " + c.r(n0()) + " at path " + r());
        }
        this.f23h = 0;
        this.f16c[this.f14a - 1] = "null";
    }

    public final void s0() {
        int i6 = 0;
        do {
            int i9 = this.f23h;
            if (i9 == 0) {
                i9 = v0();
            }
            if (i9 == 3) {
                p0(1);
            } else if (i9 == 1) {
                p0(3);
            } else {
                if (i9 == 4) {
                    i6--;
                    if (i6 >= 0) {
                        this.f14a--;
                    } else {
                        throw new RuntimeException("Expected a value but was " + c.r(n0()) + " at path " + r());
                    }
                } else if (i9 == 2) {
                    i6--;
                    if (i6 >= 0) {
                        this.f14a--;
                    } else {
                        throw new RuntimeException("Expected a value but was " + c.r(n0()) + " at path " + r());
                    }
                } else {
                    C0109i iVar = this.f22g;
                    if (i9 == 14 || i9 == 10) {
                        long d9 = this.f21f.d(f20n);
                        if (d9 == -1) {
                            d9 = iVar.f2893b;
                        }
                        iVar.C0(d9);
                    } else if (i9 == 9 || i9 == 13) {
                        D0(f19m);
                    } else if (i9 == 8 || i9 == 12) {
                        D0(f18l);
                    } else if (i9 == 17) {
                        iVar.C0((long) this.j);
                    } else if (i9 == 18) {
                        throw new RuntimeException("Expected a value but was " + c.r(n0()) + " at path " + r());
                    }
                }
                this.f23h = 0;
            }
            i6++;
            this.f23h = 0;
        } while (i6 != 0);
        int[] iArr = this.f17d;
        int i10 = this.f14a - 1;
        iArr[i10] = iArr[i10] + 1;
        this.f16c[i10] = "null";
    }

    public final boolean t() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 2 || i6 == 4 || i6 == 18) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "JsonReader(" + this.f21f + ")";
    }

    public final boolean u() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 5) {
            this.f23h = 0;
            int[] iArr = this.f17d;
            int i9 = this.f14a - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        } else if (i6 == 6) {
            this.f23h = 0;
            int[] iArr2 = this.f17d;
            int i10 = this.f14a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        } else {
            throw new RuntimeException("Expected a boolean but was " + c.r(n0()) + " at path " + r());
        }
    }

    public final void u0() {
        t0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0199, code lost:
        if (x0(r1) != false) goto L_0x0152;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x019b, code lost:
        if (r4 != 2) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x019d, code lost:
        if (r10 == false) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01a3, code lost:
        if (r11 != Long.MIN_VALUE) goto L_0x01a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01a5, code lost:
        if (r13 == false) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x01ab, code lost:
        if (r11 != 0) goto L_0x01af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x01ad, code lost:
        if (r13 != false) goto L_0x01c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01af, code lost:
        if (r13 == false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x01b2, code lost:
        r11 = -r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01b3, code lost:
        r0.f24i = r11;
        r9.C0((long) r5);
        r0.f23h = 16;
        r16 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x01c0, code lost:
        if (r4 == 2) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x01c3, code lost:
        if (r4 == 4) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x01c6, code lost:
        if (r4 != 7) goto L_0x0152;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x01c8, code lost:
        r0.j = r5;
        r0.f23h = 17;
        r16 = 17;
     */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x00f4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int v0() {
        /*
            r21 = this;
            r0 = r21
            int[] r1 = r0.f15b
            int r2 = r0.f14a
            r3 = 1
            int r2 = r2 - r3
            r4 = r1[r2]
            r5 = 0
            r8 = 93
            r10 = 6
            r11 = 3
            r12 = 59
            r13 = 44
            r14 = 7
            r15 = 4
            r6 = 5
            r7 = 2
            I8.i r9 = r0.f22g
            if (r4 != r3) goto L_0x001f
            r1[r2] = r7
        L_0x001d:
            r1 = 0
            goto L_0x007c
        L_0x001f:
            if (r4 != r7) goto L_0x003b
            int r1 = r0.z0(r3)
            r9.r0()
            if (r1 == r13) goto L_0x001d
            if (r1 == r12) goto L_0x0037
            if (r1 != r8) goto L_0x0031
            r0.f23h = r15
            return r15
        L_0x0031:
            java.lang.String r1 = "Unterminated array"
            r0.t0(r1)
            throw r5
        L_0x0037:
            r21.u0()
            throw r5
        L_0x003b:
            if (r4 == r11) goto L_0x003f
            if (r4 != r6) goto L_0x0042
        L_0x003f:
            r5 = 4
            goto L_0x024c
        L_0x0042:
            if (r4 != r15) goto L_0x005f
            r1[r2] = r6
            int r1 = r0.z0(r3)
            r9.r0()
            r2 = 58
            if (r1 == r2) goto L_0x001d
            r2 = 61
            if (r1 == r2) goto L_0x005b
            java.lang.String r1 = "Expected ':'"
            r0.t0(r1)
            throw r5
        L_0x005b:
            r21.u0()
            throw r5
        L_0x005f:
            if (r4 != r10) goto L_0x0064
            r1[r2] = r14
            goto L_0x001d
        L_0x0064:
            if (r4 != r14) goto L_0x0077
            r1 = 0
            int r1 = r0.z0(r1)
            r2 = -1
            if (r1 != r2) goto L_0x0073
            r1 = 18
            r0.f23h = r1
            return r1
        L_0x0073:
            r21.u0()
            throw r5
        L_0x0077:
            r1 = 0
            r2 = 8
            if (r4 == r2) goto L_0x0244
        L_0x007c:
            int r2 = r0.z0(r3)
            r1 = 34
            if (r2 == r1) goto L_0x023c
            r1 = 39
            if (r2 == r1) goto L_0x0237
            if (r2 == r13) goto L_0x0226
            if (r2 == r12) goto L_0x0226
            r1 = 91
            if (r2 == r1) goto L_0x021f
            if (r2 == r8) goto L_0x0216
            r1 = 123(0x7b, float:1.72E-43)
            if (r2 == r1) goto L_0x0210
            r1 = 0
            byte r4 = r9.t(r1)
            I8.B r8 = r0.f21f
            r12 = 116(0x74, float:1.63E-43)
            if (r4 == r12) goto L_0x00c7
            r12 = 84
            if (r4 != r12) goto L_0x00a7
            goto L_0x00c7
        L_0x00a7:
            r12 = 102(0x66, float:1.43E-43)
            if (r4 == r12) goto L_0x00c1
            r12 = 70
            if (r4 != r12) goto L_0x00b0
            goto L_0x00c1
        L_0x00b0:
            r12 = 110(0x6e, float:1.54E-43)
            if (r4 == r12) goto L_0x00bb
            r12 = 78
            if (r4 != r12) goto L_0x00b9
            goto L_0x00bb
        L_0x00b9:
            r13 = 0
            goto L_0x010f
        L_0x00bb:
            java.lang.String r4 = "null"
            java.lang.String r12 = "NULL"
            r13 = 7
            goto L_0x00cc
        L_0x00c1:
            java.lang.String r4 = "false"
            java.lang.String r12 = "FALSE"
            r13 = 6
            goto L_0x00cc
        L_0x00c7:
            java.lang.String r4 = "true"
            java.lang.String r12 = "TRUE"
            r13 = 5
        L_0x00cc:
            int r5 = r4.length()
            r14 = 1
        L_0x00d1:
            if (r14 >= r5) goto L_0x00f4
            int r15 = r14 + 1
            long r10 = (long) r15
            boolean r10 = r8.L(r10)
            if (r10 != 0) goto L_0x00dd
            goto L_0x00b9
        L_0x00dd:
            long r10 = (long) r14
            byte r10 = r9.t(r10)
            char r11 = r4.charAt(r14)
            if (r10 == r11) goto L_0x00ef
            char r11 = r12.charAt(r14)
            if (r10 == r11) goto L_0x00ef
            goto L_0x00b9
        L_0x00ef:
            r14 = r15
            r10 = 6
            r11 = 3
            r15 = 4
            goto L_0x00d1
        L_0x00f4:
            int r4 = r5 + 1
            long r10 = (long) r4
            boolean r4 = r8.L(r10)
            if (r4 == 0) goto L_0x0109
            long r10 = (long) r5
            byte r4 = r9.t(r10)
            boolean r4 = r0.x0(r4)
            if (r4 == 0) goto L_0x0109
            goto L_0x00b9
        L_0x0109:
            long r4 = (long) r5
            r9.C0(r4)
            r0.f23h = r13
        L_0x010f:
            if (r13 == 0) goto L_0x0112
            return r13
        L_0x0112:
            r11 = r1
            r4 = 0
            r5 = 0
            r10 = 1
            r13 = 0
        L_0x0117:
            int r14 = r5 + 1
            long r1 = (long) r14
            boolean r1 = r8.L(r1)
            if (r1 != 0) goto L_0x0122
            goto L_0x019b
        L_0x0122:
            long r1 = (long) r5
            byte r1 = r9.t(r1)
            r2 = 43
            if (r1 == r2) goto L_0x01eb
            r2 = 69
            if (r1 == r2) goto L_0x01e2
            r2 = 101(0x65, float:1.42E-43)
            if (r1 == r2) goto L_0x01e2
            r2 = 45
            if (r1 == r2) goto L_0x01d7
            r2 = 46
            if (r1 == r2) goto L_0x01d1
            r2 = 48
            if (r1 < r2) goto L_0x0195
            r2 = 57
            if (r1 <= r2) goto L_0x0144
            goto L_0x0195
        L_0x0144:
            if (r4 == r3) goto L_0x0148
            if (r4 != 0) goto L_0x014a
        L_0x0148:
            r2 = 6
            goto L_0x018e
        L_0x014a:
            if (r4 != r7) goto L_0x0179
            r17 = 0
            int r2 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r2 != 0) goto L_0x0156
        L_0x0152:
            r16 = 0
            goto L_0x01f5
        L_0x0156:
            r19 = 10
            long r19 = r19 * r11
            int r1 = r1 + -48
            long r1 = (long) r1
            long r19 = r19 - r1
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r5 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r5 > 0) goto L_0x0171
            if (r5 != 0) goto L_0x016f
            int r1 = (r19 > r11 ? 1 : (r19 == r11 ? 0 : -1))
            if (r1 >= 0) goto L_0x016f
            goto L_0x0171
        L_0x016f:
            r1 = 0
            goto L_0x0172
        L_0x0171:
            r1 = 1
        L_0x0172:
            r10 = r10 & r1
            r11 = r19
            r1 = 7
            r2 = 6
            goto L_0x01f0
        L_0x0179:
            r1 = 3
            if (r4 != r1) goto L_0x0181
            r1 = 7
            r2 = 6
            r4 = 4
            goto L_0x01f0
        L_0x0181:
            r2 = 6
            if (r4 == r6) goto L_0x018a
            if (r4 != r2) goto L_0x0187
            goto L_0x018a
        L_0x0187:
            r1 = 7
            goto L_0x01f0
        L_0x018a:
            r1 = 7
            r4 = 7
            goto L_0x01f0
        L_0x018e:
            int r1 = r1 + -48
            int r1 = -r1
            long r11 = (long) r1
            r1 = 7
            r4 = 2
            goto L_0x01f0
        L_0x0195:
            boolean r1 = r0.x0(r1)
            if (r1 != 0) goto L_0x0152
        L_0x019b:
            if (r4 != r7) goto L_0x01c0
            if (r10 == 0) goto L_0x01c0
            r1 = -9223372036854775808
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x01a7
            if (r13 == 0) goto L_0x01c0
        L_0x01a7:
            r1 = 0
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x01af
            if (r13 != 0) goto L_0x01c0
        L_0x01af:
            if (r13 == 0) goto L_0x01b2
            goto L_0x01b3
        L_0x01b2:
            long r11 = -r11
        L_0x01b3:
            r0.f24i = r11
            long r1 = (long) r5
            r9.C0(r1)
            r1 = 16
            r0.f23h = r1
            r16 = 16
            goto L_0x01f5
        L_0x01c0:
            if (r4 == r7) goto L_0x01c8
            r1 = 4
            if (r4 == r1) goto L_0x01c8
            r1 = 7
            if (r4 != r1) goto L_0x0152
        L_0x01c8:
            r0.j = r5
            r1 = 17
            r0.f23h = r1
            r16 = 17
            goto L_0x01f5
        L_0x01d1:
            r1 = 7
            r2 = 6
            if (r4 != r7) goto L_0x0152
            r4 = 3
            goto L_0x01f0
        L_0x01d7:
            r1 = 7
            r2 = 6
            if (r4 != 0) goto L_0x01de
            r4 = 1
            r13 = 1
            goto L_0x01f0
        L_0x01de:
            if (r4 != r6) goto L_0x0152
        L_0x01e0:
            r4 = 6
            goto L_0x01f0
        L_0x01e2:
            r1 = 7
            r2 = 6
            if (r4 == r7) goto L_0x01e9
            r5 = 4
            if (r4 != r5) goto L_0x0152
        L_0x01e9:
            r4 = 5
            goto L_0x01f0
        L_0x01eb:
            r1 = 7
            r2 = 6
            if (r4 != r6) goto L_0x0152
            goto L_0x01e0
        L_0x01f0:
            r5 = r14
            r1 = 0
            goto L_0x0117
        L_0x01f5:
            if (r16 == 0) goto L_0x01f8
            return r16
        L_0x01f8:
            r1 = 0
            byte r1 = r9.t(r1)
            boolean r1 = r0.x0(r1)
            if (r1 != 0) goto L_0x020b
            java.lang.String r1 = "Expected value"
            r0.t0(r1)
            r1 = 0
            throw r1
        L_0x020b:
            r1 = 0
            r21.u0()
            throw r1
        L_0x0210:
            r9.r0()
            r0.f23h = r3
            return r3
        L_0x0216:
            if (r4 != r3) goto L_0x0226
            r9.r0()
            r1 = 4
            r0.f23h = r1
            return r1
        L_0x021f:
            r9.r0()
            r1 = 3
            r0.f23h = r1
            return r1
        L_0x0226:
            if (r4 == r3) goto L_0x022a
            if (r4 != r7) goto L_0x022c
        L_0x022a:
            r1 = 0
            goto L_0x0233
        L_0x022c:
            java.lang.String r1 = "Unexpected value"
            r0.t0(r1)
            r1 = 0
            throw r1
        L_0x0233:
            r21.u0()
            throw r1
        L_0x0237:
            r1 = r5
            r21.u0()
            throw r1
        L_0x023c:
            r9.r0()
            r1 = 9
            r0.f23h = r1
            return r1
        L_0x0244:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "JsonReader is closed"
            r1.<init>(r2)
            throw r1
        L_0x024c:
            r1[r2] = r5
            r1 = 125(0x7d, float:1.75E-43)
            if (r4 != r6) goto L_0x026e
            int r2 = r0.z0(r3)
            r9.r0()
            if (r2 == r13) goto L_0x026e
            if (r2 == r12) goto L_0x0269
            if (r2 != r1) goto L_0x0262
            r0.f23h = r7
            return r7
        L_0x0262:
            java.lang.String r1 = "Unterminated object"
            r0.t0(r1)
            r1 = 0
            throw r1
        L_0x0269:
            r1 = 0
            r21.u0()
            throw r1
        L_0x026e:
            int r2 = r0.z0(r3)
            r3 = 34
            if (r2 == r3) goto L_0x0298
            r3 = 39
            if (r2 == r3) goto L_0x0290
            if (r2 != r1) goto L_0x028b
            if (r4 == r6) goto L_0x0284
            r9.r0()
            r0.f23h = r7
            return r7
        L_0x0284:
            java.lang.String r1 = "Expected name"
            r0.t0(r1)
            r1 = 0
            throw r1
        L_0x028b:
            r1 = 0
            r21.u0()
            throw r1
        L_0x0290:
            r1 = 0
            r9.r0()
            r21.u0()
            throw r1
        L_0x0298:
            r9.r0()
            r1 = 13
            r0.f23h = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.e.v0():int");
    }

    public final double w() {
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 16) {
            this.f23h = 0;
            int[] iArr = this.f17d;
            int i9 = this.f14a - 1;
            iArr[i9] = iArr[i9] + 1;
            return (double) this.f24i;
        }
        if (i6 == 17) {
            C0109i iVar = this.f22g;
            iVar.getClass();
            this.f25k = iVar.z0((long) this.j, C0857a.f15772a);
        } else if (i6 == 9) {
            this.f25k = A0(f19m);
        } else if (i6 == 8) {
            this.f25k = A0(f18l);
        } else if (i6 == 10) {
            this.f25k = B0();
        } else if (i6 != 11) {
            throw new RuntimeException("Expected a double but was " + c.r(n0()) + " at path " + r());
        }
        this.f23h = 11;
        try {
            double parseDouble = Double.parseDouble(this.f25k);
            if (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble)) {
                throw new IOException("JSON forbids NaN and infinities: " + parseDouble + " at path " + r());
            }
            this.f25k = null;
            this.f23h = 0;
            int[] iArr2 = this.f17d;
            int i10 = this.f14a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return parseDouble;
        } catch (NumberFormatException unused) {
            throw new RuntimeException("Expected a double but was " + this.f25k + " at path " + r());
        }
    }

    public final int w0(String str, c cVar) {
        int length = ((String[]) cVar.f18995b).length;
        for (int i6 = 0; i6 < length; i6++) {
            if (str.equals(((String[]) cVar.f18995b)[i6])) {
                this.f23h = 0;
                this.f16c[this.f14a - 1] = str;
                return i6;
            }
        }
        return -1;
    }

    public final int x() {
        String str;
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 16) {
            long j5 = this.f24i;
            int i9 = (int) j5;
            if (j5 == ((long) i9)) {
                this.f23h = 0;
                int[] iArr = this.f17d;
                int i10 = this.f14a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new RuntimeException("Expected an int but was " + this.f24i + " at path " + r());
        }
        if (i6 == 17) {
            C0109i iVar = this.f22g;
            iVar.getClass();
            this.f25k = iVar.z0((long) this.j, C0857a.f15772a);
        } else if (i6 == 9 || i6 == 8) {
            if (i6 == 9) {
                str = A0(f19m);
            } else {
                str = A0(f18l);
            }
            this.f25k = str;
            try {
                int parseInt = Integer.parseInt(str);
                this.f23h = 0;
                int[] iArr2 = this.f17d;
                int i11 = this.f14a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else if (i6 != 11) {
            throw new RuntimeException("Expected an int but was " + c.r(n0()) + " at path " + r());
        }
        this.f23h = 11;
        try {
            double parseDouble = Double.parseDouble(this.f25k);
            int i12 = (int) parseDouble;
            if (((double) i12) == parseDouble) {
                this.f25k = null;
                this.f23h = 0;
                int[] iArr3 = this.f17d;
                int i13 = this.f14a - 1;
                iArr3[i13] = iArr3[i13] + 1;
                return i12;
            }
            throw new RuntimeException("Expected an int but was " + this.f25k + " at path " + r());
        } catch (NumberFormatException unused2) {
            throw new RuntimeException("Expected an int but was " + this.f25k + " at path " + r());
        }
    }

    public final boolean x0(int i6) {
        if (i6 == 9 || i6 == 10 || i6 == 12 || i6 == 13 || i6 == 32) {
            return false;
        }
        if (i6 != 35) {
            if (i6 == 44) {
                return false;
            }
            if (!(i6 == 47 || i6 == 61)) {
                if (i6 == 123 || i6 == 125 || i6 == 58) {
                    return false;
                }
                if (i6 != 59) {
                    switch (i6) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        u0();
        throw null;
    }

    public final String y() {
        String str;
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 10) {
            str = B0();
        } else if (i6 == 9) {
            str = A0(f19m);
        } else if (i6 == 8) {
            str = A0(f18l);
        } else if (i6 == 11) {
            str = this.f25k;
            this.f25k = null;
        } else if (i6 == 16) {
            str = Long.toString(this.f24i);
        } else if (i6 == 17) {
            C0109i iVar = this.f22g;
            iVar.getClass();
            str = iVar.z0((long) this.j, C0857a.f15772a);
        } else {
            throw new RuntimeException("Expected a string but was " + c.r(n0()) + " at path " + r());
        }
        this.f23h = 0;
        int[] iArr = this.f17d;
        int i9 = this.f14a - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    public final String y0() {
        String str;
        int i6 = this.f23h;
        if (i6 == 0) {
            i6 = v0();
        }
        if (i6 == 14) {
            str = B0();
        } else if (i6 == 13) {
            str = A0(f19m);
        } else if (i6 == 12) {
            str = A0(f18l);
        } else if (i6 == 15) {
            str = this.f25k;
        } else {
            throw new RuntimeException("Expected a name but was " + c.r(n0()) + " at path " + r());
        }
        this.f23h = 0;
        this.f16c[this.f14a - 1] = str;
        return str;
    }

    public final int z0(boolean z9) {
        int i6 = 0;
        while (true) {
            int i9 = i6 + 1;
            B b9 = this.f21f;
            if (b9.L((long) i9)) {
                long j5 = (long) i6;
                C0109i iVar = this.f22g;
                byte t2 = iVar.t(j5);
                if (t2 == 10 || t2 == 32 || t2 == 13 || t2 == 9) {
                    i6 = i9;
                } else {
                    iVar.C0(j5);
                    if (t2 == 47) {
                        if (!b9.L(2)) {
                            return t2;
                        }
                        u0();
                        throw null;
                    } else if (t2 != 35) {
                        return t2;
                    } else {
                        u0();
                        throw null;
                    }
                }
            } else if (!z9) {
                return -1;
            } else {
                throw new EOFException("End of input");
            }
        }
    }
}
