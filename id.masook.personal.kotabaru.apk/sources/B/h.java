package B;

import java.util.ArrayList;
import z.C1893b;
import z.C1894c;
import z.e;
import z.f;

public final class h extends d {

    /* renamed from: q0  reason: collision with root package name */
    public float f323q0 = -1.0f;

    /* renamed from: r0  reason: collision with root package name */
    public int f324r0 = -1;

    /* renamed from: s0  reason: collision with root package name */
    public int f325s0 = -1;

    /* renamed from: t0  reason: collision with root package name */
    public c f326t0 = this.f199J;

    /* renamed from: u0  reason: collision with root package name */
    public int f327u0;
    public boolean v0;

    public h() {
        this.f327u0 = 0;
        this.f206R.clear();
        this.f206R.add(this.f326t0);
        int length = this.Q.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.Q[i6] = this.f326t0;
        }
    }

    public final boolean A() {
        return this.v0;
    }

    public final boolean B() {
        return this.v0;
    }

    public final void Q(C1894c cVar, boolean z9) {
        if (this.f208T != null) {
            c cVar2 = this.f326t0;
            cVar.getClass();
            int n5 = C1894c.n(cVar2);
            if (this.f327u0 == 1) {
                this.f213Y = n5;
                this.f214Z = 0;
                L(this.f208T.k());
                O(0);
                return;
            }
            this.f213Y = 0;
            this.f214Z = n5;
            O(this.f208T.q());
            L(0);
        }
    }

    public final void R(int i6) {
        this.f326t0.l(i6);
        this.v0 = true;
    }

    public final void S(int i6) {
        if (this.f327u0 != i6) {
            this.f327u0 = i6;
            ArrayList arrayList = this.f206R;
            arrayList.clear();
            if (this.f327u0 == 1) {
                this.f326t0 = this.f198I;
            } else {
                this.f326t0 = this.f199J;
            }
            arrayList.add(this.f326t0);
            c[] cVarArr = this.Q;
            int length = cVarArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                cVarArr[i9] = this.f326t0;
            }
        }
    }

    public final void b(C1894c cVar, boolean z9) {
        boolean z10;
        e eVar = (e) this.f208T;
        if (eVar != null) {
            c i6 = eVar.i(2);
            c i9 = eVar.i(4);
            d dVar = this.f208T;
            boolean z11 = true;
            if (dVar == null || dVar.f243p0[0] != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (this.f327u0 == 0) {
                i6 = eVar.i(3);
                i9 = eVar.i(5);
                d dVar2 = this.f208T;
                if (dVar2 == null || dVar2.f243p0[1] != 2) {
                    z11 = false;
                }
                z10 = z11;
            }
            if (this.v0) {
                c cVar2 = this.f326t0;
                if (cVar2.f183c) {
                    f k2 = cVar.k(cVar2);
                    cVar.d(k2, this.f326t0.d());
                    if (this.f324r0 != -1) {
                        if (z10) {
                            cVar.f(cVar.k(i9), k2, 0, 5);
                        }
                    } else if (this.f325s0 != -1 && z10) {
                        f k5 = cVar.k(i9);
                        cVar.f(k2, cVar.k(i6), 0, 5);
                        cVar.f(k5, k2, 0, 5);
                    }
                    this.v0 = false;
                    return;
                }
            }
            if (this.f324r0 != -1) {
                f k9 = cVar.k(this.f326t0);
                cVar.e(k9, cVar.k(i6), this.f324r0, 8);
                if (z10) {
                    cVar.f(cVar.k(i9), k9, 0, 5);
                }
            } else if (this.f325s0 != -1) {
                f k10 = cVar.k(this.f326t0);
                f k11 = cVar.k(i9);
                cVar.e(k10, k11, -this.f325s0, 8);
                if (z10) {
                    cVar.f(k10, cVar.k(i6), 0, 5);
                    cVar.f(k11, k10, 0, 5);
                }
            } else if (this.f323q0 != -1.0f) {
                f k12 = cVar.k(this.f326t0);
                f k13 = cVar.k(i9);
                float f9 = this.f323q0;
                C1893b l5 = cVar.l();
                l5.f24560d.g(k12, -1.0f);
                l5.f24560d.g(k13, f9);
                cVar.c(l5);
            }
        }
    }

    public final boolean c() {
        return true;
    }

    public final c i(int i6) {
        int d9 = e.d(i6);
        if (d9 != 1) {
            if (d9 != 2) {
                if (d9 != 3) {
                    if (d9 != 4) {
                        return null;
                    }
                }
            }
            if (this.f327u0 == 0) {
                return this.f326t0;
            }
            return null;
        }
        if (this.f327u0 == 1) {
            return this.f326t0;
        }
        return null;
    }
}
