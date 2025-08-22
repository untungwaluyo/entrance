package z;

import G.h;
import io.sentry.C1219j1;
import java.util.Arrays;

public final class d extends C1893b {

    /* renamed from: f  reason: collision with root package name */
    public f[] f24578f;

    /* renamed from: g  reason: collision with root package name */
    public f[] f24579g;

    /* renamed from: h  reason: collision with root package name */
    public int f24580h;

    /* renamed from: i  reason: collision with root package name */
    public C1219j1 f24581i;

    public final f d(boolean[] zArr) {
        int i6 = -1;
        for (int i9 = 0; i9 < this.f24580h; i9++) {
            f[] fVarArr = this.f24578f;
            f fVar = fVarArr[i9];
            if (!zArr[fVar.f24584b]) {
                C1219j1 j1Var = this.f24581i;
                j1Var.f19015b = fVar;
                int i10 = 8;
                if (i6 != -1) {
                    f fVar2 = fVarArr[i6];
                    while (true) {
                        if (i10 < 0) {
                            break;
                        }
                        float f9 = fVar2.f24590h[i10];
                        float f10 = ((f) j1Var.f19015b).f24590h[i10];
                        if (f10 == f9) {
                            i10--;
                        } else if (f10 >= f9) {
                        }
                    }
                } else {
                    while (true) {
                        if (i10 < 0) {
                            break;
                        }
                        float f11 = ((f) j1Var.f19015b).f24590h[i10];
                        if (f11 > 0.0f) {
                            break;
                        } else if (f11 < 0.0f) {
                            break;
                        } else {
                            i10--;
                        }
                    }
                }
                i6 = i9;
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f24578f[i6];
    }

    public final boolean e() {
        if (this.f24580h == 0) {
            return true;
        }
        return false;
    }

    public final void i(C1894c cVar, C1893b bVar, boolean z9) {
        C1893b bVar2 = bVar;
        f fVar = bVar2.f24557a;
        if (fVar != null) {
            C1892a aVar = bVar2.f24560d;
            int d9 = aVar.d();
            for (int i6 = 0; i6 < d9; i6++) {
                f e9 = aVar.e(i6);
                float f9 = aVar.f(i6);
                C1219j1 j1Var = this.f24581i;
                j1Var.f19015b = e9;
                boolean z10 = e9.f24583a;
                float[] fArr = fVar.f24590h;
                if (z10) {
                    boolean z11 = true;
                    for (int i9 = 0; i9 < 9; i9++) {
                        float[] fArr2 = ((f) j1Var.f19015b).f24590h;
                        float f10 = (fArr[i9] * f9) + fArr2[i9];
                        fArr2[i9] = f10;
                        if (Math.abs(f10) < 1.0E-4f) {
                            ((f) j1Var.f19015b).f24590h[i9] = 0.0f;
                        } else {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        ((d) j1Var.f19016c).k((f) j1Var.f19015b);
                    }
                } else {
                    for (int i10 = 0; i10 < 9; i10++) {
                        float f11 = fArr[i10];
                        if (f11 != 0.0f) {
                            float f12 = f11 * f9;
                            if (Math.abs(f12) < 1.0E-4f) {
                                f12 = 0.0f;
                            }
                            ((f) j1Var.f19015b).f24590h[i10] = f12;
                        } else {
                            ((f) j1Var.f19015b).f24590h[i10] = 0.0f;
                        }
                    }
                    j(e9);
                }
                this.f24558b = (bVar2.f24558b * f9) + this.f24558b;
            }
            k(fVar);
        }
    }

    public final void j(f fVar) {
        int i6;
        int i9 = this.f24580h + 1;
        f[] fVarArr = this.f24578f;
        if (i9 > fVarArr.length) {
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
            this.f24578f = fVarArr2;
            this.f24579g = (f[]) Arrays.copyOf(fVarArr2, fVarArr2.length * 2);
        }
        f[] fVarArr3 = this.f24578f;
        int i10 = this.f24580h;
        fVarArr3[i10] = fVar;
        int i11 = i10 + 1;
        this.f24580h = i11;
        if (i11 > 1 && fVarArr3[i10].f24584b > fVar.f24584b) {
            int i12 = 0;
            while (true) {
                i6 = this.f24580h;
                if (i12 >= i6) {
                    break;
                }
                this.f24579g[i12] = this.f24578f[i12];
                i12++;
            }
            Arrays.sort(this.f24579g, 0, i6, new h(15));
            for (int i13 = 0; i13 < this.f24580h; i13++) {
                this.f24578f[i13] = this.f24579g[i13];
            }
        }
        fVar.f24583a = true;
        fVar.a(this);
    }

    public final void k(f fVar) {
        int i6 = 0;
        while (i6 < this.f24580h) {
            if (this.f24578f[i6] == fVar) {
                while (true) {
                    int i9 = this.f24580h;
                    if (i6 < i9 - 1) {
                        f[] fVarArr = this.f24578f;
                        int i10 = i6 + 1;
                        fVarArr[i6] = fVarArr[i10];
                        i6 = i10;
                    } else {
                        this.f24580h = i9 - 1;
                        fVar.f24583a = false;
                        return;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    public final String toString() {
        String str = " goal -> (" + this.f24558b + ") : ";
        for (int i6 = 0; i6 < this.f24580h; i6++) {
            f fVar = this.f24578f[i6];
            C1219j1 j1Var = this.f24581i;
            j1Var.f19015b = fVar;
            str = str + j1Var + " ";
        }
        return str;
    }
}
