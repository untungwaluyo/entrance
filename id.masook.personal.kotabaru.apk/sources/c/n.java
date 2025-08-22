package C;

import B.d;
import z.e;

public final class n extends p {

    /* renamed from: k  reason: collision with root package name */
    public g f493k;

    /* renamed from: l  reason: collision with root package name */
    public a f494l;

    public final void a(e eVar) {
        int i6;
        float f9;
        float f10;
        float f11;
        if (e.d(this.j) != 3) {
            h hVar = this.f505e;
            if (hVar.f479c && !hVar.j && this.f504d == 3) {
                d dVar = this.f502b;
                int i9 = dVar.f246s;
                if (i9 == 2) {
                    d dVar2 = dVar.f208T;
                    if (dVar2 != null) {
                        h hVar2 = dVar2.f223e.f505e;
                        if (hVar2.j) {
                            hVar.d((int) ((((float) hVar2.f483g) * dVar.f252z) + 0.5f));
                        }
                    }
                } else if (i9 == 3) {
                    h hVar3 = dVar.f221d.f505e;
                    if (hVar3.j) {
                        int i10 = dVar.f212X;
                        if (i10 == -1) {
                            f9 = (float) hVar3.f483g;
                            f10 = dVar.f211W;
                        } else if (i10 == 0) {
                            f11 = ((float) hVar3.f483g) * dVar.f211W;
                            i6 = (int) (f11 + 0.5f);
                            hVar.d(i6);
                        } else if (i10 != 1) {
                            i6 = 0;
                            hVar.d(i6);
                        } else {
                            f9 = (float) hVar3.f483g;
                            f10 = dVar.f211W;
                        }
                        f11 = f9 / f10;
                        i6 = (int) (f11 + 0.5f);
                        hVar.d(i6);
                    }
                }
            }
            g gVar = this.f508h;
            if (gVar.f479c) {
                g gVar2 = this.f509i;
                if (gVar2.f479c) {
                    if (!gVar.j || !gVar2.j || !hVar.j) {
                        if (!hVar.j && this.f504d == 3) {
                            d dVar3 = this.f502b;
                            if (dVar3.f245r == 0 && !dVar3.y()) {
                                int i11 = ((g) gVar.f487l.get(0)).f483g + gVar.f482f;
                                int i12 = ((g) gVar2.f487l.get(0)).f483g + gVar2.f482f;
                                gVar.d(i11);
                                gVar2.d(i12);
                                hVar.d(i12 - i11);
                                return;
                            }
                        }
                        if (!hVar.j && this.f504d == 3 && this.f501a == 1 && gVar.f487l.size() > 0 && gVar2.f487l.size() > 0) {
                            int i13 = (((g) gVar2.f487l.get(0)).f483g + gVar2.f482f) - (((g) gVar.f487l.get(0)).f483g + gVar.f482f);
                            int i14 = hVar.f488m;
                            if (i13 < i14) {
                                hVar.d(i13);
                            } else {
                                hVar.d(i14);
                            }
                        }
                        if (hVar.j && gVar.f487l.size() > 0 && gVar2.f487l.size() > 0) {
                            g gVar3 = (g) gVar.f487l.get(0);
                            g gVar4 = (g) gVar2.f487l.get(0);
                            int i15 = gVar3.f483g;
                            int i16 = gVar.f482f + i15;
                            int i17 = gVar4.f483g;
                            int i18 = gVar2.f482f + i17;
                            float f12 = this.f502b.e0;
                            if (gVar3 == gVar4) {
                                f12 = 0.5f;
                            } else {
                                i15 = i16;
                                i17 = i18;
                            }
                            gVar.d((int) ((((float) ((i17 - i15) - hVar.f483g)) * f12) + ((float) i15) + 0.5f));
                            gVar2.d(gVar.f483g + hVar.f483g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        d dVar4 = this.f502b;
        l(dVar4.f199J, dVar4.f201L, 1);
    }

    /* JADX WARNING: type inference failed for: r0v124, types: [C.a, C.h] */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0088, code lost:
        r0 = r14.f502b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r14 = this;
            B.d r0 = r14.f502b
            boolean r1 = r0.f215a
            C.h r2 = r14.f505e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.k()
            r2.d(r0)
        L_0x000f:
            boolean r0 = r2.j
            C.g r1 = r14.f509i
            C.g r3 = r14.f508h
            r4 = 3
            r5 = 1
            r6 = 4
            if (r0 != 0) goto L_0x0084
            B.d r0 = r14.f502b
            int[] r7 = r0.f243p0
            r7 = r7[r5]
            r14.f504d = r7
            boolean r0 = r0.f194E
            if (r0 == 0) goto L_0x002d
            C.a r0 = new C.a
            r0.<init>(r14)
            r14.f494l = r0
        L_0x002d:
            int r0 = r14.f504d
            if (r0 == r4) goto L_0x00b2
            if (r0 != r6) goto L_0x0078
            B.d r7 = r14.f502b
            B.d r7 = r7.f208T
            if (r7 == 0) goto L_0x0078
            int[] r8 = r7.f243p0
            r8 = r8[r5]
            if (r8 != r5) goto L_0x0078
            int r0 = r7.k()
            B.d r4 = r14.f502b
            B.c r4 = r4.f199J
            int r4 = r4.e()
            int r0 = r0 - r4
            B.d r4 = r14.f502b
            B.c r4 = r4.f201L
            int r4 = r4.e()
            int r0 = r0 - r4
            C.n r4 = r7.f223e
            C.g r4 = r4.f508h
            B.d r5 = r14.f502b
            B.c r5 = r5.f199J
            int r5 = r5.e()
            C.p.b(r3, r4, r5)
            C.n r3 = r7.f223e
            C.g r3 = r3.f509i
            B.d r4 = r14.f502b
            B.c r4 = r4.f201L
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r3, r4)
            r2.d(r0)
            return
        L_0x0078:
            if (r0 != r5) goto L_0x00b2
            B.d r0 = r14.f502b
            int r0 = r0.k()
            r2.d(r0)
            goto L_0x00b2
        L_0x0084:
            int r0 = r14.f504d
            if (r0 != r6) goto L_0x00b2
            B.d r0 = r14.f502b
            B.d r7 = r0.f208T
            if (r7 == 0) goto L_0x00b2
            int[] r8 = r7.f243p0
            r8 = r8[r5]
            if (r8 != r5) goto L_0x00b2
            C.n r2 = r7.f223e
            C.g r2 = r2.f508h
            B.c r0 = r0.f199J
            int r0 = r0.e()
            C.p.b(r3, r2, r0)
            C.n r0 = r7.f223e
            C.g r0 = r0.f509i
            B.d r2 = r14.f502b
            B.c r2 = r2.f201L
            int r2 = r2.e()
            int r2 = -r2
            C.p.b(r1, r0, r2)
            return
        L_0x00b2:
            boolean r0 = r2.j
            C.g r7 = r14.f493k
            r8 = 0
            r9 = 2
            if (r0 == 0) goto L_0x01d6
            B.d r10 = r14.f502b
            boolean r11 = r10.f215a
            if (r11 == 0) goto L_0x01d6
            B.c[] r0 = r10.Q
            r11 = r0[r9]
            B.c r12 = r11.f186f
            if (r12 == 0) goto L_0x0132
            r13 = r0[r4]
            B.c r13 = r13.f186f
            if (r13 == 0) goto L_0x0132
            boolean r0 = r10.y()
            if (r0 == 0) goto L_0x00ee
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r9]
            int r0 = r0.e()
            r3.f482f = r0
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f482f = r0
            goto L_0x0125
        L_0x00ee:
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r9]
            C.g r0 = C.p.h(r0)
            if (r0 == 0) goto L_0x0107
            B.d r2 = r14.f502b
            B.c[] r2 = r2.Q
            r2 = r2[r9]
            int r2 = r2.e()
            C.p.b(r3, r0, r2)
        L_0x0107:
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            C.g r0 = C.p.h(r0)
            if (r0 == 0) goto L_0x0121
            B.d r2 = r14.f502b
            B.c[] r2 = r2.Q
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = -r2
            C.p.b(r1, r0, r2)
        L_0x0121:
            r3.f478b = r5
            r1.f478b = r5
        L_0x0125:
            B.d r0 = r14.f502b
            boolean r1 = r0.f194E
            if (r1 == 0) goto L_0x036c
            int r0 = r0.f216a0
            C.p.b(r7, r3, r0)
            goto L_0x036c
        L_0x0132:
            if (r12 == 0) goto L_0x0159
            C.g r0 = C.p.h(r11)
            if (r0 == 0) goto L_0x036c
            B.d r4 = r14.f502b
            B.c[] r4 = r4.Q
            r4 = r4[r9]
            int r4 = r4.e()
            C.p.b(r3, r0, r4)
            int r0 = r2.f483g
            C.p.b(r1, r3, r0)
            B.d r0 = r14.f502b
            boolean r1 = r0.f194E
            if (r1 == 0) goto L_0x036c
            int r0 = r0.f216a0
            C.p.b(r7, r3, r0)
            goto L_0x036c
        L_0x0159:
            r5 = r0[r4]
            B.c r9 = r5.f186f
            if (r9 == 0) goto L_0x0186
            C.g r0 = C.p.h(r5)
            if (r0 == 0) goto L_0x0179
            B.d r5 = r14.f502b
            B.c[] r5 = r5.Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r0, r4)
            int r0 = r2.f483g
            int r0 = -r0
            C.p.b(r3, r1, r0)
        L_0x0179:
            B.d r0 = r14.f502b
            boolean r1 = r0.f194E
            if (r1 == 0) goto L_0x036c
            int r0 = r0.f216a0
            C.p.b(r7, r3, r0)
            goto L_0x036c
        L_0x0186:
            r0 = r0[r6]
            B.c r4 = r0.f186f
            if (r4 == 0) goto L_0x01a4
            C.g r0 = C.p.h(r0)
            if (r0 == 0) goto L_0x036c
            C.p.b(r7, r0, r8)
            B.d r0 = r14.f502b
            int r0 = r0.f216a0
            int r0 = -r0
            C.p.b(r3, r7, r0)
            int r0 = r2.f483g
            C.p.b(r1, r3, r0)
            goto L_0x036c
        L_0x01a4:
            boolean r0 = r10 instanceof B.i
            if (r0 != 0) goto L_0x036c
            B.d r0 = r10.f208T
            if (r0 == 0) goto L_0x036c
            r0 = 7
            B.c r0 = r10.i(r0)
            B.c r0 = r0.f186f
            if (r0 != 0) goto L_0x036c
            B.d r0 = r14.f502b
            B.d r4 = r0.f208T
            C.n r4 = r4.f223e
            C.g r4 = r4.f508h
            int r0 = r0.s()
            C.p.b(r3, r4, r0)
            int r0 = r2.f483g
            C.p.b(r1, r3, r0)
            B.d r0 = r14.f502b
            boolean r1 = r0.f194E
            if (r1 == 0) goto L_0x036c
            int r0 = r0.f216a0
            C.p.b(r7, r3, r0)
            goto L_0x036c
        L_0x01d6:
            if (r0 != 0) goto L_0x022d
            int r0 = r14.f504d
            if (r0 != r4) goto L_0x022d
            B.d r0 = r14.f502b
            int r10 = r0.f246s
            if (r10 == r9) goto L_0x020d
            if (r10 == r4) goto L_0x01e5
            goto L_0x0230
        L_0x01e5:
            boolean r0 = r0.y()
            if (r0 != 0) goto L_0x0230
            B.d r0 = r14.f502b
            int r10 = r0.f245r
            if (r10 != r4) goto L_0x01f2
            goto L_0x0230
        L_0x01f2:
            C.l r0 = r0.f221d
            C.h r0 = r0.f505e
            java.util.ArrayList r10 = r2.f487l
            r10.add(r0)
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            r2.f478b = r5
            java.util.ArrayList r0 = r2.f486k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f486k
            r0.add(r1)
            goto L_0x0230
        L_0x020d:
            B.d r0 = r0.f208T
            if (r0 != 0) goto L_0x0212
            goto L_0x0230
        L_0x0212:
            C.n r0 = r0.f223e
            C.h r0 = r0.f505e
            java.util.ArrayList r10 = r2.f487l
            r10.add(r0)
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            r2.f478b = r5
            java.util.ArrayList r0 = r2.f486k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f486k
            r0.add(r1)
            goto L_0x0230
        L_0x022d:
            r2.b(r14)
        L_0x0230:
            B.d r0 = r14.f502b
            B.c[] r10 = r0.Q
            r11 = r10[r9]
            B.c r12 = r11.f186f
            if (r12 == 0) goto L_0x028d
            r13 = r10[r4]
            B.c r13 = r13.f186f
            if (r13 == 0) goto L_0x028d
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x0260
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r9]
            int r0 = r0.e()
            r3.f482f = r0
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f482f = r0
            goto L_0x0280
        L_0x0260:
            B.d r0 = r14.f502b
            B.c[] r0 = r0.Q
            r0 = r0[r9]
            C.g r0 = C.p.h(r0)
            B.d r1 = r14.f502b
            B.c[] r1 = r1.Q
            r1 = r1[r4]
            C.g r1 = C.p.h(r1)
            if (r0 == 0) goto L_0x0279
            r0.b(r14)
        L_0x0279:
            if (r1 == 0) goto L_0x027e
            r1.b(r14)
        L_0x027e:
            r14.j = r6
        L_0x0280:
            B.d r0 = r14.f502b
            boolean r0 = r0.f194E
            if (r0 == 0) goto L_0x0362
            C.a r0 = r14.f494l
            r14.c(r7, r3, r5, r0)
            goto L_0x0362
        L_0x028d:
            r13 = 0
            if (r12 == 0) goto L_0x02d9
            C.g r0 = C.p.h(r11)
            if (r0 == 0) goto L_0x0362
            B.d r6 = r14.f502b
            B.c[] r6 = r6.Q
            r6 = r6[r9]
            int r6 = r6.e()
            C.p.b(r3, r0, r6)
            r14.c(r1, r3, r5, r2)
            B.d r0 = r14.f502b
            boolean r0 = r0.f194E
            if (r0 == 0) goto L_0x02b1
            C.a r0 = r14.f494l
            r14.c(r7, r3, r5, r0)
        L_0x02b1:
            int r0 = r14.f504d
            if (r0 != r4) goto L_0x0362
            B.d r0 = r14.f502b
            float r1 = r0.f211W
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x0362
            C.l r0 = r0.f221d
            int r1 = r0.f504d
            if (r1 != r4) goto L_0x0362
            C.h r0 = r0.f505e
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            java.util.ArrayList r0 = r2.f487l
            B.d r1 = r14.f502b
            C.l r1 = r1.f221d
            C.h r1 = r1.f505e
            r0.add(r1)
            r2.f477a = r14
            goto L_0x0362
        L_0x02d9:
            r9 = r10[r4]
            B.c r11 = r9.f186f
            r12 = -1
            if (r11 == 0) goto L_0x0303
            C.g r0 = C.p.h(r9)
            if (r0 == 0) goto L_0x0362
            B.d r6 = r14.f502b
            B.c[] r6 = r6.Q
            r4 = r6[r4]
            int r4 = r4.e()
            int r4 = -r4
            C.p.b(r1, r0, r4)
            r14.c(r3, r1, r12, r2)
            B.d r0 = r14.f502b
            boolean r0 = r0.f194E
            if (r0 == 0) goto L_0x0362
            C.a r0 = r14.f494l
            r14.c(r7, r3, r5, r0)
            goto L_0x0362
        L_0x0303:
            r6 = r10[r6]
            B.c r9 = r6.f186f
            if (r9 == 0) goto L_0x031b
            C.g r0 = C.p.h(r6)
            if (r0 == 0) goto L_0x0362
            C.p.b(r7, r0, r8)
            C.a r0 = r14.f494l
            r14.c(r3, r7, r12, r0)
            r14.c(r1, r3, r5, r2)
            goto L_0x0362
        L_0x031b:
            boolean r6 = r0 instanceof B.i
            if (r6 != 0) goto L_0x0362
            B.d r6 = r0.f208T
            if (r6 == 0) goto L_0x0362
            C.n r6 = r6.f223e
            C.g r6 = r6.f508h
            int r0 = r0.s()
            C.p.b(r3, r6, r0)
            r14.c(r1, r3, r5, r2)
            B.d r0 = r14.f502b
            boolean r0 = r0.f194E
            if (r0 == 0) goto L_0x033c
            C.a r0 = r14.f494l
            r14.c(r7, r3, r5, r0)
        L_0x033c:
            int r0 = r14.f504d
            if (r0 != r4) goto L_0x0362
            B.d r0 = r14.f502b
            float r1 = r0.f211W
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x0362
            C.l r0 = r0.f221d
            int r1 = r0.f504d
            if (r1 != r4) goto L_0x0362
            C.h r0 = r0.f505e
            java.util.ArrayList r0 = r0.f486k
            r0.add(r2)
            java.util.ArrayList r0 = r2.f487l
            B.d r1 = r14.f502b
            C.l r1 = r1.f221d
            C.h r1 = r1.f505e
            r0.add(r1)
            r2.f477a = r14
        L_0x0362:
            java.util.ArrayList r0 = r2.f487l
            int r0 = r0.size()
            if (r0 != 0) goto L_0x036c
            r2.f479c = r5
        L_0x036c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.n.d():void");
    }

    public final void e() {
        g gVar = this.f508h;
        if (gVar.j) {
            this.f502b.f214Z = gVar.f483g;
        }
    }

    public final void f() {
        this.f503c = null;
        this.f508h.c();
        this.f509i.c();
        this.f493k.c();
        this.f505e.c();
        this.f507g = false;
    }

    public final boolean k() {
        if (this.f504d != 3 || this.f502b.f246s == 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        this.f507g = false;
        g gVar = this.f508h;
        gVar.c();
        gVar.j = false;
        g gVar2 = this.f509i;
        gVar2.c();
        gVar2.j = false;
        g gVar3 = this.f493k;
        gVar3.c();
        gVar3.j = false;
        this.f505e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f502b.f228h0;
    }
}
