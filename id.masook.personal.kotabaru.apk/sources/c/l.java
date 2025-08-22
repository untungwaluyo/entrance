package C;

public final class l extends p {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f490k = new int[2];

    public static void m(int[] iArr, int i6, int i9, int i10, int i11, float f9, int i12) {
        int i13 = i9 - i6;
        int i14 = i11 - i10;
        if (i12 == -1) {
            int i15 = (int) ((((float) i14) * f9) + 0.5f);
            int i16 = (int) ((((float) i13) / f9) + 0.5f);
            if (i15 <= i13) {
                iArr[0] = i15;
                iArr[1] = i14;
            } else if (i16 <= i14) {
                iArr[0] = i13;
                iArr[1] = i16;
            }
        } else if (i12 == 0) {
            iArr[0] = (int) ((((float) i14) * f9) + 0.5f);
            iArr[1] = i14;
        } else if (i12 == 1) {
            iArr[0] = i13;
            iArr[1] = (int) ((((float) i13) * f9) + 0.5f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0247, code lost:
        if (r3 != 1) goto L_0x02a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(C.e r24) {
        /*
            r23 = this;
            r0 = r23
            int r1 = r0.j
            int r1 = z.e.d(r1)
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L_0x0389
            C.h r1 = r0.f505e
            boolean r4 = r1.j
            C.g r5 = r0.f508h
            C.g r6 = r0.f509i
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1
            if (r4 != 0) goto L_0x02a5
            int r4 = r0.f504d
            if (r4 != r3) goto L_0x02a5
            B.d r4 = r0.f502b
            int r9 = r4.f245r
            r10 = 2
            if (r9 == r10) goto L_0x028d
            if (r9 == r3) goto L_0x0028
            goto L_0x02a5
        L_0x0028:
            int r9 = r4.f246s
            r10 = -1
            if (r9 == 0) goto L_0x0062
            if (r9 != r3) goto L_0x0030
            goto L_0x0062
        L_0x0030:
            int r9 = r4.f212X
            if (r9 == r10) goto L_0x0053
            if (r9 == 0) goto L_0x0048
            if (r9 == r8) goto L_0x003a
            r4 = 0
            goto L_0x005d
        L_0x003a:
            C.n r9 = r4.f223e
            C.h r9 = r9.f505e
            int r9 = r9.f483g
            float r9 = (float) r9
            float r4 = r4.f211W
        L_0x0043:
            float r9 = r9 * r4
        L_0x0045:
            float r9 = r9 + r7
            int r4 = (int) r9
            goto L_0x005d
        L_0x0048:
            C.n r9 = r4.f223e
            C.h r9 = r9.f505e
            int r9 = r9.f483g
            float r9 = (float) r9
            float r4 = r4.f211W
            float r9 = r9 / r4
            goto L_0x0045
        L_0x0053:
            C.n r9 = r4.f223e
            C.h r9 = r9.f505e
            int r9 = r9.f483g
            float r9 = (float) r9
            float r4 = r4.f211W
            goto L_0x0043
        L_0x005d:
            r1.d(r4)
            goto L_0x02a5
        L_0x0062:
            C.n r9 = r4.f223e
            C.g r11 = r9.f508h
            C.g r9 = r9.f509i
            B.c r12 = r4.f198I
            B.c r12 = r12.f186f
            if (r12 == 0) goto L_0x0070
            r12 = 1
            goto L_0x0071
        L_0x0070:
            r12 = 0
        L_0x0071:
            B.c r13 = r4.f199J
            B.c r13 = r13.f186f
            if (r13 == 0) goto L_0x0079
            r13 = 1
            goto L_0x007a
        L_0x0079:
            r13 = 0
        L_0x007a:
            B.c r14 = r4.f200K
            B.c r14 = r14.f186f
            if (r14 == 0) goto L_0x0082
            r14 = 1
            goto L_0x0083
        L_0x0082:
            r14 = 0
        L_0x0083:
            B.c r15 = r4.f201L
            B.c r15 = r15.f186f
            if (r15 == 0) goto L_0x008b
            r15 = 1
            goto L_0x008c
        L_0x008b:
            r15 = 0
        L_0x008c:
            int r3 = r4.f212X
            if (r12 == 0) goto L_0x01a4
            if (r13 == 0) goto L_0x01a4
            if (r14 == 0) goto L_0x01a4
            if (r15 == 0) goto L_0x01a4
            float r4 = r4.f211W
            boolean r10 = r11.j
            int[] r12 = f490k
            if (r10 == 0) goto L_0x00ed
            boolean r10 = r9.j
            if (r10 == 0) goto L_0x00ed
            boolean r7 = r5.f479c
            if (r7 == 0) goto L_0x00ec
            boolean r7 = r6.f479c
            if (r7 != 0) goto L_0x00ab
            goto L_0x00ec
        L_0x00ab:
            java.util.ArrayList r7 = r5.f487l
            java.lang.Object r7 = r7.get(r2)
            C.g r7 = (C.g) r7
            int r7 = r7.f483g
            int r5 = r5.f482f
            int r17 = r7 + r5
            java.util.ArrayList r5 = r6.f487l
            java.lang.Object r5 = r5.get(r2)
            C.g r5 = (C.g) r5
            int r5 = r5.f483g
            int r6 = r6.f482f
            int r18 = r5 - r6
            int r5 = r11.f483g
            int r6 = r11.f482f
            int r19 = r5 + r6
            int r5 = r9.f483g
            int r6 = r9.f482f
            int r20 = r5 - r6
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r2 = r12[r2]
            r1.d(r2)
            B.d r1 = r0.f502b
            C.n r1 = r1.f223e
            C.h r1 = r1.f505e
            r2 = r12[r8]
            r1.d(r2)
        L_0x00ec:
            return
        L_0x00ed:
            boolean r10 = r5.j
            java.util.ArrayList r13 = r11.f487l
            if (r10 == 0) goto L_0x0141
            boolean r10 = r6.j
            if (r10 == 0) goto L_0x0141
            boolean r10 = r11.f479c
            if (r10 == 0) goto L_0x0140
            boolean r10 = r9.f479c
            if (r10 != 0) goto L_0x0100
            goto L_0x0140
        L_0x0100:
            int r10 = r5.f483g
            int r14 = r5.f482f
            int r17 = r10 + r14
            int r10 = r6.f483g
            int r14 = r6.f482f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r14 = r11.f482f
            int r19 = r10 + r14
            java.util.ArrayList r10 = r9.f487l
            java.lang.Object r10 = r10.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r14 = r9.f482f
            int r20 = r10 - r14
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r10 = r12[r2]
            r1.d(r10)
            B.d r10 = r0.f502b
            C.n r10 = r10.f223e
            C.h r10 = r10.f505e
            r14 = r12[r8]
            r10.d(r14)
            goto L_0x0141
        L_0x0140:
            return
        L_0x0141:
            boolean r10 = r5.f479c
            if (r10 == 0) goto L_0x01a3
            boolean r10 = r6.f479c
            if (r10 == 0) goto L_0x01a3
            boolean r10 = r11.f479c
            if (r10 == 0) goto L_0x01a3
            boolean r10 = r9.f479c
            if (r10 != 0) goto L_0x0152
            goto L_0x01a3
        L_0x0152:
            java.util.ArrayList r10 = r5.f487l
            java.lang.Object r10 = r10.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r14 = r5.f482f
            int r17 = r10 + r14
            java.util.ArrayList r10 = r6.f487l
            java.lang.Object r10 = r10.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r14 = r6.f482f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r11 = r11.f482f
            int r19 = r10 + r11
            java.util.ArrayList r10 = r9.f487l
            java.lang.Object r10 = r10.get(r2)
            C.g r10 = (C.g) r10
            int r10 = r10.f483g
            int r9 = r9.f482f
            int r20 = r10 - r9
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r3 = r12[r2]
            r1.d(r3)
            B.d r3 = r0.f502b
            C.n r3 = r3.f223e
            C.h r3 = r3.f505e
            r4 = r12[r8]
            r3.d(r4)
            goto L_0x02a5
        L_0x01a3:
            return
        L_0x01a4:
            if (r12 == 0) goto L_0x021a
            if (r14 == 0) goto L_0x021a
            boolean r9 = r5.f479c
            if (r9 == 0) goto L_0x0219
            boolean r9 = r6.f479c
            if (r9 != 0) goto L_0x01b1
            goto L_0x0219
        L_0x01b1:
            float r4 = r4.f211W
            java.util.ArrayList r9 = r5.f487l
            java.lang.Object r9 = r9.get(r2)
            C.g r9 = (C.g) r9
            int r9 = r9.f483g
            int r11 = r5.f482f
            int r9 = r9 + r11
            java.util.ArrayList r11 = r6.f487l
            java.lang.Object r11 = r11.get(r2)
            C.g r11 = (C.g) r11
            int r11 = r11.f483g
            int r12 = r6.f482f
            int r11 = r11 - r12
            if (r3 == r10) goto L_0x01f7
            if (r3 == 0) goto L_0x01f7
            if (r3 == r8) goto L_0x01d5
            goto L_0x02a5
        L_0x01d5:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L_0x01e9
            float r3 = (float) r10
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x01e9:
            r1.d(r3)
            B.d r3 = r0.f502b
            C.n r3 = r3.f223e
            C.h r3 = r3.f505e
            r3.d(r10)
            goto L_0x02a5
        L_0x01f7:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L_0x020b
            float r3 = (float) r10
            float r3 = r3 / r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x020b:
            r1.d(r3)
            B.d r3 = r0.f502b
            C.n r3 = r3.f223e
            C.h r3 = r3.f505e
            r3.d(r10)
            goto L_0x02a5
        L_0x0219:
            return
        L_0x021a:
            if (r13 == 0) goto L_0x02a5
            if (r15 == 0) goto L_0x02a5
            boolean r12 = r11.f479c
            if (r12 == 0) goto L_0x028c
            boolean r12 = r9.f479c
            if (r12 != 0) goto L_0x0227
            goto L_0x028c
        L_0x0227:
            float r4 = r4.f211W
            java.util.ArrayList r12 = r11.f487l
            java.lang.Object r12 = r12.get(r2)
            C.g r12 = (C.g) r12
            int r12 = r12.f483g
            int r11 = r11.f482f
            int r12 = r12 + r11
            java.util.ArrayList r11 = r9.f487l
            java.lang.Object r11 = r11.get(r2)
            C.g r11 = (C.g) r11
            int r11 = r11.f483g
            int r9 = r9.f482f
            int r11 = r11 - r9
            if (r3 == r10) goto L_0x026b
            if (r3 == 0) goto L_0x024a
            if (r3 == r8) goto L_0x026b
            goto L_0x02a5
        L_0x024a:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L_0x025e
            float r3 = (float) r10
            float r3 = r3 / r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x025e:
            r1.d(r10)
            B.d r4 = r0.f502b
            C.n r4 = r4.f223e
            C.h r4 = r4.f505e
            r4.d(r3)
            goto L_0x02a5
        L_0x026b:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L_0x027f
            float r3 = (float) r10
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x027f:
            r1.d(r10)
            B.d r4 = r0.f502b
            C.n r4 = r4.f223e
            C.h r4 = r4.f505e
            r4.d(r3)
            goto L_0x02a5
        L_0x028c:
            return
        L_0x028d:
            B.d r3 = r4.f208T
            if (r3 == 0) goto L_0x02a5
            C.l r3 = r3.f221d
            C.h r3 = r3.f505e
            boolean r9 = r3.j
            if (r9 == 0) goto L_0x02a5
            float r4 = r4.f250w
            int r3 = r3.f483g
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
            r1.d(r3)
        L_0x02a5:
            boolean r3 = r5.f479c
            if (r3 == 0) goto L_0x0388
            boolean r3 = r6.f479c
            if (r3 != 0) goto L_0x02af
            goto L_0x0388
        L_0x02af:
            boolean r3 = r5.j
            if (r3 == 0) goto L_0x02bc
            boolean r3 = r6.j
            if (r3 == 0) goto L_0x02bc
            boolean r3 = r1.j
            if (r3 == 0) goto L_0x02bc
            return
        L_0x02bc:
            boolean r3 = r1.j
            if (r3 != 0) goto L_0x02f7
            int r3 = r0.f504d
            r4 = 3
            if (r3 != r4) goto L_0x02f7
            B.d r3 = r0.f502b
            int r4 = r3.f245r
            if (r4 != 0) goto L_0x02f7
            boolean r3 = r3.x()
            if (r3 != 0) goto L_0x02f7
            java.util.ArrayList r3 = r5.f487l
            java.lang.Object r3 = r3.get(r2)
            C.g r3 = (C.g) r3
            java.util.ArrayList r4 = r6.f487l
            java.lang.Object r2 = r4.get(r2)
            C.g r2 = (C.g) r2
            int r3 = r3.f483g
            int r4 = r5.f482f
            int r3 = r3 + r4
            int r2 = r2.f483g
            int r4 = r6.f482f
            int r2 = r2 + r4
            int r4 = r2 - r3
            r5.d(r3)
            r6.d(r2)
            r1.d(r4)
            return
        L_0x02f7:
            boolean r3 = r1.j
            if (r3 != 0) goto L_0x0348
            int r3 = r0.f504d
            r4 = 3
            if (r3 != r4) goto L_0x0348
            int r3 = r0.f501a
            if (r3 != r8) goto L_0x0348
            java.util.ArrayList r3 = r5.f487l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0348
            java.util.ArrayList r3 = r6.f487l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0348
            java.util.ArrayList r3 = r5.f487l
            java.lang.Object r3 = r3.get(r2)
            C.g r3 = (C.g) r3
            java.util.ArrayList r4 = r6.f487l
            java.lang.Object r4 = r4.get(r2)
            C.g r4 = (C.g) r4
            int r3 = r3.f483g
            int r8 = r5.f482f
            int r3 = r3 + r8
            int r4 = r4.f483g
            int r8 = r6.f482f
            int r4 = r4 + r8
            int r4 = r4 - r3
            int r3 = r1.f488m
            int r3 = java.lang.Math.min(r4, r3)
            B.d r4 = r0.f502b
            int r8 = r4.f249v
            int r4 = r4.f248u
            int r3 = java.lang.Math.max(r4, r3)
            if (r8 <= 0) goto L_0x0345
            int r3 = java.lang.Math.min(r8, r3)
        L_0x0345:
            r1.d(r3)
        L_0x0348:
            boolean r3 = r1.j
            if (r3 != 0) goto L_0x034d
            return
        L_0x034d:
            java.util.ArrayList r3 = r5.f487l
            java.lang.Object r3 = r3.get(r2)
            C.g r3 = (C.g) r3
            java.util.ArrayList r4 = r6.f487l
            java.lang.Object r2 = r4.get(r2)
            C.g r2 = (C.g) r2
            int r4 = r3.f483g
            int r8 = r5.f482f
            int r8 = r8 + r4
            int r9 = r2.f483g
            int r10 = r6.f482f
            int r10 = r10 + r9
            B.d r11 = r0.f502b
            float r11 = r11.f222d0
            if (r3 != r2) goto L_0x0370
            r11 = 1056964608(0x3f000000, float:0.5)
            goto L_0x0372
        L_0x0370:
            r4 = r8
            r9 = r10
        L_0x0372:
            int r9 = r9 - r4
            int r2 = r1.f483g
            int r9 = r9 - r2
            float r2 = (float) r4
            float r2 = r2 + r7
            float r3 = (float) r9
            float r3 = r3 * r11
            float r3 = r3 + r2
            int r2 = (int) r3
            r5.d(r2)
            int r2 = r5.f483g
            int r1 = r1.f483g
            int r2 = r2 + r1
            r6.d(r2)
        L_0x0388:
            return
        L_0x0389:
            B.d r1 = r0.f502b
            B.c r3 = r1.f198I
            B.c r1 = r1.f200K
            r0.l(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.l.a(C.e):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007a, code lost:
        r0 = r11.f502b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r11 = this;
            B.d r0 = r11.f502b
            boolean r1 = r0.f215a
            C.h r2 = r11.f505e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.q()
            r2.d(r0)
        L_0x000f:
            boolean r0 = r2.j
            C.g r1 = r11.f509i
            C.g r3 = r11.f508h
            r4 = 1
            r5 = 3
            r6 = 4
            r7 = 0
            if (r0 != 0) goto L_0x0076
            B.d r0 = r11.f502b
            int[] r8 = r0.f243p0
            r8 = r8[r7]
            r11.f504d = r8
            if (r8 == r5) goto L_0x00a6
            if (r8 != r6) goto L_0x006c
            B.d r9 = r0.f208T
            if (r9 == 0) goto L_0x006c
            int[] r10 = r9.f243p0
            r10 = r10[r7]
            if (r10 == r4) goto L_0x0033
            if (r10 != r6) goto L_0x006c
        L_0x0033:
            int r0 = r9.q()
            B.d r4 = r11.f502b
            B.c r4 = r4.f198I
            int r4 = r4.e()
            int r0 = r0 - r4
            B.d r4 = r11.f502b
            B.c r4 = r4.f200K
            int r4 = r4.e()
            int r0 = r0 - r4
            C.l r4 = r9.f221d
            C.g r4 = r4.f508h
            B.d r5 = r11.f502b
            B.c r5 = r5.f198I
            int r5 = r5.e()
            C.p.b(r3, r4, r5)
            C.l r3 = r9.f221d
            C.g r3 = r3.f509i
            B.d r4 = r11.f502b
            B.c r4 = r4.f200K
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r3, r4)
            r2.d(r0)
            return
        L_0x006c:
            if (r8 != r4) goto L_0x00a6
            int r0 = r0.q()
            r2.d(r0)
            goto L_0x00a6
        L_0x0076:
            int r0 = r11.f504d
            if (r0 != r6) goto L_0x00a6
            B.d r0 = r11.f502b
            B.d r8 = r0.f208T
            if (r8 == 0) goto L_0x00a6
            int[] r9 = r8.f243p0
            r9 = r9[r7]
            if (r9 == r4) goto L_0x0088
            if (r9 != r6) goto L_0x00a6
        L_0x0088:
            C.l r2 = r8.f221d
            C.g r2 = r2.f508h
            B.c r0 = r0.f198I
            int r0 = r0.e()
            C.p.b(r3, r2, r0)
            C.l r0 = r8.f221d
            C.g r0 = r0.f509i
            B.d r2 = r11.f502b
            B.c r2 = r2.f200K
            int r2 = r2.e()
            int r2 = -r2
            C.p.b(r1, r0, r2)
            return
        L_0x00a6:
            boolean r0 = r2.j
            if (r0 == 0) goto L_0x017d
            B.d r0 = r11.f502b
            boolean r8 = r0.f215a
            if (r8 == 0) goto L_0x017d
            B.c[] r5 = r0.Q
            r6 = r5[r7]
            B.c r8 = r6.f186f
            if (r8 == 0) goto L_0x0118
            r9 = r5[r4]
            B.c r9 = r9.f186f
            if (r9 == 0) goto L_0x0118
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x00df
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f482f = r0
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f482f = r0
            goto L_0x0313
        L_0x00df:
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r7]
            C.g r0 = C.p.h(r0)
            if (r0 == 0) goto L_0x00f8
            B.d r2 = r11.f502b
            B.c[] r2 = r2.Q
            r2 = r2[r7]
            int r2 = r2.e()
            C.p.b(r3, r0, r2)
        L_0x00f8:
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            C.g r0 = C.p.h(r0)
            if (r0 == 0) goto L_0x0112
            B.d r2 = r11.f502b
            B.c[] r2 = r2.Q
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = -r2
            C.p.b(r1, r0, r2)
        L_0x0112:
            r3.f478b = r4
            r1.f478b = r4
            goto L_0x0313
        L_0x0118:
            if (r8 == 0) goto L_0x0134
            C.g r0 = C.p.h(r6)
            if (r0 == 0) goto L_0x0313
            B.d r4 = r11.f502b
            B.c[] r4 = r4.Q
            r4 = r4[r7]
            int r4 = r4.e()
            C.p.b(r3, r0, r4)
            int r0 = r2.f483g
            C.p.b(r1, r3, r0)
            goto L_0x0313
        L_0x0134:
            r5 = r5[r4]
            B.c r6 = r5.f186f
            if (r6 == 0) goto L_0x0156
            C.g r0 = C.p.h(r5)
            if (r0 == 0) goto L_0x0313
            B.d r5 = r11.f502b
            B.c[] r5 = r5.Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r0, r4)
            int r0 = r2.f483g
            int r0 = -r0
            C.p.b(r3, r1, r0)
            goto L_0x0313
        L_0x0156:
            boolean r4 = r0 instanceof B.i
            if (r4 != 0) goto L_0x0313
            B.d r4 = r0.f208T
            if (r4 == 0) goto L_0x0313
            r4 = 7
            B.c r0 = r0.i(r4)
            B.c r0 = r0.f186f
            if (r0 != 0) goto L_0x0313
            B.d r0 = r11.f502b
            B.d r4 = r0.f208T
            C.l r4 = r4.f221d
            C.g r4 = r4.f508h
            int r0 = r0.r()
            C.p.b(r3, r4, r0)
            int r0 = r2.f483g
            C.p.b(r1, r3, r0)
            goto L_0x0313
        L_0x017d:
            int r0 = r11.f504d
            if (r0 != r5) goto L_0x0273
            B.d r0 = r11.f502b
            int r8 = r0.f245r
            r9 = 2
            if (r8 == r9) goto L_0x0254
            if (r8 == r5) goto L_0x018c
            goto L_0x0273
        L_0x018c:
            int r8 = r0.f246s
            if (r8 != r5) goto L_0x0219
            r3.f477a = r11
            r1.f477a = r11
            C.n r5 = r0.f223e
            C.g r8 = r5.f508h
            r8.f477a = r11
            C.g r5 = r5.f509i
            r5.f477a = r11
            r2.f477a = r11
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x01ee
            java.util.ArrayList r0 = r2.f487l
            B.d r5 = r11.f502b
            C.n r5 = r5.f223e
            C.h r5 = r5.f505e
            r0.add(r5)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.h r5 = r0.f505e
            r5.f477a = r11
            java.util.ArrayList r5 = r2.f487l
            C.g r0 = r0.f508h
            r5.add(r0)
            java.util.ArrayList r0 = r2.f487l
            B.d r5 = r11.f502b
            C.n r5 = r5.f223e
            C.g r5 = r5.f509i
            r0.add(r5)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.g r0 = r0.f508h
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.g r0 = r0.f509i
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            goto L_0x0273
        L_0x01ee:
            B.d r0 = r11.f502b
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x020d
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r0 = r0.f487l
            r0.add(r2)
            java.util.ArrayList r0 = r2.f486k
            B.d r5 = r11.f502b
            C.n r5 = r5.f223e
            C.h r5 = r5.f505e
            r0.add(r5)
            goto L_0x0273
        L_0x020d:
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r0 = r0.f487l
            r0.add(r2)
            goto L_0x0273
        L_0x0219:
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r5 = r2.f487l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.g r0 = r0.f508h
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            B.d r0 = r11.f502b
            C.n r0 = r0.f223e
            C.g r0 = r0.f509i
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            r2.f478b = r4
            java.util.ArrayList r0 = r2.f486k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f486k
            r0.add(r1)
            java.util.ArrayList r0 = r3.f487l
            r0.add(r2)
            java.util.ArrayList r0 = r1.f487l
            r0.add(r2)
            goto L_0x0273
        L_0x0254:
            B.d r0 = r0.f208T
            if (r0 != 0) goto L_0x0259
            goto L_0x0273
        L_0x0259:
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r5 = r2.f487l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            r2.f478b = r4
            java.util.ArrayList r0 = r2.f486k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f486k
            r0.add(r1)
        L_0x0273:
            B.d r0 = r11.f502b
            B.c[] r5 = r0.Q
            r8 = r5[r7]
            B.c r9 = r8.f186f
            if (r9 == 0) goto L_0x02c5
            r10 = r5[r4]
            B.c r10 = r10.f186f
            if (r10 == 0) goto L_0x02c5
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x02a4
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f482f = r0
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f482f = r0
            goto L_0x0313
        L_0x02a4:
            B.d r0 = r11.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r7]
            C.g r0 = C.p.h(r0)
            B.d r1 = r11.f502b
            B.c[] r1 = r1.Q
            r1 = r1[r4]
            C.g r1 = C.p.h(r1)
            if (r0 == 0) goto L_0x02bd
            r0.b(r11)
        L_0x02bd:
            if (r1 == 0) goto L_0x02c2
            r1.b(r11)
        L_0x02c2:
            r11.j = r6
            goto L_0x0313
        L_0x02c5:
            if (r9 == 0) goto L_0x02de
            C.g r0 = C.p.h(r8)
            if (r0 == 0) goto L_0x0313
            B.d r5 = r11.f502b
            B.c[] r5 = r5.Q
            r5 = r5[r7]
            int r5 = r5.e()
            C.p.b(r3, r0, r5)
            r11.c(r1, r3, r4, r2)
            goto L_0x0313
        L_0x02de:
            r5 = r5[r4]
            B.c r6 = r5.f186f
            if (r6 == 0) goto L_0x02fd
            C.g r0 = C.p.h(r5)
            if (r0 == 0) goto L_0x0313
            B.d r5 = r11.f502b
            B.c[] r5 = r5.Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r0, r4)
            r0 = -1
            r11.c(r3, r1, r0, r2)
            goto L_0x0313
        L_0x02fd:
            boolean r5 = r0 instanceof B.i
            if (r5 != 0) goto L_0x0313
            B.d r5 = r0.f208T
            if (r5 == 0) goto L_0x0313
            C.l r5 = r5.f221d
            C.g r5 = r5.f508h
            int r0 = r0.r()
            C.p.b(r3, r5, r0)
            r11.c(r1, r3, r4, r2)
        L_0x0313:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.l.d():void");
    }

    public final void e() {
        g gVar = this.f508h;
        if (gVar.j) {
            this.f502b.f213Y = gVar.f483g;
        }
    }

    public final void f() {
        this.f503c = null;
        this.f508h.c();
        this.f509i.c();
        this.f505e.c();
        this.f507g = false;
    }

    public final boolean k() {
        if (this.f504d != 3 || this.f502b.f245r == 0) {
            return true;
        }
        return false;
    }

    public final void n() {
        this.f507g = false;
        g gVar = this.f508h;
        gVar.c();
        gVar.j = false;
        g gVar2 = this.f509i;
        gVar2.c();
        gVar2.j = false;
        this.f505e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f502b.f228h0;
    }
}
