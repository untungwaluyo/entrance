package r1;

import B1.a;
import B1.g;
import B1.m;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import q1.C1603a;
import s1.C1710a;
import s1.e;
import s1.f;
import s1.i;
import s1.r;
import u1.C1755e;
import v1.C1782a;
import v1.C1783b;

public abstract class b implements C1710a, k, e {

    /* renamed from: a  reason: collision with root package name */
    public final PathMeasure f22659a = new PathMeasure();

    /* renamed from: b  reason: collision with root package name */
    public final Path f22660b = new Path();

    /* renamed from: c  reason: collision with root package name */
    public final Path f22661c = new Path();

    /* renamed from: d  reason: collision with root package name */
    public final RectF f22662d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    public final u f22663e;

    /* renamed from: f  reason: collision with root package name */
    public final x1.b f22664f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f22665g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public final float[] f22666h;

    /* renamed from: i  reason: collision with root package name */
    public final C1603a f22667i;
    public final i j;

    /* renamed from: k  reason: collision with root package name */
    public final f f22668k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f22669l;

    /* renamed from: m  reason: collision with root package name */
    public final i f22670m;

    /* renamed from: n  reason: collision with root package name */
    public r f22671n;

    /* renamed from: o  reason: collision with root package name */
    public e f22672o;

    /* renamed from: p  reason: collision with root package name */
    public float f22673p;

    public b(u uVar, x1.b bVar, Paint.Cap cap, Paint.Join join, float f9, C1782a aVar, C1783b bVar2, ArrayList arrayList, C1783b bVar3) {
        C1603a aVar2 = new C1603a(1, 0);
        this.f22667i = aVar2;
        this.f22673p = 0.0f;
        this.f22663e = uVar;
        this.f22664f = bVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f9);
        this.f22668k = (f) aVar.f();
        this.j = bVar2.f();
        if (bVar3 == null) {
            this.f22670m = null;
        } else {
            this.f22670m = bVar3.f();
        }
        this.f22669l = new ArrayList(arrayList.size());
        this.f22666h = new float[arrayList.size()];
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            this.f22669l.add(((C1783b) arrayList.get(i6)).f());
        }
        bVar.d(this.f22668k);
        bVar.d(this.j);
        for (int i9 = 0; i9 < this.f22669l.size(); i9++) {
            bVar.d((e) this.f22669l.get(i9));
        }
        i iVar = this.f22670m;
        if (iVar != null) {
            bVar.d(iVar);
        }
        this.f22668k.a(this);
        this.j.a(this);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((e) this.f22669l.get(i10)).a(this);
        }
        i iVar2 = this.f22670m;
        if (iVar2 != null) {
            iVar2.a(this);
        }
        if (bVar.l() != null) {
            i n5 = ((C1783b) bVar.l().f16829a).f();
            this.f22672o = n5;
            n5.a(this);
            bVar.d(this.f22672o);
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        Path path = this.f22660b;
        path.reset();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f22665g;
            if (i6 < arrayList.size()) {
                C1668a aVar = (C1668a) arrayList.get(i6);
                for (int i9 = 0; i9 < aVar.f22657a.size(); i9++) {
                    path.addPath(((m) aVar.f22657a.get(i9)).e(), matrix);
                }
                i6++;
            } else {
                RectF rectF2 = this.f22662d;
                path.computeBounds(rectF2, false);
                float l5 = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - l5, rectF2.top - l5, rectF2.right + l5, rectF2.bottom + l5);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    public final void b() {
        this.f22663e.invalidateSelf();
    }

    public final void c(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C1668a aVar = null;
        t tVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList2.get(size);
            if (cVar instanceof t) {
                t tVar2 = (t) cVar;
                if (tVar2.f22791c == 2) {
                    tVar = tVar2;
                }
            }
        }
        if (tVar != null) {
            tVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f22665g;
            if (size2 < 0) {
                break;
            }
            c cVar2 = (c) list2.get(size2);
            if (cVar2 instanceof t) {
                t tVar3 = (t) cVar2;
                if (tVar3.f22791c == 2) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    C1668a aVar2 = new C1668a(tVar3);
                    tVar3.d(this);
                    aVar = aVar2;
                }
            }
            if (cVar2 instanceof m) {
                if (aVar == null) {
                    aVar = new C1668a(tVar);
                }
                aVar.f22657a.add((m) cVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    public void f(ColorFilter colorFilter, c cVar) {
        PointF pointF = y.f22110a;
        if (colorFilter == 4) {
            this.f22668k.j(cVar);
        } else if (colorFilter == y.f22122n) {
            this.j.j(cVar);
        } else {
            ColorFilter colorFilter2 = y.f22104F;
            x1.b bVar = this.f22664f;
            if (colorFilter == colorFilter2) {
                r rVar = this.f22671n;
                if (rVar != null) {
                    bVar.o(rVar);
                }
                r rVar2 = new r(cVar, (Object) null);
                this.f22671n = rVar2;
                rVar2.a(this);
                bVar.d(this.f22671n);
            } else if (colorFilter == y.f22114e) {
                e eVar = this.f22672o;
                if (eVar != null) {
                    eVar.j(cVar);
                    return;
                }
                r rVar3 = new r(cVar, (Object) null);
                this.f22672o = rVar3;
                rVar3.a(this);
                bVar.d(this.f22672o);
            }
        }
    }

    public void g(Canvas canvas, Matrix matrix, int i6, a aVar) {
        float f9;
        float f10;
        float f11;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        float f12;
        b bVar = this;
        Canvas canvas2 = canvas;
        a aVar2 = aVar;
        float[] fArr2 = (float[]) m.f392e.get();
        boolean z9 = false;
        fArr2[0] = 0.0f;
        int i9 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] != fArr2[2] && fArr2[1] != fArr2[3]) {
            float f13 = 100.0f;
            float intValue = ((float) ((Integer) bVar.f22668k.e()).intValue()) / 100.0f;
            int c9 = g.c((int) (((float) i6) * intValue));
            C1603a aVar3 = bVar.f22667i;
            aVar3.setAlpha(c9);
            aVar3.setStrokeWidth(bVar.j.l());
            if (aVar3.getStrokeWidth() > 0.0f) {
                ArrayList arrayList = bVar.f22669l;
                if (!arrayList.isEmpty()) {
                    int i10 = 0;
                    while (true) {
                        int size = arrayList.size();
                        fArr = bVar.f22666h;
                        if (i10 >= size) {
                            break;
                        }
                        float floatValue = ((Float) ((e) arrayList.get(i10)).e()).floatValue();
                        fArr[i10] = floatValue;
                        if (i10 % 2 == 0) {
                            if (floatValue < 1.0f) {
                                fArr[i10] = 1.0f;
                            }
                        } else if (floatValue < 0.1f) {
                            fArr[i10] = 0.1f;
                        }
                        i10++;
                    }
                    i iVar = bVar.f22670m;
                    if (iVar == null) {
                        f12 = 0.0f;
                    } else {
                        f12 = ((Float) iVar.e()).floatValue();
                    }
                    aVar3.setPathEffect(new DashPathEffect(fArr, f12));
                }
                r rVar = bVar.f22671n;
                if (rVar != null) {
                    aVar3.setColorFilter((ColorFilter) rVar.e());
                }
                e eVar = bVar.f22672o;
                if (eVar != null) {
                    float floatValue2 = ((Float) eVar.e()).floatValue();
                    if (floatValue2 == 0.0f) {
                        aVar3.setMaskFilter((MaskFilter) null);
                    } else if (floatValue2 != bVar.f22673p) {
                        x1.b bVar2 = bVar.f22664f;
                        if (bVar2.f23960A == floatValue2) {
                            blurMaskFilter = bVar2.f23961B;
                        } else {
                            BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                            bVar2.f23961B = blurMaskFilter2;
                            bVar2.f23960A = floatValue2;
                            blurMaskFilter = blurMaskFilter2;
                        }
                        aVar3.setMaskFilter(blurMaskFilter);
                    }
                    bVar.f22673p = floatValue2;
                }
                if (aVar2 != null) {
                    aVar2.a((int) (intValue * 255.0f), aVar3);
                }
                canvas.save();
                canvas.concat(matrix);
                int i11 = 0;
                while (true) {
                    ArrayList arrayList2 = bVar.f22665g;
                    if (i11 < arrayList2.size()) {
                        C1668a aVar4 = (C1668a) arrayList2.get(i11);
                        t tVar = aVar4.f22658b;
                        Path path = bVar.f22660b;
                        ArrayList arrayList3 = aVar4.f22657a;
                        if (tVar != null) {
                            path.reset();
                            for (int size2 = arrayList3.size() - i9; size2 >= 0; size2--) {
                                path.addPath(((m) arrayList3.get(size2)).e());
                            }
                            t tVar2 = aVar4.f22658b;
                            float floatValue3 = ((Float) tVar2.f22792d.e()).floatValue() / f13;
                            float floatValue4 = ((Float) tVar2.f22793e.e()).floatValue() / f13;
                            float floatValue5 = ((Float) tVar2.f22794f.e()).floatValue() / 360.0f;
                            if (floatValue3 >= 0.01f || floatValue4 <= 0.99f) {
                                PathMeasure pathMeasure = bVar.f22659a;
                                pathMeasure.setPath(path, z9);
                                float length = pathMeasure.getLength();
                                while (pathMeasure.nextContour()) {
                                    length += pathMeasure.getLength();
                                }
                                float f14 = floatValue5 * length;
                                float f15 = (floatValue3 * length) + f14;
                                float min = Math.min((floatValue4 * length) + f14, (f15 + length) - 1.0f);
                                int size3 = arrayList3.size() - i9;
                                float f16 = 0.0f;
                                while (size3 >= 0) {
                                    Path path2 = bVar.f22661c;
                                    path2.set(((m) arrayList3.get(size3)).e());
                                    pathMeasure.setPath(path2, z9);
                                    float length2 = pathMeasure.getLength();
                                    if (min > length) {
                                        float f17 = min - length;
                                        if (f17 < f16 + length2 && f16 < f17) {
                                            if (f15 > length) {
                                                f11 = (f15 - length) / length2;
                                            } else {
                                                f11 = 0.0f;
                                            }
                                            m.a(path2, f11, Math.min(f17 / length2, 1.0f), 0.0f);
                                            canvas2.drawPath(path2, aVar3);
                                            f16 += length2;
                                            size3--;
                                            bVar = this;
                                            z9 = false;
                                        }
                                    }
                                    float f18 = f16 + length2;
                                    if (f18 >= f15 && f16 <= min) {
                                        if (f18 > min || f15 >= f16) {
                                            if (f15 < f16) {
                                                f9 = 0.0f;
                                            } else {
                                                f9 = (f15 - f16) / length2;
                                            }
                                            if (min > f18) {
                                                f10 = 1.0f;
                                            } else {
                                                f10 = (min - f16) / length2;
                                            }
                                            m.a(path2, f9, f10, 0.0f);
                                            canvas2.drawPath(path2, aVar3);
                                        } else {
                                            canvas2.drawPath(path2, aVar3);
                                        }
                                    }
                                    f16 += length2;
                                    size3--;
                                    bVar = this;
                                    z9 = false;
                                }
                            } else {
                                canvas2.drawPath(path, aVar3);
                            }
                        } else {
                            path.reset();
                            for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                                path.addPath(((m) arrayList3.get(size4)).e());
                            }
                            canvas2.drawPath(path, aVar3);
                        }
                        i11++;
                        bVar = this;
                        z9 = false;
                        i9 = 1;
                        f13 = 100.0f;
                    } else {
                        canvas.restore();
                        return;
                    }
                }
            }
        }
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
    }
}
