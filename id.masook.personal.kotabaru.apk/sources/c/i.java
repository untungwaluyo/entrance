package C;

import B.c;
import B.d;
import B.e;
import B.h;
import E.f;
import java.util.HashSet;
import java.util.Iterator;

public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final b f489a = new Object();

    public static boolean a(d dVar) {
        e eVar;
        boolean z9;
        boolean z10;
        int[] iArr = dVar.f243p0;
        int i6 = iArr[0];
        int i9 = iArr[1];
        d dVar2 = dVar.f208T;
        if (dVar2 != null) {
            eVar = (e) dVar2;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            int i10 = eVar.f243p0[0];
        }
        if (eVar != null) {
            int i11 = eVar.f243p0[1];
        }
        if (i6 == 1 || dVar.A() || i6 == 2 || ((i6 == 3 && dVar.f245r == 0 && dVar.f211W == 0.0f && dVar.t(0)) || (i6 == 3 && dVar.f245r == 1 && dVar.u(0, dVar.q())))) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (i9 == 1 || dVar.B() || i9 == 2 || ((i9 == 3 && dVar.f246s == 0 && dVar.f211W == 0.0f && dVar.t(1)) || (i9 == 3 && dVar.f246s == 1 && dVar.u(1, dVar.k())))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (dVar.f211W > 0.0f && (z9 || z10)) {
            return true;
        }
        if (!z9 || !z10) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r10v5, types: [C.o, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static C.o b(B.d r7, int r8, java.util.ArrayList r9, C.o r10) {
        /*
            if (r8 != 0) goto L_0x0005
            int r0 = r7.f239n0
            goto L_0x0007
        L_0x0005:
            int r0 = r7.f241o0
        L_0x0007:
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L_0x002f
            if (r10 == 0) goto L_0x0011
            int r3 = r10.f497b
            if (r0 == r3) goto L_0x002f
        L_0x0011:
            r3 = 0
        L_0x0012:
            int r4 = r9.size()
            if (r3 >= r4) goto L_0x0032
            java.lang.Object r4 = r9.get(r3)
            C.o r4 = (C.o) r4
            int r5 = r4.f497b
            if (r5 != r0) goto L_0x002c
            if (r10 == 0) goto L_0x002a
            r10.c(r8, r4)
            r9.remove(r10)
        L_0x002a:
            r10 = r4
            goto L_0x0032
        L_0x002c:
            int r3 = r3 + 1
            goto L_0x0012
        L_0x002f:
            if (r0 == r2) goto L_0x0032
            return r10
        L_0x0032:
            r0 = 1
            if (r10 != 0) goto L_0x008f
            boolean r3 = r7 instanceof B.i
            if (r3 == 0) goto L_0x006f
            r3 = r7
            B.i r3 = (B.i) r3
            r4 = 0
        L_0x003d:
            int r5 = r3.f329r0
            if (r4 >= r5) goto L_0x0056
            B.d[] r5 = r3.f328q0
            r5 = r5[r4]
            if (r8 != 0) goto L_0x004c
            int r6 = r5.f239n0
            if (r6 == r2) goto L_0x004c
            goto L_0x0057
        L_0x004c:
            if (r8 != r0) goto L_0x0053
            int r6 = r5.f241o0
            if (r6 == r2) goto L_0x0053
            goto L_0x0057
        L_0x0053:
            int r4 = r4 + 1
            goto L_0x003d
        L_0x0056:
            r6 = -1
        L_0x0057:
            if (r6 == r2) goto L_0x006f
            r3 = 0
        L_0x005a:
            int r4 = r9.size()
            if (r3 >= r4) goto L_0x006f
            java.lang.Object r4 = r9.get(r3)
            C.o r4 = (C.o) r4
            int r5 = r4.f497b
            if (r5 != r6) goto L_0x006c
            r10 = r4
            goto L_0x006f
        L_0x006c:
            int r3 = r3 + 1
            goto L_0x005a
        L_0x006f:
            if (r10 != 0) goto L_0x008c
            C.o r10 = new C.o
            r10.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10.f496a = r3
            r3 = 0
            r10.f499d = r3
            r10.f500e = r2
            int r2 = C.o.f495f
            int r3 = r2 + 1
            C.o.f495f = r3
            r10.f497b = r2
            r10.f498c = r8
        L_0x008c:
            r9.add(r10)
        L_0x008f:
            java.util.ArrayList r2 = r10.f496a
            boolean r3 = r2.contains(r7)
            if (r3 == 0) goto L_0x0098
            goto L_0x00d3
        L_0x0098:
            r2.add(r7)
            boolean r2 = r7 instanceof B.h
            if (r2 == 0) goto L_0x00ac
            r2 = r7
            B.h r2 = (B.h) r2
            B.c r3 = r2.f326t0
            int r2 = r2.f327u0
            if (r2 != 0) goto L_0x00a9
            r1 = 1
        L_0x00a9:
            r3.c(r1, r10, r9)
        L_0x00ac:
            int r0 = r10.f497b
            if (r8 != 0) goto L_0x00bd
            r7.f239n0 = r0
            B.c r0 = r7.f198I
            r0.c(r8, r10, r9)
            B.c r0 = r7.f200K
            r0.c(r8, r10, r9)
            goto L_0x00ce
        L_0x00bd:
            r7.f241o0 = r0
            B.c r0 = r7.f199J
            r0.c(r8, r10, r9)
            B.c r0 = r7.f202M
            r0.c(r8, r10, r9)
            B.c r0 = r7.f201L
            r0.c(r8, r10, r9)
        L_0x00ce:
            B.c r7 = r7.f205P
            r7.c(r8, r10, r9)
        L_0x00d3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: C.i.b(B.d, int, java.util.ArrayList, C.o):C.o");
    }

    /* JADX WARNING: type inference failed for: r9v7, types: [C.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v8, types: [C.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v11, types: [C.b, java.lang.Object] */
    public static void c(int i6, d dVar, f fVar, boolean z9) {
        boolean z10;
        c cVar;
        c cVar2;
        boolean z11;
        c cVar3;
        c cVar4;
        d dVar2 = dVar;
        f fVar2 = fVar;
        boolean z12 = z9;
        if (!dVar2.f236m) {
            if (!(dVar2 instanceof e) && dVar.z() && a(dVar)) {
                e.V(dVar2, fVar2, new Object());
            }
            c i9 = dVar2.i(2);
            c i10 = dVar2.i(4);
            int d9 = i9.d();
            int d10 = i10.d();
            HashSet hashSet = i9.f181a;
            char c9 = 0;
            if (hashSet != null && i9.f183c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    c cVar5 = (c) it.next();
                    d dVar3 = cVar5.f184d;
                    int i11 = i6 + 1;
                    boolean a3 = a(dVar3);
                    if (dVar3.z() && a3) {
                        e.V(dVar3, fVar2, new Object());
                    }
                    c cVar6 = dVar3.f198I;
                    c cVar7 = dVar3.f200K;
                    if ((cVar5 != cVar6 || (cVar4 = cVar7.f186f) == null || !cVar4.f183c) && (cVar5 != cVar7 || (cVar3 = cVar6.f186f) == null || !cVar3.f183c)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    int i12 = dVar3.f243p0[c9];
                    if (i12 != 3 || a3) {
                        if (!dVar3.z()) {
                            if (cVar5 == cVar6 && cVar7.f186f == null) {
                                int e9 = cVar6.e() + d9;
                                dVar3.J(e9, dVar3.q() + e9);
                                c(i11, dVar3, fVar2, z12);
                            } else if (cVar5 == cVar7 && cVar6.f186f == null) {
                                int e10 = d9 - cVar7.e();
                                dVar3.J(e10 - dVar3.q(), e10);
                                c(i11, dVar3, fVar2, z12);
                            } else if (z11 && !dVar3.x()) {
                                d(i11, dVar3, fVar2, z12);
                            }
                        }
                    } else if (i12 == 3 && dVar3.f249v >= 0 && dVar3.f248u >= 0 && ((dVar3.g0 == 8 || (dVar3.f245r == 0 && dVar3.f211W == 0.0f)) && !dVar3.x() && !dVar3.f195F && z11 && !dVar3.x())) {
                        e(i11, dVar2, fVar2, dVar3, z12);
                    }
                    c9 = 0;
                }
            }
            if (!(dVar2 instanceof h)) {
                HashSet hashSet2 = i10.f181a;
                if (hashSet2 != null && i10.f183c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        c cVar8 = (c) it2.next();
                        d dVar4 = cVar8.f184d;
                        int i13 = i6 + 1;
                        boolean a7 = a(dVar4);
                        if (dVar4.z() && a7) {
                            e.V(dVar4, fVar2, new Object());
                        }
                        c cVar9 = dVar4.f198I;
                        c cVar10 = dVar4.f200K;
                        if ((cVar8 != cVar9 || (cVar2 = cVar10.f186f) == null || !cVar2.f183c) && (cVar8 != cVar10 || (cVar = cVar9.f186f) == null || !cVar.f183c)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        int i14 = dVar4.f243p0[0];
                        if (i14 != 3 || a7) {
                            if (!dVar4.z()) {
                                if (cVar8 == cVar9 && cVar10.f186f == null) {
                                    int e11 = cVar9.e() + d10;
                                    dVar4.J(e11, dVar4.q() + e11);
                                    c(i13, dVar4, fVar2, z12);
                                } else if (cVar8 == cVar10 && cVar9.f186f == null) {
                                    int e12 = d10 - cVar10.e();
                                    dVar4.J(e12 - dVar4.q(), e12);
                                    c(i13, dVar4, fVar2, z12);
                                } else if (z10 && !dVar4.x()) {
                                    d(i13, dVar4, fVar2, z12);
                                }
                            }
                        } else if (i14 == 3 && dVar4.f249v >= 0 && dVar4.f248u >= 0) {
                            if (dVar4.g0 != 8) {
                                if (dVar4.f245r == 0) {
                                    if (dVar4.f211W != 0.0f) {
                                    }
                                }
                            }
                            if (!dVar4.x() && !dVar4.f195F && z10 && !dVar4.x()) {
                                e(i13, dVar2, fVar2, dVar4, z12);
                            }
                        }
                    }
                }
                dVar2.f236m = true;
            }
        }
    }

    public static void d(int i6, d dVar, f fVar, boolean z9) {
        float f9;
        float f10 = dVar.f222d0;
        c cVar = dVar.f198I;
        int d9 = cVar.f186f.d();
        c cVar2 = dVar.f200K;
        int d10 = cVar2.f186f.d();
        int e9 = cVar.e() + d9;
        int e10 = d10 - cVar2.e();
        if (d9 == d10) {
            f10 = 0.5f;
        } else {
            d9 = e9;
            d10 = e10;
        }
        int q5 = dVar.q();
        int i9 = (d10 - d9) - q5;
        if (d9 > d10) {
            i9 = (d9 - d10) - q5;
        }
        if (i9 > 0) {
            f9 = (f10 * ((float) i9)) + 0.5f;
        } else {
            f9 = f10 * ((float) i9);
        }
        int i10 = ((int) f9) + d9;
        int i11 = i10 + q5;
        if (d9 > d10) {
            i11 = i10 - q5;
        }
        dVar.J(i10, i11);
        c(i6 + 1, dVar, fVar, z9);
    }

    public static void e(int i6, d dVar, f fVar, d dVar2, boolean z9) {
        int i9;
        float f9 = dVar2.f222d0;
        c cVar = dVar2.f198I;
        int e9 = cVar.e() + cVar.f186f.d();
        c cVar2 = dVar2.f200K;
        int d9 = cVar2.f186f.d() - cVar2.e();
        if (d9 >= e9) {
            int q5 = dVar2.q();
            if (dVar2.g0 != 8) {
                int i10 = dVar2.f245r;
                if (i10 == 2) {
                    if (dVar instanceof e) {
                        i9 = dVar.q();
                    } else {
                        i9 = dVar.f208T.q();
                    }
                    q5 = (int) (dVar2.f222d0 * 0.5f * ((float) i9));
                } else if (i10 == 0) {
                    q5 = d9 - e9;
                }
                q5 = Math.max(dVar2.f248u, q5);
                int i11 = dVar2.f249v;
                if (i11 > 0) {
                    q5 = Math.min(i11, q5);
                }
            }
            int i12 = e9 + ((int) ((f9 * ((float) ((d9 - e9) - q5))) + 0.5f));
            dVar2.J(i12, q5 + i12);
            c(i6 + 1, dVar2, fVar, z9);
        }
    }

    public static void f(int i6, d dVar, f fVar) {
        float f9;
        float f10 = dVar.e0;
        c cVar = dVar.f199J;
        int d9 = cVar.f186f.d();
        c cVar2 = dVar.f201L;
        int d10 = cVar2.f186f.d();
        int e9 = cVar.e() + d9;
        int e10 = d10 - cVar2.e();
        if (d9 == d10) {
            f10 = 0.5f;
        } else {
            d9 = e9;
            d10 = e10;
        }
        int k2 = dVar.k();
        int i9 = (d10 - d9) - k2;
        if (d9 > d10) {
            i9 = (d9 - d10) - k2;
        }
        if (i9 > 0) {
            f9 = (f10 * ((float) i9)) + 0.5f;
        } else {
            f9 = f10 * ((float) i9);
        }
        int i10 = (int) f9;
        int i11 = d9 + i10;
        int i12 = i11 + k2;
        if (d9 > d10) {
            i11 = d9 - i10;
            i12 = i11 - k2;
        }
        dVar.K(i11, i12);
        i(i6 + 1, dVar, fVar);
    }

    public static void g(int i6, d dVar, f fVar, d dVar2) {
        int i9;
        float f9 = dVar2.e0;
        c cVar = dVar2.f199J;
        int e9 = cVar.e() + cVar.f186f.d();
        c cVar2 = dVar2.f201L;
        int d9 = cVar2.f186f.d() - cVar2.e();
        if (d9 >= e9) {
            int k2 = dVar2.k();
            if (dVar2.g0 != 8) {
                int i10 = dVar2.f246s;
                if (i10 == 2) {
                    if (dVar instanceof e) {
                        i9 = dVar.k();
                    } else {
                        i9 = dVar.f208T.k();
                    }
                    k2 = (int) (f9 * 0.5f * ((float) i9));
                } else if (i10 == 0) {
                    k2 = d9 - e9;
                }
                k2 = Math.max(dVar2.x, k2);
                int i11 = dVar2.f251y;
                if (i11 > 0) {
                    k2 = Math.min(i11, k2);
                }
            }
            int i12 = e9 + ((int) ((f9 * ((float) ((d9 - e9) - k2))) + 0.5f));
            dVar2.K(i12, k2 + i12);
            i(i6 + 1, dVar2, fVar);
        }
    }

    public static boolean h(int i6, int i9, int i10, int i11) {
        boolean z9;
        boolean z10;
        if (i10 == 1 || i10 == 2 || (i10 == 4 && i6 != 2)) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (i11 == 1 || i11 == 2 || (i11 == 4 && i9 != 2)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 || z10) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r10v7, types: [C.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r10v14, types: [C.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r15v2, types: [C.b, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v5, types: [C.b, java.lang.Object] */
    public static void i(int i6, d dVar, f fVar) {
        c cVar;
        boolean z9;
        c cVar2;
        c cVar3;
        boolean z10;
        c cVar4;
        c cVar5;
        d dVar2 = dVar;
        f fVar2 = fVar;
        if (!dVar2.f238n) {
            if (!(dVar2 instanceof e) && dVar.z() && a(dVar)) {
                e.V(dVar2, fVar2, new Object());
            }
            c i9 = dVar2.i(3);
            c i10 = dVar2.i(5);
            int d9 = i9.d();
            int d10 = i10.d();
            HashSet hashSet = i9.f181a;
            if (hashSet != null && i9.f183c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    c cVar6 = (c) it.next();
                    d dVar3 = cVar6.f184d;
                    int i11 = i6 + 1;
                    boolean a3 = a(dVar3);
                    if (dVar3.z() && a3) {
                        e.V(dVar3, fVar2, new Object());
                    }
                    c cVar7 = dVar3.f199J;
                    c cVar8 = dVar3.f201L;
                    if ((cVar6 != cVar7 || (cVar5 = cVar8.f186f) == null || !cVar5.f183c) && (cVar6 != cVar8 || (cVar4 = cVar7.f186f) == null || !cVar4.f183c)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    int i12 = dVar3.f243p0[1];
                    if (i12 != 3 || a3) {
                        if (!dVar3.z()) {
                            if (cVar6 == cVar7 && cVar8.f186f == null) {
                                int e9 = cVar7.e() + d9;
                                dVar3.K(e9, dVar3.k() + e9);
                                i(i11, dVar3, fVar2);
                            } else if (cVar6 == cVar8 && cVar7.f186f == null) {
                                int e10 = d9 - cVar8.e();
                                dVar3.K(e10 - dVar3.k(), e10);
                                i(i11, dVar3, fVar2);
                            } else if (z10 && !dVar3.y()) {
                                f(i11, dVar3, fVar2);
                            }
                        }
                    } else if (i12 == 3 && dVar3.f251y >= 0 && dVar3.x >= 0) {
                        if ((dVar3.g0 == 8 || (dVar3.f246s == 0 && dVar3.f211W == 0.0f)) && !dVar3.y() && !dVar3.f195F && z10 && !dVar3.y()) {
                            g(i11, dVar2, fVar2, dVar3);
                        }
                    }
                }
            }
            if (!(dVar2 instanceof h)) {
                HashSet hashSet2 = i10.f181a;
                if (hashSet2 != null && i10.f183c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        c cVar9 = (c) it2.next();
                        d dVar4 = cVar9.f184d;
                        int i13 = i6 + 1;
                        boolean a7 = a(dVar4);
                        if (dVar4.z() && a7) {
                            e.V(dVar4, fVar2, new Object());
                        }
                        c cVar10 = dVar4.f199J;
                        c cVar11 = dVar4.f201L;
                        if ((cVar9 != cVar10 || (cVar3 = cVar11.f186f) == null || !cVar3.f183c) && (cVar9 != cVar11 || (cVar2 = cVar10.f186f) == null || !cVar2.f183c)) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        int i14 = dVar4.f243p0[1];
                        if (i14 != 3 || a7) {
                            if (!dVar4.z()) {
                                if (cVar9 == cVar10 && cVar11.f186f == null) {
                                    int e11 = cVar10.e() + d10;
                                    dVar4.K(e11, dVar4.k() + e11);
                                    i(i13, dVar4, fVar2);
                                } else if (cVar9 == cVar11 && cVar10.f186f == null) {
                                    int e12 = d10 - cVar11.e();
                                    dVar4.K(e12 - dVar4.k(), e12);
                                    i(i13, dVar4, fVar2);
                                } else if (z9 && !dVar4.y()) {
                                    f(i13, dVar4, fVar2);
                                }
                            }
                        } else if (i14 == 3 && dVar4.f251y >= 0 && dVar4.x >= 0) {
                            if (dVar4.g0 != 8) {
                                if (dVar4.f246s == 0) {
                                    if (dVar4.f211W != 0.0f) {
                                    }
                                }
                            }
                            if (!dVar4.y() && !dVar4.f195F && z9 && !dVar4.y()) {
                                g(i13, dVar2, fVar2, dVar4);
                            }
                        }
                    }
                }
                c i15 = dVar2.i(6);
                if (i15.f181a != null && i15.f183c) {
                    int d11 = i15.d();
                    Iterator it3 = i15.f181a.iterator();
                    while (it3.hasNext()) {
                        c cVar12 = (c) it3.next();
                        d dVar5 = cVar12.f184d;
                        int i16 = i6 + 1;
                        boolean a9 = a(dVar5);
                        if (dVar5.z() && a9) {
                            e.V(dVar5, fVar2, new Object());
                        }
                        if ((dVar5.f243p0[1] != 3 || a9) && !dVar5.z() && cVar12 == (cVar = dVar5.f202M)) {
                            int e13 = cVar12.e() + d11;
                            if (dVar5.f194E) {
                                int i17 = e13 - dVar5.f216a0;
                                int i18 = dVar5.f210V + i17;
                                dVar5.f214Z = i17;
                                dVar5.f199J.l(i17);
                                dVar5.f201L.l(i18);
                                cVar.l(e13);
                                dVar5.f234l = true;
                            }
                            try {
                                i(i16, dVar5, fVar2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                dVar2.f238n = true;
            }
        }
    }
}
