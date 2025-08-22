package B;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public int f273a;

    /* renamed from: b  reason: collision with root package name */
    public d f274b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f275c = 0;

    /* renamed from: d  reason: collision with root package name */
    public c f276d;

    /* renamed from: e  reason: collision with root package name */
    public c f277e;

    /* renamed from: f  reason: collision with root package name */
    public c f278f;

    /* renamed from: g  reason: collision with root package name */
    public c f279g;

    /* renamed from: h  reason: collision with root package name */
    public int f280h;

    /* renamed from: i  reason: collision with root package name */
    public int f281i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f282k;

    /* renamed from: l  reason: collision with root package name */
    public int f283l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f284m = 0;

    /* renamed from: n  reason: collision with root package name */
    public int f285n = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f286o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f287p = 0;

    /* renamed from: q  reason: collision with root package name */
    public int f288q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ g f289r;

    public f(g gVar, int i6, c cVar, c cVar2, c cVar3, c cVar4, int i9) {
        this.f289r = gVar;
        this.f273a = i6;
        this.f276d = cVar;
        this.f277e = cVar2;
        this.f278f = cVar3;
        this.f279g = cVar4;
        this.f280h = gVar.f320w0;
        this.f281i = gVar.f317s0;
        this.j = gVar.f321x0;
        this.f282k = gVar.f318t0;
        this.f288q = i9;
    }

    public final void a(d dVar) {
        int i6 = this.f273a;
        g gVar = this.f289r;
        int i9 = 0;
        if (i6 == 0) {
            int U9 = gVar.U(dVar, this.f288q);
            if (dVar.f243p0[0] == 3) {
                this.f287p++;
                U9 = 0;
            }
            int i10 = gVar.f305P0;
            if (dVar.g0 != 8) {
                i9 = i10;
            }
            this.f283l = U9 + i9 + this.f283l;
            int T7 = gVar.T(dVar, this.f288q);
            if (this.f274b == null || this.f275c < T7) {
                this.f274b = dVar;
                this.f275c = T7;
                this.f284m = T7;
            }
        } else {
            int U10 = gVar.U(dVar, this.f288q);
            int T9 = gVar.T(dVar, this.f288q);
            if (dVar.f243p0[1] == 3) {
                this.f287p++;
                T9 = 0;
            }
            int i11 = gVar.f306Q0;
            if (dVar.g0 != 8) {
                i9 = i11;
            }
            this.f284m = T9 + i9 + this.f284m;
            if (this.f274b == null || this.f275c < U10) {
                this.f274b = dVar;
                this.f275c = U10;
                this.f283l = U10;
            }
        }
        this.f286o++;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r21, boolean r22, boolean r23) {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.f286o
            r2 = 0
            r3 = 0
        L_0x0006:
            B.g r4 = r0.f289r
            if (r3 >= r1) goto L_0x001e
            int r5 = r0.f285n
            int r5 = r5 + r3
            int r6 = r4.f316b1
            if (r5 < r6) goto L_0x0012
            goto L_0x001e
        L_0x0012:
            B.d[] r4 = r4.f315a1
            r4 = r4[r5]
            if (r4 == 0) goto L_0x001b
            r4.D()
        L_0x001b:
            int r3 = r3 + 1
            goto L_0x0006
        L_0x001e:
            if (r1 == 0) goto L_0x02d0
            B.d r3 = r0.f274b
            if (r3 != 0) goto L_0x0026
            goto L_0x02d0
        L_0x0026:
            if (r23 == 0) goto L_0x002c
            if (r21 != 0) goto L_0x002c
            r5 = 1
            goto L_0x002d
        L_0x002c:
            r5 = 0
        L_0x002d:
            r6 = -1
            r7 = 0
            r8 = -1
            r9 = -1
        L_0x0031:
            if (r7 >= r1) goto L_0x0053
            if (r22 == 0) goto L_0x0039
            int r10 = r1 + -1
            int r10 = r10 - r7
            goto L_0x003a
        L_0x0039:
            r10 = r7
        L_0x003a:
            int r11 = r0.f285n
            int r11 = r11 + r10
            int r10 = r4.f316b1
            if (r11 < r10) goto L_0x0042
            goto L_0x0053
        L_0x0042:
            B.d[] r10 = r4.f315a1
            r10 = r10[r11]
            if (r10 == 0) goto L_0x0050
            int r10 = r10.g0
            if (r10 != 0) goto L_0x0050
            if (r8 != r6) goto L_0x004f
            r8 = r7
        L_0x004f:
            r9 = r7
        L_0x0050:
            int r7 = r7 + 1
            goto L_0x0031
        L_0x0053:
            int r7 = r0.f273a
            if (r7 != 0) goto L_0x01ad
            B.d r7 = r0.f274b
            int r11 = r4.f294E0
            r7.f231j0 = r11
            int r11 = r0.f281i
            if (r21 <= 0) goto L_0x0064
            int r12 = r4.f306Q0
            int r11 = r11 + r12
        L_0x0064:
            B.c r12 = r0.f277e
            B.c r13 = r7.f199J
            r13.a(r12, r11)
            B.c r11 = r7.f201L
            if (r23 == 0) goto L_0x0076
            B.c r12 = r0.f279g
            int r14 = r0.f282k
            r11.a(r12, r14)
        L_0x0076:
            if (r21 <= 0) goto L_0x0081
            B.c r12 = r0.f277e
            B.d r12 = r12.f184d
            B.c r12 = r12.f201L
            r12.a(r13, r2)
        L_0x0081:
            int r12 = r4.f308S0
            r14 = 3
            if (r12 != r14) goto L_0x00a8
            boolean r12 = r7.f194E
            if (r12 != 0) goto L_0x00a8
            r12 = 0
        L_0x008b:
            if (r12 >= r1) goto L_0x00a8
            if (r22 == 0) goto L_0x0093
            int r15 = r1 + -1
            int r15 = r15 - r12
            goto L_0x0094
        L_0x0093:
            r15 = r12
        L_0x0094:
            int r10 = r0.f285n
            int r10 = r10 + r15
            int r15 = r4.f316b1
            if (r10 < r15) goto L_0x009c
            goto L_0x00a8
        L_0x009c:
            B.d[] r15 = r4.f315a1
            r10 = r15[r10]
            boolean r15 = r10.f194E
            if (r15 == 0) goto L_0x00a5
            goto L_0x00a9
        L_0x00a5:
            int r12 = r12 + 1
            goto L_0x008b
        L_0x00a8:
            r10 = r7
        L_0x00a9:
            r12 = 0
            r15 = 0
        L_0x00ab:
            if (r15 >= r1) goto L_0x02d0
            if (r22 == 0) goto L_0x00b4
            int r16 = r1 + -1
            int r16 = r16 - r15
            goto L_0x00b6
        L_0x00b4:
            r16 = r15
        L_0x00b6:
            int r14 = r0.f285n
            int r14 = r14 + r16
            int r3 = r4.f316b1
            if (r14 < r3) goto L_0x00c0
            goto L_0x02d0
        L_0x00c0:
            B.d[] r3 = r4.f315a1
            r3 = r3[r14]
            if (r3 != 0) goto L_0x00cb
            r17 = r1
            r2 = 3
            goto L_0x01a4
        L_0x00cb:
            B.c r14 = r3.f198I
            if (r15 != 0) goto L_0x00d6
            B.c r2 = r0.f276d
            int r6 = r0.f280h
            r3.f(r14, r2, r6)
        L_0x00d6:
            if (r16 != 0) goto L_0x0122
            int r2 = r4.f293D0
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r22 == 0) goto L_0x00e5
            r16 = r2
            float r2 = r4.f299J0
            float r2 = r6 - r2
            goto L_0x00e9
        L_0x00e5:
            r16 = r2
            float r2 = r4.f299J0
        L_0x00e9:
            int r6 = r0.f285n
            if (r6 != 0) goto L_0x0105
            int r6 = r4.f295F0
            r18 = r2
            r2 = -1
            if (r6 == r2) goto L_0x0107
            if (r22 == 0) goto L_0x00fd
            float r2 = r4.f301L0
            r16 = 1065353216(0x3f800000, float:1.0)
            float r2 = r16 - r2
            goto L_0x00ff
        L_0x00fd:
            float r2 = r4.f301L0
        L_0x00ff:
            r19 = r6
            r6 = r2
            r2 = r19
            goto L_0x011e
        L_0x0105:
            r18 = r2
        L_0x0107:
            if (r23 == 0) goto L_0x011a
            int r2 = r4.f297H0
            r6 = -1
            if (r2 == r6) goto L_0x011a
            if (r22 == 0) goto L_0x0117
            float r6 = r4.f303N0
            r16 = 1065353216(0x3f800000, float:1.0)
            float r6 = r16 - r6
            goto L_0x011e
        L_0x0117:
            float r6 = r4.f303N0
            goto L_0x011e
        L_0x011a:
            r2 = r16
            r6 = r18
        L_0x011e:
            r3.f230i0 = r2
            r3.f222d0 = r6
        L_0x0122:
            int r2 = r1 + -1
            if (r15 != r2) goto L_0x0132
            B.c r2 = r0.f278f
            int r6 = r0.j
            r17 = r1
            B.c r1 = r3.f200K
            r3.f(r1, r2, r6)
            goto L_0x0134
        L_0x0132:
            r17 = r1
        L_0x0134:
            if (r12 == 0) goto L_0x015c
            int r1 = r4.f305P0
            B.c r2 = r12.f200K
            r14.a(r2, r1)
            if (r15 != r8) goto L_0x0149
            int r1 = r0.f280h
            boolean r6 = r14.h()
            if (r6 == 0) goto L_0x0149
            r14.f188h = r1
        L_0x0149:
            r1 = 0
            r2.a(r14, r1)
            r1 = 1
            int r6 = r9 + 1
            if (r15 != r6) goto L_0x015c
            int r1 = r0.j
            boolean r6 = r2.h()
            if (r6 == 0) goto L_0x015c
            r2.f188h = r1
        L_0x015c:
            if (r3 == r7) goto L_0x01a2
            int r1 = r4.f308S0
            r2 = 3
            if (r1 != r2) goto L_0x0176
            boolean r6 = r10.f194E
            if (r6 == 0) goto L_0x0176
            if (r3 == r10) goto L_0x0176
            boolean r6 = r3.f194E
            if (r6 == 0) goto L_0x0176
            B.c r1 = r3.f202M
            B.c r6 = r10.f202M
            r12 = 0
            r1.a(r6, r12)
            goto L_0x01a3
        L_0x0176:
            B.c r6 = r3.f199J
            if (r1 == 0) goto L_0x019d
            B.c r12 = r3.f201L
            r14 = 1
            if (r1 == r14) goto L_0x0198
            if (r5 == 0) goto L_0x0190
            B.c r1 = r0.f277e
            int r14 = r0.f281i
            r6.a(r1, r14)
            B.c r1 = r0.f279g
            int r6 = r0.f282k
            r12.a(r1, r6)
            goto L_0x01a3
        L_0x0190:
            r1 = 0
            r6.a(r13, r1)
            r12.a(r11, r1)
            goto L_0x01a3
        L_0x0198:
            r1 = 0
            r12.a(r11, r1)
            goto L_0x01a3
        L_0x019d:
            r1 = 0
            r6.a(r13, r1)
            goto L_0x01a3
        L_0x01a2:
            r2 = 3
        L_0x01a3:
            r12 = r3
        L_0x01a4:
            int r15 = r15 + 1
            r1 = r17
            r2 = 0
            r6 = -1
            r14 = 3
            goto L_0x00ab
        L_0x01ad:
            r17 = r1
            B.d r1 = r0.f274b
            int r2 = r4.f293D0
            r1.f230i0 = r2
            int r2 = r0.f280h
            if (r21 <= 0) goto L_0x01bc
            int r3 = r4.f305P0
            int r2 = r2 + r3
        L_0x01bc:
            B.c r3 = r1.f198I
            B.c r6 = r1.f200K
            if (r22 == 0) goto L_0x01dd
            B.c r7 = r0.f278f
            r6.a(r7, r2)
            if (r23 == 0) goto L_0x01d0
            B.c r2 = r0.f276d
            int r7 = r0.j
            r3.a(r2, r7)
        L_0x01d0:
            if (r21 <= 0) goto L_0x01f7
            B.c r2 = r0.f278f
            B.d r2 = r2.f184d
            B.c r2 = r2.f198I
            r7 = 0
            r2.a(r6, r7)
            goto L_0x01f7
        L_0x01dd:
            B.c r7 = r0.f276d
            r3.a(r7, r2)
            if (r23 == 0) goto L_0x01eb
            B.c r2 = r0.f278f
            int r7 = r0.j
            r6.a(r2, r7)
        L_0x01eb:
            if (r21 <= 0) goto L_0x01f7
            B.c r2 = r0.f276d
            B.d r2 = r2.f184d
            B.c r2 = r2.f200K
            r7 = 0
            r2.a(r3, r7)
        L_0x01f7:
            r7 = r17
            r2 = 0
            r10 = 0
        L_0x01fb:
            if (r2 >= r7) goto L_0x02d0
            int r11 = r0.f285n
            int r11 = r11 + r2
            int r12 = r4.f316b1
            if (r11 < r12) goto L_0x0206
            goto L_0x02d0
        L_0x0206:
            B.d[] r12 = r4.f315a1
            r11 = r12[r11]
            if (r11 != 0) goto L_0x0210
            r13 = 0
            r15 = 1
            goto L_0x02cc
        L_0x0210:
            B.c r12 = r11.f199J
            if (r2 != 0) goto L_0x0240
            B.c r13 = r0.f277e
            int r14 = r0.f281i
            r11.f(r12, r13, r14)
            int r13 = r4.f294E0
            float r14 = r4.f300K0
            int r15 = r0.f285n
            if (r15 != 0) goto L_0x022d
            int r15 = r4.f296G0
            r16 = r13
            r13 = -1
            if (r15 == r13) goto L_0x0230
            float r14 = r4.f302M0
            goto L_0x023b
        L_0x022d:
            r16 = r13
            r13 = -1
        L_0x0230:
            if (r23 == 0) goto L_0x0239
            int r15 = r4.f298I0
            if (r15 == r13) goto L_0x0239
            float r14 = r4.f304O0
            goto L_0x023b
        L_0x0239:
            r15 = r16
        L_0x023b:
            r11.f231j0 = r15
            r11.e0 = r14
            goto L_0x0241
        L_0x0240:
            r13 = -1
        L_0x0241:
            int r14 = r7 + -1
            if (r2 != r14) goto L_0x024e
            B.c r14 = r0.f279g
            int r15 = r0.f282k
            B.c r13 = r11.f201L
            r11.f(r13, r14, r15)
        L_0x024e:
            if (r10 == 0) goto L_0x0276
            int r13 = r4.f306Q0
            B.c r10 = r10.f201L
            r12.a(r10, r13)
            if (r2 != r8) goto L_0x0263
            int r13 = r0.f281i
            boolean r14 = r12.h()
            if (r14 == 0) goto L_0x0263
            r12.f188h = r13
        L_0x0263:
            r13 = 0
            r10.a(r12, r13)
            r12 = 1
            int r13 = r9 + 1
            if (r2 != r13) goto L_0x0276
            int r12 = r0.f282k
            boolean r13 = r10.h()
            if (r13 == 0) goto L_0x0276
            r10.f188h = r12
        L_0x0276:
            if (r11 == r1) goto L_0x029a
            B.c r10 = r11.f200K
            B.c r12 = r11.f198I
            r13 = 2
            if (r22 == 0) goto L_0x029d
            int r14 = r4.f307R0
            if (r14 == 0) goto L_0x0296
            r15 = 1
            if (r14 == r15) goto L_0x0291
            if (r14 == r13) goto L_0x0289
            goto L_0x029a
        L_0x0289:
            r13 = 0
            r12.a(r3, r13)
            r10.a(r6, r13)
            goto L_0x029a
        L_0x0291:
            r13 = 0
            r12.a(r3, r13)
            goto L_0x029a
        L_0x0296:
            r13 = 0
            r10.a(r6, r13)
        L_0x029a:
            r13 = 0
            r15 = 1
            goto L_0x02cb
        L_0x029d:
            int r14 = r4.f307R0
            if (r14 == 0) goto L_0x02c6
            r15 = 1
            if (r14 == r15) goto L_0x02c1
            if (r14 == r13) goto L_0x02a8
        L_0x02a6:
            r13 = 0
            goto L_0x02cb
        L_0x02a8:
            if (r5 == 0) goto L_0x02b9
            B.c r13 = r0.f276d
            int r14 = r0.f280h
            r12.a(r13, r14)
            B.c r12 = r0.f278f
            int r13 = r0.j
            r10.a(r12, r13)
            goto L_0x02a6
        L_0x02b9:
            r13 = 0
            r12.a(r3, r13)
            r10.a(r6, r13)
            goto L_0x02cb
        L_0x02c1:
            r13 = 0
            r10.a(r6, r13)
            goto L_0x02cb
        L_0x02c6:
            r13 = 0
            r15 = 1
            r12.a(r3, r13)
        L_0x02cb:
            r10 = r11
        L_0x02cc:
            int r2 = r2 + 1
            goto L_0x01fb
        L_0x02d0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.f.b(int, boolean, boolean):void");
    }

    public final int c() {
        if (this.f273a == 1) {
            return this.f284m - this.f289r.f306Q0;
        }
        return this.f284m;
    }

    public final int d() {
        if (this.f273a == 0) {
            return this.f283l - this.f289r.f305P0;
        }
        return this.f283l;
    }

    public final void e(int i6) {
        g gVar;
        int i9;
        int i10 = this.f287p;
        if (i10 != 0) {
            int i11 = this.f286o;
            int i12 = i6 / i10;
            int i13 = 0;
            while (true) {
                gVar = this.f289r;
                if (i13 >= i11 || (i9 = this.f285n + i13) >= gVar.f316b1) {
                    this.f283l = 0;
                    this.f284m = 0;
                    this.f274b = null;
                    this.f275c = 0;
                    int i14 = this.f286o;
                    int i15 = 0;
                } else {
                    d dVar = gVar.f315a1[i9];
                    if (this.f273a == 0) {
                        if (dVar != null) {
                            int[] iArr = dVar.f243p0;
                            if (iArr[0] == 3 && dVar.f245r == 0) {
                                gVar.V(1, i12, iArr[1], dVar.k(), dVar);
                            }
                        }
                    } else if (dVar != null) {
                        int[] iArr2 = dVar.f243p0;
                        if (iArr2[1] == 3 && dVar.f246s == 0) {
                            gVar.V(iArr2[0], dVar.q(), 1, i12, dVar);
                        }
                    }
                    i13++;
                }
            }
            this.f283l = 0;
            this.f284m = 0;
            this.f274b = null;
            this.f275c = 0;
            int i142 = this.f286o;
            int i152 = 0;
            while (i152 < i142) {
                int i16 = this.f285n + i152;
                if (i16 < gVar.f316b1) {
                    d dVar2 = gVar.f315a1[i16];
                    if (this.f273a == 0) {
                        int q5 = dVar2.q();
                        int i17 = gVar.f305P0;
                        if (dVar2.g0 == 8) {
                            i17 = 0;
                        }
                        this.f283l = q5 + i17 + this.f283l;
                        int T7 = gVar.T(dVar2, this.f288q);
                        if (this.f274b == null || this.f275c < T7) {
                            this.f274b = dVar2;
                            this.f275c = T7;
                            this.f284m = T7;
                        }
                    } else {
                        int U9 = gVar.U(dVar2, this.f288q);
                        int T9 = gVar.T(dVar2, this.f288q);
                        int i18 = gVar.f306Q0;
                        if (dVar2.g0 == 8) {
                            i18 = 0;
                        }
                        this.f284m = T9 + i18 + this.f284m;
                        if (this.f274b == null || this.f275c < U9) {
                            this.f274b = dVar2;
                            this.f275c = U9;
                            this.f283l = U9;
                        }
                    }
                    i152++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(int i6, c cVar, c cVar2, c cVar3, c cVar4, int i9, int i10, int i11, int i12, int i13) {
        this.f273a = i6;
        this.f276d = cVar;
        this.f277e = cVar2;
        this.f278f = cVar3;
        this.f279g = cVar4;
        this.f280h = i9;
        this.f281i = i10;
        this.j = i11;
        this.f282k = i12;
        this.f288q = i13;
    }
}
