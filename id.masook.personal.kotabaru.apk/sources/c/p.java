package C;

import B.c;
import B.d;
import z.e;

public abstract class p implements e {

    /* renamed from: a  reason: collision with root package name */
    public int f501a;

    /* renamed from: b  reason: collision with root package name */
    public d f502b;

    /* renamed from: c  reason: collision with root package name */
    public m f503c;

    /* renamed from: d  reason: collision with root package name */
    public int f504d;

    /* renamed from: e  reason: collision with root package name */
    public final h f505e = new h(this);

    /* renamed from: f  reason: collision with root package name */
    public int f506f = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f507g = false;

    /* renamed from: h  reason: collision with root package name */
    public final g f508h = new g(this);

    /* renamed from: i  reason: collision with root package name */
    public final g f509i = new g(this);
    public int j = 1;

    public p(d dVar) {
        this.f502b = dVar;
    }

    public static void b(g gVar, g gVar2, int i6) {
        gVar.f487l.add(gVar2);
        gVar.f482f = i6;
        gVar2.f486k.add(gVar);
    }

    public static g h(c cVar) {
        c cVar2 = cVar.f186f;
        if (cVar2 == null) {
            return null;
        }
        int d9 = e.d(cVar2.f185e);
        d dVar = cVar2.f184d;
        if (d9 == 1) {
            return dVar.f221d.f508h;
        }
        if (d9 == 2) {
            return dVar.f223e.f508h;
        }
        if (d9 == 3) {
            return dVar.f221d.f509i;
        }
        if (d9 == 4) {
            return dVar.f223e.f509i;
        }
        if (d9 != 5) {
            return null;
        }
        return dVar.f223e.f493k;
    }

    public static g i(c cVar, int i6) {
        p pVar;
        c cVar2 = cVar.f186f;
        if (cVar2 == null) {
            return null;
        }
        d dVar = cVar2.f184d;
        if (i6 == 0) {
            pVar = dVar.f221d;
        } else {
            pVar = dVar.f223e;
        }
        int d9 = e.d(cVar2.f185e);
        if (d9 == 1 || d9 == 2) {
            return pVar.f508h;
        }
        if (d9 == 3 || d9 == 4) {
            return pVar.f509i;
        }
        return null;
    }

    public final void c(g gVar, g gVar2, int i6, h hVar) {
        gVar.f487l.add(gVar2);
        gVar.f487l.add(this.f505e);
        gVar.f484h = i6;
        gVar.f485i = hVar;
        gVar2.f486k.add(gVar);
        hVar.f486k.add(gVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i6, int i9) {
        int i10;
        if (i9 == 0) {
            d dVar = this.f502b;
            int i11 = dVar.f249v;
            i10 = Math.max(dVar.f248u, i6);
            if (i11 > 0) {
                i10 = Math.min(i11, i6);
            }
            if (i10 == i6) {
                return i6;
            }
        } else {
            d dVar2 = this.f502b;
            int i12 = dVar2.f251y;
            int max = Math.max(dVar2.x, i6);
            if (i12 > 0) {
                max = Math.min(i12, i6);
            }
            if (i10 == i6) {
                return i6;
            }
        }
        return i10;
    }

    public long j() {
        h hVar = this.f505e;
        if (hVar.j) {
            return (long) hVar.f483g;
        }
        return 0;
    }

    public abstract boolean k();

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        if (r9.f501a == 3) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(B.c r12, B.c r13, int r14) {
        /*
            r11 = this;
            C.g r0 = h(r12)
            C.g r1 = h(r13)
            boolean r2 = r0.j
            if (r2 == 0) goto L_0x00ed
            boolean r2 = r1.j
            if (r2 != 0) goto L_0x0012
            goto L_0x00ed
        L_0x0012:
            int r2 = r0.f483g
            int r12 = r12.e()
            int r12 = r12 + r2
            int r2 = r1.f483g
            int r13 = r13.e()
            int r2 = r2 - r13
            int r13 = r2 - r12
            C.h r3 = r11.f505e
            boolean r4 = r3.j
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r4 != 0) goto L_0x00b2
            int r4 = r11.f504d
            r6 = 3
            if (r4 != r6) goto L_0x00b2
            int r4 = r11.f501a
            if (r4 == 0) goto L_0x00ab
            r7 = 1
            if (r4 == r7) goto L_0x009d
            r8 = 2
            if (r4 == r8) goto L_0x0074
            if (r4 == r6) goto L_0x003d
            goto L_0x00b2
        L_0x003d:
            B.d r4 = r11.f502b
            C.l r8 = r4.f221d
            int r9 = r8.f504d
            if (r9 != r6) goto L_0x0054
            int r9 = r8.f501a
            if (r9 != r6) goto L_0x0054
            C.n r9 = r4.f223e
            int r10 = r9.f504d
            if (r10 != r6) goto L_0x0054
            int r9 = r9.f501a
            if (r9 != r6) goto L_0x0054
            goto L_0x00b2
        L_0x0054:
            if (r14 != 0) goto L_0x0058
            C.n r8 = r4.f223e
        L_0x0058:
            C.h r6 = r8.f505e
            boolean r8 = r6.j
            if (r8 == 0) goto L_0x00b2
            float r4 = r4.f211W
            if (r14 != r7) goto L_0x0069
            int r6 = r6.f483g
            float r6 = (float) r6
            float r6 = r6 / r4
            float r6 = r6 + r5
            int r4 = (int) r6
            goto L_0x0070
        L_0x0069:
            int r6 = r6.f483g
            float r6 = (float) r6
            float r4 = r4 * r6
            float r4 = r4 + r5
            int r4 = (int) r4
        L_0x0070:
            r3.d(r4)
            goto L_0x00b2
        L_0x0074:
            B.d r4 = r11.f502b
            B.d r6 = r4.f208T
            if (r6 == 0) goto L_0x00b2
            if (r14 != 0) goto L_0x007f
            C.l r6 = r6.f221d
            goto L_0x0081
        L_0x007f:
            C.n r6 = r6.f223e
        L_0x0081:
            C.h r6 = r6.f505e
            boolean r7 = r6.j
            if (r7 == 0) goto L_0x00b2
            if (r14 != 0) goto L_0x008c
            float r4 = r4.f250w
            goto L_0x008e
        L_0x008c:
            float r4 = r4.f252z
        L_0x008e:
            int r6 = r6.f483g
            float r6 = (float) r6
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            int r4 = r11.g(r4, r14)
            r3.d(r4)
            goto L_0x00b2
        L_0x009d:
            int r4 = r3.f488m
            int r4 = r11.g(r4, r14)
            int r4 = java.lang.Math.min(r4, r13)
            r3.d(r4)
            goto L_0x00b2
        L_0x00ab:
            int r4 = r11.g(r13, r14)
            r3.d(r4)
        L_0x00b2:
            boolean r4 = r3.j
            if (r4 != 0) goto L_0x00b7
            return
        L_0x00b7:
            int r4 = r3.f483g
            C.g r6 = r11.f509i
            C.g r7 = r11.f508h
            if (r4 != r13) goto L_0x00c6
            r7.d(r12)
            r6.d(r2)
            return
        L_0x00c6:
            if (r14 != 0) goto L_0x00cd
            B.d r13 = r11.f502b
            float r13 = r13.f222d0
            goto L_0x00d1
        L_0x00cd:
            B.d r13 = r11.f502b
            float r13 = r13.e0
        L_0x00d1:
            if (r0 != r1) goto L_0x00d9
            int r12 = r0.f483g
            int r2 = r1.f483g
            r13 = 1056964608(0x3f000000, float:0.5)
        L_0x00d9:
            int r2 = r2 - r12
            int r2 = r2 - r4
            float r12 = (float) r12
            float r12 = r12 + r5
            float r14 = (float) r2
            float r14 = r14 * r13
            float r14 = r14 + r12
            int r12 = (int) r14
            r7.d(r12)
            int r12 = r7.f483g
            int r13 = r3.f483g
            int r12 = r12 + r13
            r6.d(r12)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.p.l(B.c, B.c, int):void");
    }
}
