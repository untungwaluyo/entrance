package J8;

import G.h;
import H7.g;
import I7.n;
import I7.w;
import I8.B;
import I8.C0109i;
import I8.E;
import I8.y;
import V7.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import v7.C1806a;
import z4.d;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f3224a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c9) {
        if ('0' <= c9 && c9 < ':') {
            return c9 - '0';
        }
        if ('a' <= c9 && c9 < 'g') {
            return c9 - 'W';
        }
        if ('A' <= c9 && c9 < 'G') {
            return c9 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c9);
    }

    public static final LinkedHashMap b(ArrayList arrayList) {
        String str = y.f2924b;
        y g5 = d.g("/", false);
        f fVar = r2;
        f fVar2 = new f(g5, true, (String) null, 0, 0, 0, 0, 0, 0, 0, (Long) null, (Long) null, (Long) null, 65532);
        LinkedHashMap J9 = w.J(new g(g5, fVar));
        for (f fVar3 : n.l0(arrayList, new h(3))) {
            if (((f) J9.put(fVar3.f3235a, fVar3)) == null) {
                while (true) {
                    y yVar = fVar3.f3235a;
                    y c9 = yVar.c();
                    if (c9 == null) {
                        break;
                    }
                    f fVar4 = (f) J9.get(c9);
                    if (fVar4 != null) {
                        fVar4.f3250q.add(yVar);
                        break;
                    }
                    f fVar5 = r3;
                    f fVar6 = new f(c9, true, (String) null, 0, 0, 0, 0, 0, 0, 0, (Long) null, (Long) null, (Long) null, 65532);
                    f fVar7 = fVar5;
                    J9.put(c9, fVar7);
                    fVar7.f3250q.add(yVar);
                    fVar3 = fVar7;
                }
            }
        }
        return J9;
    }

    public static final String c(int i6) {
        C1806a.a(16);
        String num = Integer.toString(i6, 16);
        k.e(num, "toString(...)");
        return "0x".concat(num);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: kotlin.jvm.internal.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: kotlin.jvm.internal.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: kotlin.jvm.internal.t} */
    /* JADX WARNING: type inference failed for: r13v0, types: [kotlin.jvm.internal.s, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v0, types: [kotlin.jvm.internal.s, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v0, types: [kotlin.jvm.internal.s, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final J8.f d(I8.B r32) {
        /*
            r11 = r32
            int r0 = r32.r()
            r1 = 33639248(0x2014b50, float:9.499037E-38)
            if (r0 != r1) goto L_0x0169
            r0 = 4
            r11.p0(r0)
            short r0 = r32.w()
            r1 = 65535(0xffff, float:9.1834E-41)
            r2 = r0 & r1
            r0 = r0 & 1
            if (r0 != 0) goto L_0x0151
            short r0 = r32.w()
            r12 = r0 & r1
            short r0 = r32.w()
            r16 = r0 & r1
            short r0 = r32.w()
            r15 = r0 & r1
            int r0 = r32.r()
            long r2 = (long) r0
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r21 = r2 & r4
            kotlin.jvm.internal.s r13 = new kotlin.jvm.internal.s
            r13.<init>()
            int r0 = r32.r()
            long r2 = (long) r0
            long r2 = r2 & r4
            r13.f20329a = r2
            kotlin.jvm.internal.s r14 = new kotlin.jvm.internal.s
            r14.<init>()
            int r0 = r32.r()
            long r2 = (long) r0
            long r2 = r2 & r4
            r14.f20329a = r2
            short r0 = r32.w()
            r0 = r0 & r1
            short r2 = r32.w()
            r10 = r2 & r1
            short r2 = r32.w()
            r9 = r2 & r1
            r1 = 8
            r11.p0(r1)
            kotlin.jvm.internal.s r8 = new kotlin.jvm.internal.s
            r8.<init>()
            int r1 = r32.r()
            long r1 = (long) r1
            long r1 = r1 & r4
            r8.f20329a = r1
            long r0 = (long) r0
            java.lang.String r7 = r11.x(r0)
            r6 = 0
            boolean r0 = d8.l.E(r7, r6)
            if (r0 != 0) goto L_0x0149
            long r0 = r14.f20329a
            r17 = 0
            r2 = 8
            int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x0092
            long r0 = (long) r2
            r19 = r7
            goto L_0x0096
        L_0x0092:
            r19 = r7
            r0 = r17
        L_0x0096:
            long r6 = r13.f20329a
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x009e
            long r6 = (long) r2
            long r0 = r0 + r6
        L_0x009e:
            long r6 = r8.f20329a
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x00a6
            long r2 = (long) r2
            long r0 = r0 + r2
        L_0x00a6:
            r23 = r0
            kotlin.jvm.internal.t r7 = new kotlin.jvm.internal.t
            r7.<init>()
            kotlin.jvm.internal.t r6 = new kotlin.jvm.internal.t
            r6.<init>()
            kotlin.jvm.internal.t r5 = new kotlin.jvm.internal.t
            r5.<init>()
            kotlin.jvm.internal.q r4 = new kotlin.jvm.internal.q
            r4.<init>()
            J8.h r2 = new J8.h
            r0 = r2
            r1 = r4
            r25 = r15
            r15 = r2
            r2 = r23
            r26 = r12
            r12 = r4
            r4 = r14
            r27 = r5
            r5 = r32
            r20 = r6
            r28 = r14
            r14 = 0
            r6 = r13
            r29 = r19
            r19 = r7
            r7 = r8
            r30 = r8
            r8 = r19
            r14 = r9
            r9 = r20
            r31 = r13
            r13 = r10
            r10 = r27
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10)
            e(r11, r13, r15)
            int r0 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r0 <= 0) goto L_0x00fb
            boolean r0 = r12.f20327a
            if (r0 == 0) goto L_0x00f3
            goto L_0x00fb
        L_0x00f3:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "bad zip: zip64 extra required but absent"
            r0.<init>(r1)
            throw r0
        L_0x00fb:
            long r0 = (long) r14
            java.lang.String r5 = r11.x(r0)
            java.lang.String r0 = I8.y.f2924b
            java.lang.String r0 = "/"
            r1 = 0
            I8.y r2 = z4.d.g(r0, r1)
            r3 = r29
            I8.y r4 = r2.e(r3)
            boolean r0 = d8.s.v(r3, r0, r1)
            J8.f r1 = new J8.f
            r2 = r1
            r3 = r31
            long r8 = r3.f20329a
            r3 = r28
            long r10 = r3.f20329a
            r3 = r30
            long r13 = r3.f20329a
            r3 = r19
            java.lang.Object r3 = r3.f20330a
            r17 = r3
            java.lang.Long r17 = (java.lang.Long) r17
            r3 = r20
            java.lang.Object r3 = r3.f20330a
            r18 = r3
            java.lang.Long r18 = (java.lang.Long) r18
            r3 = r27
            java.lang.Object r3 = r3.f20330a
            r19 = r3
            java.lang.Long r19 = (java.lang.Long) r19
            r20 = 57344(0xe000, float:8.0356E-41)
            r3 = r4
            r4 = r0
            r6 = r21
            r12 = r26
            r15 = r25
            r2.<init>(r3, r4, r5, r6, r8, r10, r12, r13, r15, r16, r17, r18, r19, r20)
            return r1
        L_0x0149:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "bad zip: filename contains 0x00"
            r0.<init>(r1)
            throw r0
        L_0x0151:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "unsupported zip: general purpose bit flag="
            r1.<init>(r3)
            java.lang.String r2 = c(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0169:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "bad zip: expected "
            r3.<init>(r4)
            java.lang.String r1 = c(r1)
            r3.append(r1)
            java.lang.String r1 = " but was "
            r3.append(r1)
            java.lang.String r0 = c(r0)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: J8.b.d(I8.B):J8.f");
    }

    public static final void e(B b9, int i6, p pVar) {
        long j = (long) i6;
        while (j != 0) {
            if (j >= 4) {
                short w7 = b9.w() & 65535;
                long w9 = ((long) b9.w()) & 65535;
                long j5 = j - ((long) 4);
                if (j5 >= w9) {
                    b9.n0(w9);
                    C0109i iVar = b9.f2851b;
                    long j9 = iVar.f2893b;
                    pVar.invoke(Integer.valueOf(w7), Long.valueOf(w9));
                    long j10 = (iVar.f2893b + w9) - j9;
                    int i9 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
                    if (i9 >= 0) {
                        if (i9 > 0) {
                            iVar.C0(j10);
                        }
                        j = j5 - w9;
                    } else {
                        throw new IOException(j.e(w7, "unsupported zip: too many bytes processed for "));
                    }
                } else {
                    throw new IOException("bad zip: truncated value in extra field");
                }
            } else {
                throw new IOException("bad zip: truncated header in extra field");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v5, types: [kotlin.jvm.internal.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v0, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public static final f f(B b9, f fVar) {
        B b10 = b9;
        f fVar2 = fVar;
        int r7 = b9.r();
        if (r7 == 67324752) {
            b10.p0(2);
            short w7 = b9.w();
            short s3 = w7 & 65535;
            if ((w7 & 1) == 0) {
                b10.p0(18);
                short w9 = b9.w() & 65535;
                b10.p0(((long) b9.w()) & 65535);
                if (fVar2 == null) {
                    b10.p0((long) w9);
                    return null;
                }
                ? obj = new Object();
                ? obj2 = new Object();
                ? obj3 = new Object();
                e(b10, w9, new g(b10, (t) obj, (t) obj2, (t) obj3));
                Long l5 = fVar2.f3245l;
                Long l7 = fVar2.f3246m;
                return new f(fVar2.f3235a, fVar2.f3236b, fVar2.f3237c, fVar2.f3238d, fVar2.f3239e, fVar2.f3240f, fVar2.f3241g, fVar2.f3242h, fVar2.f3243i, fVar2.j, fVar2.f3244k, l5, l7, (Integer) obj.f20330a, (Integer) obj2.f20330a, (Integer) obj3.f20330a);
            }
            throw new IOException("unsupported zip: general purpose bit flag=" + c(s3));
        }
        throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(r7));
    }

    public static final int g(E e9, int i6) {
        int i9;
        k.f(e9, "<this>");
        int i10 = i6 + 1;
        int length = e9.f2863e.length;
        int[] iArr = e9.f2864f;
        k.f(iArr, "<this>");
        int i11 = length - 1;
        int i12 = 0;
        while (true) {
            if (i12 <= i11) {
                i9 = (i12 + i11) >>> 1;
                int i13 = iArr[i9];
                if (i13 >= i10) {
                    if (i13 <= i10) {
                        break;
                    }
                    i11 = i9 - 1;
                } else {
                    i12 = i9 + 1;
                }
            } else {
                i9 = (-i12) - 1;
                break;
            }
        }
        if (i9 >= 0) {
            return i9;
        }
        return ~i9;
    }
}
