package s1;

import C1.a;
import V1.c;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p1.y;
import v1.C1782a;
import v1.C1783b;
import v1.C1785d;
import v1.e;
import x1.b;

public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f23176a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    public final Matrix f23177b;

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f23178c;

    /* renamed from: d  reason: collision with root package name */
    public final Matrix f23179d;

    /* renamed from: e  reason: collision with root package name */
    public final float[] f23180e;

    /* renamed from: f  reason: collision with root package name */
    public e f23181f;

    /* renamed from: g  reason: collision with root package name */
    public e f23182g;

    /* renamed from: h  reason: collision with root package name */
    public e f23183h;

    /* renamed from: i  reason: collision with root package name */
    public e f23184i;
    public e j;

    /* renamed from: k  reason: collision with root package name */
    public i f23185k;

    /* renamed from: l  reason: collision with root package name */
    public i f23186l;

    /* renamed from: m  reason: collision with root package name */
    public e f23187m;

    /* renamed from: n  reason: collision with root package name */
    public e f23188n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f23189o;

    public q(C1785d dVar) {
        e eVar;
        e eVar2;
        e eVar3;
        i iVar;
        i iVar2;
        i iVar3;
        c cVar = dVar.f23617a;
        if (cVar == null) {
            eVar = null;
        } else {
            eVar = cVar.f();
        }
        this.f23181f = eVar;
        e eVar4 = dVar.f23618b;
        if (eVar4 == null) {
            eVar2 = null;
        } else {
            eVar2 = eVar4.f();
        }
        this.f23182g = eVar2;
        C1782a aVar = dVar.f23619c;
        if (aVar == null) {
            eVar3 = null;
        } else {
            eVar3 = aVar.f();
        }
        this.f23183h = eVar3;
        C1783b bVar = dVar.f23620d;
        if (bVar == null) {
            iVar = null;
        } else {
            iVar = bVar.f();
        }
        this.f23184i = iVar;
        C1783b bVar2 = dVar.f23622f;
        if (bVar2 == null) {
            iVar2 = null;
        } else {
            iVar2 = bVar2.f();
        }
        this.f23185k = iVar2;
        this.f23189o = dVar.j;
        if (iVar2 != null) {
            this.f23177b = new Matrix();
            this.f23178c = new Matrix();
            this.f23179d = new Matrix();
            this.f23180e = new float[9];
        } else {
            this.f23177b = null;
            this.f23178c = null;
            this.f23179d = null;
            this.f23180e = null;
        }
        C1783b bVar3 = dVar.f23623g;
        if (bVar3 == null) {
            iVar3 = null;
        } else {
            iVar3 = bVar3.f();
        }
        this.f23186l = iVar3;
        C1782a aVar2 = dVar.f23621e;
        if (aVar2 != null) {
            this.j = aVar2.f();
        }
        C1783b bVar4 = dVar.f23624h;
        if (bVar4 != null) {
            this.f23187m = bVar4.f();
        } else {
            this.f23187m = null;
        }
        C1783b bVar5 = dVar.f23625i;
        if (bVar5 != null) {
            this.f23188n = bVar5.f();
        } else {
            this.f23188n = null;
        }
    }

    public final void a(b bVar) {
        bVar.d(this.j);
        bVar.d(this.f23187m);
        bVar.d(this.f23188n);
        bVar.d(this.f23181f);
        bVar.d(this.f23182g);
        bVar.d(this.f23183h);
        bVar.d(this.f23184i);
        bVar.d(this.f23185k);
        bVar.d(this.f23186l);
    }

    public final void b(C1710a aVar) {
        e eVar = this.j;
        if (eVar != null) {
            eVar.a(aVar);
        }
        e eVar2 = this.f23187m;
        if (eVar2 != null) {
            eVar2.a(aVar);
        }
        e eVar3 = this.f23188n;
        if (eVar3 != null) {
            eVar3.a(aVar);
        }
        e eVar4 = this.f23181f;
        if (eVar4 != null) {
            eVar4.a(aVar);
        }
        e eVar5 = this.f23182g;
        if (eVar5 != null) {
            eVar5.a(aVar);
        }
        e eVar6 = this.f23183h;
        if (eVar6 != null) {
            eVar6.a(aVar);
        }
        e eVar7 = this.f23184i;
        if (eVar7 != null) {
            eVar7.a(aVar);
        }
        i iVar = this.f23185k;
        if (iVar != null) {
            iVar.a(aVar);
        }
        i iVar2 = this.f23186l;
        if (iVar2 != null) {
            iVar2.a(aVar);
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [s1.e, s1.i] */
    /* JADX WARNING: type inference failed for: r4v9, types: [s1.e, s1.i] */
    public final boolean c(ColorFilter colorFilter, io.sentry.internal.debugmeta.c cVar) {
        if (colorFilter == y.f22110a) {
            e eVar = this.f23181f;
            if (eVar == null) {
                this.f23181f = new r(cVar, new PointF());
                return true;
            }
            eVar.j(cVar);
            return true;
        } else if (colorFilter == y.f22111b) {
            e eVar2 = this.f23182g;
            if (eVar2 == null) {
                this.f23182g = new r(cVar, new PointF());
                return true;
            }
            eVar2.j(cVar);
            return true;
        } else {
            if (colorFilter == y.f22112c) {
                e eVar3 = this.f23182g;
                if (eVar3 instanceof o) {
                    o oVar = (o) eVar3;
                    io.sentry.internal.debugmeta.c cVar2 = oVar.f23171m;
                    oVar.f23171m = cVar;
                    return true;
                }
            }
            if (colorFilter == y.f22113d) {
                e eVar4 = this.f23182g;
                if (eVar4 instanceof o) {
                    o oVar2 = (o) eVar4;
                    io.sentry.internal.debugmeta.c cVar3 = oVar2.f23172n;
                    oVar2.f23172n = cVar;
                    return true;
                }
            }
            if (colorFilter == y.j) {
                e eVar5 = this.f23183h;
                if (eVar5 == null) {
                    this.f23183h = new r(cVar, new C1.c());
                    return true;
                }
                eVar5.j(cVar);
                return true;
            } else if (colorFilter == y.f22119k) {
                e eVar6 = this.f23184i;
                if (eVar6 == null) {
                    this.f23184i = new r(cVar, Float.valueOf(0.0f));
                    return true;
                }
                eVar6.j(cVar);
                return true;
            } else if (colorFilter == 3) {
                e eVar7 = this.j;
                if (eVar7 == null) {
                    this.j = new r(cVar, 100);
                    return true;
                }
                eVar7.j(cVar);
                return true;
            } else if (colorFilter == y.x) {
                e eVar8 = this.f23187m;
                if (eVar8 == null) {
                    this.f23187m = new r(cVar, Float.valueOf(100.0f));
                    return true;
                }
                eVar8.j(cVar);
                return true;
            } else if (colorFilter == y.f22132y) {
                e eVar9 = this.f23188n;
                if (eVar9 == null) {
                    this.f23188n = new r(cVar, Float.valueOf(100.0f));
                    return true;
                }
                eVar9.j(cVar);
                return true;
            } else if (colorFilter == y.f22120l) {
                if (this.f23185k == null) {
                    this.f23185k = new e(Collections.singletonList(new a(Float.valueOf(0.0f))));
                }
                this.f23185k.j(cVar);
                return true;
            } else if (colorFilter != y.f22121m) {
                return false;
            } else {
                if (this.f23186l == null) {
                    this.f23186l = new e(Collections.singletonList(new a(Float.valueOf(0.0f))));
                }
                this.f23186l.j(cVar);
                return true;
            }
        }
    }

    public final void d() {
        for (int i6 = 0; i6 < 9; i6++) {
            this.f23180e[i6] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        C1.c cVar;
        float f9;
        float f10;
        float f11;
        PointF pointF2;
        Matrix matrix = this.f23176a;
        matrix.reset();
        e eVar = this.f23182g;
        if (!(eVar == null || (pointF2 = (PointF) eVar.e()) == null)) {
            float f12 = pointF2.x;
            if (!(f12 == 0.0f && pointF2.y == 0.0f)) {
                matrix.preTranslate(f12, pointF2.y);
            }
        }
        if (!this.f23189o) {
            e eVar2 = this.f23184i;
            if (eVar2 != null) {
                if (eVar2 instanceof r) {
                    f11 = ((Float) eVar2.e()).floatValue();
                } else {
                    f11 = ((i) eVar2).l();
                }
                if (f11 != 0.0f) {
                    matrix.preRotate(f11);
                }
            }
        } else if (eVar != null) {
            float f13 = eVar.f23142d;
            PointF pointF3 = (PointF) eVar.e();
            float f14 = pointF3.x;
            float f15 = pointF3.y;
            eVar.i(1.0E-4f + f13);
            PointF pointF4 = (PointF) eVar.e();
            eVar.i(f13);
            matrix.preRotate((float) Math.toDegrees(Math.atan2((double) (pointF4.y - f15), (double) (pointF4.x - f14))));
        }
        i iVar = this.f23185k;
        if (iVar != null) {
            i iVar2 = this.f23186l;
            if (iVar2 == null) {
                f9 = 0.0f;
            } else {
                f9 = (float) Math.cos(Math.toRadians((double) ((-iVar2.l()) + 90.0f)));
            }
            i iVar3 = this.f23186l;
            if (iVar3 == null) {
                f10 = 1.0f;
            } else {
                f10 = (float) Math.sin(Math.toRadians((double) ((-iVar3.l()) + 90.0f)));
            }
            float tan = (float) Math.tan(Math.toRadians((double) iVar.l()));
            d();
            float[] fArr = this.f23180e;
            fArr[0] = f9;
            fArr[1] = f10;
            float f16 = -f10;
            fArr[3] = f16;
            fArr[4] = f9;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f23177b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = tan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f23178c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = f9;
            fArr[1] = f16;
            fArr[3] = f10;
            fArr[4] = f9;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.f23179d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        e eVar3 = this.f23183h;
        if (!(eVar3 == null || (cVar = (C1.c) eVar3.e()) == null)) {
            float f17 = cVar.f536a;
            if (!(f17 == 1.0f && cVar.f537b == 1.0f)) {
                matrix.preScale(f17, cVar.f537b);
            }
        }
        e eVar4 = this.f23181f;
        if (!(eVar4 == null || (pointF = (PointF) eVar4.e()) == null)) {
            float f18 = pointF.x;
            if (!(f18 == 0.0f && pointF.y == 0.0f)) {
                matrix.preTranslate(-f18, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f9) {
        PointF pointF;
        C1.c cVar;
        float f10;
        e eVar = this.f23182g;
        PointF pointF2 = null;
        if (eVar == null) {
            pointF = null;
        } else {
            pointF = (PointF) eVar.e();
        }
        e eVar2 = this.f23183h;
        if (eVar2 == null) {
            cVar = null;
        } else {
            cVar = (C1.c) eVar2.e();
        }
        Matrix matrix = this.f23176a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f9, pointF.y * f9);
        }
        if (cVar != null) {
            double d9 = (double) f9;
            matrix.preScale((float) Math.pow((double) cVar.f536a, d9), (float) Math.pow((double) cVar.f537b, d9));
        }
        e eVar3 = this.f23184i;
        if (eVar3 != null) {
            float floatValue = ((Float) eVar3.e()).floatValue();
            e eVar4 = this.f23181f;
            if (eVar4 != null) {
                pointF2 = (PointF) eVar4.e();
            }
            float f11 = floatValue * f9;
            float f12 = 0.0f;
            if (pointF2 == null) {
                f10 = 0.0f;
            } else {
                f10 = pointF2.x;
            }
            if (pointF2 != null) {
                f12 = pointF2.y;
            }
            matrix.preRotate(f11, f10, f12);
        }
        return matrix;
    }
}
