package z1;

import io.sentry.internal.debugmeta.c;

/* renamed from: z1.g  reason: case insensitive filesystem */
public abstract class C1905g {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24614a = c.z("ty", "d");

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v15, resolved type: v1.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v16, resolved type: v1.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v67, resolved type: v1.b} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v1, types: [w1.b] */
    /* JADX WARNING: type inference failed for: r7v26 */
    /* JADX WARNING: type inference failed for: r9v5 */
    /* JADX WARNING: type inference failed for: r9v6 */
    /* JADX WARNING: type inference failed for: r9v7 */
    /* JADX WARNING: type inference failed for: r9v8 */
    /* JADX WARNING: type inference failed for: r9v9 */
    /* JADX WARNING: type inference failed for: r9v10 */
    /* JADX WARNING: type inference failed for: r7v31 */
    /* JADX WARNING: type inference failed for: r7v33 */
    /* JADX WARNING: type inference failed for: r7v40 */
    /* JADX WARNING: type inference failed for: r13v27, types: [w1.a] */
    /* JADX WARNING: type inference failed for: r17v19, types: [w1.l] */
    /* JADX WARNING: type inference failed for: r18v24, types: [w1.d] */
    /* JADX WARNING: type inference failed for: r18v25, types: [w1.e] */
    /* JADX WARNING: type inference failed for: r9v19 */
    /* JADX WARNING: type inference failed for: r9v20 */
    /* JADX WARNING: type inference failed for: r9v21 */
    /* JADX WARNING: type inference failed for: r13v28, types: [w1.i] */
    /* JADX WARNING: type inference failed for: r7v66 */
    /* JADX WARNING: type inference failed for: r13v29, types: [w1.i] */
    /* JADX WARNING: type inference failed for: r19v22, types: [w1.h] */
    /* JADX WARNING: type inference failed for: r18v26, types: [w1.o] */
    /* JADX WARNING: type inference failed for: r7v69 */
    /* JADX WARNING: type inference failed for: r13v30, types: [w1.p] */
    /* JADX WARNING: type inference failed for: r7v70 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static w1.C1810b a(A1.e r32, p1.h r33) {
        /*
            r0 = r32
            r1 = r33
            java.lang.String r2 = "o"
            java.lang.String r3 = "g"
            java.lang.String r4 = "d"
            r5 = 3
            r6 = 4
            r7 = 0
            r9 = 0
            r10 = 5
            r11 = 1
            r32.e()
            r12 = 2
            r13 = 2
        L_0x0015:
            boolean r14 = r32.t()
            if (r14 == 0) goto L_0x0036
            io.sentry.internal.debugmeta.c r14 = f24614a
            int r14 = r0.q0(r14)
            if (r14 == 0) goto L_0x0031
            if (r14 == r11) goto L_0x002c
            r32.r0()
            r32.s0()
            goto L_0x0015
        L_0x002c:
            int r13 = r32.x()
            goto L_0x0015
        L_0x0031:
            java.lang.String r14 = r32.y()
            goto L_0x0037
        L_0x0036:
            r14 = r7
        L_0x0037:
            if (r14 != 0) goto L_0x003a
            return r7
        L_0x003a:
            r15 = 0
            r16 = 100
            int r17 = r14.hashCode()
            switch(r17) {
                case 3239: goto L_0x00e5;
                case 3270: goto L_0x00d9;
                case 3295: goto L_0x00cd;
                case 3307: goto L_0x00c1;
                case 3308: goto L_0x00b6;
                case 3488: goto L_0x00ab;
                case 3633: goto L_0x00a0;
                case 3634: goto L_0x0095;
                case 3646: goto L_0x0088;
                case 3669: goto L_0x007b;
                case 3679: goto L_0x006e;
                case 3681: goto L_0x0061;
                case 3705: goto L_0x0054;
                case 3710: goto L_0x0047;
                default: goto L_0x0044;
            }
        L_0x0044:
            r8 = -1
            goto L_0x00f0
        L_0x0047:
            java.lang.String r8 = "tr"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x0050
            goto L_0x0044
        L_0x0050:
            r8 = 13
            goto L_0x00f0
        L_0x0054:
            java.lang.String r8 = "tm"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x005d
            goto L_0x0044
        L_0x005d:
            r8 = 12
            goto L_0x00f0
        L_0x0061:
            java.lang.String r8 = "st"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x006a
            goto L_0x0044
        L_0x006a:
            r8 = 11
            goto L_0x00f0
        L_0x006e:
            java.lang.String r8 = "sr"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x0077
            goto L_0x0044
        L_0x0077:
            r8 = 10
            goto L_0x00f0
        L_0x007b:
            java.lang.String r8 = "sh"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x0084
            goto L_0x0044
        L_0x0084:
            r8 = 9
            goto L_0x00f0
        L_0x0088:
            java.lang.String r8 = "rp"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x0091
            goto L_0x0044
        L_0x0091:
            r8 = 8
            goto L_0x00f0
        L_0x0095:
            java.lang.String r8 = "rd"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x009e
            goto L_0x0044
        L_0x009e:
            r8 = 7
            goto L_0x00f0
        L_0x00a0:
            java.lang.String r8 = "rc"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00a9
            goto L_0x0044
        L_0x00a9:
            r8 = 6
            goto L_0x00f0
        L_0x00ab:
            java.lang.String r8 = "mm"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00b4
            goto L_0x0044
        L_0x00b4:
            r8 = 5
            goto L_0x00f0
        L_0x00b6:
            java.lang.String r8 = "gs"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00bf
            goto L_0x0044
        L_0x00bf:
            r8 = 4
            goto L_0x00f0
        L_0x00c1:
            java.lang.String r8 = "gr"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00cb
            goto L_0x0044
        L_0x00cb:
            r8 = 3
            goto L_0x00f0
        L_0x00cd:
            java.lang.String r8 = "gf"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00d7
            goto L_0x0044
        L_0x00d7:
            r8 = 2
            goto L_0x00f0
        L_0x00d9:
            java.lang.String r8 = "fl"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00e3
            goto L_0x0044
        L_0x00e3:
            r8 = 1
            goto L_0x00f0
        L_0x00e5:
            java.lang.String r8 = "el"
            boolean r8 = r14.equals(r8)
            if (r8 != 0) goto L_0x00ef
            goto L_0x0044
        L_0x00ef:
            r8 = 0
        L_0x00f0:
            switch(r8) {
                case 0: goto L_0x06f9;
                case 1: goto L_0x0687;
                case 2: goto L_0x05df;
                case 3: goto L_0x0598;
                case 4: goto L_0x0461;
                case 5: goto L_0x0414;
                case 6: goto L_0x03ce;
                case 7: goto L_0x0398;
                case 8: goto L_0x0352;
                case 9: goto L_0x030d;
                case 10: goto L_0x0275;
                case 11: goto L_0x0165;
                case 12: goto L_0x0104;
                case 13: goto L_0x00fe;
                default: goto L_0x00f3;
            }
        L_0x00f3:
            java.lang.String r1 = "Unknown shape type "
            java.lang.String r1 = r1.concat(r14)
            B1.c.b(r1)
            goto L_0x074c
        L_0x00fe:
            v1.d r7 = z1.C1901c.a(r32, r33)
            goto L_0x074c
        L_0x0104:
            io.sentry.internal.debugmeta.c r2 = z1.C1897C.f24597a
            r14 = r7
            r16 = r14
            r17 = r16
            r18 = r17
            r15 = 0
            r19 = 0
        L_0x0110:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x015d
            io.sentry.internal.debugmeta.c r2 = z1.C1897C.f24597a
            int r2 = r0.q0(r2)
            if (r2 == 0) goto L_0x0158
            if (r2 == r11) goto L_0x0153
            if (r2 == r12) goto L_0x014e
            if (r2 == r5) goto L_0x0149
            if (r2 == r6) goto L_0x0131
            if (r2 == r10) goto L_0x012c
            r32.s0()
            goto L_0x0110
        L_0x012c:
            boolean r19 = r32.u()
            goto L_0x0110
        L_0x0131:
            int r2 = r32.x()
            if (r2 == r11) goto L_0x0147
            if (r2 != r12) goto L_0x013b
            r15 = 2
            goto L_0x0110
        L_0x013b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unknown trim path type "
            java.lang.String r1 = kotlin.jvm.internal.j.e(r2, r1)
            r0.<init>(r1)
            throw r0
        L_0x0147:
            r15 = 1
            goto L_0x0110
        L_0x0149:
            java.lang.String r14 = r32.y()
            goto L_0x0110
        L_0x014e:
            v1.b r18 = k4.u0.t(r0, r1, r9)
            goto L_0x0110
        L_0x0153:
            v1.b r17 = k4.u0.t(r0, r1, r9)
            goto L_0x0110
        L_0x0158:
            v1.b r16 = k4.u0.t(r0, r1, r9)
            goto L_0x0110
        L_0x015d:
            w1.p r7 = new w1.p
            r13 = r7
            r13.<init>(r14, r15, r16, r17, r18, r19)
            goto L_0x074c
        L_0x0165:
            io.sentry.internal.debugmeta.c r6 = z1.C1896B.f24595a
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r8 = r7
            r19 = r8
            r20 = r19
            r22 = r20
            r24 = r22
            r10 = 0
            r13 = 0
            r27 = 0
            r28 = 0
        L_0x017b:
            boolean r14 = r32.t()
            if (r14 == 0) goto L_0x0243
            io.sentry.internal.debugmeta.c r14 = z1.C1896B.f24595a
            int r14 = r0.q0(r14)
            switch(r14) {
                case 0: goto L_0x023e;
                case 1: goto L_0x0239;
                case 2: goto L_0x0234;
                case 3: goto L_0x022f;
                case 4: goto L_0x0223;
                case 5: goto L_0x0217;
                case 6: goto L_0x020f;
                case 7: goto L_0x020a;
                case 8: goto L_0x018e;
                default: goto L_0x018a;
            }
        L_0x018a:
            r32.s0()
            goto L_0x017b
        L_0x018e:
            r32.b()
        L_0x0191:
            boolean r14 = r32.t()
            if (r14 == 0) goto L_0x01f5
            r32.e()
            r14 = r7
            r15 = r14
        L_0x019c:
            boolean r18 = r32.t()
            if (r18 == 0) goto L_0x01be
            io.sentry.internal.debugmeta.c r7 = z1.C1896B.f24596b
            int r7 = r0.q0(r7)
            if (r7 == 0) goto L_0x01b9
            if (r7 == r11) goto L_0x01b4
            r32.r0()
            r32.s0()
        L_0x01b2:
            r7 = 0
            goto L_0x019c
        L_0x01b4:
            v1.b r15 = k4.u0.t(r0, r1, r11)
            goto L_0x01b2
        L_0x01b9:
            java.lang.String r14 = r32.y()
            goto L_0x01b2
        L_0x01be:
            r32.p()
            r14.getClass()
            int r7 = r14.hashCode()
            switch(r7) {
                case 100: goto L_0x01df;
                case 103: goto L_0x01d6;
                case 111: goto L_0x01cd;
                default: goto L_0x01cb;
            }
        L_0x01cb:
            r7 = -1
            goto L_0x01e7
        L_0x01cd:
            boolean r7 = r14.equals(r2)
            if (r7 != 0) goto L_0x01d4
            goto L_0x01cb
        L_0x01d4:
            r7 = 2
            goto L_0x01e7
        L_0x01d6:
            boolean r7 = r14.equals(r3)
            if (r7 != 0) goto L_0x01dd
            goto L_0x01cb
        L_0x01dd:
            r7 = 1
            goto L_0x01e7
        L_0x01df:
            boolean r7 = r14.equals(r4)
            if (r7 != 0) goto L_0x01e6
            goto L_0x01cb
        L_0x01e6:
            r7 = 0
        L_0x01e7:
            switch(r7) {
                case 0: goto L_0x01ee;
                case 1: goto L_0x01ee;
                case 2: goto L_0x01eb;
                default: goto L_0x01ea;
            }
        L_0x01ea:
            goto L_0x01f3
        L_0x01eb:
            r20 = r15
            goto L_0x01f3
        L_0x01ee:
            r1.f22010o = r11
            r6.add(r15)
        L_0x01f3:
            r7 = 0
            goto L_0x0191
        L_0x01f5:
            r32.n()
            int r7 = r6.size()
            if (r7 != r11) goto L_0x0207
            java.lang.Object r7 = r6.get(r9)
            v1.b r7 = (v1.C1783b) r7
            r6.add(r7)
        L_0x0207:
            r7 = 0
            goto L_0x017b
        L_0x020a:
            boolean r28 = r32.u()
            goto L_0x0207
        L_0x020f:
            double r14 = r32.w()
            float r7 = (float) r14
            r27 = r7
            goto L_0x0207
        L_0x0217:
            int[] r7 = z.e.e(r5)
            int r13 = r32.x()
            int r13 = r13 - r11
            r13 = r7[r13]
            goto L_0x0207
        L_0x0223:
            int[] r7 = z.e.e(r5)
            int r10 = r32.x()
            int r10 = r10 - r11
            r10 = r7[r10]
            goto L_0x0207
        L_0x022f:
            v1.a r8 = k4.u0.v(r32, r33)
            goto L_0x0207
        L_0x0234:
            v1.b r24 = k4.u0.t(r0, r1, r11)
            goto L_0x0207
        L_0x0239:
            v1.a r22 = k4.u0.s(r32, r33)
            goto L_0x0207
        L_0x023e:
            java.lang.String r19 = r32.y()
            goto L_0x0207
        L_0x0243:
            if (r8 != 0) goto L_0x025a
            v1.a r1 = new v1.a
            C1.a r2 = new C1.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
            r2.<init>(r3)
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r1.<init>(r12, r2)
            r23 = r1
            goto L_0x025c
        L_0x025a:
            r23 = r8
        L_0x025c:
            if (r10 != 0) goto L_0x0261
            r25 = 1
            goto L_0x0263
        L_0x0261:
            r25 = r10
        L_0x0263:
            if (r13 != 0) goto L_0x0268
            r26 = 1
            goto L_0x026a
        L_0x0268:
            r26 = r13
        L_0x026a:
            w1.o r7 = new w1.o
            r18 = r7
            r21 = r6
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            goto L_0x074c
        L_0x0275:
            io.sentry.internal.debugmeta.c r2 = z1.t.f24645a
            if (r13 != r5) goto L_0x027b
            r2 = 1
            goto L_0x027c
        L_0x027b:
            r2 = 0
        L_0x027c:
            r30 = r2
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
        L_0x0292:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x0304
            io.sentry.internal.debugmeta.c r2 = z1.t.f24645a
            int r2 = r0.q0(r2)
            switch(r2) {
                case 0: goto L_0x02fe;
                case 1: goto L_0x02dc;
                case 2: goto L_0x02d7;
                case 3: goto L_0x02d2;
                case 4: goto L_0x02cd;
                case 5: goto L_0x02c8;
                case 6: goto L_0x02c3;
                case 7: goto L_0x02be;
                case 8: goto L_0x02b9;
                case 9: goto L_0x02b4;
                case 10: goto L_0x02a8;
                default: goto L_0x02a1;
            }
        L_0x02a1:
            r32.r0()
            r32.s0()
            goto L_0x0292
        L_0x02a8:
            int r2 = r32.x()
            if (r2 != r5) goto L_0x02b1
            r30 = 1
            goto L_0x0292
        L_0x02b1:
            r30 = 0
            goto L_0x0292
        L_0x02b4:
            boolean r29 = r32.u()
            goto L_0x0292
        L_0x02b9:
            v1.b r27 = k4.u0.t(r0, r1, r9)
            goto L_0x0292
        L_0x02be:
            v1.b r25 = k4.u0.t(r0, r1, r11)
            goto L_0x0292
        L_0x02c3:
            v1.b r28 = k4.u0.t(r0, r1, r9)
            goto L_0x0292
        L_0x02c8:
            v1.b r26 = k4.u0.t(r0, r1, r11)
            goto L_0x0292
        L_0x02cd:
            v1.b r24 = k4.u0.t(r0, r1, r9)
            goto L_0x0292
        L_0x02d2:
            v1.e r23 = z1.C1899a.b(r32, r33)
            goto L_0x0292
        L_0x02d7:
            v1.b r22 = k4.u0.t(r0, r1, r9)
            goto L_0x0292
        L_0x02dc:
            int r2 = r32.x()
            int[] r3 = z.e.e(r12)
            int r4 = r3.length
            r6 = 0
        L_0x02e6:
            if (r6 >= r4) goto L_0x02fa
            r7 = r3[r6]
            r8 = 0
            if (r7 == r11) goto L_0x02f2
            if (r7 != r12) goto L_0x02f1
            r10 = 2
            goto L_0x02f3
        L_0x02f1:
            throw r8
        L_0x02f2:
            r10 = 1
        L_0x02f3:
            if (r10 != r2) goto L_0x02f8
            r21 = r7
            goto L_0x0292
        L_0x02f8:
            int r6 = r6 + r11
            goto L_0x02e6
        L_0x02fa:
            r8 = 0
            r21 = 0
            goto L_0x0292
        L_0x02fe:
            r8 = 0
            java.lang.String r20 = r32.y()
            goto L_0x0292
        L_0x0304:
            w1.h r7 = new w1.h
            r19 = r7
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            goto L_0x074c
        L_0x030d:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.C1895A.f24594a
            r7 = r8
            r2 = 0
            r3 = 0
        L_0x0313:
            boolean r4 = r32.t()
            if (r4 == 0) goto L_0x034a
            io.sentry.internal.debugmeta.c r4 = z1.C1895A.f24594a
            int r4 = r0.q0(r4)
            if (r4 == 0) goto L_0x0345
            if (r4 == r11) goto L_0x0340
            if (r4 == r12) goto L_0x0330
            if (r4 == r5) goto L_0x032b
            r32.s0()
            goto L_0x0313
        L_0x032b:
            boolean r3 = r32.u()
            goto L_0x0313
        L_0x0330:
            v1.a r8 = new v1.a
            float r4 = B1.m.c()
            z1.x r6 = z1.x.f24649a
            java.util.ArrayList r4 = z1.p.a(r0, r1, r4, r6, r9)
            r8.<init>(r10, r4)
            goto L_0x0313
        L_0x0340:
            int r2 = r32.x()
            goto L_0x0313
        L_0x0345:
            java.lang.String r7 = r32.y()
            goto L_0x0313
        L_0x034a:
            w1.n r1 = new w1.n
            r1.<init>(r7, r2, r8, r3)
        L_0x034f:
            r7 = r1
            goto L_0x074c
        L_0x0352:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.v.f24647a
            r14 = r8
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = 0
        L_0x035d:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x0390
            io.sentry.internal.debugmeta.c r2 = z1.v.f24647a
            int r2 = r0.q0(r2)
            if (r2 == 0) goto L_0x038b
            if (r2 == r11) goto L_0x0386
            if (r2 == r12) goto L_0x0381
            if (r2 == r5) goto L_0x037c
            if (r2 == r6) goto L_0x0377
            r32.s0()
            goto L_0x035d
        L_0x0377:
            boolean r18 = r32.u()
            goto L_0x035d
        L_0x037c:
            v1.d r17 = z1.C1901c.a(r32, r33)
            goto L_0x035d
        L_0x0381:
            v1.b r16 = k4.u0.t(r0, r1, r9)
            goto L_0x035d
        L_0x0386:
            v1.b r15 = k4.u0.t(r0, r1, r9)
            goto L_0x035d
        L_0x038b:
            java.lang.String r14 = r32.y()
            goto L_0x035d
        L_0x0390:
            w1.i r7 = new w1.i
            r13 = r7
            r13.<init>((java.lang.String) r14, (v1.C1783b) r15, (v1.C1783b) r16, (v1.C1785d) r17, (boolean) r18)
            goto L_0x074c
        L_0x0398:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.w.f24648a
            r2 = r8
            r3 = r2
        L_0x039d:
            boolean r4 = r32.t()
            if (r4 == 0) goto L_0x03c2
            io.sentry.internal.debugmeta.c r4 = z1.w.f24648a
            int r4 = r0.q0(r4)
            if (r4 == 0) goto L_0x03bd
            if (r4 == r11) goto L_0x03b8
            if (r4 == r12) goto L_0x03b3
            r32.s0()
            goto L_0x039d
        L_0x03b3:
            boolean r9 = r32.u()
            goto L_0x039d
        L_0x03b8:
            v1.b r3 = k4.u0.t(r0, r1, r11)
            goto L_0x039d
        L_0x03bd:
            java.lang.String r2 = r32.y()
            goto L_0x039d
        L_0x03c2:
            if (r9 == 0) goto L_0x03c7
            r7 = r8
            goto L_0x074c
        L_0x03c7:
            w1.j r7 = new w1.j
            r7.<init>(r2, r3)
            goto L_0x074c
        L_0x03ce:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.u.f24646a
            r14 = r8
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = 0
        L_0x03d9:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x040c
            io.sentry.internal.debugmeta.c r2 = z1.u.f24646a
            int r2 = r0.q0(r2)
            if (r2 == 0) goto L_0x0407
            if (r2 == r11) goto L_0x0402
            if (r2 == r12) goto L_0x03fd
            if (r2 == r5) goto L_0x03f8
            if (r2 == r6) goto L_0x03f3
            r32.s0()
            goto L_0x03d9
        L_0x03f3:
            boolean r18 = r32.u()
            goto L_0x03d9
        L_0x03f8:
            v1.b r17 = k4.u0.t(r0, r1, r11)
            goto L_0x03d9
        L_0x03fd:
            v1.a r16 = k4.u0.w(r32, r33)
            goto L_0x03d9
        L_0x0402:
            v1.e r15 = z1.C1899a.b(r32, r33)
            goto L_0x03d9
        L_0x0407:
            java.lang.String r14 = r32.y()
            goto L_0x03d9
        L_0x040c:
            w1.i r7 = new w1.i
            r13 = r7
            r13.<init>((java.lang.String) r14, (v1.e) r15, (v1.C1782a) r16, (v1.C1783b) r17, (boolean) r18)
            goto L_0x074c
        L_0x0414:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.s.f24644a
            r7 = r8
            r2 = 0
        L_0x0419:
            boolean r3 = r32.t()
            if (r3 == 0) goto L_0x0454
            io.sentry.internal.debugmeta.c r3 = z1.s.f24644a
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x044f
            if (r3 == r11) goto L_0x0437
            if (r3 == r12) goto L_0x0432
            r32.r0()
            r32.s0()
            goto L_0x0419
        L_0x0432:
            boolean r2 = r32.u()
            goto L_0x0419
        L_0x0437:
            int r3 = r32.x()
            if (r3 == r11) goto L_0x0445
            if (r3 == r12) goto L_0x044d
            if (r3 == r5) goto L_0x044b
            if (r3 == r6) goto L_0x0449
            if (r3 == r10) goto L_0x0447
        L_0x0445:
            r9 = 1
            goto L_0x0419
        L_0x0447:
            r9 = 5
            goto L_0x0419
        L_0x0449:
            r9 = 4
            goto L_0x0419
        L_0x044b:
            r9 = 3
            goto L_0x0419
        L_0x044d:
            r9 = 2
            goto L_0x0419
        L_0x044f:
            java.lang.String r7 = r32.y()
            goto L_0x0419
        L_0x0454:
            w1.g r3 = new w1.g
            r3.<init>(r7, r2, r9)
            java.lang.String r2 = "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove()."
            r1.a(r2)
            r7 = r3
            goto L_0x074c
        L_0x0461:
            r8 = r7
            io.sentry.internal.debugmeta.c r6 = z1.m.f24629a
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = r8
            r19 = r7
            r21 = r19
            r23 = r21
            r24 = r23
            r25 = r24
            r30 = r25
            r20 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r31 = 0
        L_0x0480:
            boolean r10 = r32.t()
            if (r10 == 0) goto L_0x0574
            io.sentry.internal.debugmeta.c r10 = z1.m.f24629a
            int r10 = r0.q0(r10)
            switch(r10) {
                case 0: goto L_0x056e;
                case 1: goto L_0x0544;
                case 2: goto L_0x053e;
                case 3: goto L_0x0530;
                case 4: goto L_0x052a;
                case 5: goto L_0x0524;
                case 6: goto L_0x051e;
                case 7: goto L_0x0511;
                case 8: goto L_0x0504;
                case 9: goto L_0x04fb;
                case 10: goto L_0x04f6;
                case 11: goto L_0x0496;
                default: goto L_0x048f;
            }
        L_0x048f:
            r32.r0()
            r32.s0()
            goto L_0x0480
        L_0x0496:
            r32.b()
        L_0x0499:
            boolean r10 = r32.t()
            if (r10 == 0) goto L_0x04e3
            r32.e()
            r10 = r8
            r13 = r10
        L_0x04a4:
            boolean r14 = r32.t()
            if (r14 == 0) goto L_0x04c5
            io.sentry.internal.debugmeta.c r14 = z1.m.f24631c
            int r14 = r0.q0(r14)
            if (r14 == 0) goto L_0x04c0
            if (r14 == r11) goto L_0x04bb
            r32.r0()
            r32.s0()
            goto L_0x04a4
        L_0x04bb:
            v1.b r13 = k4.u0.t(r0, r1, r11)
            goto L_0x04a4
        L_0x04c0:
            java.lang.String r10 = r32.y()
            goto L_0x04a4
        L_0x04c5:
            r32.p()
            boolean r14 = r10.equals(r2)
            if (r14 == 0) goto L_0x04d1
            r30 = r13
            goto L_0x0499
        L_0x04d1:
            boolean r14 = r10.equals(r4)
            if (r14 != 0) goto L_0x04dd
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L_0x0499
        L_0x04dd:
            r1.f22010o = r11
            r6.add(r13)
            goto L_0x0499
        L_0x04e3:
            r32.n()
            int r10 = r6.size()
            if (r10 != r11) goto L_0x0480
            java.lang.Object r10 = r6.get(r9)
            v1.b r10 = (v1.C1783b) r10
            r6.add(r10)
            goto L_0x0480
        L_0x04f6:
            boolean r31 = r32.u()
            goto L_0x0480
        L_0x04fb:
            double r13 = r32.w()
            float r10 = (float) r13
            r28 = r10
            goto L_0x0480
        L_0x0504:
            int[] r10 = z.e.e(r5)
            int r13 = r32.x()
            int r13 = r13 - r11
            r27 = r10[r13]
            goto L_0x0480
        L_0x0511:
            int[] r10 = z.e.e(r5)
            int r13 = r32.x()
            int r13 = r13 - r11
            r26 = r10[r13]
            goto L_0x0480
        L_0x051e:
            v1.b r25 = k4.u0.t(r0, r1, r11)
            goto L_0x0480
        L_0x0524:
            v1.a r24 = k4.u0.w(r32, r33)
            goto L_0x0480
        L_0x052a:
            v1.a r23 = k4.u0.w(r32, r33)
            goto L_0x0480
        L_0x0530:
            int r10 = r32.x()
            if (r10 != r11) goto L_0x053a
            r20 = 1
            goto L_0x0480
        L_0x053a:
            r20 = 2
            goto L_0x0480
        L_0x053e:
            v1.a r7 = k4.u0.v(r32, r33)
            goto L_0x0480
        L_0x0544:
            r32.e()
            r10 = -1
        L_0x0548:
            boolean r13 = r32.t()
            if (r13 == 0) goto L_0x0569
            io.sentry.internal.debugmeta.c r13 = z1.m.f24630b
            int r13 = r0.q0(r13)
            if (r13 == 0) goto L_0x0564
            if (r13 == r11) goto L_0x055f
            r32.r0()
            r32.s0()
            goto L_0x0548
        L_0x055f:
            v1.a r21 = k4.u0.u(r0, r1, r10)
            goto L_0x0548
        L_0x0564:
            int r10 = r32.x()
            goto L_0x0548
        L_0x0569:
            r32.p()
            goto L_0x0480
        L_0x056e:
            java.lang.String r19 = r32.y()
            goto L_0x0480
        L_0x0574:
            if (r7 != 0) goto L_0x058b
            v1.a r1 = new v1.a
            C1.a r2 = new C1.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
            r2.<init>(r3)
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r1.<init>(r12, r2)
            r22 = r1
            goto L_0x058d
        L_0x058b:
            r22 = r7
        L_0x058d:
            w1.e r7 = new w1.e
            r18 = r7
            r29 = r6
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            goto L_0x074c
        L_0x0598:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.z.f24652a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r7 = r8
        L_0x05a1:
            boolean r3 = r32.t()
            if (r3 == 0) goto L_0x05d8
            io.sentry.internal.debugmeta.c r3 = z1.z.f24652a
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x05d3
            if (r3 == r11) goto L_0x05ce
            if (r3 == r12) goto L_0x05b7
            r32.s0()
            goto L_0x05a1
        L_0x05b7:
            r32.b()
        L_0x05ba:
            boolean r3 = r32.t()
            if (r3 == 0) goto L_0x05ca
            w1.b r3 = a(r32, r33)
            if (r3 == 0) goto L_0x05ba
            r2.add(r3)
            goto L_0x05ba
        L_0x05ca:
            r32.n()
            goto L_0x05a1
        L_0x05ce:
            boolean r9 = r32.u()
            goto L_0x05a1
        L_0x05d3:
            java.lang.String r7 = r32.y()
            goto L_0x05a1
        L_0x05d8:
            w1.m r1 = new w1.m
            r1.<init>(r7, r2, r9)
            goto L_0x034f
        L_0x05df:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.l.f24627a
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
            r21 = r2
            r7 = r8
            r19 = r7
            r22 = r19
            r24 = r22
            r25 = r24
            r20 = 0
            r26 = 0
        L_0x05f3:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x0665
            io.sentry.internal.debugmeta.c r2 = z1.l.f24627a
            int r2 = r0.q0(r2)
            switch(r2) {
                case 0: goto L_0x0660;
                case 1: goto L_0x0637;
                case 2: goto L_0x0632;
                case 3: goto L_0x0626;
                case 4: goto L_0x0621;
                case 5: goto L_0x061c;
                case 6: goto L_0x060e;
                case 7: goto L_0x0609;
                default: goto L_0x0602;
            }
        L_0x0602:
            r32.r0()
            r32.s0()
            goto L_0x05f3
        L_0x0609:
            boolean r26 = r32.u()
            goto L_0x05f3
        L_0x060e:
            int r2 = r32.x()
            if (r2 != r11) goto L_0x0619
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
        L_0x0616:
            r21 = r2
            goto L_0x05f3
        L_0x0619:
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.EVEN_ODD
            goto L_0x0616
        L_0x061c:
            v1.a r25 = k4.u0.w(r32, r33)
            goto L_0x05f3
        L_0x0621:
            v1.a r24 = k4.u0.w(r32, r33)
            goto L_0x05f3
        L_0x0626:
            int r2 = r32.x()
            if (r2 != r11) goto L_0x062f
            r20 = 1
            goto L_0x05f3
        L_0x062f:
            r20 = 2
            goto L_0x05f3
        L_0x0632:
            v1.a r7 = k4.u0.v(r32, r33)
            goto L_0x05f3
        L_0x0637:
            r32.e()
            r2 = -1
        L_0x063b:
            boolean r3 = r32.t()
            if (r3 == 0) goto L_0x065c
            io.sentry.internal.debugmeta.c r3 = z1.l.f24628b
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x0657
            if (r3 == r11) goto L_0x0652
            r32.r0()
            r32.s0()
            goto L_0x063b
        L_0x0652:
            v1.a r22 = k4.u0.u(r0, r1, r2)
            goto L_0x063b
        L_0x0657:
            int r2 = r32.x()
            goto L_0x063b
        L_0x065c:
            r32.p()
            goto L_0x05f3
        L_0x0660:
            java.lang.String r19 = r32.y()
            goto L_0x05f3
        L_0x0665:
            if (r7 != 0) goto L_0x067c
            v1.a r1 = new v1.a
            C1.a r2 = new C1.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
            r2.<init>(r3)
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r1.<init>(r12, r2)
            r23 = r1
            goto L_0x067e
        L_0x067c:
            r23 = r7
        L_0x067e:
            w1.d r7 = new w1.d
            r18 = r7
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
            goto L_0x074c
        L_0x0687:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.y.f24651a
            r7 = r8
            r18 = r7
            r21 = r18
            r2 = 1
            r19 = 0
            r23 = 0
        L_0x0694:
            boolean r3 = r32.t()
            if (r3 == 0) goto L_0x06d1
            io.sentry.internal.debugmeta.c r3 = z1.y.f24651a
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x06cc
            if (r3 == r11) goto L_0x06c7
            if (r3 == r12) goto L_0x06c2
            if (r3 == r5) goto L_0x06bd
            if (r3 == r6) goto L_0x06b8
            if (r3 == r10) goto L_0x06b3
            r32.r0()
            r32.s0()
            goto L_0x0694
        L_0x06b3:
            boolean r23 = r32.u()
            goto L_0x0694
        L_0x06b8:
            int r2 = r32.x()
            goto L_0x0694
        L_0x06bd:
            boolean r19 = r32.u()
            goto L_0x0694
        L_0x06c2:
            v1.a r7 = k4.u0.v(r32, r33)
            goto L_0x0694
        L_0x06c7:
            v1.a r21 = k4.u0.s(r32, r33)
            goto L_0x0694
        L_0x06cc:
            java.lang.String r18 = r32.y()
            goto L_0x0694
        L_0x06d1:
            if (r7 != 0) goto L_0x06e5
            v1.a r7 = new v1.a
            C1.a r1 = new C1.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r16)
            r1.<init>(r3)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r7.<init>(r12, r1)
        L_0x06e5:
            r22 = r7
            if (r2 != r11) goto L_0x06ee
            android.graphics.Path$FillType r1 = android.graphics.Path.FillType.WINDING
        L_0x06eb:
            r20 = r1
            goto L_0x06f1
        L_0x06ee:
            android.graphics.Path$FillType r1 = android.graphics.Path.FillType.EVEN_ODD
            goto L_0x06eb
        L_0x06f1:
            w1.l r7 = new w1.l
            r17 = r7
            r17.<init>(r18, r19, r20, r21, r22, r23)
            goto L_0x074c
        L_0x06f9:
            r8 = r7
            io.sentry.internal.debugmeta.c r2 = z1.C1903e.f24606a
            if (r13 != r5) goto L_0x0700
            r2 = 1
            goto L_0x0701
        L_0x0700:
            r2 = 0
        L_0x0701:
            r17 = r2
            r14 = r8
            r15 = r14
            r16 = r15
            r18 = 0
        L_0x0709:
            boolean r2 = r32.t()
            if (r2 == 0) goto L_0x0746
            io.sentry.internal.debugmeta.c r2 = z1.C1903e.f24606a
            int r2 = r0.q0(r2)
            if (r2 == 0) goto L_0x0741
            if (r2 == r11) goto L_0x073c
            if (r2 == r12) goto L_0x0737
            if (r2 == r5) goto L_0x0732
            if (r2 == r6) goto L_0x0726
            r32.r0()
            r32.s0()
            goto L_0x0709
        L_0x0726:
            int r2 = r32.x()
            if (r2 != r5) goto L_0x072f
            r17 = 1
            goto L_0x0709
        L_0x072f:
            r17 = 0
            goto L_0x0709
        L_0x0732:
            boolean r18 = r32.u()
            goto L_0x0709
        L_0x0737:
            v1.a r16 = k4.u0.w(r32, r33)
            goto L_0x0709
        L_0x073c:
            v1.e r15 = z1.C1899a.b(r32, r33)
            goto L_0x0709
        L_0x0741:
            java.lang.String r14 = r32.y()
            goto L_0x0709
        L_0x0746:
            w1.a r7 = new w1.a
            r13 = r7
            r13.<init>(r14, r15, r16, r17, r18)
        L_0x074c:
            boolean r1 = r32.t()
            if (r1 == 0) goto L_0x0756
            r32.s0()
            goto L_0x074c
        L_0x0756:
            r32.p()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.C1905g.a(A1.e, p1.h):w1.b");
    }
}
