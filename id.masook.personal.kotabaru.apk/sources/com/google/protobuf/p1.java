package com.google.protobuf;

import java.util.Arrays;

public final class p1 {

    /* renamed from: f  reason: collision with root package name */
    public static final p1 f14523f = new p1(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f14524a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f14525b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f14526c;

    /* renamed from: d  reason: collision with root package name */
    public int f14527d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14528e;

    public p1() {
        this(0, new int[8], new Object[8], true);
    }

    public static p1 e(p1 p1Var, p1 p1Var2) {
        int i6 = p1Var.f14524a + p1Var2.f14524a;
        int[] copyOf = Arrays.copyOf(p1Var.f14525b, i6);
        System.arraycopy(p1Var2.f14525b, 0, copyOf, p1Var.f14524a, p1Var2.f14524a);
        Object[] copyOf2 = Arrays.copyOf(p1Var.f14526c, i6);
        System.arraycopy(p1Var2.f14526c, 0, copyOf2, p1Var.f14524a, p1Var2.f14524a);
        return new p1(i6, copyOf, copyOf2, true);
    }

    public final void a() {
        if (!this.f14528e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void b(int i6) {
        int[] iArr = this.f14525b;
        if (i6 > iArr.length) {
            int i9 = this.f14524a;
            int i10 = (i9 / 2) + i9;
            if (i10 >= i6) {
                i6 = i10;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f14525b = Arrays.copyOf(iArr, i6);
            this.f14526c = Arrays.copyOf(this.f14526c, i6);
        }
    }

    public final int c() {
        int w02;
        int i6 = this.f14527d;
        if (i6 != -1) {
            return i6;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f14524a; i10++) {
            int i11 = this.f14525b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                w02 = C0706w.w0(i12, ((Long) this.f14526c[i10]).longValue());
            } else if (i13 == 1) {
                ((Long) this.f14526c[i10]).getClass();
                w02 = C0706w.h0(i12);
            } else if (i13 == 2) {
                w02 = C0706w.c0(i12, (C0691o) this.f14526c[i10]);
            } else if (i13 == 3) {
                i9 = ((p1) this.f14526c[i10]).c() + (C0706w.t0(i12) * 2) + i9;
            } else if (i13 == 5) {
                ((Integer) this.f14526c[i10]).getClass();
                w02 = C0706w.g0(i12);
            } else {
                throw new IllegalStateException(C0694p0.c());
            }
            i9 = w02 + i9;
        }
        this.f14527d = i9;
        return i9;
    }

    public final boolean d(int i6, C0700t tVar) {
        int E9;
        a();
        int i9 = i6 >>> 3;
        int i10 = i6 & 7;
        if (i10 == 0) {
            f(i6, Long.valueOf(tVar.u()));
            return true;
        } else if (i10 == 1) {
            f(i6, Long.valueOf(tVar.q()));
            return true;
        } else if (i10 == 2) {
            f(i6, tVar.m());
            return true;
        } else if (i10 == 3) {
            p1 p1Var = new p1();
            do {
                E9 = tVar.E();
                if (E9 == 0 || !p1Var.d(E9, tVar)) {
                    tVar.a((i9 << 3) | 4);
                    f(i6, p1Var);
                }
                E9 = tVar.E();
                break;
            } while (!p1Var.d(E9, tVar));
            tVar.a((i9 << 3) | 4);
            f(i6, p1Var);
            return true;
        } else if (i10 == 4) {
            return false;
        } else {
            if (i10 == 5) {
                f(i6, Integer.valueOf(tVar.p()));
                return true;
            }
            throw C0694p0.c();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        int i6 = this.f14524a;
        if (i6 == p1Var.f14524a) {
            int[] iArr = this.f14525b;
            int[] iArr2 = p1Var.f14525b;
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    Object[] objArr = this.f14526c;
                    Object[] objArr2 = p1Var.f14526c;
                    int i10 = this.f14524a;
                    int i11 = 0;
                    while (i11 < i10) {
                        if (objArr[i11].equals(objArr2[i11])) {
                            i11++;
                        }
                    }
                    return true;
                } else if (iArr[i9] != iArr2[i9]) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        return false;
    }

    public final void f(int i6, Object obj) {
        a();
        b(this.f14524a + 1);
        int[] iArr = this.f14525b;
        int i9 = this.f14524a;
        iArr[i9] = i6;
        this.f14526c[i9] = obj;
        this.f14524a = i9 + 1;
    }

    public final void g(C0713z0 z0Var) {
        if (this.f14524a != 0) {
            z0Var.getClass();
            for (int i6 = 0; i6 < this.f14524a; i6++) {
                int i9 = this.f14525b[i6];
                Object obj = this.f14526c[i6];
                int i10 = i9 >>> 3;
                int i11 = i9 & 7;
                if (i11 == 0) {
                    z0Var.j(i10, ((Long) obj).longValue());
                } else if (i11 == 1) {
                    z0Var.f(i10, ((Long) obj).longValue());
                } else if (i11 == 2) {
                    z0Var.b(i10, (C0691o) obj);
                } else if (i11 == 3) {
                    C0706w wVar = (C0706w) z0Var.f14597a;
                    wVar.Q0(i10, 3);
                    ((p1) obj).g(z0Var);
                    wVar.Q0(i10, 4);
                } else if (i11 == 5) {
                    z0Var.e(i10, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(C0694p0.c());
                }
            }
        }
    }

    public final int hashCode() {
        int i6 = this.f14524a;
        int i9 = (527 + i6) * 31;
        int[] iArr = this.f14525b;
        int i10 = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i6; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i9 + i11) * 31;
        Object[] objArr = this.f14526c;
        int i14 = this.f14524a;
        for (int i15 = 0; i15 < i14; i15++) {
            i10 = (i10 * 31) + objArr[i15].hashCode();
        }
        return i13 + i10;
    }

    public p1(int i6, int[] iArr, Object[] objArr, boolean z9) {
        this.f14527d = -1;
        this.f14524a = i6;
        this.f14525b = iArr;
        this.f14526c = objArr;
        this.f14528e = z9;
    }
}
