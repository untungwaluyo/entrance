package B;

import A1.c;
import kotlin.jvm.internal.j;
import z.C1893b;
import z.C1894c;
import z.e;
import z.f;

public final class a extends i {

    /* renamed from: s0  reason: collision with root package name */
    public int f162s0;

    /* renamed from: t0  reason: collision with root package name */
    public boolean f163t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f164u0;
    public boolean v0;

    public final boolean A() {
        return this.v0;
    }

    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i6;
        int i9;
        int i10;
        int i11 = 0;
        boolean z9 = true;
        while (true) {
            i6 = this.f329r0;
            if (i11 >= i6) {
                break;
            }
            d dVar = this.f328q0[i11];
            if ((this.f163t0 || dVar.c()) && ((((i9 = this.f162s0) == 0 || i9 == 1) && !dVar.A()) || (((i10 = this.f162s0) == 2 || i10 == 3) && !dVar.B()))) {
                z9 = false;
            }
            i11++;
        }
        if (!z9 || i6 <= 0) {
            return false;
        }
        int i12 = 0;
        boolean z10 = false;
        for (int i13 = 0; i13 < this.f329r0; i13++) {
            d dVar2 = this.f328q0[i13];
            if (this.f163t0 || dVar2.c()) {
                if (!z10) {
                    int i14 = this.f162s0;
                    if (i14 == 0) {
                        i12 = dVar2.i(2).d();
                    } else if (i14 == 1) {
                        i12 = dVar2.i(4).d();
                    } else if (i14 == 2) {
                        i12 = dVar2.i(3).d();
                    } else if (i14 == 3) {
                        i12 = dVar2.i(5).d();
                    }
                    z10 = true;
                }
                int i15 = this.f162s0;
                if (i15 == 0) {
                    i12 = Math.min(i12, dVar2.i(2).d());
                } else if (i15 == 1) {
                    i12 = Math.max(i12, dVar2.i(4).d());
                } else if (i15 == 2) {
                    i12 = Math.min(i12, dVar2.i(3).d());
                } else if (i15 == 3) {
                    i12 = Math.max(i12, dVar2.i(5).d());
                }
            }
        }
        int i16 = i12 + this.f164u0;
        int i17 = this.f162s0;
        if (i17 == 0 || i17 == 1) {
            J(i16, i16);
        } else {
            K(i16, i16);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i6 = this.f162s0;
        if (i6 == 0 || i6 == 1) {
            return 0;
        }
        if (i6 == 2 || i6 == 3) {
            return 1;
        }
        return -1;
    }

    public final void b(C1894c cVar, boolean z9) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i6;
        int i9;
        int i10;
        int i11;
        C1894c cVar2 = cVar;
        c[] cVarArr = this.Q;
        c cVar3 = this.f198I;
        cVarArr[0] = cVar3;
        c cVar4 = this.f199J;
        int i12 = 2;
        cVarArr[2] = cVar4;
        c cVar5 = this.f200K;
        cVarArr[1] = cVar5;
        c cVar6 = this.f201L;
        cVarArr[3] = cVar6;
        for (c cVar7 : cVarArr) {
            cVar7.f189i = cVar2.k(cVar7);
        }
        int i13 = this.f162s0;
        if (i13 >= 0 && i13 < 4) {
            c cVar8 = cVarArr[i13];
            if (!this.v0) {
                T();
            }
            if (this.v0) {
                this.v0 = false;
                int i14 = this.f162s0;
                if (i14 == 0 || i14 == 1) {
                    cVar2.d(cVar3.f189i, this.f213Y);
                    cVar2.d(cVar5.f189i, this.f213Y);
                } else if (i14 == 2 || i14 == 3) {
                    cVar2.d(cVar4.f189i, this.f214Z);
                    cVar2.d(cVar6.f189i, this.f214Z);
                }
            } else {
                int i15 = 0;
                while (true) {
                    if (i15 >= this.f329r0) {
                        z10 = false;
                        break;
                    }
                    d dVar = this.f328q0[i15];
                    if ((this.f163t0 || dVar.c()) && ((((i11 = this.f162s0) == 0 || i11 == 1) && dVar.f243p0[0] == 3 && dVar.f198I.f186f != null && dVar.f200K.f186f != null) || ((i11 == 2 || i11 == 3) && dVar.f243p0[1] == 3 && dVar.f199J.f186f != null && dVar.f201L.f186f != null))) {
                        z10 = true;
                    } else {
                        i15++;
                    }
                }
                if (cVar3.g() || cVar5.g()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (cVar4.g() || cVar6.g()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z10 || (((i10 = this.f162s0) != 0 || !z11) && ((i10 != 2 || !z12) && ((i10 != 1 || !z11) && (i10 != 3 || !z12))))) {
                    i6 = 4;
                } else {
                    i6 = 5;
                }
                int i16 = 0;
                while (i16 < this.f329r0) {
                    d dVar2 = this.f328q0[i16];
                    if (this.f163t0 || dVar2.c()) {
                        f k2 = cVar2.k(dVar2.Q[this.f162s0]);
                        int i17 = this.f162s0;
                        c cVar9 = dVar2.Q[i17];
                        cVar9.f189i = k2;
                        c cVar10 = cVar9.f186f;
                        if (cVar10 == null || cVar10.f184d != this) {
                            i9 = 0;
                        } else {
                            i9 = cVar9.f187g;
                        }
                        if (i17 == 0 || i17 == i12) {
                            C1893b l5 = cVar.l();
                            f m4 = cVar.m();
                            m4.f24586d = 0;
                            l5.c(cVar8.f189i, k2, m4, this.f164u0 - i9);
                            cVar2.c(l5);
                        } else {
                            C1893b l7 = cVar.l();
                            f m9 = cVar.m();
                            m9.f24586d = 0;
                            l7.b(cVar8.f189i, k2, m9, this.f164u0 + i9);
                            cVar2.c(l7);
                        }
                        cVar2.e(cVar8.f189i, k2, this.f164u0 + i9, i6);
                    }
                    i16++;
                    i12 = 2;
                }
                int i18 = this.f162s0;
                if (i18 == 0) {
                    cVar2.e(cVar5.f189i, cVar3.f189i, 0, 8);
                    cVar2.e(cVar3.f189i, this.f208T.f200K.f189i, 0, 4);
                    cVar2.e(cVar3.f189i, this.f208T.f198I.f189i, 0, 0);
                } else if (i18 == 1) {
                    cVar2.e(cVar3.f189i, cVar5.f189i, 0, 8);
                    cVar2.e(cVar3.f189i, this.f208T.f198I.f189i, 0, 4);
                    cVar2.e(cVar3.f189i, this.f208T.f200K.f189i, 0, 0);
                } else if (i18 == 2) {
                    cVar2.e(cVar6.f189i, cVar4.f189i, 0, 8);
                    cVar2.e(cVar4.f189i, this.f208T.f201L.f189i, 0, 4);
                    cVar2.e(cVar4.f189i, this.f208T.f199J.f189i, 0, 0);
                } else if (i18 == 3) {
                    cVar2.e(cVar4.f189i, cVar6.f189i, 0, 8);
                    cVar2.e(cVar4.f189i, this.f208T.f199J.f189i, 0, 4);
                    cVar2.e(cVar4.f189i, this.f208T.f201L.f189i, 0, 0);
                }
            }
        }
    }

    public final boolean c() {
        return true;
    }

    public final String toString() {
        String n5 = c.n(new StringBuilder("[Barrier] "), this.f228h0, " {");
        for (int i6 = 0; i6 < this.f329r0; i6++) {
            d dVar = this.f328q0[i6];
            if (i6 > 0) {
                n5 = j.f(n5, ", ");
            }
            StringBuilder b9 = e.b(n5);
            b9.append(dVar.f228h0);
            n5 = b9.toString();
        }
        return j.f(n5, "}");
    }
}
