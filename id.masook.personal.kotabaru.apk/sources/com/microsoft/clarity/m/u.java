package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.l.a;
import kotlin.jvm.internal.k;

public final class u implements b {

    /* renamed from: a  reason: collision with root package name */
    public final s f15191a;

    /* renamed from: b  reason: collision with root package name */
    public final long f15192b;

    /* renamed from: c  reason: collision with root package name */
    public final K f15193c;

    public u(long j, K k2, s sVar) {
        k.f(sVar, "parserFactory");
        this.f15191a = sVar;
        this.f15192b = j;
        this.f15193c = k2;
    }

    public final a a() {
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:167:0x049f, code lost:
        r8 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x04a1, code lost:
        r7 = r40.c();
        r0 = r39;
        r3 = 2;
        r4 = false;
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04bf, code lost:
        throw new com.microsoft.clarity.c.d("Unknown SkPicture tag ".concat(r7), "Tag", com.microsoft.clarity.m.u.class.getName());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0126, code lost:
        r34 = r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.microsoft.clarity.m.d r40) {
        /*
            r39 = this;
            r0 = r39
            r1 = r40
            r3 = 2
            r4 = 0
            r6 = 1
            java.lang.String r7 = "buffer"
            kotlin.jvm.internal.k.f(r1, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.String r16 = r40.c()
            r17 = r7
            r18 = r9
            r19 = r10
            r20 = r11
            r21 = r12
            r22 = r13
            r23 = r14
            r7 = r16
        L_0x0052:
            java.lang.String r9 = "eof "
            boolean r9 = kotlin.jvm.internal.k.a(r7, r9)
            if (r9 != 0) goto L_0x04c0
            int r9 = r7.hashCode()
            r10 = 75
            switch(r9) {
                case 3002409: goto L_0x048f;
                case 3026845: goto L_0x0266;
                case 3135084: goto L_0x023c;
                case 3235914: goto L_0x0208;
                case 3435441: goto L_0x01e7;
                case 3445930: goto L_0x01bc;
                case 3451324: goto L_0x0196;
                case 3496342: goto L_0x012d;
                case 3533483: goto L_0x00c5;
                case 3566649: goto L_0x009a;
                case 3616049: goto L_0x0065;
                default: goto L_0x0063;
            }
        L_0x0063:
            goto L_0x04ac
        L_0x0065:
            java.lang.String r9 = "vert"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L_0x04ac
            long r12 = r0.f15192b
            int r7 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0079
            com.microsoft.clarity.m.A r7 = new com.microsoft.clarity.m.A
            r7.<init>()
            goto L_0x007e
        L_0x0079:
            com.microsoft.clarity.m.z r7 = new com.microsoft.clarity.m.z
            r7.<init>()
        L_0x007e:
            int r9 = r40.l()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11 = 0
        L_0x0088:
            if (r11 >= r9) goto L_0x0093
            com.microsoft.clarity.models.display.common.Vertices r12 = r7.a(r1)
            r10.add(r12)
            int r11 = r11 + r6
            goto L_0x0088
        L_0x0093:
            r21 = r10
        L_0x0095:
            r9 = 1
            r10 = 3
            r11 = 2
            goto L_0x04a1
        L_0x009a:
            java.lang.String r9 = "tpfc"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L_0x04ac
            com.microsoft.clarity.m.s r7 = r0.f15191a
            com.microsoft.clarity.m.x r9 = new com.microsoft.clarity.m.x
            com.microsoft.clarity.g.e0 r10 = r7.f15189a
            com.microsoft.clarity.p.c r7 = r7.f15190b
            r9.<init>(r10, r7)
            int r7 = r40.l()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11 = 0
        L_0x00b7:
            if (r11 >= r7) goto L_0x00c2
            com.microsoft.clarity.models.display.typefaces.Typeface r12 = r9.a(r1)
            r10.add(r12)
            int r11 = r11 + r6
            goto L_0x00b7
        L_0x00c2:
            r18 = r10
            goto L_0x0095
        L_0x00c5:
            java.lang.String r9 = "slug"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L_0x04ac
            com.microsoft.clarity.m.s r7 = r0.f15191a
            long r9 = r0.f15192b
            com.microsoft.clarity.g.K r11 = r0.f15193c
            com.microsoft.clarity.m.l r7 = r7.a(r9, r11)
            java.lang.String r9 = "paintParser"
            kotlin.jvm.internal.k.f(r7, r9)
            int r9 = r40.l()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11 = 0
        L_0x00e6:
            if (r11 >= r9) goto L_0x0126
            r40.i()
            int r12 = r40.l()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r14 = 0
        L_0x00f5:
            if (r14 >= r12) goto L_0x0100
            com.microsoft.clarity.models.display.paints.Paint r2 = r7.a(r1, r8)
            r13.add(r2)
            int r14 = r14 + r6
            goto L_0x00f5
        L_0x0100:
            com.microsoft.clarity.models.display.common.Point r2 = new com.microsoft.clarity.models.display.common.Point
            float r12 = r40.b()
            float r13 = r40.b()
            r2.<init>(r12, r13)
            int r2 = r40.d()
            if (r2 < 0) goto L_0x0117
            r12 = 65536(0x10000, float:9.18355E-41)
            if (r12 >= r2) goto L_0x0119
        L_0x0117:
            r2 = 128(0x80, float:1.794E-43)
        L_0x0119:
            r1.a(r2, r4)
            com.microsoft.clarity.models.display.blobs.Slug r2 = new com.microsoft.clarity.models.display.blobs.Slug
            r2.<init>()
            r10.add(r2)
            int r11 = r11 + r6
            goto L_0x00e6
        L_0x0126:
            r34 = r8
            r9 = 1
            r10 = 3
            r11 = 2
            goto L_0x049f
        L_0x012d:
            java.lang.String r2 = "read"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            long r12 = r0.f15192b
            com.microsoft.clarity.g.K r2 = r0.f15193c
            int r7 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0143
            com.microsoft.clarity.m.k r7 = new com.microsoft.clarity.m.k
            r7.<init>(r2)
            goto L_0x0154
        L_0x0143:
            r9 = 92
            int r7 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r7 >= 0) goto L_0x014f
            com.microsoft.clarity.m.i r7 = new com.microsoft.clarity.m.i
            r7.<init>(r2)
            goto L_0x0154
        L_0x014f:
            com.microsoft.clarity.m.j r7 = new com.microsoft.clarity.m.j
            r7.<init>(r12, r2)
        L_0x0154:
            int r2 = r40.l()
            int r9 = r1.f15171b
            int r9 = r9 + r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0160:
            r10 = 0
        L_0x0161:
            int r11 = r1.f15171b
            if (r11 >= r9) goto L_0x0192
            com.microsoft.clarity.models.display.commands.DisplayCommand r11 = r7.a(r1)
            if (r11 == 0) goto L_0x0161
            if (r10 == 0) goto L_0x0172
            boolean r12 = r11 instanceof com.microsoft.clarity.models.display.commands.Restore
            if (r12 == 0) goto L_0x0172
            goto L_0x0160
        L_0x0172:
            boolean r12 = r2.isEmpty()
            if (r12 != 0) goto L_0x018e
            boolean r12 = r11 instanceof com.microsoft.clarity.models.display.commands.DrawViewAnnotation
            if (r12 == 0) goto L_0x018e
            r12 = r11
            com.microsoft.clarity.models.display.commands.DrawViewAnnotation r12 = (com.microsoft.clarity.models.display.commands.DrawViewAnnotation) r12
            boolean r12 = r12.isClipRectSource()
            if (r12 == 0) goto L_0x018e
            int r10 = V3.b.s(r2)
            r2.set(r10, r11)
            r10 = 1
            goto L_0x0161
        L_0x018e:
            r2.add(r11)
            goto L_0x0161
        L_0x0192:
            r17 = r2
            goto L_0x0095
        L_0x0196:
            java.lang.String r2 = "pth "
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            int r2 = r40.l()
            r40.l()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r9 = 0
        L_0x01ab:
            if (r9 >= r2) goto L_0x01b8
            com.microsoft.clarity.models.display.paths.Path r10 = com.microsoft.clarity.m.t.b(r40)
            if (r10 == 0) goto L_0x01b6
            r7.add(r10)
        L_0x01b6:
            int r9 = r9 + r6
            goto L_0x01ab
        L_0x01b8:
            r23 = r7
            goto L_0x0095
        L_0x01bc:
            java.lang.String r2 = "pnt "
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            com.microsoft.clarity.m.s r2 = r0.f15191a
            long r9 = r0.f15192b
            com.microsoft.clarity.g.K r7 = r0.f15193c
            com.microsoft.clarity.m.l r2 = r2.a(r9, r7)
            int r7 = r40.l()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
        L_0x01d8:
            if (r10 >= r7) goto L_0x01e3
            com.microsoft.clarity.models.display.paints.Paint r11 = r2.a(r1, r8)
            r9.add(r11)
            int r10 = r10 + r6
            goto L_0x01d8
        L_0x01e3:
            r22 = r9
            goto L_0x0095
        L_0x01e7:
            java.lang.String r2 = "pctr"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            com.microsoft.clarity.m.s r2 = r0.f15191a
            com.microsoft.clarity.g.K r7 = r0.f15193c
            com.microsoft.clarity.m.v r9 = new com.microsoft.clarity.m.v
            r9.<init>(r2, r7)
            int r2 = r40.l()
            r7 = 0
        L_0x01fd:
            if (r7 >= r2) goto L_0x0126
            com.microsoft.clarity.m.a r10 = r9.a(r1)
            r15.add(r10)
            int r7 = r7 + r6
            goto L_0x01fd
        L_0x0208:
            java.lang.String r2 = "imag"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            long r9 = r0.f15192b
            r11 = 78
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 >= 0) goto L_0x021e
            com.microsoft.clarity.m.g r2 = new com.microsoft.clarity.m.g
            r2.<init>()
            goto L_0x0223
        L_0x021e:
            com.microsoft.clarity.m.f r2 = new com.microsoft.clarity.m.f
            r2.<init>()
        L_0x0223:
            int r7 = r40.l()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
        L_0x022d:
            if (r10 >= r7) goto L_0x0238
            com.microsoft.clarity.models.display.images.Image r11 = r2.a(r1)
            r9.add(r11)
            int r10 = r10 + r6
            goto L_0x022d
        L_0x0238:
            r19 = r9
            goto L_0x0095
        L_0x023c:
            java.lang.String r2 = "fact"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            r40.l()
            int r2 = r40.d()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = 0
        L_0x0251:
            if (r8 >= r2) goto L_0x0263
            int r9 = r40.g()
            java.lang.String r9 = r1.a(r9)
            kotlin.jvm.internal.k.c(r9)
            r7.add(r9)
            int r8 = r8 + r6
            goto L_0x0251
        L_0x0263:
            r8 = r7
            goto L_0x0095
        L_0x0266:
            java.lang.String r2 = "blob"
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L_0x04ac
            int r2 = r40.l()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r9 = 0
        L_0x0278:
            if (r9 >= r2) goto L_0x0489
            com.microsoft.clarity.models.display.common.Rect r10 = r40.i()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L_0x0283:
            int r12 = r40.d()
            if (r12 != 0) goto L_0x0293
            com.microsoft.clarity.models.display.blobs.TextBlob r12 = new com.microsoft.clarity.models.display.blobs.TextBlob
            r12.<init>(r10, r11)
            r7.add(r12)
            int r9 = r9 + r6
            goto L_0x0278
        L_0x0293:
            byte r13 = r40.a()
            byte r14 = r40.a()
            if (r14 == 0) goto L_0x029f
            r14 = 1
            goto L_0x02a0
        L_0x029f:
            r14 = 0
        L_0x02a0:
            r1.a(r3, r4)
            if (r14 == 0) goto L_0x02a8
            r40.l()
        L_0x02a8:
            com.microsoft.clarity.models.display.common.Point r5 = new com.microsoft.clarity.models.display.common.Point
            float r6 = r40.b()
            float r3 = r40.b()
            r5.<init>(r6, r3)
            int r3 = r40.l()
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 & r3
            if (r6 == 0) goto L_0x02d7
            int r6 = r3 >>> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            r20 = r7
            double r6 = (double) r6
            r34 = r8
            r35 = r9
            double r8 = (double) r4
            r36 = r10
            r37 = r11
            r4 = 2
            double r10 = (double) r4
            double r8 = r8 * r10
            double r8 = r8 + r6
            float r4 = (float) r8
        L_0x02d4:
            r26 = r4
            goto L_0x02e6
        L_0x02d7:
            r20 = r7
            r34 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            float r4 = r40.b()
            goto L_0x02d4
        L_0x02e6:
            r4 = 1073741824(0x40000000, float:2.0)
            r4 = r4 & r3
            if (r4 == 0) goto L_0x02f6
            float r4 = r40.b()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r27 = r4
            goto L_0x02f8
        L_0x02f6:
            r27 = 0
        L_0x02f8:
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            r4 = r4 & r3
            if (r4 == 0) goto L_0x0308
            float r4 = r40.b()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r28 = r4
            goto L_0x030a
        L_0x0308:
            r28 = 0
        L_0x030a:
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r3 & r4
            if (r3 == 0) goto L_0x0329
            int r3 = r40.d()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            if (r3 >= 0) goto L_0x0320
            r7 = 0
            r1.a(r3, r7)
            r29 = r4
            goto L_0x032b
        L_0x0320:
            r4 = 1
            int r3 = r3 - r4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r29 = r3
            goto L_0x032b
        L_0x0329:
            r29 = 0
        L_0x032b:
            int r3 = r40.l()
            r4 = 3
            int r7 = r3 + 3
            r4 = 2
            int r7 = r7 >>> r4
            int r7 = r7 << r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r8 = 0
        L_0x033b:
            if (r8 >= r12) goto L_0x0353
            int r9 = r40.k()
            int r10 = r40.k()
            int r10 = r10 << 8
            int r10 = r10 + r9
            H7.m r9 = new H7.m
            r9.<init>(r10)
            r4.add(r9)
            r9 = 1
            int r8 = r8 + r9
            goto L_0x033b
        L_0x0353:
            int r7 = r7 - r3
            r3 = 0
            r1.a(r7, r3)
            int r7 = r40.l()
            r8 = 3
            int r9 = r7 + 3
            r8 = 2
            int r9 = r9 >>> r8
            int r9 = r9 << r8
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r11 = 1
            java.lang.Integer r24 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r25 = java.lang.Integer.valueOf(r8)
            r38 = 4
            java.lang.Integer r16 = java.lang.Integer.valueOf(r38)
            r6 = 4
            java.lang.Integer[] r8 = new java.lang.Integer[r6]
            r8[r3] = r10
            r8[r11] = r24
            r3 = 2
            r8[r3] = r25
            r3 = 3
            r8[r3] = r16
            java.util.ArrayList r3 = V3.b.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r10 = 0
        L_0x038c:
            if (r10 >= r12) goto L_0x03c0
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Object r6 = r3.get(r13)
            java.lang.String r0 = "scalarsPerPositions[pos]"
            kotlin.jvm.internal.k.e(r6, r0)
            java.lang.Number r6 = (java.lang.Number) r6
            int r0 = r6.intValue()
            r6 = 0
        L_0x03a3:
            if (r6 >= r0) goto L_0x03b7
            float r24 = r40.b()
            r25 = r0
            java.lang.Float r0 = java.lang.Float.valueOf(r24)
            r11.add(r0)
            r0 = 1
            int r6 = r6 + r0
            r0 = r25
            goto L_0x03a3
        L_0x03b7:
            r0 = 1
            r8.add(r11)
            int r10 = r10 + r0
            r0 = r39
            r6 = 4
            goto L_0x038c
        L_0x03c0:
            int r9 = r9 - r7
            r0 = 0
            r1.a(r9, r0)
            if (r14 == 0) goto L_0x0403
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r3 = r40.l()
            r6 = 3
            int r7 = r3 + 3
            r6 = 2
            int r7 = r7 >>> r6
            int r7 = r7 << r6
            r6 = 0
        L_0x03d7:
            if (r6 >= r12) goto L_0x03e8
            int r9 = r40.l()
            H7.m r10 = new H7.m
            r10.<init>(r9)
            r0.add(r10)
            r9 = 1
            int r6 = r6 + r9
            goto L_0x03d7
        L_0x03e8:
            r9 = 1
            int r7 = r7 - r3
            r3 = 0
            r1.a(r7, r3)
            int r6 = r40.l()
            r10 = 3
            int r7 = r6 + 3
            r11 = 2
            int r7 = r7 >>> r11
            int r7 = r7 << r11
            java.lang.String r12 = r1.a(r6)
            int r7 = r7 - r6
            r1.a(r7, r3)
            r33 = r12
            goto L_0x040a
        L_0x0403:
            r3 = 0
            r9 = 1
            r10 = 3
            r11 = 2
            r0 = 0
            r33 = 0
        L_0x040a:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = I7.o.L(r4)
            r6.<init>(r7)
            java.util.Iterator r4 = r4.iterator()
        L_0x0417:
            boolean r7 = r4.hasNext()
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r7 == 0) goto L_0x0437
            java.lang.Object r7 = r4.next()
            H7.m r7 = (H7.m) r7
            int r7 = r7.f2053a
            r14 = r4
            long r3 = (long) r7
            long r3 = r3 & r12
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r6.add(r3)
            r4 = r14
            r3 = 0
            goto L_0x0417
        L_0x0437:
            java.util.ArrayList r3 = I7.n.q0(r6)
            if (r0 == 0) goto L_0x0465
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = I7.o.L(r0)
            r4.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x044a:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0462
            java.lang.Object r6 = r0.next()
            H7.m r6 = (H7.m) r6
            int r6 = r6.f2053a
            long r6 = (long) r6
            long r6 = r6 & r12
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r4.add(r6)
            goto L_0x044a
        L_0x0462:
            r32 = r4
            goto L_0x0467
        L_0x0465:
            r32 = 0
        L_0x0467:
            com.microsoft.clarity.models.display.blobs.TextBlobRun r0 = new com.microsoft.clarity.models.display.blobs.TextBlobRun
            r24 = r0
            r25 = r5
            r30 = r3
            r31 = r8
            r24.<init>(r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r3 = r37
            r3.add(r0)
            r0 = r39
            r11 = r3
            r7 = r20
            r8 = r34
            r9 = r35
            r10 = r36
            r3 = 2
            r4 = 0
            r6 = 1
            goto L_0x0283
        L_0x0489:
            r20 = r7
            r34 = r8
            goto L_0x0095
        L_0x048f:
            r34 = r8
            r9 = 1
            r10 = 3
            r11 = 2
            java.lang.String r0 = "aray"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L_0x04ac
            r40.l()
        L_0x049f:
            r8 = r34
        L_0x04a1:
            java.lang.String r7 = r40.c()
            r0 = r39
            r3 = 2
            r4 = 0
            r6 = 1
            goto L_0x0052
        L_0x04ac:
            com.microsoft.clarity.c.d r0 = new com.microsoft.clarity.c.d
            java.lang.String r1 = "Unknown SkPicture tag "
            java.lang.String r1 = r1.concat(r7)
            java.lang.Class<com.microsoft.clarity.m.u> r2 = com.microsoft.clarity.m.u.class
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "Tag"
            r0.<init>(r1, r3, r2)
            throw r0
        L_0x04c0:
            com.microsoft.clarity.m.a r0 = new com.microsoft.clarity.m.a
            r16 = r0
            r24 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.m.u.a(com.microsoft.clarity.m.d):java.lang.Object");
    }
}
