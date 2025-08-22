package z1;

import io.sentry.internal.debugmeta.c;

public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24640a = c.z("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b  reason: collision with root package name */
    public static final c f24641b = c.z("id", "layers", "w", "h", "p", "u");

    /* renamed from: c  reason: collision with root package name */
    public static final c f24642c = c.z("list");

    /* renamed from: d  reason: collision with root package name */
    public static final c f24643d = c.z("cm", "tm", "dr");

    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0357, code lost:
        r2 = r20;
        r15 = r21;
        r8 = r22;
        r11 = r23;
        r14 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0375, code lost:
        r2 = r20;
        r8 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00d1, code lost:
        r30 = r1;
        r20 = r2;
        r22 = r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p1.h a(A1.e r31) {
        /*
            r0 = r31
            float r2 = B1.m.c()
            u.g r3 = new u.g
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            u.j r9 = new u.j
            r9.<init>()
            p1.h r10 = new p1.h
            r10.<init>()
            r31.e()
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x0037:
            boolean r17 = r31.t()
            if (r17 == 0) goto L_0x03be
            io.sentry.internal.debugmeta.c r12 = f24640a
            int r12 = r0.q0(r12)
            r19 = 0
            switch(r12) {
                case 0: goto L_0x03ad;
                case 1: goto L_0x039e;
                case 2: goto L_0x038f;
                case 3: goto L_0x037b;
                case 4: goto L_0x0363;
                case 5: goto L_0x0319;
                case 6: goto L_0x02d3;
                case 7: goto L_0x020f;
                case 8: goto L_0x0188;
                case 9: goto L_0x00d8;
                case 10: goto L_0x005b;
                default: goto L_0x0048;
            }
        L_0x0048:
            r31.r0()
            r31.s0()
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
        L_0x0058:
            r8 = 1
            goto L_0x0357
        L_0x005b:
            r31.b()
        L_0x005e:
            boolean r12 = r31.t()
            if (r12 == 0) goto L_0x00c9
            r31.e()
            r12 = r19
            r21 = 0
            r22 = 0
        L_0x006d:
            boolean r18 = r31.t()
            if (r18 == 0) goto L_0x00ae
            io.sentry.internal.debugmeta.c r1 = f24643d
            int r1 = r0.q0(r1)
            if (r1 == 0) goto L_0x00a5
            r23 = r11
            r11 = 1
            if (r1 == r11) goto L_0x009a
            r11 = 2
            if (r1 == r11) goto L_0x008c
            r31.r0()
            r31.s0()
        L_0x0089:
            r11 = r23
            goto L_0x006d
        L_0x008c:
            r1 = r14
            r11 = r15
            double r14 = r31.w()
            float r14 = (float) r14
            r15 = r11
            r22 = r14
        L_0x0096:
            r11 = r23
            r14 = r1
            goto L_0x006d
        L_0x009a:
            r1 = r14
            r11 = r15
            double r14 = r31.w()
            float r14 = (float) r14
            r15 = r11
            r21 = r14
            goto L_0x0096
        L_0x00a5:
            r23 = r11
            r1 = r14
            r11 = r15
            java.lang.String r12 = r31.y()
            goto L_0x0089
        L_0x00ae:
            r23 = r11
            r1 = r14
            r11 = r15
            r31.p()
            u1.h r14 = new u1.h
            r15 = r21
            r21 = r11
            r11 = r22
            r14.<init>(r12, r15, r11)
            r8.add(r14)
            r14 = r1
            r15 = r21
            r11 = r23
            goto L_0x005e
        L_0x00c9:
            r23 = r11
            r1 = r14
            r21 = r15
            r31.n()
        L_0x00d1:
            r30 = r1
            r20 = r2
            r22 = r8
            goto L_0x0058
        L_0x00d8:
            r23 = r11
            r1 = r14
            r21 = r15
            r31.b()
        L_0x00e0:
            boolean r11 = r31.t()
            if (r11 == 0) goto L_0x0183
            io.sentry.internal.debugmeta.c r11 = z1.j.f24624a
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r31.e()
            r14 = 0
            r27 = r14
            r29 = r19
            r30 = r29
            r26 = 0
        L_0x00fa:
            boolean r12 = r31.t()
            if (r12 == 0) goto L_0x016e
            io.sentry.internal.debugmeta.c r12 = z1.j.f24624a
            int r12 = r0.q0(r12)
            if (r12 == 0) goto L_0x0164
            r14 = 1
            if (r12 == r14) goto L_0x0160
            r14 = 2
            if (r12 == r14) goto L_0x015b
            r14 = 3
            if (r12 == r14) goto L_0x0156
            r14 = 4
            if (r12 == r14) goto L_0x0151
            r14 = 5
            if (r12 == r14) goto L_0x011e
            r31.r0()
            r31.s0()
            goto L_0x00fa
        L_0x011e:
            r31.e()
        L_0x0121:
            boolean r12 = r31.t()
            if (r12 == 0) goto L_0x014d
            io.sentry.internal.debugmeta.c r12 = z1.j.f24625b
            int r12 = r0.q0(r12)
            if (r12 == 0) goto L_0x0136
            r31.r0()
            r31.s0()
            goto L_0x0121
        L_0x0136:
            r31.b()
        L_0x0139:
            boolean r12 = r31.t()
            if (r12 == 0) goto L_0x0149
            w1.b r12 = z1.C1905g.a(r0, r10)
            w1.m r12 = (w1.C1821m) r12
            r11.add(r12)
            goto L_0x0139
        L_0x0149:
            r31.n()
            goto L_0x0121
        L_0x014d:
            r31.p()
            goto L_0x00fa
        L_0x0151:
            java.lang.String r30 = r31.y()
            goto L_0x00fa
        L_0x0156:
            java.lang.String r29 = r31.y()
            goto L_0x00fa
        L_0x015b:
            double r27 = r31.w()
            goto L_0x00fa
        L_0x0160:
            r31.w()
            goto L_0x00fa
        L_0x0164:
            java.lang.String r12 = r31.y()
            r14 = 0
            char r26 = r12.charAt(r14)
            goto L_0x00fa
        L_0x016e:
            r31.p()
            u1.d r12 = new u1.d
            r24 = r12
            r25 = r11
            r24.<init>(r25, r26, r27, r29, r30)
            int r11 = r12.hashCode()
            r9.d(r11, r12)
            goto L_0x00e0
        L_0x0183:
            r31.n()
            goto L_0x00d1
        L_0x0188:
            r23 = r11
            r1 = r14
            r21 = r15
            r31.e()
        L_0x0190:
            boolean r11 = r31.t()
            if (r11 == 0) goto L_0x0204
            io.sentry.internal.debugmeta.c r11 = f24642c
            int r11 = r0.q0(r11)
            if (r11 == 0) goto L_0x01a5
            r31.r0()
            r31.s0()
            goto L_0x0190
        L_0x01a5:
            r31.b()
        L_0x01a8:
            boolean r11 = r31.t()
            if (r11 == 0) goto L_0x01fe
            io.sentry.internal.debugmeta.c r11 = z1.k.f24626a
            r31.e()
            r11 = r19
            r12 = r11
            r14 = r12
        L_0x01b7:
            boolean r15 = r31.t()
            if (r15 == 0) goto L_0x01ee
            io.sentry.internal.debugmeta.c r15 = z1.k.f24626a
            int r15 = r0.q0(r15)
            if (r15 == 0) goto L_0x01e7
            r22 = r8
            r8 = 1
            if (r15 == r8) goto L_0x01e2
            r8 = 2
            if (r15 == r8) goto L_0x01dd
            r8 = 3
            if (r15 == r8) goto L_0x01d9
            r31.r0()
            r31.s0()
        L_0x01d6:
            r8 = r22
            goto L_0x01b7
        L_0x01d9:
            r31.w()
            goto L_0x01d6
        L_0x01dd:
            java.lang.String r14 = r31.y()
            goto L_0x01d6
        L_0x01e2:
            java.lang.String r12 = r31.y()
            goto L_0x01d6
        L_0x01e7:
            r22 = r8
            java.lang.String r11 = r31.y()
            goto L_0x01b7
        L_0x01ee:
            r22 = r8
            r31.p()
            u1.c r8 = new u1.c
            r8.<init>(r11, r12, r14)
            r7.put(r12, r8)
            r8 = r22
            goto L_0x01a8
        L_0x01fe:
            r22 = r8
            r31.n()
            goto L_0x0190
        L_0x0204:
            r22 = r8
            r31.p()
            r30 = r1
            r20 = r2
            goto L_0x0058
        L_0x020f:
            r22 = r8
            r23 = r11
            r1 = r14
            r21 = r15
            r31.b()
        L_0x0219:
            boolean r8 = r31.t()
            if (r8 == 0) goto L_0x02ca
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            u.g r11 = new u.g
            r11.<init>()
            r31.e()
            r12 = r19
            r28 = r12
            r29 = r28
            r25 = 0
            r26 = 0
        L_0x0236:
            boolean r14 = r31.t()
            if (r14 == 0) goto L_0x02aa
            io.sentry.internal.debugmeta.c r14 = f24641b
            int r14 = r0.q0(r14)
            if (r14 == 0) goto L_0x02a0
            r15 = 1
            if (r14 == r15) goto L_0x0275
            r15 = 2
            if (r14 == r15) goto L_0x026f
            r15 = 3
            if (r14 == r15) goto L_0x0269
            r15 = 4
            if (r14 == r15) goto L_0x0263
            r15 = 5
            if (r14 == r15) goto L_0x025e
            r31.r0()
            r31.s0()
            r30 = r1
            r20 = r2
            goto L_0x029b
        L_0x025e:
            java.lang.String r29 = r31.y()
            goto L_0x0236
        L_0x0263:
            r15 = 5
            java.lang.String r28 = r31.y()
            goto L_0x0236
        L_0x0269:
            r15 = 5
            int r26 = r31.x()
            goto L_0x0236
        L_0x026f:
            r15 = 5
            int r25 = r31.x()
            goto L_0x0236
        L_0x0275:
            r15 = 5
            r31.b()
        L_0x0279:
            boolean r14 = r31.t()
            if (r14 == 0) goto L_0x0294
            x1.e r14 = z1.q.a(r0, r10)
            r30 = r1
            r20 = r2
            long r1 = r14.f24010d
            r11.h(r1, r14)
            r8.add(r14)
            r2 = r20
            r1 = r30
            goto L_0x0279
        L_0x0294:
            r30 = r1
            r20 = r2
            r31.n()
        L_0x029b:
            r2 = r20
            r1 = r30
            goto L_0x0236
        L_0x02a0:
            r30 = r1
            r20 = r2
            r15 = 5
            java.lang.String r12 = r31.y()
            goto L_0x0236
        L_0x02aa:
            r30 = r1
            r20 = r2
            r15 = 5
            r31.p()
            if (r28 == 0) goto L_0x02c1
            p1.w r1 = new p1.w
            r24 = r1
            r27 = r12
            r24.<init>(r25, r26, r27, r28, r29)
            r6.put(r12, r1)
            goto L_0x02c4
        L_0x02c1:
            r5.put(r12, r8)
        L_0x02c4:
            r2 = r20
            r1 = r30
            goto L_0x0219
        L_0x02ca:
            r30 = r1
            r20 = r2
            r31.n()
            goto L_0x0058
        L_0x02d3:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
            r31.b()
            r1 = 0
        L_0x02e1:
            boolean r2 = r31.t()
            if (r2 == 0) goto L_0x0314
            x1.e r2 = z1.q.a(r0, r10)
            int r8 = r2.f24011e
            r11 = 3
            if (r8 != r11) goto L_0x02f2
            r8 = 1
            int r1 = r1 + r8
        L_0x02f2:
            r4.add(r2)
            long r14 = r2.f24010d
            r3.h(r14, r2)
            r2 = 4
            if (r1 <= r2) goto L_0x02e1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "You have "
            r2.<init>(r8)
            r2.append(r1)
            java.lang.String r8 = " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers."
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            B1.c.b(r2)
            goto L_0x02e1
        L_0x0314:
            r31.n()
            goto L_0x0058
        L_0x0319:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
            java.lang.String r1 = r31.y()
            java.lang.String r2 = "\\."
            java.lang.String[] r1 = r1.split(r2)
            r2 = 0
            r8 = r1[r2]
            int r2 = java.lang.Integer.parseInt(r8)
            r8 = 1
            r11 = r1[r8]
            int r11 = java.lang.Integer.parseInt(r11)
            r12 = 2
            r1 = r1[r12]
            int r1 = java.lang.Integer.parseInt(r1)
            r12 = 4
            if (r2 >= r12) goto L_0x0346
            goto L_0x0352
        L_0x0346:
            if (r2 <= r12) goto L_0x0349
            goto L_0x0357
        L_0x0349:
            if (r11 >= r12) goto L_0x034c
            goto L_0x0352
        L_0x034c:
            if (r11 <= r12) goto L_0x034f
            goto L_0x0357
        L_0x034f:
            if (r1 < 0) goto L_0x0352
            goto L_0x0357
        L_0x0352:
            java.lang.String r1 = "Lottie only supports bodymovin >= 4.4.0"
            r10.a(r1)
        L_0x0357:
            r2 = r20
            r15 = r21
            r8 = r22
            r11 = r23
            r14 = r30
            goto L_0x0037
        L_0x0363:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
            r8 = 1
            double r1 = r31.w()
            float r1 = (float) r1
            r16 = r1
        L_0x0375:
            r2 = r20
            r8 = r22
            goto L_0x0037
        L_0x037b:
            r20 = r2
            r22 = r8
            r30 = r14
            r21 = r15
            r8 = 1
            double r1 = r31.w()
            float r1 = (float) r1
            r2 = 1008981770(0x3c23d70a, float:0.01)
            float r11 = r1 - r2
            goto L_0x0375
        L_0x038f:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r8 = 1
            double r1 = r31.w()
            float r15 = (float) r1
            goto L_0x0375
        L_0x039e:
            r20 = r2
            r22 = r8
            r23 = r11
            r21 = r15
            r8 = 1
            double r1 = r31.w()
            int r14 = (int) r1
            goto L_0x0375
        L_0x03ad:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
            r8 = 1
            double r1 = r31.w()
            int r13 = (int) r1
            goto L_0x0375
        L_0x03be:
            r20 = r2
            r22 = r8
            r23 = r11
            r30 = r14
            r21 = r15
            float r0 = (float) r13
            float r0 = r0 * r20
            int r0 = (int) r0
            r12 = r30
            float r1 = (float) r12
            float r1 = r1 * r20
            int r1 = (int) r1
            android.graphics.Rect r2 = new android.graphics.Rect
            r8 = 0
            r2.<init>(r8, r8, r0, r1)
            float r0 = B1.m.c()
            r10.f22006k = r2
            r15 = r21
            r10.f22007l = r15
            r11 = r23
            r10.f22008m = r11
            r1 = r16
            r10.f22009n = r1
            r10.j = r4
            r10.f22005i = r3
            r10.f21999c = r5
            r10.f22000d = r6
            r10.f22001e = r0
            r10.f22004h = r9
            r10.f22002f = r7
            r0 = r22
            r10.f22003g = r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.r.a(A1.e):p1.h");
    }
}
