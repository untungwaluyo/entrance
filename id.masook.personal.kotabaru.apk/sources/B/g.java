package B;

import C.b;
import E.f;
import java.util.ArrayList;
import z.C1894c;

public final class g extends i {

    /* renamed from: A0  reason: collision with root package name */
    public int f290A0;

    /* renamed from: B0  reason: collision with root package name */
    public b f291B0;

    /* renamed from: C0  reason: collision with root package name */
    public f f292C0;

    /* renamed from: D0  reason: collision with root package name */
    public int f293D0;

    /* renamed from: E0  reason: collision with root package name */
    public int f294E0;

    /* renamed from: F0  reason: collision with root package name */
    public int f295F0;

    /* renamed from: G0  reason: collision with root package name */
    public int f296G0;

    /* renamed from: H0  reason: collision with root package name */
    public int f297H0;

    /* renamed from: I0  reason: collision with root package name */
    public int f298I0;

    /* renamed from: J0  reason: collision with root package name */
    public float f299J0;

    /* renamed from: K0  reason: collision with root package name */
    public float f300K0;

    /* renamed from: L0  reason: collision with root package name */
    public float f301L0;

    /* renamed from: M0  reason: collision with root package name */
    public float f302M0;

    /* renamed from: N0  reason: collision with root package name */
    public float f303N0;

    /* renamed from: O0  reason: collision with root package name */
    public float f304O0;

    /* renamed from: P0  reason: collision with root package name */
    public int f305P0;

    /* renamed from: Q0  reason: collision with root package name */
    public int f306Q0;

    /* renamed from: R0  reason: collision with root package name */
    public int f307R0;

    /* renamed from: S0  reason: collision with root package name */
    public int f308S0;

    /* renamed from: T0  reason: collision with root package name */
    public int f309T0;

    /* renamed from: U0  reason: collision with root package name */
    public int f310U0;

    /* renamed from: V0  reason: collision with root package name */
    public int f311V0;

    /* renamed from: W0  reason: collision with root package name */
    public ArrayList f312W0;

    /* renamed from: X0  reason: collision with root package name */
    public d[] f313X0;

    /* renamed from: Y0  reason: collision with root package name */
    public d[] f314Y0;
    public int[] Z0;

    /* renamed from: a1  reason: collision with root package name */
    public d[] f315a1;

    /* renamed from: b1  reason: collision with root package name */
    public int f316b1;

    /* renamed from: s0  reason: collision with root package name */
    public int f317s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f318t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f319u0;
    public int v0;

    /* renamed from: w0  reason: collision with root package name */
    public int f320w0;

    /* renamed from: x0  reason: collision with root package name */
    public int f321x0;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f322y0;
    public int z0;

    public final void S() {
        for (int i6 = 0; i6 < this.f329r0; i6++) {
            d dVar = this.f328q0[i6];
            if (dVar != null) {
                dVar.f195F = true;
            }
        }
    }

    public final int T(d dVar, int i6) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f243p0;
        if (iArr[1] == 3) {
            int i9 = dVar.f246s;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (dVar.f252z * ((float) i6));
                if (i10 != dVar.k()) {
                    dVar.f226g = true;
                    V(iArr[0], dVar.q(), 1, i10, dVar);
                }
                return i10;
            } else if (i9 == 1) {
                return dVar.k();
            } else {
                if (i9 == 3) {
                    return (int) ((((float) dVar.q()) * dVar.f211W) + 0.5f);
                }
            }
        }
        return dVar.k();
    }

    public final int U(d dVar, int i6) {
        if (dVar == null) {
            return 0;
        }
        int[] iArr = dVar.f243p0;
        if (iArr[0] == 3) {
            int i9 = dVar.f245r;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (dVar.f250w * ((float) i6));
                if (i10 != dVar.q()) {
                    dVar.f226g = true;
                    V(1, i10, iArr[1], dVar.k(), dVar);
                }
                return i10;
            } else if (i9 == 1) {
                return dVar.q();
            } else {
                if (i9 == 3) {
                    return (int) ((((float) dVar.k()) * dVar.f211W) + 0.5f);
                }
            }
        }
        return dVar.q();
    }

    public final void V(int i6, int i9, int i10, int i11, d dVar) {
        f fVar;
        d dVar2;
        while (true) {
            fVar = this.f292C0;
            if (fVar != null || (dVar2 = this.f208T) == null) {
                b bVar = this.f291B0;
                bVar.f452a = i6;
                bVar.f453b = i10;
                bVar.f454c = i9;
                bVar.f455d = i11;
                fVar.b(dVar, bVar);
                dVar.O(bVar.f456e);
                dVar.L(bVar.f457f);
                dVar.f194E = bVar.f459h;
                dVar.I(bVar.f458g);
            } else {
                this.f292C0 = ((e) dVar2).f269u0;
            }
        }
        b bVar2 = this.f291B0;
        bVar2.f452a = i6;
        bVar2.f453b = i10;
        bVar2.f454c = i9;
        bVar2.f455d = i11;
        fVar.b(dVar, bVar2);
        dVar.O(bVar2.f456e);
        dVar.L(bVar2.f457f);
        dVar.f194E = bVar2.f459h;
        dVar.I(bVar2.f458g);
    }

    public final void b(C1894c cVar, boolean z9) {
        boolean z10;
        boolean z11;
        d dVar;
        float f9;
        int i6;
        boolean z12;
        super.b(cVar, z9);
        d dVar2 = this.f208T;
        if (dVar2 == null || !((e) dVar2).v0) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i9 = this.f309T0;
        ArrayList arrayList = this.f312W0;
        if (i9 != 0) {
            if (i9 == 1) {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    f fVar = (f) arrayList.get(i10);
                    if (i10 == size - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    fVar.b(i10, z10, z11);
                }
            } else if (i9 != 2) {
                if (i9 == 3) {
                    int size2 = arrayList.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        f fVar2 = (f) arrayList.get(i11);
                        if (i11 == size2 - 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        fVar2.b(i11, z10, z12);
                    }
                }
            } else if (!(this.Z0 == null || this.f314Y0 == null || this.f313X0 == null)) {
                for (int i12 = 0; i12 < this.f316b1; i12++) {
                    this.f315a1[i12].D();
                }
                int[] iArr = this.Z0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                float f10 = this.f299J0;
                d dVar3 = null;
                int i15 = 0;
                while (i15 < i13) {
                    if (z10) {
                        i6 = (i13 - i15) - 1;
                        f9 = 1.0f - this.f299J0;
                    } else {
                        f9 = f10;
                        i6 = i15;
                    }
                    d dVar4 = this.f314Y0[i6];
                    if (!(dVar4 == null || dVar4.g0 == 8)) {
                        c cVar2 = dVar4.f198I;
                        if (i15 == 0) {
                            dVar4.f(cVar2, this.f198I, this.f320w0);
                            dVar4.f230i0 = this.f293D0;
                            dVar4.f222d0 = f9;
                        }
                        if (i15 == i13 - 1) {
                            dVar4.f(dVar4.f200K, this.f200K, this.f321x0);
                        }
                        if (i15 > 0 && dVar3 != null) {
                            int i16 = this.f305P0;
                            c cVar3 = dVar3.f200K;
                            dVar4.f(cVar2, cVar3, i16);
                            dVar3.f(cVar3, cVar2, 0);
                        }
                        dVar3 = dVar4;
                    }
                    i15++;
                    f10 = f9;
                }
                for (int i17 = 0; i17 < i14; i17++) {
                    d dVar5 = this.f313X0[i17];
                    if (!(dVar5 == null || dVar5.g0 == 8)) {
                        c cVar4 = dVar5.f199J;
                        if (i17 == 0) {
                            dVar5.f(cVar4, this.f199J, this.f317s0);
                            dVar5.f231j0 = this.f294E0;
                            dVar5.e0 = this.f300K0;
                        }
                        if (i17 == i14 - 1) {
                            dVar5.f(dVar5.f201L, this.f201L, this.f318t0);
                        }
                        if (i17 > 0 && dVar3 != null) {
                            int i18 = this.f306Q0;
                            c cVar5 = dVar3.f201L;
                            dVar5.f(cVar4, cVar5, i18);
                            dVar3.f(cVar5, cVar4, 0);
                        }
                        dVar3 = dVar5;
                    }
                }
                for (int i19 = 0; i19 < i13; i19++) {
                    for (int i20 = 0; i20 < i14; i20++) {
                        int i21 = (i20 * i13) + i19;
                        if (this.f311V0 == 1) {
                            i21 = (i19 * i14) + i20;
                        }
                        d[] dVarArr = this.f315a1;
                        if (!(i21 >= dVarArr.length || (dVar = dVarArr[i21]) == null || dVar.g0 == 8)) {
                            d dVar6 = this.f314Y0[i19];
                            d dVar7 = this.f313X0[i20];
                            if (dVar != dVar6) {
                                dVar.f(dVar.f198I, dVar6.f198I, 0);
                                dVar.f(dVar.f200K, dVar6.f200K, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.f(dVar.f199J, dVar7.f199J, 0);
                                dVar.f(dVar.f201L, dVar7.f201L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z10, true);
        }
        this.f322y0 = false;
    }
}
