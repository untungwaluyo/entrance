package a5;

import A1.c;
import android.support.v4.media.session.h;
import io.sentry.hints.i;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.j;
import z.e;

/* renamed from: a5.a  reason: case insensitive filesystem */
public class C0263a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Reader f6697a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f6698b = new char[1024];

    /* renamed from: c  reason: collision with root package name */
    public int f6699c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f6700d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f6701e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f6702f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f6703g = 0;

    /* renamed from: h  reason: collision with root package name */
    public long f6704h;

    /* renamed from: i  reason: collision with root package name */
    public int f6705i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public int[] f6706k;

    /* renamed from: l  reason: collision with root package name */
    public int f6707l;

    /* renamed from: m  reason: collision with root package name */
    public String[] f6708m;

    /* renamed from: n  reason: collision with root package name */
    public int[] f6709n;

    /* renamed from: o  reason: collision with root package name */
    public int f6710o = 2;

    static {
        i.f18972d = new i(18);
    }

    public C0263a(Reader reader) {
        int[] iArr = new int[32];
        this.f6706k = iArr;
        this.f6707l = 1;
        iArr[0] = 6;
        this.f6708m = new String[32];
        this.f6709n = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f6697a = reader;
    }

    public final void A0(int i6) {
        int i9 = this.f6707l;
        if (i9 - 1 < 255) {
            int[] iArr = this.f6706k;
            if (i9 == iArr.length) {
                int i10 = i9 * 2;
                this.f6706k = Arrays.copyOf(iArr, i10);
                this.f6709n = Arrays.copyOf(this.f6709n, i10);
                this.f6708m = (String[]) Arrays.copyOf(this.f6708m, i10);
            }
            int[] iArr2 = this.f6706k;
            int i11 = this.f6707l;
            this.f6707l = i11 + 1;
            iArr2[i11] = i6;
            return;
        }
        throw new IOException("Nesting limit 255 reached" + n0());
    }

    public final char B0() {
        int i6;
        if (this.f6699c != this.f6700d || u(1)) {
            int i9 = this.f6699c;
            int i10 = i9 + 1;
            this.f6699c = i10;
            char[] cArr = this.f6698b;
            char c9 = cArr[i9];
            if (c9 != 10) {
                if (c9 != '\"') {
                    if (c9 != '\'') {
                        if (!(c9 == '/' || c9 == '\\')) {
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
                                H0("Invalid escape sequence");
                                throw null;
                            } else if (i9 + 5 <= this.f6700d || u(4)) {
                                int i11 = this.f6699c;
                                int i12 = i11 + 4;
                                int i13 = 0;
                                while (i11 < i12) {
                                    char c10 = cArr[i11];
                                    int i14 = i13 << 4;
                                    if (c10 >= '0' && c10 <= '9') {
                                        i6 = c10 - '0';
                                    } else if (c10 >= 'a' && c10 <= 'f') {
                                        i6 = c10 - 'W';
                                    } else if (c10 < 'A' || c10 > 'F') {
                                        H0("Malformed Unicode escape \\u".concat(new String(cArr, this.f6699c, 4)));
                                        throw null;
                                    } else {
                                        i6 = c10 - '7';
                                    }
                                    i13 = i6 + i14;
                                    i11++;
                                }
                                this.f6699c += 4;
                                return (char) i13;
                            } else {
                                H0("Unterminated escape sequence");
                                throw null;
                            }
                        }
                    }
                }
                return c9;
            } else if (this.f6710o != 3) {
                this.f6701e++;
                this.f6702f = i10;
            } else {
                H0("Cannot escape a newline character in strict mode");
                throw null;
            }
            if (this.f6710o == 3) {
                H0("Invalid escaped character \"'\" in strict mode");
                throw null;
            }
            return c9;
        }
        H0("Unterminated escape sequence");
        throw null;
    }

    public final void C0(int i6) {
        if (i6 != 0) {
            this.f6710o = i6;
            return;
        }
        throw null;
    }

    public final void D0(char c9) {
        do {
            int i6 = this.f6699c;
            int i9 = this.f6700d;
            while (i6 < i9) {
                int i10 = i6 + 1;
                char c10 = this.f6698b[i6];
                if (c10 == c9) {
                    this.f6699c = i10;
                    return;
                } else if (c10 == '\\') {
                    this.f6699c = i10;
                    B0();
                    i6 = this.f6699c;
                    i9 = this.f6700d;
                } else {
                    if (c10 == 10) {
                        this.f6701e++;
                        this.f6702f = i10;
                    }
                    i6 = i10;
                }
            }
            this.f6699c = i6;
        } while (u(1));
        H0("Unterminated string");
        throw null;
    }

    public final void E0() {
        char c9;
        do {
            if (this.f6699c < this.f6700d || u(1)) {
                int i6 = this.f6699c;
                int i9 = i6 + 1;
                this.f6699c = i9;
                c9 = this.f6698b[i6];
                if (c9 == 10) {
                    this.f6701e++;
                    this.f6702f = i9;
                    return;
                }
            } else {
                return;
            }
        } while (c9 != 13);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0048, code lost:
        n();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F0() {
        /*
            r4 = this;
        L_0x0000:
            r0 = 0
        L_0x0001:
            int r1 = r4.f6699c
            int r2 = r1 + r0
            int r3 = r4.f6700d
            if (r2 >= r3) goto L_0x0051
            char[] r2 = r4.f6698b
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L_0x004b
            r2 = 10
            if (r1 == r2) goto L_0x004b
            r2 = 12
            if (r1 == r2) goto L_0x004b
            r2 = 13
            if (r1 == r2) goto L_0x004b
            r2 = 32
            if (r1 == r2) goto L_0x004b
            r2 = 35
            if (r1 == r2) goto L_0x0048
            r2 = 44
            if (r1 == r2) goto L_0x004b
            r2 = 47
            if (r1 == r2) goto L_0x0048
            r2 = 61
            if (r1 == r2) goto L_0x0048
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L_0x004b
            r2 = 58
            if (r1 == r2) goto L_0x004b
            r2 = 59
            if (r1 == r2) goto L_0x0048
            switch(r1) {
                case 91: goto L_0x004b;
                case 92: goto L_0x0048;
                case 93: goto L_0x004b;
                default: goto L_0x0045;
            }
        L_0x0045:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0048:
            r4.n()
        L_0x004b:
            int r1 = r4.f6699c
            int r1 = r1 + r0
            r4.f6699c = r1
            return
        L_0x0051:
            int r1 = r1 + r0
            r4.f6699c = r1
            r0 = 1
            boolean r0 = r4.u(r0)
            if (r0 != 0) goto L_0x0000
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0263a.F0():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0056, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005c, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        r7.f6703g = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G0() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            int r2 = r7.f6703g
            if (r2 != 0) goto L_0x000a
            int r2 = r7.p()
        L_0x000a:
            r3 = 39
            r4 = 34
            java.lang.String r5 = "<skipped>"
            r6 = 1
            switch(r2) {
                case 1: goto L_0x006f;
                case 2: goto L_0x005f;
                case 3: goto L_0x0059;
                case 4: goto L_0x0051;
                case 5: goto L_0x0014;
                case 6: goto L_0x0014;
                case 7: goto L_0x0014;
                case 8: goto L_0x004d;
                case 9: goto L_0x0049;
                case 10: goto L_0x0045;
                case 11: goto L_0x0014;
                case 12: goto L_0x0038;
                case 13: goto L_0x002b;
                case 14: goto L_0x001e;
                case 15: goto L_0x0014;
                case 16: goto L_0x0016;
                case 17: goto L_0x0015;
                default: goto L_0x0014;
            }
        L_0x0014:
            goto L_0x0074
        L_0x0015:
            return
        L_0x0016:
            int r2 = r7.f6699c
            int r3 = r7.f6705i
            int r2 = r2 + r3
            r7.f6699c = r2
            goto L_0x0074
        L_0x001e:
            r7.F0()
            if (r1 != 0) goto L_0x0074
            java.lang.String[] r2 = r7.f6708m
            int r3 = r7.f6707l
            int r3 = r3 - r6
            r2[r3] = r5
            goto L_0x0074
        L_0x002b:
            r7.D0(r4)
            if (r1 != 0) goto L_0x0074
            java.lang.String[] r2 = r7.f6708m
            int r3 = r7.f6707l
            int r3 = r3 - r6
            r2[r3] = r5
            goto L_0x0074
        L_0x0038:
            r7.D0(r3)
            if (r1 != 0) goto L_0x0074
            java.lang.String[] r2 = r7.f6708m
            int r3 = r7.f6707l
            int r3 = r3 - r6
            r2[r3] = r5
            goto L_0x0074
        L_0x0045:
            r7.F0()
            goto L_0x0074
        L_0x0049:
            r7.D0(r4)
            goto L_0x0074
        L_0x004d:
            r7.D0(r3)
            goto L_0x0074
        L_0x0051:
            int r2 = r7.f6707l
            int r2 = r2 - r6
            r7.f6707l = r2
        L_0x0056:
            int r1 = r1 + -1
            goto L_0x0074
        L_0x0059:
            r7.A0(r6)
        L_0x005c:
            int r1 = r1 + 1
            goto L_0x0074
        L_0x005f:
            if (r1 != 0) goto L_0x0069
            java.lang.String[] r2 = r7.f6708m
            int r3 = r7.f6707l
            int r3 = r3 - r6
            r4 = 0
            r2[r3] = r4
        L_0x0069:
            int r2 = r7.f6707l
            int r2 = r2 - r6
            r7.f6707l = r2
            goto L_0x0056
        L_0x006f:
            r2 = 3
            r7.A0(r2)
            goto L_0x005c
        L_0x0074:
            r7.f6703g = r0
            if (r1 > 0) goto L_0x0002
            int[] r0 = r7.f6709n
            int r1 = r7.f6707l
            int r1 = r1 - r6
            r2 = r0[r1]
            int r2 = r2 + r6
            r0[r1] = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0263a.G0():void");
    }

    public final void H0(String str) {
        StringBuilder b9 = e.b(str);
        b9.append(n0());
        b9.append("\nSee ");
        b9.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("malformed-json"));
        throw new IOException(b9.toString());
    }

    public final IllegalStateException I0(String str) {
        String str2;
        if (z0() == 9) {
            str2 = "adapter-not-null-safe";
        } else {
            str2 = "unexpected-json-structure";
        }
        StringBuilder s3 = h.s("Expected ", str, " but was ");
        s3.append(c.t(z0()));
        s3.append(n0());
        s3.append("\nSee ");
        s3.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(str2));
        return new IllegalStateException(s3.toString());
    }

    public final void b() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 3) {
            A0(1);
            this.f6709n[this.f6707l - 1] = 0;
            this.f6703g = 0;
            return;
        }
        throw I0("BEGIN_ARRAY");
    }

    public final void close() {
        this.f6703g = 0;
        this.f6706k[0] = 8;
        this.f6707l = 1;
        this.f6697a.close();
    }

    public final void e() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 1) {
            A0(3);
            this.f6703g = 0;
            return;
        }
        throw I0("BEGIN_OBJECT");
    }

    public final void n() {
        if (this.f6710o != 1) {
            H0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
            throw null;
        }
    }

    public final String n0() {
        return " at line " + (this.f6701e + 1) + " column " + ((this.f6699c - this.f6702f) + 1) + " path " + w(false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01a2, code lost:
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0219, code lost:
        if (y(r1) != false) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x021c, code lost:
        if (r6 != 2) goto L_0x0241;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x021e, code lost:
        if (r11 == false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0224, code lost:
        if (r7 != Long.MIN_VALUE) goto L_0x022b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0226, code lost:
        if (r15 == false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0229, code lost:
        r1 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x022d, code lost:
        if (r7 != 0) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x022f, code lost:
        if (r15 != false) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0231, code lost:
        if (r15 == false) goto L_0x0234;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0234, code lost:
        r7 = -r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0235, code lost:
        r0.f6704h = r7;
        r0.f6699c += r9;
        r10 = 15;
        r0.f6703g = 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0241, code lost:
        if (r6 == r1) goto L_0x0249;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0244, code lost:
        if (r6 == 4) goto L_0x0249;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0247, code lost:
        if (r6 != 7) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0249, code lost:
        r0.f6705i = r9;
        r10 = 16;
        r0.f6703g = 16;
     */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x0160 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x013a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int p() {
        /*
            r19 = this;
            r0 = r19
            int[] r1 = r0.f6706k
            int r2 = r0.f6707l
            r3 = 1
            int r2 = r2 - r3
            r4 = r1[r2]
            char[] r5 = r0.f6698b
            r6 = 0
            r11 = 39
            r12 = 6
            r13 = 93
            r14 = 59
            r15 = 44
            r7 = 3
            r10 = 4
            r8 = 5
            r9 = 2
            if (r4 != r3) goto L_0x0021
            r1[r2] = r9
        L_0x001e:
            r1 = 0
            goto L_0x00de
        L_0x0021:
            if (r4 != r9) goto L_0x003a
            int r1 = r0.u0(r3)
            if (r1 == r15) goto L_0x001e
            if (r1 == r14) goto L_0x0036
            if (r1 != r13) goto L_0x0030
            r0.f6703g = r10
            return r10
        L_0x0030:
            java.lang.String r1 = "Unterminated array"
            r0.H0(r1)
            throw r6
        L_0x0036:
            r19.n()
            goto L_0x001e
        L_0x003a:
            r9 = 125(0x7d, float:1.75E-43)
            if (r4 == r7) goto L_0x0040
            if (r4 != r8) goto L_0x0043
        L_0x0040:
            r3 = 4
            goto L_0x02d7
        L_0x0043:
            if (r4 != r10) goto L_0x0074
            r1[r2] = r8
            int r1 = r0.u0(r3)
            r2 = 58
            if (r1 == r2) goto L_0x001e
            r2 = 61
            if (r1 != r2) goto L_0x006e
            r19.n()
            int r1 = r0.f6699c
            int r2 = r0.f6700d
            if (r1 < r2) goto L_0x0062
            boolean r1 = r0.u(r3)
            if (r1 == 0) goto L_0x001e
        L_0x0062:
            int r1 = r0.f6699c
            char r2 = r5[r1]
            r9 = 62
            if (r2 != r9) goto L_0x001e
            int r1 = r1 + r3
            r0.f6699c = r1
            goto L_0x001e
        L_0x006e:
            java.lang.String r1 = "Expected ':'"
            r0.H0(r1)
            throw r6
        L_0x0074:
            if (r4 != r12) goto L_0x00c0
            int r1 = r0.f6710o
            if (r1 != r3) goto L_0x00b6
            r0.u0(r3)
            int r1 = r0.f6699c
            int r2 = r1 + -1
            r0.f6699c = r2
            int r1 = r1 + 4
            int r2 = r0.f6700d
            if (r1 <= r2) goto L_0x0090
            boolean r1 = r0.u(r8)
            if (r1 != 0) goto L_0x0090
            goto L_0x00b6
        L_0x0090:
            int r1 = r0.f6699c
            char r2 = r5[r1]
            r6 = 41
            if (r2 != r6) goto L_0x00b6
            int r2 = r1 + 1
            char r2 = r5[r2]
            if (r2 != r13) goto L_0x00b6
            int r2 = r1 + 2
            char r2 = r5[r2]
            if (r2 != r9) goto L_0x00b6
            int r2 = r1 + 3
            char r2 = r5[r2]
            if (r2 != r11) goto L_0x00b6
            int r2 = r1 + 4
            char r2 = r5[r2]
            r6 = 10
            if (r2 == r6) goto L_0x00b3
            goto L_0x00b6
        L_0x00b3:
            int r1 = r1 + r8
            r0.f6699c = r1
        L_0x00b6:
            int[] r1 = r0.f6706k
            int r2 = r0.f6707l
            int r2 = r2 - r3
            r6 = 7
            r1[r2] = r6
            goto L_0x001e
        L_0x00c0:
            r6 = 7
            if (r4 != r6) goto L_0x00d9
            r1 = 0
            int r2 = r0.u0(r1)
            r6 = -1
            if (r2 != r6) goto L_0x00d0
            r1 = 17
            r0.f6703g = r1
            return r1
        L_0x00d0:
            r19.n()
            int r2 = r0.f6699c
            int r2 = r2 - r3
            r0.f6699c = r2
            goto L_0x00de
        L_0x00d9:
            r1 = 0
            r2 = 8
            if (r4 == r2) goto L_0x02cf
        L_0x00de:
            int r2 = r0.u0(r3)
            r6 = 34
            if (r2 == r6) goto L_0x02ca
            if (r2 == r11) goto L_0x02c2
            if (r2 == r15) goto L_0x02a8
            if (r2 == r14) goto L_0x02a8
            r6 = 91
            if (r2 == r6) goto L_0x02a4
            if (r2 == r13) goto L_0x029d
            r4 = 123(0x7b, float:1.72E-43)
            if (r2 == r4) goto L_0x0299
            int r2 = r0.f6699c
            int r2 = r2 - r3
            r0.f6699c = r2
            char r2 = r5[r2]
            r4 = 116(0x74, float:1.63E-43)
            if (r2 == r4) goto L_0x0127
            r4 = 84
            if (r2 != r4) goto L_0x0106
            goto L_0x0127
        L_0x0106:
            r4 = 102(0x66, float:1.43E-43)
            if (r2 == r4) goto L_0x0121
            r4 = 70
            if (r2 != r4) goto L_0x010f
            goto L_0x0121
        L_0x010f:
            r4 = 110(0x6e, float:1.54E-43)
            if (r2 == r4) goto L_0x011b
            r4 = 78
            if (r2 != r4) goto L_0x0118
            goto L_0x011b
        L_0x0118:
            r6 = 0
            goto L_0x0182
        L_0x011b:
            java.lang.String r2 = "null"
            java.lang.String r4 = "NULL"
            r6 = 7
            goto L_0x012c
        L_0x0121:
            java.lang.String r2 = "false"
            java.lang.String r4 = "FALSE"
            r6 = 6
            goto L_0x012c
        L_0x0127:
            java.lang.String r2 = "true"
            java.lang.String r4 = "TRUE"
            r6 = 5
        L_0x012c:
            int r9 = r0.f6710o
            if (r9 == r7) goto L_0x0132
            r9 = 1
            goto L_0x0133
        L_0x0132:
            r9 = 0
        L_0x0133:
            int r11 = r2.length()
            r13 = 0
        L_0x0138:
            if (r13 >= r11) goto L_0x0160
            int r14 = r0.f6699c
            int r14 = r14 + r13
            int r15 = r0.f6700d
            if (r14 < r15) goto L_0x014a
            int r14 = r13 + 1
            boolean r14 = r0.u(r14)
            if (r14 != 0) goto L_0x014a
            goto L_0x0118
        L_0x014a:
            int r14 = r0.f6699c
            int r14 = r14 + r13
            char r14 = r5[r14]
            char r15 = r2.charAt(r13)
            if (r14 == r15) goto L_0x015d
            if (r9 == 0) goto L_0x0118
            char r15 = r4.charAt(r13)
            if (r14 != r15) goto L_0x0118
        L_0x015d:
            int r13 = r13 + 1
            goto L_0x0138
        L_0x0160:
            int r2 = r0.f6699c
            int r2 = r2 + r11
            int r4 = r0.f6700d
            if (r2 < r4) goto L_0x016f
            int r2 = r11 + 1
            boolean r2 = r0.u(r2)
            if (r2 == 0) goto L_0x017b
        L_0x016f:
            int r2 = r0.f6699c
            int r2 = r2 + r11
            char r2 = r5[r2]
            boolean r2 = r0.y(r2)
            if (r2 == 0) goto L_0x017b
            goto L_0x0118
        L_0x017b:
            int r2 = r0.f6699c
            int r2 = r2 + r11
            r0.f6699c = r2
            r0.f6703g = r6
        L_0x0182:
            if (r6 == 0) goto L_0x0185
            return r6
        L_0x0185:
            int r2 = r0.f6699c
            int r4 = r0.f6700d
            r13 = 0
            r7 = r13
            r6 = 0
            r9 = 0
            r11 = 1
            r15 = 0
        L_0x0190:
            int r1 = r2 + r9
            if (r1 != r4) goto L_0x01ab
            int r1 = r5.length
            if (r9 != r1) goto L_0x019a
        L_0x0197:
            r10 = 0
            goto L_0x027d
        L_0x019a:
            int r1 = r9 + 1
            boolean r1 = r0.u(r1)
            if (r1 != 0) goto L_0x01a5
        L_0x01a2:
            r1 = 2
            goto L_0x021c
        L_0x01a5:
            int r1 = r0.f6699c
            int r2 = r0.f6700d
            r4 = r2
            r2 = r1
        L_0x01ab:
            int r1 = r2 + r9
            char r1 = r5[r1]
            r10 = 43
            if (r1 == r10) goto L_0x026f
            r10 = 69
            if (r1 == r10) goto L_0x0264
            r10 = 101(0x65, float:1.42E-43)
            if (r1 == r10) goto L_0x0264
            r10 = 45
            if (r1 == r10) goto L_0x0257
            r10 = 46
            if (r1 == r10) goto L_0x0250
            r10 = 48
            if (r1 < r10) goto L_0x0215
            r10 = 57
            if (r1 <= r10) goto L_0x01cc
            goto L_0x0215
        L_0x01cc:
            if (r6 == r3) goto L_0x01d0
            if (r6 != 0) goto L_0x01d3
        L_0x01d0:
            r16 = r4
            goto L_0x020e
        L_0x01d3:
            r10 = 2
            if (r6 != r10) goto L_0x01fe
            int r10 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r10 != 0) goto L_0x01db
            goto L_0x0197
        L_0x01db:
            r17 = 10
            long r17 = r17 * r7
            int r1 = r1 + -48
            r16 = r4
            long r3 = (long) r1
            long r17 = r17 - r3
            r3 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x01f8
            if (r1 != 0) goto L_0x01f6
            int r1 = (r17 > r7 ? 1 : (r17 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x01f6
            goto L_0x01f8
        L_0x01f6:
            r1 = 0
            goto L_0x01f9
        L_0x01f8:
            r1 = 1
        L_0x01f9:
            r11 = r11 & r1
            r7 = r17
            goto L_0x0275
        L_0x01fe:
            r16 = r4
            r1 = 3
            if (r6 != r1) goto L_0x0206
            r6 = 4
            goto L_0x0275
        L_0x0206:
            r1 = 5
            if (r6 == r1) goto L_0x020b
            if (r6 != r12) goto L_0x0275
        L_0x020b:
            r6 = 7
            goto L_0x0275
        L_0x020e:
            int r1 = r1 + -48
            int r1 = -r1
            long r7 = (long) r1
            r6 = 2
            goto L_0x0275
        L_0x0215:
            boolean r1 = r0.y(r1)
            if (r1 != 0) goto L_0x0197
            goto L_0x01a2
        L_0x021c:
            if (r6 != r1) goto L_0x0241
            if (r11 == 0) goto L_0x0229
            r1 = -9223372036854775808
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x022b
            if (r15 == 0) goto L_0x0229
            goto L_0x022b
        L_0x0229:
            r1 = 2
            goto L_0x0241
        L_0x022b:
            int r1 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r1 != 0) goto L_0x0231
            if (r15 != 0) goto L_0x0229
        L_0x0231:
            if (r15 == 0) goto L_0x0234
            goto L_0x0235
        L_0x0234:
            long r7 = -r7
        L_0x0235:
            r0.f6704h = r7
            int r1 = r0.f6699c
            int r1 = r1 + r9
            r0.f6699c = r1
            r10 = 15
            r0.f6703g = r10
            goto L_0x027d
        L_0x0241:
            if (r6 == r1) goto L_0x0249
            r1 = 4
            if (r6 == r1) goto L_0x0249
            r1 = 7
            if (r6 != r1) goto L_0x0197
        L_0x0249:
            r0.f6705i = r9
            r10 = 16
            r0.f6703g = r10
            goto L_0x027d
        L_0x0250:
            r16 = r4
            r1 = 2
            if (r6 != r1) goto L_0x0197
            r6 = 3
            goto L_0x0275
        L_0x0257:
            r16 = r4
            r1 = 2
            if (r6 != 0) goto L_0x025f
            r6 = 1
            r15 = 1
            goto L_0x0275
        L_0x025f:
            r3 = 5
            if (r6 != r3) goto L_0x0197
        L_0x0262:
            r6 = 6
            goto L_0x0275
        L_0x0264:
            r16 = r4
            r1 = 2
            r3 = 5
            if (r6 == r1) goto L_0x026d
            r1 = 4
            if (r6 != r1) goto L_0x0197
        L_0x026d:
            r6 = 5
            goto L_0x0275
        L_0x026f:
            r16 = r4
            r3 = 5
            if (r6 != r3) goto L_0x0197
            goto L_0x0262
        L_0x0275:
            int r9 = r9 + 1
            r4 = r16
            r3 = 1
            r10 = 4
            goto L_0x0190
        L_0x027d:
            if (r10 == 0) goto L_0x0280
            return r10
        L_0x0280:
            int r1 = r0.f6699c
            char r1 = r5[r1]
            boolean r1 = r0.y(r1)
            if (r1 == 0) goto L_0x0292
            r19.n()
            r1 = 10
            r0.f6703g = r1
            return r1
        L_0x0292:
            java.lang.String r1 = "Expected value"
            r0.H0(r1)
            r1 = 0
            throw r1
        L_0x0299:
            r1 = 1
            r0.f6703g = r1
            return r1
        L_0x029d:
            r1 = 1
            if (r4 != r1) goto L_0x02a9
            r2 = 4
            r0.f6703g = r2
            return r2
        L_0x02a4:
            r2 = 3
            r0.f6703g = r2
            return r2
        L_0x02a8:
            r1 = 1
        L_0x02a9:
            if (r4 == r1) goto L_0x02b6
            r2 = 2
            if (r4 != r2) goto L_0x02af
            goto L_0x02b6
        L_0x02af:
            java.lang.String r1 = "Unexpected value"
            r0.H0(r1)
            r1 = 0
            throw r1
        L_0x02b6:
            r19.n()
            int r2 = r0.f6699c
            int r2 = r2 - r1
            r0.f6699c = r2
            r1 = 7
            r0.f6703g = r1
            return r1
        L_0x02c2:
            r19.n()
            r1 = 8
            r0.f6703g = r1
            return r1
        L_0x02ca:
            r1 = 9
            r0.f6703g = r1
            return r1
        L_0x02cf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "JsonReader is closed"
            r1.<init>(r2)
            throw r1
        L_0x02d7:
            r1[r2] = r3
            r1 = 5
            if (r4 != r1) goto L_0x02f5
            r1 = 1
            int r2 = r0.u0(r1)
            if (r2 == r15) goto L_0x02f5
            if (r2 == r14) goto L_0x02f2
            if (r2 != r9) goto L_0x02eb
            r1 = 2
            r0.f6703g = r1
            return r1
        L_0x02eb:
            java.lang.String r1 = "Unterminated object"
            r0.H0(r1)
            r1 = 0
            throw r1
        L_0x02f2:
            r19.n()
        L_0x02f5:
            r1 = 1
            int r2 = r0.u0(r1)
            r3 = 34
            if (r2 == r3) goto L_0x0331
            if (r2 == r11) goto L_0x0329
            java.lang.String r3 = "Expected name"
            if (r2 == r9) goto L_0x031d
            r19.n()
            int r4 = r0.f6699c
            int r4 = r4 - r1
            r0.f6699c = r4
            char r1 = (char) r2
            boolean r1 = r0.y(r1)
            if (r1 == 0) goto L_0x0318
            r1 = 14
            r0.f6703g = r1
            return r1
        L_0x0318:
            r0.H0(r3)
            r1 = 0
            throw r1
        L_0x031d:
            r1 = 0
            r2 = 5
            if (r4 == r2) goto L_0x0325
            r2 = 2
            r0.f6703g = r2
            return r2
        L_0x0325:
            r0.H0(r3)
            throw r1
        L_0x0329:
            r19.n()
            r1 = 12
            r0.f6703g = r1
            return r1
        L_0x0331:
            r1 = 13
            r0.f6703g = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0263a.p():int");
    }

    public final boolean p0() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 5) {
            this.f6703g = 0;
            int[] iArr = this.f6709n;
            int i9 = this.f6707l - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        } else if (i6 == 6) {
            this.f6703g = 0;
            int[] iArr2 = this.f6709n;
            int i10 = this.f6707l - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        } else {
            throw I0("a boolean");
        }
    }

    public final double q0() {
        char c9;
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            this.f6703g = 0;
            int[] iArr = this.f6709n;
            int i9 = this.f6707l - 1;
            iArr[i9] = iArr[i9] + 1;
            return (double) this.f6704h;
        }
        if (i6 == 16) {
            this.j = new String(this.f6698b, this.f6699c, this.f6705i);
            this.f6699c += this.f6705i;
        } else if (i6 == 8 || i6 == 9) {
            if (i6 == 8) {
                c9 = '\'';
            } else {
                c9 = '\"';
            }
            this.j = w0(c9);
        } else if (i6 == 10) {
            this.j = y0();
        } else if (i6 != 11) {
            throw I0("a double");
        }
        this.f6703g = 11;
        double parseDouble = Double.parseDouble(this.j);
        if (this.f6710o == 1 || (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble))) {
            this.j = null;
            this.f6703g = 0;
            int[] iArr2 = this.f6709n;
            int i10 = this.f6707l - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return parseDouble;
        }
        H0("JSON forbids NaN and infinities: " + parseDouble);
        throw null;
    }

    public final void r() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 4) {
            int i9 = this.f6707l;
            this.f6707l = i9 - 1;
            int[] iArr = this.f6709n;
            int i10 = i9 - 2;
            iArr[i10] = iArr[i10] + 1;
            this.f6703g = 0;
            return;
        }
        throw I0("END_ARRAY");
    }

    public final int r0() {
        char c9;
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            long j5 = this.f6704h;
            int i9 = (int) j5;
            if (j5 == ((long) i9)) {
                this.f6703g = 0;
                int[] iArr = this.f6709n;
                int i10 = this.f6707l - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new NumberFormatException("Expected an int but was " + this.f6704h + n0());
        }
        if (i6 == 16) {
            this.j = new String(this.f6698b, this.f6699c, this.f6705i);
            this.f6699c += this.f6705i;
        } else if (i6 == 8 || i6 == 9 || i6 == 10) {
            if (i6 == 10) {
                this.j = y0();
            } else {
                if (i6 == 8) {
                    c9 = '\'';
                } else {
                    c9 = '\"';
                }
                this.j = w0(c9);
            }
            try {
                int parseInt = Integer.parseInt(this.j);
                this.f6703g = 0;
                int[] iArr2 = this.f6709n;
                int i11 = this.f6707l - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw I0("an int");
        }
        this.f6703g = 11;
        double parseDouble = Double.parseDouble(this.j);
        int i12 = (int) parseDouble;
        if (((double) i12) == parseDouble) {
            this.j = null;
            this.f6703g = 0;
            int[] iArr3 = this.f6709n;
            int i13 = this.f6707l - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return i12;
        }
        throw new NumberFormatException("Expected an int but was " + this.j + n0());
    }

    public final long s0() {
        char c9;
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 15) {
            this.f6703g = 0;
            int[] iArr = this.f6709n;
            int i9 = this.f6707l - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f6704h;
        }
        if (i6 == 16) {
            this.j = new String(this.f6698b, this.f6699c, this.f6705i);
            this.f6699c += this.f6705i;
        } else if (i6 == 8 || i6 == 9 || i6 == 10) {
            if (i6 == 10) {
                this.j = y0();
            } else {
                if (i6 == 8) {
                    c9 = '\'';
                } else {
                    c9 = '\"';
                }
                this.j = w0(c9);
            }
            try {
                long parseLong = Long.parseLong(this.j);
                this.f6703g = 0;
                int[] iArr2 = this.f6709n;
                int i10 = this.f6707l - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw I0("a long");
        }
        this.f6703g = 11;
        double parseDouble = Double.parseDouble(this.j);
        long j5 = (long) parseDouble;
        if (((double) j5) == parseDouble) {
            this.j = null;
            this.f6703g = 0;
            int[] iArr3 = this.f6709n;
            int i11 = this.f6707l - 1;
            iArr3[i11] = iArr3[i11] + 1;
            return j5;
        }
        throw new NumberFormatException("Expected a long but was " + this.j + n0());
    }

    public final void t() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 2) {
            int i9 = this.f6707l;
            int i10 = i9 - 1;
            this.f6707l = i10;
            this.f6708m[i10] = null;
            int[] iArr = this.f6709n;
            int i11 = i9 - 2;
            iArr[i11] = iArr[i11] + 1;
            this.f6703g = 0;
            return;
        }
        throw I0("END_OBJECT");
    }

    public final String t0() {
        String str;
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 14) {
            str = y0();
        } else if (i6 == 12) {
            str = w0('\'');
        } else if (i6 == 13) {
            str = w0('\"');
        } else {
            throw I0("a name");
        }
        this.f6703g = 0;
        this.f6708m[this.f6707l - 1] = str;
        return str;
    }

    public final String toString() {
        return C0263a.class.getSimpleName() + n0();
    }

    public final boolean u(int i6) {
        int i9;
        int i10;
        int i11 = this.f6702f;
        int i12 = this.f6699c;
        this.f6702f = i11 - i12;
        int i13 = this.f6700d;
        char[] cArr = this.f6698b;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f6700d = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f6700d = 0;
        }
        this.f6699c = 0;
        do {
            int i15 = this.f6700d;
            int read = this.f6697a.read(cArr, i15, cArr.length - i15);
            if (read == -1) {
                return false;
            }
            i9 = this.f6700d + read;
            this.f6700d = i9;
            if (this.f6701e == 0 && (i10 = this.f6702f) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f6699c++;
                this.f6702f = i10 + 1;
                i6++;
                continue;
            }
        } while (i9 < i6);
        return true;
    }

    public final int u0(boolean z9) {
        int i6 = this.f6699c;
        int i9 = this.f6700d;
        while (true) {
            if (i6 == i9) {
                this.f6699c = i6;
                if (u(1)) {
                    i6 = this.f6699c;
                    i9 = this.f6700d;
                } else if (!z9) {
                    return -1;
                } else {
                    throw new EOFException("End of input" + n0());
                }
            }
            int i10 = i6 + 1;
            char[] cArr = this.f6698b;
            char c9 = cArr[i6];
            if (c9 == 10) {
                this.f6701e++;
                this.f6702f = i10;
            } else if (!(c9 == ' ' || c9 == 13 || c9 == 9)) {
                if (c9 == '/') {
                    this.f6699c = i10;
                    if (i10 == i9) {
                        this.f6699c = i6;
                        boolean u9 = u(2);
                        this.f6699c++;
                        if (!u9) {
                            return c9;
                        }
                    }
                    n();
                    int i11 = this.f6699c;
                    char c10 = cArr[i11];
                    if (c10 == '*') {
                        this.f6699c = i11 + 1;
                        while (true) {
                            if (this.f6699c + 2 <= this.f6700d || u(2)) {
                                int i12 = this.f6699c;
                                if (cArr[i12] != 10) {
                                    int i13 = 0;
                                    while (i13 < 2) {
                                        if (cArr[this.f6699c + i13] == "*/".charAt(i13)) {
                                            i13++;
                                        }
                                    }
                                    i6 = this.f6699c + 2;
                                    i9 = this.f6700d;
                                    break;
                                }
                                this.f6701e++;
                                this.f6702f = i12 + 1;
                                this.f6699c++;
                            } else {
                                H0("Unterminated comment");
                                throw null;
                            }
                        }
                    } else if (c10 != '/') {
                        return c9;
                    } else {
                        this.f6699c = i11 + 1;
                        E0();
                        i6 = this.f6699c;
                        i9 = this.f6700d;
                    }
                } else if (c9 == '#') {
                    this.f6699c = i10;
                    n();
                    E0();
                    i6 = this.f6699c;
                    i9 = this.f6700d;
                } else {
                    this.f6699c = i10;
                    return c9;
                }
            }
            i6 = i10;
        }
    }

    public final void v0() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 7) {
            this.f6703g = 0;
            int[] iArr = this.f6709n;
            int i9 = this.f6707l - 1;
            iArr[i9] = iArr[i9] + 1;
            return;
        }
        throw I0("null");
    }

    public final String w(boolean z9) {
        StringBuilder sb = new StringBuilder("$");
        int i6 = 0;
        while (true) {
            int i9 = this.f6707l;
            if (i6 >= i9) {
                return sb.toString();
            }
            int i10 = this.f6706k[i6];
            switch (i10) {
                case 1:
                case 2:
                    int i11 = this.f6709n[i6];
                    if (z9 && i11 > 0 && i6 == i9 - 1) {
                        i11--;
                    }
                    sb.append('[');
                    sb.append(i11);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f6708m[i6];
                    if (str == null) {
                        break;
                    } else {
                        sb.append(str);
                        break;
                    }
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(j.e(i10, "Unknown scope value: "));
            }
            i6++;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        r11.f6699c = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
        if (r1 != null) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006b, code lost:
        if (r1 != null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006d, code lost:
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007b, code lost:
        r1.append(r5, r3, r2 - r3);
        r11.f6699c = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String w0(char r12) {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            int r2 = r11.f6699c
            int r3 = r11.f6700d
        L_0x0006:
            r4 = r3
            r3 = r2
        L_0x0008:
            char[] r5 = r11.f6698b
            r6 = 1
            r7 = 16
            if (r2 >= r4) goto L_0x006b
            int r8 = r2 + 1
            char r2 = r5[r2]
            int r9 = r11.f6710o
            r10 = 3
            if (r9 != r10) goto L_0x0023
            r9 = 32
            if (r2 < r9) goto L_0x001d
            goto L_0x0023
        L_0x001d:
            java.lang.String r12 = "Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode"
            r11.H0(r12)
            throw r0
        L_0x0023:
            if (r2 != r12) goto L_0x0039
            r11.f6699c = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L_0x0031
            java.lang.String r12 = new java.lang.String
            r12.<init>(r5, r3, r8)
            return r12
        L_0x0031:
            r1.append(r5, r3, r8)
            java.lang.String r12 = r1.toString()
            return r12
        L_0x0039:
            r9 = 92
            if (r2 != r9) goto L_0x005e
            r11.f6699c = r8
            int r8 = r8 - r3
            int r2 = r8 + -1
            if (r1 != 0) goto L_0x004f
            int r8 = r8 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r8, r7)
            r1.<init>(r4)
        L_0x004f:
            r1.append(r5, r3, r2)
            char r2 = r11.B0()
            r1.append(r2)
            int r2 = r11.f6699c
            int r3 = r11.f6700d
            goto L_0x0006
        L_0x005e:
            r5 = 10
            if (r2 != r5) goto L_0x0069
            int r2 = r11.f6701e
            int r2 = r2 + r6
            r11.f6701e = r2
            r11.f6702f = r8
        L_0x0069:
            r2 = r8
            goto L_0x0008
        L_0x006b:
            if (r1 != 0) goto L_0x007b
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r7)
            r4.<init>(r1)
            r1 = r4
        L_0x007b:
            int r4 = r2 - r3
            r1.append(r5, r3, r4)
            r11.f6699c = r2
            boolean r2 = r11.u(r6)
            if (r2 == 0) goto L_0x008a
            goto L_0x0002
        L_0x008a:
            java.lang.String r12 = "Unterminated string"
            r11.H0(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0263a.w0(char):java.lang.String");
    }

    public final boolean x() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 2 || i6 == 4 || i6 == 17) {
            return false;
        }
        return true;
    }

    public final String x0() {
        String str;
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
        }
        if (i6 == 10) {
            str = y0();
        } else if (i6 == 8) {
            str = w0('\'');
        } else if (i6 == 9) {
            str = w0('\"');
        } else if (i6 == 11) {
            str = this.j;
            this.j = null;
        } else if (i6 == 15) {
            str = Long.toString(this.f6704h);
        } else if (i6 == 16) {
            str = new String(this.f6698b, this.f6699c, this.f6705i);
            this.f6699c += this.f6705i;
        } else {
            throw I0("a string");
        }
        this.f6703g = 0;
        int[] iArr = this.f6709n;
        int i9 = this.f6707l - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    public final boolean y(char c9) {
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
    public final java.lang.String y0() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L_0x0002:
            r2 = 0
        L_0x0003:
            int r3 = r7.f6699c
            int r4 = r3 + r2
            int r5 = r7.f6700d
            char[] r6 = r7.f6698b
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
            int r3 = r7.f6699c
            r0.append(r6, r3, r2)
            int r3 = r7.f6699c
            int r3 = r3 + r2
            r7.f6699c = r3
            r2 = 1
            boolean r2 = r7.u(r2)
            if (r2 != 0) goto L_0x0002
        L_0x007a:
            if (r0 != 0) goto L_0x0084
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f6699c
            r0.<init>(r6, r2, r1)
            goto L_0x008d
        L_0x0084:
            int r2 = r7.f6699c
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L_0x008d:
            int r2 = r7.f6699c
            int r2 = r2 + r1
            r7.f6699c = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.C0263a.y0():java.lang.String");
    }

    public final int z0() {
        int i6 = this.f6703g;
        if (i6 == 0) {
            i6 = p();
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
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                throw new AssertionError();
        }
    }
}
