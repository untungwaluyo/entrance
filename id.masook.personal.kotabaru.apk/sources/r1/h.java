package r1;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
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
import s1.j;
import s1.r;
import u.g;
import u1.C1755e;
import v1.C1783b;
import w1.C1812d;
import x1.b;

public final class h implements e, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final String f22704a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f22705b;

    /* renamed from: c  reason: collision with root package name */
    public final b f22706c;

    /* renamed from: d  reason: collision with root package name */
    public final g f22707d = new g();

    /* renamed from: e  reason: collision with root package name */
    public final g f22708e = new g();

    /* renamed from: f  reason: collision with root package name */
    public final Path f22709f;

    /* renamed from: g  reason: collision with root package name */
    public final C1603a f22710g;

    /* renamed from: h  reason: collision with root package name */
    public final RectF f22711h;

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f22712i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final j f22713k;

    /* renamed from: l  reason: collision with root package name */
    public final f f22714l;

    /* renamed from: m  reason: collision with root package name */
    public final j f22715m;

    /* renamed from: n  reason: collision with root package name */
    public final j f22716n;

    /* renamed from: o  reason: collision with root package name */
    public r f22717o;

    /* renamed from: p  reason: collision with root package name */
    public r f22718p;

    /* renamed from: q  reason: collision with root package name */
    public final u f22719q;

    /* renamed from: r  reason: collision with root package name */
    public final int f22720r;

    /* renamed from: s  reason: collision with root package name */
    public e f22721s;

    /* renamed from: t  reason: collision with root package name */
    public float f22722t;

    public h(u uVar, p1.h hVar, b bVar, C1812d dVar) {
        Path path = new Path();
        this.f22709f = path;
        this.f22710g = new C1603a(1, 0);
        this.f22711h = new RectF();
        this.f22712i = new ArrayList();
        this.f22722t = 0.0f;
        this.f22706c = bVar;
        this.f22704a = dVar.f23817g;
        this.f22705b = dVar.f23818h;
        this.f22719q = uVar;
        this.j = dVar.f23811a;
        path.setFillType(dVar.f23812b);
        this.f22720r = (int) (hVar.b() / 32.0f);
        e f9 = dVar.f23813c.f();
        this.f22713k = (j) f9;
        f9.a(this);
        bVar.d(f9);
        e f10 = dVar.f23814d.f();
        this.f22714l = (f) f10;
        f10.a(this);
        bVar.d(f10);
        e f11 = dVar.f23815e.f();
        this.f22715m = (j) f11;
        f11.a(this);
        bVar.d(f11);
        e f12 = dVar.f23816f.f();
        this.f22716n = (j) f12;
        f12.a(this);
        bVar.d(f12);
        if (bVar.l() != null) {
            i n5 = ((C1783b) bVar.l().f16829a).f();
            this.f22721s = n5;
            n5.a(this);
            bVar.d(this.f22721s);
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        Path path = this.f22709f;
        path.reset();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f22712i;
            if (i6 < arrayList.size()) {
                path.addPath(((m) arrayList.get(i6)).e(), matrix);
                i6++;
            } else {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    public final void b() {
        this.f22719q.invalidateSelf();
    }

    public final void c(List list, List list2) {
        for (int i6 = 0; i6 < list2.size(); i6++) {
            c cVar = (c) list2.get(i6);
            if (cVar instanceof m) {
                this.f22712i.add((m) cVar);
            }
        }
    }

    public final int[] d(int[] iArr) {
        r rVar = this.f22718p;
        if (rVar != null) {
            Integer[] numArr = (Integer[]) rVar.e();
            int i6 = 0;
            if (iArr.length == numArr.length) {
                while (i6 < iArr.length) {
                    iArr[i6] = numArr[i6].intValue();
                    i6++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i6 < numArr.length) {
                    iArr[i6] = numArr[i6].intValue();
                    i6++;
                }
            }
        }
        return iArr;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        PointF pointF = y.f22110a;
        if (colorFilter == 4) {
            this.f22714l.j(cVar);
            return;
        }
        ColorFilter colorFilter2 = y.f22104F;
        b bVar = this.f22706c;
        if (colorFilter == colorFilter2) {
            r rVar = this.f22717o;
            if (rVar != null) {
                bVar.o(rVar);
            }
            r rVar2 = new r(cVar, (Object) null);
            this.f22717o = rVar2;
            rVar2.a(this);
            bVar.d(this.f22717o);
        } else if (colorFilter == y.f22105G) {
            r rVar3 = this.f22718p;
            if (rVar3 != null) {
                bVar.o(rVar3);
            }
            this.f22707d.b();
            this.f22708e.b();
            r rVar4 = new r(cVar, (Object) null);
            this.f22718p = rVar4;
            rVar4.a(this);
            bVar.d(this.f22718p);
        } else if (colorFilter == y.f22114e) {
            e eVar = this.f22721s;
            if (eVar != null) {
                eVar.j(cVar);
                return;
            }
            r rVar5 = new r(cVar, (Object) null);
            this.f22721s = rVar5;
            rVar5.a(this);
            bVar.d(this.f22721s);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: android.graphics.LinearGradient} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.graphics.Canvas r25, android.graphics.Matrix r26, int r27, B1.a r28) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r2 = r28
            boolean r3 = r0.f22705b
            if (r3 == 0) goto L_0x000b
            return
        L_0x000b:
            android.graphics.Path r3 = r0.f22709f
            r3.reset()
            r4 = 0
            r5 = 0
        L_0x0012:
            java.util.ArrayList r6 = r0.f22712i
            int r7 = r6.size()
            if (r5 >= r7) goto L_0x002a
            java.lang.Object r6 = r6.get(r5)
            r1.m r6 = (r1.m) r6
            android.graphics.Path r6 = r6.e()
            r3.addPath(r6, r1)
            int r5 = r5 + 1
            goto L_0x0012
        L_0x002a:
            android.graphics.RectF r5 = r0.f22711h
            r3.computeBounds(r5, r4)
            int r5 = r0.j
            r6 = 1
            r8 = 2
            s1.j r9 = r0.f22713k
            s1.j r10 = r0.f22716n
            s1.j r11 = r0.f22715m
            r12 = 0
            if (r5 != r6) goto L_0x00a3
            int r5 = r24.i()
            long r13 = (long) r5
            u.g r5 = r0.f22707d
            java.lang.Object r15 = r5.d(r13)
            android.graphics.LinearGradient r15 = (android.graphics.LinearGradient) r15
            if (r15 == 0) goto L_0x004d
            goto L_0x0119
        L_0x004d:
            java.lang.Object r11 = r11.e()
            android.graphics.PointF r11 = (android.graphics.PointF) r11
            java.lang.Object r10 = r10.e()
            android.graphics.PointF r10 = (android.graphics.PointF) r10
            java.lang.Object r9 = r9.e()
            w1.c r9 = (w1.C1811c) r9
            int[] r15 = r9.f23810b
            int[] r15 = r0.d(r15)
            int r7 = r15.length
            if (r7 >= r8) goto L_0x007f
            int[] r7 = new int[r8]
            r9 = r15[r4]
            r7[r4] = r9
            r9 = r15[r4]
            r7[r6] = r9
            float[] r8 = new float[r8]
            r8[r4] = r12
            r4 = 1065353216(0x3f800000, float:1.0)
            r8[r6] = r4
            r21 = r7
            r22 = r8
            goto L_0x0085
        L_0x007f:
            float[] r8 = r9.f23809a
            r22 = r8
            r21 = r15
        L_0x0085:
            android.graphics.LinearGradient r15 = new android.graphics.LinearGradient
            float r4 = r11.x
            float r6 = r11.y
            float r7 = r10.x
            float r8 = r10.y
            android.graphics.Shader$TileMode r23 = android.graphics.Shader.TileMode.CLAMP
            r16 = r15
            r17 = r4
            r18 = r6
            r19 = r7
            r20 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r5.h(r13, r15)
            goto L_0x0119
        L_0x00a3:
            int r5 = r24.i()
            long r13 = (long) r5
            u.g r5 = r0.f22708e
            java.lang.Object r7 = r5.d(r13)
            android.graphics.RadialGradient r7 = (android.graphics.RadialGradient) r7
            if (r7 == 0) goto L_0x00b4
            r15 = r7
            goto L_0x0119
        L_0x00b4:
            java.lang.Object r7 = r11.e()
            android.graphics.PointF r7 = (android.graphics.PointF) r7
            java.lang.Object r10 = r10.e()
            android.graphics.PointF r10 = (android.graphics.PointF) r10
            java.lang.Object r9 = r9.e()
            w1.c r9 = (w1.C1811c) r9
            int[] r11 = r9.f23810b
            int[] r11 = r0.d(r11)
            int r15 = r11.length
            if (r15 >= r8) goto L_0x00e6
            int[] r9 = new int[r8]
            r15 = r11[r4]
            r9[r4] = r15
            r11 = r11[r4]
            r9[r6] = r11
            float[] r8 = new float[r8]
            r8[r4] = r12
            r4 = 1065353216(0x3f800000, float:1.0)
            r8[r6] = r4
            r20 = r8
            r19 = r9
            goto L_0x00ec
        L_0x00e6:
            float[] r8 = r9.f23809a
            r20 = r8
            r19 = r11
        L_0x00ec:
            float r4 = r7.x
            float r6 = r7.y
            float r7 = r10.x
            float r8 = r10.y
            float r7 = r7 - r4
            double r9 = (double) r7
            float r8 = r8 - r6
            double r7 = (double) r8
            double r7 = java.lang.Math.hypot(r9, r7)
            float r7 = (float) r7
            int r8 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r8 > 0) goto L_0x0108
            r7 = 981668463(0x3a83126f, float:0.001)
            r18 = 981668463(0x3a83126f, float:0.001)
            goto L_0x010a
        L_0x0108:
            r18 = r7
        L_0x010a:
            android.graphics.RadialGradient r7 = new android.graphics.RadialGradient
            android.graphics.Shader$TileMode r21 = android.graphics.Shader.TileMode.CLAMP
            r15 = r7
            r16 = r4
            r17 = r6
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r5.h(r13, r7)
        L_0x0119:
            r15.setLocalMatrix(r1)
            q1.a r1 = r0.f22710g
            r1.setShader(r15)
            s1.r r4 = r0.f22717o
            if (r4 == 0) goto L_0x012e
            java.lang.Object r4 = r4.e()
            android.graphics.ColorFilter r4 = (android.graphics.ColorFilter) r4
            r1.setColorFilter(r4)
        L_0x012e:
            s1.e r4 = r0.f22721s
            if (r4 == 0) goto L_0x0157
            java.lang.Object r4 = r4.e()
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r5 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r5 != 0) goto L_0x0145
            r5 = 0
            r1.setMaskFilter(r5)
            goto L_0x0155
        L_0x0145:
            float r5 = r0.f22722t
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x0155
            android.graphics.BlurMaskFilter r5 = new android.graphics.BlurMaskFilter
            android.graphics.BlurMaskFilter$Blur r6 = android.graphics.BlurMaskFilter.Blur.NORMAL
            r5.<init>(r4, r6)
            r1.setMaskFilter(r5)
        L_0x0155:
            r0.f22722t = r4
        L_0x0157:
            s1.f r4 = r0.f22714l
            java.lang.Object r4 = r4.e()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            float r4 = (float) r4
            r5 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r5
            r5 = r27
            float r5 = (float) r5
            float r5 = r5 * r4
            int r5 = (int) r5
            int r5 = B1.g.c(r5)
            r1.setAlpha(r5)
            if (r2 == 0) goto L_0x017e
            r5 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            r2.a(r4, r1)
        L_0x017e:
            r2 = r25
            r2.drawPath(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.h.g(android.graphics.Canvas, android.graphics.Matrix, int, B1.a):void");
    }

    public final String getName() {
        return this.f22704a;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        B1.g.g(eVar, i6, arrayList, eVar2, this);
    }

    public final int i() {
        int i6;
        float f9 = this.f22715m.f23142d;
        float f10 = (float) this.f22720r;
        int round = Math.round(f9 * f10);
        int round2 = Math.round(this.f22716n.f23142d * f10);
        int round3 = Math.round(this.f22713k.f23142d * f10);
        if (round != 0) {
            i6 = 527 * round;
        } else {
            i6 = 17;
        }
        if (round2 != 0) {
            i6 = i6 * 31 * round2;
        }
        if (round3 != 0) {
            return i6 * 31 * round3;
        }
        return i6;
    }
}
