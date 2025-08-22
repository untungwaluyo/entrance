package z1;

import io.sentry.internal.debugmeta.c;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24637a = c.z("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* renamed from: b  reason: collision with root package name */
    public static final c f24638b = c.z("d", "a");

    /* renamed from: c  reason: collision with root package name */
    public static final c f24639c = c.z("ty", "nm");

    /* JADX WARNING: type inference failed for: r1v58, types: [E2.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v40, types: [java.lang.Object, z1.i] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x03e6, code lost:
        r13 = false;
        r14 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static x1.e a(A1.e r50, p1.h r51) {
        /*
            r0 = r50
            r7 = r51
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r50.e()
            r9 = 0
            java.lang.Float r11 = java.lang.Float.valueOf(r9)
            r6 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r12 = java.lang.Float.valueOf(r6)
            r13 = 0
            r14 = 1
            java.lang.String r15 = "UNSET"
            r16 = 0
            r17 = 0
            r19 = -1
            r6 = r16
            r23 = r6
            r31 = r23
            r32 = r31
            r34 = r32
            r36 = r34
            r37 = r36
            r41 = r37
            r21 = r19
            r19 = 0
            r20 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 1065353216(0x3f800000, float:1.0)
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 1
            r35 = 0
            r38 = 1
            r39 = 0
            r40 = 0
        L_0x0054:
            boolean r42 = r50.t()
            if (r42 == 0) goto L_0x05c9
            io.sentry.internal.debugmeta.c r3 = f24637a
            int r3 = r0.q0(r3)
            switch(r3) {
                case 0: goto L_0x05c0;
                case 1: goto L_0x05b3;
                case 2: goto L_0x05a9;
                case 3: goto L_0x0595;
                case 4: goto L_0x0587;
                case 5: goto L_0x0572;
                case 6: goto L_0x055d;
                case 7: goto L_0x054e;
                case 8: goto L_0x0543;
                case 9: goto L_0x04fc;
                case 10: goto L_0x0404;
                case 11: goto L_0x03eb;
                case 12: goto L_0x0293;
                case 13: goto L_0x00f0;
                case 14: goto L_0x00e8;
                case 15: goto L_0x00e0;
                case 16: goto L_0x00d1;
                case 17: goto L_0x00c2;
                case 18: goto L_0x00ba;
                case 19: goto L_0x00b2;
                case 20: goto L_0x00ad;
                case 21: goto L_0x00a8;
                case 22: goto L_0x00a3;
                case 23: goto L_0x0097;
                case 24: goto L_0x006d;
                default: goto L_0x0063;
            }
        L_0x0063:
            r50.r0()
            r50.s0()
            r13 = 2
        L_0x006a:
            r14 = 0
            goto L_0x03e6
        L_0x006d:
            int r3 = r50.x()
            r38 = 18
            int[] r9 = z.e.e(r38)
            int r9 = r9.length
            if (r3 < r9) goto L_0x008f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported Blend Mode: "
            r9.<init>(r1)
            r9.append(r3)
            java.lang.String r1 = r9.toString()
            r7.a(r1)
            r9 = 0
            r38 = 1
            goto L_0x0054
        L_0x008f:
            int[] r1 = z.e.e(r38)
            r38 = r1[r3]
        L_0x0095:
            r9 = 0
            goto L_0x0054
        L_0x0097:
            int r1 = r50.x()
            if (r1 != r14) goto L_0x00a0
            r40 = 1
            goto L_0x0095
        L_0x00a0:
            r40 = 0
            goto L_0x0095
        L_0x00a3:
            boolean r35 = r50.u()
            goto L_0x0095
        L_0x00a8:
            java.lang.String r6 = r50.y()
            goto L_0x0095
        L_0x00ad:
            v1.b r34 = k4.u0.t(r0, r7, r13)
            goto L_0x0095
        L_0x00b2:
            double r2 = r50.w()
            float r2 = (float) r2
            r39 = r2
            goto L_0x0095
        L_0x00ba:
            double r2 = r50.w()
            float r2 = (float) r2
            r19 = r2
            goto L_0x0095
        L_0x00c2:
            double r2 = r50.w()
            float r9 = B1.m.c()
            double r4 = (double) r9
            double r2 = r2 * r4
            float r2 = (float) r2
            r30 = r2
            goto L_0x0095
        L_0x00d1:
            double r2 = r50.w()
            float r4 = B1.m.c()
            double r4 = (double) r4
            double r2 = r2 * r4
            float r2 = (float) r2
            r29 = r2
            goto L_0x0095
        L_0x00e0:
            double r2 = r50.w()
            float r2 = (float) r2
            r28 = r2
            goto L_0x0095
        L_0x00e8:
            double r2 = r50.w()
            float r2 = (float) r2
            r27 = r2
            goto L_0x0095
        L_0x00f0:
            r50.b()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x00f8:
            boolean r3 = r50.t()
            if (r3 == 0) goto L_0x027d
            r50.e()
        L_0x0101:
            boolean r3 = r50.t()
            if (r3 == 0) goto L_0x0278
            io.sentry.internal.debugmeta.c r3 = f24639c
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x0120
            if (r3 == r14) goto L_0x0118
            r50.r0()
            r50.s0()
            goto L_0x0101
        L_0x0118:
            java.lang.String r3 = r50.y()
            r2.add(r3)
            goto L_0x0101
        L_0x0120:
            int r3 = r50.x()
            r4 = 29
            if (r3 != r4) goto L_0x018b
            io.sentry.internal.debugmeta.c r3 = z1.C1902d.f24604a
            r36 = r16
        L_0x012c:
            boolean r3 = r50.t()
            if (r3 == 0) goto L_0x0101
            io.sentry.internal.debugmeta.c r3 = z1.C1902d.f24604a
            int r3 = r0.q0(r3)
            if (r3 == 0) goto L_0x0141
            r50.r0()
            r50.s0()
            goto L_0x012c
        L_0x0141:
            r50.b()
        L_0x0144:
            boolean r3 = r50.t()
            if (r3 == 0) goto L_0x0187
            r50.e()
            r3 = r16
        L_0x014f:
            r4 = 0
        L_0x0150:
            boolean r5 = r50.t()
            if (r5 == 0) goto L_0x017f
            io.sentry.internal.debugmeta.c r5 = z1.C1902d.f24605b
            int r5 = r0.q0(r5)
            if (r5 == 0) goto L_0x0177
            if (r5 == r14) goto L_0x0167
            r50.r0()
            r50.s0()
            goto L_0x0150
        L_0x0167:
            if (r4 == 0) goto L_0x0173
            h0.a r3 = new h0.a
            v1.b r5 = k4.u0.t(r0, r7, r14)
            r3.<init>((java.lang.Object) r5)
            goto L_0x0150
        L_0x0173:
            r50.s0()
            goto L_0x0150
        L_0x0177:
            int r4 = r50.x()
            if (r4 != 0) goto L_0x014f
            r4 = 1
            goto L_0x0150
        L_0x017f:
            r50.p()
            if (r3 == 0) goto L_0x0144
            r36 = r3
            goto L_0x0144
        L_0x0187:
            r50.n()
            goto L_0x012c
        L_0x018b:
            r4 = 25
            if (r3 != r4) goto L_0x0101
            z1.i r3 = new z1.i
            r3.<init>()
        L_0x0194:
            boolean r4 = r50.t()
            if (r4 == 0) goto L_0x024b
            io.sentry.internal.debugmeta.c r4 = z1.i.f24617f
            int r4 = r0.q0(r4)
            if (r4 == 0) goto L_0x01a9
            r50.r0()
            r50.s0()
            goto L_0x0194
        L_0x01a9:
            r50.b()
        L_0x01ac:
            boolean r4 = r50.t()
            if (r4 == 0) goto L_0x0246
            r50.e()
            java.lang.String r4 = ""
        L_0x01b7:
            boolean r5 = r50.t()
            if (r5 == 0) goto L_0x0241
            io.sentry.internal.debugmeta.c r5 = z1.i.f24618g
            int r5 = r0.q0(r5)
            if (r5 == 0) goto L_0x023b
            if (r5 == r14) goto L_0x01ce
            r50.r0()
            r50.s0()
            goto L_0x01b7
        L_0x01ce:
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case 353103893: goto L_0x0206;
                case 397447147: goto L_0x01fb;
                case 1041377119: goto L_0x01f0;
                case 1379387491: goto L_0x01e5;
                case 1383710113: goto L_0x01da;
                default: goto L_0x01d8;
            }
        L_0x01d8:
            r5 = -1
            goto L_0x0210
        L_0x01da:
            java.lang.String r5 = "Softness"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x01e3
            goto L_0x01d8
        L_0x01e3:
            r5 = 4
            goto L_0x0210
        L_0x01e5:
            java.lang.String r5 = "Shadow Color"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x01ee
            goto L_0x01d8
        L_0x01ee:
            r5 = 3
            goto L_0x0210
        L_0x01f0:
            java.lang.String r5 = "Direction"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x01f9
            goto L_0x01d8
        L_0x01f9:
            r5 = 2
            goto L_0x0210
        L_0x01fb:
            java.lang.String r5 = "Opacity"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0204
            goto L_0x01d8
        L_0x0204:
            r5 = 1
            goto L_0x0210
        L_0x0206:
            java.lang.String r5 = "Distance"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x020f
            goto L_0x01d8
        L_0x020f:
            r5 = 0
        L_0x0210:
            switch(r5) {
                case 0: goto L_0x0233;
                case 1: goto L_0x022c;
                case 2: goto L_0x0225;
                case 3: goto L_0x021e;
                case 4: goto L_0x0217;
                default: goto L_0x0213;
            }
        L_0x0213:
            r50.s0()
            goto L_0x01b7
        L_0x0217:
            v1.b r5 = k4.u0.t(r0, r7, r14)
            r3.f24623e = r5
            goto L_0x01b7
        L_0x021e:
            v1.a r5 = k4.u0.s(r50, r51)
            r3.f24619a = r5
            goto L_0x01b7
        L_0x0225:
            v1.b r5 = k4.u0.t(r0, r7, r13)
            r3.f24621c = r5
            goto L_0x01b7
        L_0x022c:
            v1.b r5 = k4.u0.t(r0, r7, r13)
            r3.f24620b = r5
            goto L_0x01b7
        L_0x0233:
            v1.b r5 = k4.u0.t(r0, r7, r14)
            r3.f24622d = r5
            goto L_0x01b7
        L_0x023b:
            java.lang.String r4 = r50.y()
            goto L_0x01b7
        L_0x0241:
            r50.p()
            goto L_0x01ac
        L_0x0246:
            r50.n()
            goto L_0x0194
        L_0x024b:
            v1.a r4 = r3.f24619a
            if (r4 == 0) goto L_0x0274
            v1.b r5 = r3.f24620b
            if (r5 == 0) goto L_0x0274
            v1.b r9 = r3.f24621c
            if (r9 == 0) goto L_0x0274
            v1.b r1 = r3.f24622d
            if (r1 == 0) goto L_0x0274
            v1.b r3 = r3.f24623e
            if (r3 == 0) goto L_0x0274
            D8.a r37 = new D8.a
            r49 = 19
            r43 = r37
            r44 = r4
            r45 = r5
            r46 = r9
            r47 = r1
            r48 = r3
            r43.<init>(r44, r45, r46, r47, r48, r49)
            goto L_0x0101
        L_0x0274:
            r37 = r16
            goto L_0x0101
        L_0x0278:
            r50.p()
            goto L_0x00f8
        L_0x027d:
            r50.n()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r7.a(r1)
            goto L_0x0095
        L_0x0293:
            r50.e()
        L_0x0296:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x03e2
            io.sentry.internal.debugmeta.c r1 = f24638b
            int r1 = r0.q0(r1)
            if (r1 == 0) goto L_0x03cd
            if (r1 == r14) goto L_0x02ad
            r50.r0()
            r50.s0()
            goto L_0x0296
        L_0x02ad:
            r50.b()
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x03bb
            io.sentry.internal.debugmeta.c r1 = z1.C1900b.f24599a
            r50.e()
            r2 = r16
            r3 = r2
        L_0x02be:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x03ac
            io.sentry.internal.debugmeta.c r1 = z1.C1900b.f24599a
            int r1 = r0.q0(r1)
            if (r1 == 0) goto L_0x0328
            if (r1 == r14) goto L_0x02d5
            r50.r0()
            r50.s0()
            goto L_0x02be
        L_0x02d5:
            r50.e()
            r44 = r16
            r45 = r44
            r46 = r45
            r47 = r46
            r48 = r47
        L_0x02e2:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x031b
            io.sentry.internal.debugmeta.c r1 = z1.C1900b.f24601c
            int r1 = r0.q0(r1)
            if (r1 == 0) goto L_0x0316
            if (r1 == r14) goto L_0x0311
            r2 = 2
            if (r1 == r2) goto L_0x030c
            r2 = 3
            if (r1 == r2) goto L_0x0307
            r2 = 4
            if (r1 == r2) goto L_0x0302
            r50.r0()
            r50.s0()
            goto L_0x02e2
        L_0x0302:
            v1.a r48 = k4.u0.v(r50, r51)
            goto L_0x02e2
        L_0x0307:
            v1.b r47 = k4.u0.t(r0, r7, r14)
            goto L_0x02e2
        L_0x030c:
            v1.b r46 = k4.u0.t(r0, r7, r14)
            goto L_0x02e2
        L_0x0311:
            v1.a r45 = k4.u0.s(r50, r51)
            goto L_0x02e2
        L_0x0316:
            v1.a r44 = k4.u0.s(r50, r51)
            goto L_0x02e2
        L_0x031b:
            r50.p()
            D8.a r2 = new D8.a
            r49 = 18
            r43 = r2
            r43.<init>(r44, r45, r46, r47, r48, r49)
            goto L_0x02be
        L_0x0328:
            r50.e()
            r4 = r16
            r5 = r4
            r9 = r5
            r3 = 0
        L_0x0330:
            boolean r32 = r50.t()
            if (r32 == 0) goto L_0x037d
            io.sentry.internal.debugmeta.c r1 = z1.C1900b.f24600b
            int r1 = r0.q0(r1)
            if (r1 == 0) goto L_0x0378
            if (r1 == r14) goto L_0x0373
            r13 = 2
            if (r1 == r13) goto L_0x036e
            r13 = 3
            if (r1 == r13) goto L_0x034e
            r50.r0()
            r50.s0()
        L_0x034c:
            r13 = 0
            goto L_0x0330
        L_0x034e:
            int r1 = r50.x()
            if (r1 == r14) goto L_0x036a
            r3 = 2
            if (r1 == r3) goto L_0x036a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r13 = "Unsupported text range units: "
            r3.<init>(r13)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r7.a(r1)
        L_0x0368:
            r3 = 2
            goto L_0x034c
        L_0x036a:
            if (r1 != r14) goto L_0x0368
            r3 = 1
            goto L_0x034c
        L_0x036e:
            v1.a r9 = k4.u0.v(r50, r51)
            goto L_0x034c
        L_0x0373:
            v1.a r5 = k4.u0.v(r50, r51)
            goto L_0x034c
        L_0x0378:
            v1.a r4 = k4.u0.v(r50, r51)
            goto L_0x034c
        L_0x037d:
            r50.p()
            if (r4 != 0) goto L_0x0399
            if (r5 == 0) goto L_0x0399
            v1.a r4 = new v1.a
            C1.a r1 = new C1.a
            r13 = 0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            r1.<init>(r14)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r13 = 2
            r4.<init>(r13, r1)
            goto L_0x039a
        L_0x0399:
            r13 = 2
        L_0x039a:
            E2.q r1 = new E2.q
            r1.<init>()
            r1.f986b = r4
            r1.f987c = r5
            r1.f988d = r9
            r1.f985a = r3
            r3 = r1
            r13 = 0
            r14 = 1
            goto L_0x02be
        L_0x03ac:
            r13 = 2
            r50.p()
            io.sentry.j1 r1 = new io.sentry.j1
            r4 = 23
            r5 = 0
            r1.<init>(r4, r2, r3, r5)
            r32 = r1
            goto L_0x03bc
        L_0x03bb:
            r13 = 2
        L_0x03bc:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x03c6
            r50.s0()
            goto L_0x03bc
        L_0x03c6:
            r50.n()
        L_0x03c9:
            r13 = 0
            r14 = 1
            goto L_0x0296
        L_0x03cd:
            r13 = 2
            v1.a r1 = new v1.a
            float r2 = B1.m.c()
            z1.h r3 = z1.C1906h.f24615a
            r4 = 0
            java.util.ArrayList r2 = z1.p.a(r0, r7, r2, r3, r4)
            r3 = 6
            r1.<init>(r3, r2)
            r31 = r1
            goto L_0x03c9
        L_0x03e2:
            r13 = 2
            r50.p()
        L_0x03e6:
            r9 = 0
            r13 = 0
            r14 = 1
            goto L_0x0054
        L_0x03eb:
            r13 = 2
            r50.b()
        L_0x03ef:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x03ff
            w1.b r1 = z1.C1905g.a(r50, r51)
            if (r1 == 0) goto L_0x03ef
            r8.add(r1)
            goto L_0x03ef
        L_0x03ff:
            r50.n()
            goto L_0x006a
        L_0x0404:
            r13 = 2
            r50.b()
        L_0x0408:
            boolean r1 = r50.t()
            if (r1 == 0) goto L_0x04ed
            r50.e()
            r3 = r16
            r4 = r3
            r1 = 0
            r2 = 0
        L_0x0416:
            boolean r5 = r50.t()
            if (r5 == 0) goto L_0x04df
            java.lang.String r5 = r50.y0()
            r5.getClass()
            int r9 = r5.hashCode()
            switch(r9) {
                case 111: goto L_0x044d;
                case 3588: goto L_0x0442;
                case 104433: goto L_0x0437;
                case 3357091: goto L_0x042c;
                default: goto L_0x042a;
            }
        L_0x042a:
            r9 = -1
            goto L_0x0457
        L_0x042c:
            java.lang.String r9 = "mode"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0435
            goto L_0x042a
        L_0x0435:
            r9 = 3
            goto L_0x0457
        L_0x0437:
            java.lang.String r9 = "inv"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0440
            goto L_0x042a
        L_0x0440:
            r9 = 2
            goto L_0x0457
        L_0x0442:
            java.lang.String r9 = "pt"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x044b
            goto L_0x042a
        L_0x044b:
            r9 = 1
            goto L_0x0457
        L_0x044d:
            java.lang.String r9 = "o"
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x0456
            goto L_0x042a
        L_0x0456:
            r9 = 0
        L_0x0457:
            switch(r9) {
                case 0: goto L_0x04d8;
                case 1: goto L_0x04c5;
                case 2: goto L_0x04c0;
                case 3: goto L_0x045f;
                default: goto L_0x045a;
            }
        L_0x045a:
            r50.s0()
        L_0x045d:
            r14 = 0
            goto L_0x0416
        L_0x045f:
            java.lang.String r1 = r50.y()
            r1.getClass()
            int r9 = r1.hashCode()
            switch(r9) {
                case 97: goto L_0x0490;
                case 105: goto L_0x0485;
                case 110: goto L_0x047a;
                case 115: goto L_0x046f;
                default: goto L_0x046d;
            }
        L_0x046d:
            r1 = -1
            goto L_0x049a
        L_0x046f:
            java.lang.String r9 = "s"
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L_0x0478
            goto L_0x046d
        L_0x0478:
            r1 = 3
            goto L_0x049a
        L_0x047a:
            java.lang.String r9 = "n"
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L_0x0483
            goto L_0x046d
        L_0x0483:
            r1 = 2
            goto L_0x049a
        L_0x0485:
            java.lang.String r9 = "i"
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L_0x048e
            goto L_0x046d
        L_0x048e:
            r1 = 1
            goto L_0x049a
        L_0x0490:
            java.lang.String r9 = "a"
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L_0x0499
            goto L_0x046d
        L_0x0499:
            r1 = 0
        L_0x049a:
            switch(r1) {
                case 0: goto L_0x04b3;
                case 1: goto L_0x04b9;
                case 2: goto L_0x04b7;
                case 3: goto L_0x04b5;
                default: goto L_0x049d;
            }
        L_0x049d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r9 = "Unknown mask mode "
            r1.<init>(r9)
            r1.append(r5)
            java.lang.String r5 = ". Defaulting to Add."
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            B1.c.b(r1)
        L_0x04b3:
            r1 = 1
            goto L_0x045d
        L_0x04b5:
            r1 = 2
            goto L_0x045d
        L_0x04b7:
            r1 = 4
            goto L_0x045d
        L_0x04b9:
            java.lang.String r1 = "Animation contains intersect masks. They are not supported but will be treated like add masks."
            r7.a(r1)
            r1 = 3
            goto L_0x045d
        L_0x04c0:
            boolean r2 = r50.u()
            goto L_0x045d
        L_0x04c5:
            v1.a r3 = new v1.a
            float r5 = B1.m.c()
            z1.x r9 = z1.x.f24649a
            r14 = 0
            java.util.ArrayList r5 = z1.p.a(r0, r7, r5, r9, r14)
            r9 = 5
            r3.<init>(r9, r5)
            goto L_0x0416
        L_0x04d8:
            r14 = 0
            v1.a r4 = k4.u0.v(r50, r51)
            goto L_0x0416
        L_0x04df:
            r14 = 0
            r50.p()
            w1.f r5 = new w1.f
            r5.<init>(r1, r3, r4, r2)
            r10.add(r5)
            goto L_0x0408
        L_0x04ed:
            r14 = 0
            int r1 = r10.size()
            int r2 = r7.f22011p
            int r2 = r2 + r1
            r7.f22011p = r2
            r50.n()
            goto L_0x03e6
        L_0x04fc:
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            r2 = 6
            int[] r3 = z.e.e(r2)
            int r2 = r3.length
            if (r1 < r2) goto L_0x051d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported matte type: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r7.a(r1)
            goto L_0x03e6
        L_0x051d:
            r2 = 6
            int[] r3 = z.e.e(r2)
            r33 = r3[r1]
            int r1 = z.e.d(r33)
            r2 = 3
            if (r1 == r2) goto L_0x0535
            r3 = 4
            if (r1 == r3) goto L_0x052f
            goto L_0x053b
        L_0x052f:
            java.lang.String r1 = "Unsupported matte type: Luma Inverted"
            r7.a(r1)
            goto L_0x053b
        L_0x0535:
            r3 = 4
            java.lang.String r1 = "Unsupported matte type: Luma"
            r7.a(r1)
        L_0x053b:
            int r1 = r7.f22011p
            r4 = 1
            int r1 = r1 + r4
            r7.f22011p = r1
            goto L_0x03e6
        L_0x0543:
            r2 = 3
            r3 = 4
            r4 = 1
            r13 = 2
            r14 = 0
            v1.d r41 = z1.C1901c.a(r50, r51)
            goto L_0x03e6
        L_0x054e:
            r2 = 3
            r3 = 4
            r4 = 1
            r13 = 2
            r14 = 0
            java.lang.String r1 = r50.y()
            int r26 = android.graphics.Color.parseColor(r1)
            goto L_0x03e6
        L_0x055d:
            r2 = 3
            r3 = 4
            r4 = 1
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            float r1 = (float) r1
            float r5 = B1.m.c()
            float r5 = r5 * r1
            int r1 = (int) r5
            r25 = r1
            goto L_0x03e6
        L_0x0572:
            r2 = 3
            r3 = 4
            r4 = 1
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            float r1 = (float) r1
            float r5 = B1.m.c()
            float r5 = r5 * r1
            int r1 = (int) r5
            r24 = r1
            goto L_0x03e6
        L_0x0587:
            r2 = 3
            r3 = 4
            r4 = 1
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            long r2 = (long) r1
            r21 = r2
            goto L_0x03e6
        L_0x0595:
            r4 = 1
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            r20 = 7
            r2 = 6
            if (r1 >= r2) goto L_0x03e6
            int[] r3 = z.e.e(r20)
            r20 = r3[r1]
            goto L_0x03e6
        L_0x05a9:
            r2 = 6
            r4 = 1
            r13 = 2
            r14 = 0
            java.lang.String r23 = r50.y()
            goto L_0x03e6
        L_0x05b3:
            r2 = 6
            r4 = 1
            r13 = 2
            r14 = 0
            int r1 = r50.x()
            long r2 = (long) r1
            r17 = r2
            goto L_0x03e6
        L_0x05c0:
            r4 = 1
            r13 = 2
            r14 = 0
            java.lang.String r15 = r50.y()
            goto L_0x03e6
        L_0x05c9:
            r50.p()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r0 = 0
            int r1 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x05ef
            C1.a r9 = new C1.a
            java.lang.Float r13 = java.lang.Float.valueOf(r19)
            r4 = 0
            r5 = 0
            r0 = r9
            r1 = r51
            r2 = r11
            r3 = r11
            r16 = r10
            r10 = r6
            r6 = r13
            r0.<init>((p1.h) r1, (java.lang.Object) r2, (java.lang.Object) r3, (android.view.animation.Interpolator) r4, (float) r5, (java.lang.Float) r6)
            r14.add(r9)
        L_0x05ed:
            r0 = 0
            goto L_0x05f3
        L_0x05ef:
            r16 = r10
            r10 = r6
            goto L_0x05ed
        L_0x05f3:
            int r0 = (r39 > r0 ? 1 : (r39 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x05f8
            goto L_0x05fc
        L_0x05f8:
            float r0 = r7.f22008m
            r39 = r0
        L_0x05fc:
            C1.a r9 = new C1.a
            java.lang.Float r6 = java.lang.Float.valueOf(r39)
            r4 = 0
            r0 = r9
            r1 = r51
            r2 = r12
            r3 = r12
            r5 = r19
            r0.<init>((p1.h) r1, (java.lang.Object) r2, (java.lang.Object) r3, (android.view.animation.Interpolator) r4, (float) r5, (java.lang.Float) r6)
            r14.add(r9)
            C1.a r9 = new C1.a
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
            r0 = r9
            r2 = r11
            r3 = r11
            r5 = r39
            r0.<init>((p1.h) r1, (java.lang.Object) r2, (java.lang.Object) r3, (android.view.animation.Interpolator) r4, (float) r5, (java.lang.Float) r6)
            r14.add(r9)
            java.lang.String r0 = ".ai"
            boolean r0 = r15.endsWith(r0)
            if (r0 != 0) goto L_0x0638
            java.lang.String r0 = "ai"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0635
            goto L_0x0638
        L_0x0635:
            r13 = r40
            goto L_0x063e
        L_0x0638:
            java.lang.String r0 = "Convert your Illustrator layers to shape layers."
            r7.a(r0)
            goto L_0x0635
        L_0x063e:
            if (r13 == 0) goto L_0x064d
            if (r41 != 0) goto L_0x0647
            v1.d r41 = new v1.d
            r41.<init>()
        L_0x0647:
            r0 = r41
            r0.j = r13
            r11 = r0
            goto L_0x064f
        L_0x064d:
            r11 = r41
        L_0x064f:
            x1.e r39 = new x1.e
            r0 = r39
            r1 = r8
            r2 = r51
            r3 = r15
            r4 = r17
            r6 = r20
            r7 = r21
            r9 = r23
            r10 = r16
            r12 = r24
            r13 = r25
            r21 = r14
            r14 = r26
            r15 = r27
            r16 = r28
            r17 = r29
            r18 = r30
            r19 = r31
            r20 = r32
            r22 = r33
            r23 = r34
            r24 = r35
            r25 = r36
            r26 = r37
            r27 = r38
            r0.<init>(r1, r2, r3, r4, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r39
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.q.a(A1.e, p1.h):x1.e");
    }
}
