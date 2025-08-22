package x1;

import B1.a;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import g6.V;
import h0.C1015a;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p1.u;
import q1.C1603a;
import r1.e;
import s1.C1710a;
import s1.i;
import s1.q;
import u1.C1755e;
import u1.C1756f;
import v1.C1785d;

public abstract class b implements e, C1710a, C1756f {

    /* renamed from: A  reason: collision with root package name */
    public float f23960A;

    /* renamed from: B  reason: collision with root package name */
    public BlurMaskFilter f23961B;

    /* renamed from: C  reason: collision with root package name */
    public C1603a f23962C;

    /* renamed from: a  reason: collision with root package name */
    public final Path f23963a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final Matrix f23964b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f23965c = new Matrix();

    /* renamed from: d  reason: collision with root package name */
    public final C1603a f23966d;

    /* renamed from: e  reason: collision with root package name */
    public final C1603a f23967e;

    /* renamed from: f  reason: collision with root package name */
    public final C1603a f23968f;

    /* renamed from: g  reason: collision with root package name */
    public final C1603a f23969g;

    /* renamed from: h  reason: collision with root package name */
    public final C1603a f23970h;

    /* renamed from: i  reason: collision with root package name */
    public final RectF f23971i;
    public final RectF j;

    /* renamed from: k  reason: collision with root package name */
    public final RectF f23972k;

    /* renamed from: l  reason: collision with root package name */
    public final RectF f23973l;

    /* renamed from: m  reason: collision with root package name */
    public final RectF f23974m;

    /* renamed from: n  reason: collision with root package name */
    public final Matrix f23975n;

    /* renamed from: o  reason: collision with root package name */
    public final u f23976o;

    /* renamed from: p  reason: collision with root package name */
    public final e f23977p;

    /* renamed from: q  reason: collision with root package name */
    public final V f23978q;

    /* renamed from: r  reason: collision with root package name */
    public final i f23979r;

    /* renamed from: s  reason: collision with root package name */
    public b f23980s;

    /* renamed from: t  reason: collision with root package name */
    public b f23981t;

    /* renamed from: u  reason: collision with root package name */
    public List f23982u;

    /* renamed from: v  reason: collision with root package name */
    public final ArrayList f23983v;

    /* renamed from: w  reason: collision with root package name */
    public final q f23984w;
    public boolean x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f23985y;

    /* renamed from: z  reason: collision with root package name */
    public C1603a f23986z;

    /* JADX WARNING: type inference failed for: r9v3, types: [s1.e, s1.i] */
    public b(u uVar, e eVar) {
        boolean z9 = true;
        this.f23966d = new C1603a(1, 0);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f23967e = new C1603a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f23968f = new C1603a(mode2);
        C1603a aVar = new C1603a(1, 0);
        this.f23969g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        C1603a aVar2 = new C1603a();
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f23970h = aVar2;
        this.f23971i = new RectF();
        this.j = new RectF();
        this.f23972k = new RectF();
        this.f23973l = new RectF();
        this.f23974m = new RectF();
        this.f23975n = new Matrix();
        this.f23983v = new ArrayList();
        this.x = true;
        this.f23960A = 0.0f;
        this.f23976o = uVar;
        this.f23977p = eVar;
        if (eVar.f24026u == 3) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        C1785d dVar = eVar.f24015i;
        dVar.getClass();
        q qVar = new q(dVar);
        this.f23984w = qVar;
        qVar.b(this);
        List list = eVar.f24014h;
        if (list != null && !list.isEmpty()) {
            V v9 = new V(list);
            this.f23978q = v9;
            Iterator it = ((ArrayList) v9.f16482b).iterator();
            while (it.hasNext()) {
                ((s1.e) it.next()).a(this);
            }
            Iterator it2 = ((ArrayList) this.f23978q.f16483c).iterator();
            while (it2.hasNext()) {
                s1.e eVar2 = (s1.e) it2.next();
                d(eVar2);
                eVar2.a(this);
            }
        }
        e eVar3 = this.f23977p;
        if (!eVar3.f24025t.isEmpty()) {
            ? eVar4 = new s1.e(eVar3.f24025t);
            this.f23979r = eVar4;
            eVar4.f23140b = true;
            eVar4.a(new a(this));
            z9 = ((Float) this.f23979r.e()).floatValue() != 1.0f ? false : z9;
            if (z9 != this.x) {
                this.x = z9;
                this.f23976o.invalidateSelf();
            }
            d(this.f23979r);
        } else if (true != this.x) {
            this.x = true;
            this.f23976o.invalidateSelf();
        }
    }

    public void a(RectF rectF, Matrix matrix, boolean z9) {
        this.f23971i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f23975n;
        matrix2.set(matrix);
        if (z9) {
            List list = this.f23982u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f23982u.get(size)).f23984w.e());
                }
            } else {
                b bVar = this.f23981t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.f23984w.e());
                }
            }
        }
        matrix2.preConcat(this.f23984w.e());
    }

    public final void b() {
        this.f23976o.invalidateSelf();
    }

    public final void d(s1.e eVar) {
        if (eVar != null) {
            this.f23983v.add(eVar);
        }
    }

    public void f(ColorFilter colorFilter, c cVar) {
        this.f23984w.c(colorFilter, cVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x011c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.graphics.Canvas r23, android.graphics.Matrix r24, int r25, B1.a r26) {
        /*
            r22 = this;
            r0 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            boolean r1 = r0.x
            if (r1 == 0) goto L_0x0413
            x1.e r1 = r0.f23977p
            boolean r2 = r1.f24027v
            if (r2 == 0) goto L_0x0016
            goto L_0x0413
        L_0x0016:
            r22.i()
            android.graphics.Matrix r11 = r0.f23964b
            r11.reset()
            r11.set(r8)
            java.util.List r2 = r0.f23982u
            int r2 = r2.size()
            r12 = 1
            int r2 = r2 - r12
        L_0x0029:
            if (r2 < 0) goto L_0x003f
            java.util.List r3 = r0.f23982u
            java.lang.Object r3 = r3.get(r2)
            x1.b r3 = (x1.b) r3
            s1.q r3 = r3.f23984w
            android.graphics.Matrix r3 = r3.e()
            r11.preConcat(r3)
            int r2 = r2 + -1
            goto L_0x0029
        L_0x003f:
            s1.q r2 = r0.f23984w
            s1.e r3 = r2.j
            if (r3 == 0) goto L_0x0052
            java.lang.Object r3 = r3.e()
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x0052
            int r3 = r3.intValue()
            goto L_0x0054
        L_0x0052:
            r3 = 100
        L_0x0054:
            float r4 = (float) r9
            r5 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 / r5
            float r3 = (float) r3
            float r4 = r4 * r3
            r3 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r3
            float r4 = r4 * r5
            int r13 = (int) r4
            x1.b r3 = r0.f23980s
            r14 = 0
            if (r3 == 0) goto L_0x0068
            r3 = 1
            goto L_0x0069
        L_0x0068:
            r3 = 0
        L_0x0069:
            int r4 = r1.f24029y
            if (r3 != 0) goto L_0x0083
            boolean r3 = r22.m()
            if (r3 != 0) goto L_0x0083
            if (r4 != r12) goto L_0x0083
            android.graphics.Matrix r1 = r2.e()
            r11.preConcat(r1)
            r0.k(r7, r11, r13, r10)
            r22.n()
            return
        L_0x0083:
            android.graphics.RectF r15 = r0.f23971i
            r0.a(r15, r11, r14)
            x1.b r3 = r0.f23980s
            r6 = 3
            r5 = 0
            if (r3 == 0) goto L_0x00a6
            int r1 = r1.f24026u
            if (r1 != r6) goto L_0x0093
            goto L_0x00a6
        L_0x0093:
            android.graphics.RectF r1 = r0.f23973l
            r1.set(r5, r5, r5, r5)
            x1.b r3 = r0.f23980s
            r3.a(r1, r8, r12)
            boolean r1 = r15.intersect(r1)
            if (r1 != 0) goto L_0x00a6
            r15.set(r5, r5, r5, r5)
        L_0x00a6:
            android.graphics.Matrix r1 = r2.e()
            r11.preConcat(r1)
            android.graphics.RectF r1 = r0.f23972k
            r1.set(r5, r5, r5, r5)
            boolean r2 = r22.m()
            android.graphics.Path r3 = r0.f23963a
            g6.V r5 = r0.f23978q
            if (r2 != 0) goto L_0x00c3
        L_0x00bc:
            r18 = r3
            r19 = r5
        L_0x00c0:
            r1 = 0
            goto L_0x015c
        L_0x00c3:
            java.lang.Object r2 = r5.f16484d
            java.util.List r2 = (java.util.List) r2
            int r2 = r2.size()
            r6 = 0
        L_0x00cc:
            if (r6 >= r2) goto L_0x014e
            java.lang.Object r14 = r5.f16484d
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r14 = r14.get(r6)
            w1.f r14 = (w1.C1814f) r14
            java.lang.Object r12 = r5.f16482b
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.lang.Object r12 = r12.get(r6)
            s1.e r12 = (s1.e) r12
            java.lang.Object r12 = r12.e()
            android.graphics.Path r12 = (android.graphics.Path) r12
            if (r12 != 0) goto L_0x00f1
            r17 = r2
        L_0x00ec:
            r18 = r3
            r19 = r5
            goto L_0x0143
        L_0x00f1:
            r3.set(r12)
            r3.transform(r11)
            int r12 = r14.f23831a
            int r12 = z.e.d(r12)
            r17 = r2
            if (r12 == 0) goto L_0x010b
            r2 = 1
            if (r12 == r2) goto L_0x00bc
            r2 = 2
            if (r12 == r2) goto L_0x010b
            r2 = 3
            if (r12 == r2) goto L_0x00bc
            goto L_0x0110
        L_0x010b:
            boolean r2 = r14.f23834d
            if (r2 == 0) goto L_0x0110
            goto L_0x00bc
        L_0x0110:
            android.graphics.RectF r2 = r0.f23974m
            r12 = 0
            r3.computeBounds(r2, r12)
            if (r6 != 0) goto L_0x011c
            r1.set(r2)
            goto L_0x00ec
        L_0x011c:
            float r14 = r1.left
            float r12 = r2.left
            float r12 = java.lang.Math.min(r14, r12)
            float r14 = r1.top
            r18 = r3
            float r3 = r2.top
            float r3 = java.lang.Math.min(r14, r3)
            float r14 = r1.right
            r19 = r5
            float r5 = r2.right
            float r5 = java.lang.Math.max(r14, r5)
            float r14 = r1.bottom
            float r2 = r2.bottom
            float r2 = java.lang.Math.max(r14, r2)
            r1.set(r12, r3, r5, r2)
        L_0x0143:
            int r6 = r6 + 1
            r2 = r17
            r3 = r18
            r5 = r19
            r12 = 1
            goto L_0x00cc
        L_0x014e:
            r18 = r3
            r19 = r5
            boolean r1 = r15.intersect(r1)
            if (r1 != 0) goto L_0x00c0
            r1 = 0
            r15.set(r1, r1, r1, r1)
        L_0x015c:
            android.graphics.RectF r2 = r0.j
            int r3 = r23.getWidth()
            float r3 = (float) r3
            int r5 = r23.getHeight()
            float r5 = (float) r5
            r2.set(r1, r1, r3, r5)
            android.graphics.Matrix r3 = r0.f23965c
            r7.getMatrix(r3)
            boolean r5 = r3.isIdentity()
            if (r5 != 0) goto L_0x017c
            r3.invert(r3)
            r3.mapRect(r2)
        L_0x017c:
            boolean r2 = r15.intersect(r2)
            if (r2 != 0) goto L_0x0185
            r15.set(r1, r1, r1, r1)
        L_0x0185:
            float r1 = r15.width()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x03db
            float r1 = r15.height()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x03db
            q1.a r12 = r0.f23966d
            r14 = 255(0xff, float:3.57E-43)
            r12.setAlpha(r14)
            int r1 = z.e.d(r4)
            r6 = 4
            r3 = 1
            if (r1 == r3) goto L_0x01c3
            r3 = 2
            if (r1 == r3) goto L_0x01c0
            r3 = 16
            r5 = 3
            if (r1 == r5) goto L_0x01c5
            if (r1 == r6) goto L_0x01bd
            r5 = 5
            if (r1 == r5) goto L_0x01ba
            if (r1 == r3) goto L_0x01b7
            r3 = 0
            goto L_0x01c5
        L_0x01b7:
            r3 = 13
            goto L_0x01c5
        L_0x01ba:
            r3 = 18
            goto L_0x01c5
        L_0x01bd:
            r3 = 17
            goto L_0x01c5
        L_0x01c0:
            r3 = 15
            goto L_0x01c5
        L_0x01c3:
            r3 = 14
        L_0x01c5:
            M.d.a(r3, r12)
            r5 = 31
            B1.m.e(r7, r15, r12, r5)
            r1 = 2
            if (r4 == r1) goto L_0x01d9
            r22.j(r23)
            r21 = r18
            r14 = r19
            r8 = 3
            goto L_0x0212
        L_0x01d9:
            q1.a r1 = r0.f23962C
            if (r1 != 0) goto L_0x01e8
            q1.a r1 = new q1.a
            r1.<init>()
            r0.f23962C = r1
            r3 = -1
            r1.setColor(r3)
        L_0x01e8:
            float r1 = r15.left
            float r3 = r1 - r2
            float r1 = r15.top
            float r4 = r1 - r2
            float r1 = r15.right
            float r16 = r1 + r2
            float r1 = r15.bottom
            float r17 = r1 + r2
            q1.a r2 = r0.f23962C
            r1 = r23
            r20 = r2
            r2 = r3
            r21 = r18
            r3 = r4
            r4 = r16
            r14 = r19
            r8 = 31
            r16 = 3
            r5 = r17
            r8 = 3
            r6 = r20
            r1.drawRect(r2, r3, r4, r5, r6)
        L_0x0212:
            r0.k(r7, r11, r13, r10)
            boolean r1 = r22.m()
            r2 = 19
            if (r1 == 0) goto L_0x03bf
            q1.a r1 = r0.f23967e
            B1.m.e(r7, r15, r1, r2)
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r3 >= r4) goto L_0x022b
            r22.j(r23)
        L_0x022b:
            r3 = 0
        L_0x022c:
            java.lang.Object r4 = r14.f16484d
            java.util.List r4 = (java.util.List) r4
            int r4 = r4.size()
            if (r3 >= r4) goto L_0x03bc
            java.lang.Object r4 = r14.f16484d
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r4.get(r3)
            w1.f r5 = (w1.C1814f) r5
            java.lang.Object r6 = r14.f16482b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r10 = r6.get(r3)
            s1.e r10 = (s1.e) r10
            java.lang.Object r13 = r14.f16483c
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            java.lang.Object r13 = r13.get(r3)
            s1.e r13 = (s1.e) r13
            int r2 = r5.f23831a
            int r2 = z.e.d(r2)
            q1.a r8 = r0.f23968f
            r18 = 1076048691(0x40233333, float:2.55)
            boolean r5 = r5.f23834d
            if (r2 == 0) goto L_0x0359
            r19 = r14
            r14 = 1
            if (r2 == r14) goto L_0x0303
            r14 = 2
            if (r2 == r14) goto L_0x02a6
            r14 = 3
            if (r2 == r14) goto L_0x0277
            r4 = r21
            r2 = 255(0xff, float:3.57E-43)
            r5 = 31
            r6 = 4
            goto L_0x03b1
        L_0x0277:
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L_0x027f
            r6 = 4
            goto L_0x0291
        L_0x027f:
            r2 = 0
        L_0x0280:
            int r5 = r4.size()
            if (r2 >= r5) goto L_0x029c
            java.lang.Object r5 = r4.get(r2)
            w1.f r5 = (w1.C1814f) r5
            int r5 = r5.f23831a
            r6 = 4
            if (r5 == r6) goto L_0x0299
        L_0x0291:
            r4 = r21
        L_0x0293:
            r2 = 255(0xff, float:3.57E-43)
        L_0x0295:
            r5 = 31
            goto L_0x03b1
        L_0x0299:
            int r2 = r2 + 1
            goto L_0x0280
        L_0x029c:
            r2 = 255(0xff, float:3.57E-43)
            r6 = 4
            r12.setAlpha(r2)
            r7.drawRect(r15, r12)
            goto L_0x0291
        L_0x02a6:
            r6 = 4
            r14 = 3
            if (r5 == 0) goto L_0x02d8
            r2 = 31
            B1.m.e(r7, r15, r1, r2)
            r7.drawRect(r15, r12)
            java.lang.Object r2 = r13.e()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            float r2 = (float) r2
            float r2 = r2 * r18
            int r2 = (int) r2
            r8.setAlpha(r2)
            java.lang.Object r2 = r10.e()
            android.graphics.Path r2 = (android.graphics.Path) r2
            r4 = r21
            r4.set(r2)
            r4.transform(r11)
            r7.drawPath(r4, r8)
            r23.restore()
            goto L_0x0293
        L_0x02d8:
            r4 = r21
            r2 = 31
            B1.m.e(r7, r15, r1, r2)
            java.lang.Object r2 = r10.e()
            android.graphics.Path r2 = (android.graphics.Path) r2
            r4.set(r2)
            r4.transform(r11)
            java.lang.Object r2 = r13.e()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            float r2 = (float) r2
            float r2 = r2 * r18
            int r2 = (int) r2
            r12.setAlpha(r2)
            r7.drawPath(r4, r12)
            r23.restore()
            goto L_0x0293
        L_0x0303:
            r4 = r21
            r6 = 4
            r14 = 3
            if (r3 != 0) goto L_0x0317
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r12.setColor(r2)
            r2 = 255(0xff, float:3.57E-43)
            r12.setAlpha(r2)
            r7.drawRect(r15, r12)
            goto L_0x0319
        L_0x0317:
            r2 = 255(0xff, float:3.57E-43)
        L_0x0319:
            if (r5 == 0) goto L_0x0348
            r5 = 31
            B1.m.e(r7, r15, r8, r5)
            r7.drawRect(r15, r12)
            java.lang.Object r5 = r13.e()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            float r5 = (float) r5
            float r5 = r5 * r18
            int r5 = (int) r5
            r8.setAlpha(r5)
            java.lang.Object r5 = r10.e()
            android.graphics.Path r5 = (android.graphics.Path) r5
            r4.set(r5)
            r4.transform(r11)
            r7.drawPath(r4, r8)
            r23.restore()
            goto L_0x0295
        L_0x0348:
            java.lang.Object r5 = r10.e()
            android.graphics.Path r5 = (android.graphics.Path) r5
            r4.set(r5)
            r4.transform(r11)
            r7.drawPath(r4, r8)
            goto L_0x0295
        L_0x0359:
            r19 = r14
            r4 = r21
            r2 = 255(0xff, float:3.57E-43)
            r6 = 4
            r14 = 3
            if (r5 == 0) goto L_0x038f
            r5 = 31
            B1.m.e(r7, r15, r12, r5)
            r7.drawRect(r15, r12)
            java.lang.Object r10 = r10.e()
            android.graphics.Path r10 = (android.graphics.Path) r10
            r4.set(r10)
            r4.transform(r11)
            java.lang.Object r10 = r13.e()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            float r10 = (float) r10
            float r10 = r10 * r18
            int r10 = (int) r10
            r12.setAlpha(r10)
            r7.drawPath(r4, r8)
            r23.restore()
            goto L_0x03b1
        L_0x038f:
            r5 = 31
            java.lang.Object r8 = r10.e()
            android.graphics.Path r8 = (android.graphics.Path) r8
            r4.set(r8)
            r4.transform(r11)
            java.lang.Object r8 = r13.e()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            float r8 = (float) r8
            float r8 = r8 * r18
            int r8 = (int) r8
            r12.setAlpha(r8)
            r7.drawPath(r4, r12)
        L_0x03b1:
            int r3 = r3 + 1
            r21 = r4
            r14 = r19
            r2 = 19
            r8 = 3
            goto L_0x022c
        L_0x03bc:
            r23.restore()
        L_0x03bf:
            x1.b r1 = r0.f23980s
            if (r1 == 0) goto L_0x03d8
            q1.a r1 = r0.f23969g
            r2 = 19
            B1.m.e(r7, r15, r1, r2)
            r22.j(r23)
            x1.b r1 = r0.f23980s
            r2 = 0
            r3 = r24
            r1.g(r7, r3, r9, r2)
            r23.restore()
        L_0x03d8:
            r23.restore()
        L_0x03db:
            boolean r1 = r0.f23985y
            if (r1 == 0) goto L_0x0410
            q1.a r1 = r0.f23986z
            if (r1 == 0) goto L_0x0410
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r1.setStyle(r2)
            q1.a r1 = r0.f23986z
            r2 = -251901(0xfffffffffffc2803, float:NaN)
            r1.setColor(r2)
            q1.a r1 = r0.f23986z
            r2 = 1082130432(0x40800000, float:4.0)
            r1.setStrokeWidth(r2)
            q1.a r1 = r0.f23986z
            r7.drawRect(r15, r1)
            q1.a r1 = r0.f23986z
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r1.setStyle(r2)
            q1.a r1 = r0.f23986z
            r2 = 1357638635(0x50ebebeb, float:3.1664855E10)
            r1.setColor(r2)
            q1.a r1 = r0.f23986z
            r7.drawRect(r15, r1)
        L_0x0410:
            r22.n()
        L_0x0413:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.b.g(android.graphics.Canvas, android.graphics.Matrix, int, B1.a):void");
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        b bVar = this.f23980s;
        e eVar3 = this.f23977p;
        if (bVar != null) {
            String str = bVar.f23977p.f24009c;
            C1755e eVar4 = new C1755e(eVar2);
            eVar4.f23442a.add(str);
            if (eVar.a(i6, this.f23980s.f23977p.f24009c)) {
                b bVar2 = this.f23980s;
                C1755e eVar5 = new C1755e(eVar4);
                eVar5.f23443b = bVar2;
                arrayList.add(eVar5);
            }
            if (eVar.c(i6, this.f23980s.f23977p.f24009c) && eVar.d(i6, eVar3.f24009c)) {
                this.f23980s.p(eVar, eVar.b(i6, this.f23980s.f23977p.f24009c) + i6, arrayList, eVar4);
            }
        }
        if (eVar.c(i6, eVar3.f24009c)) {
            String str2 = eVar3.f24009c;
            if (!"__container".equals(str2)) {
                C1755e eVar6 = new C1755e(eVar2);
                eVar6.f23442a.add(str2);
                if (eVar.a(i6, str2)) {
                    C1755e eVar7 = new C1755e(eVar6);
                    eVar7.f23443b = this;
                    arrayList.add(eVar7);
                }
                eVar2 = eVar6;
            }
            if (eVar.d(i6, str2)) {
                p(eVar, eVar.b(i6, str2) + i6, arrayList, eVar2);
            }
        }
    }

    public final void i() {
        if (this.f23982u == null) {
            if (this.f23981t == null) {
                this.f23982u = Collections.emptyList();
                return;
            }
            this.f23982u = new ArrayList();
            for (b bVar = this.f23981t; bVar != null; bVar = bVar.f23981t) {
                this.f23982u.add(bVar);
            }
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.f23971i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f23970h);
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i6, a aVar);

    public C1015a l() {
        return this.f23977p.f24028w;
    }

    public final boolean m() {
        V v9 = this.f23978q;
        if (v9 == null || ((ArrayList) v9.f16482b).isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: B1.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: B1.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: B1.f} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n() {
        /*
            r5 = this;
            p1.u r0 = r5.f23976o
            p1.h r0 = r0.f22067a
            p1.C r0 = r0.f21997a
            x1.e r1 = r5.f23977p
            java.lang.String r1 = r1.f24009c
            boolean r2 = r0.f21970a
            if (r2 != 0) goto L_0x000f
            goto L_0x0056
        L_0x000f:
            java.util.HashMap r2 = r0.f21972c
            java.lang.Object r3 = r2.get(r1)
            B1.f r3 = (B1.f) r3
            if (r3 != 0) goto L_0x0021
            B1.f r3 = new B1.f
            r3.<init>()
            r2.put(r1, r3)
        L_0x0021:
            int r2 = r3.f357a
            int r2 = r2 + 1
            r3.f357a = r2
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r4) goto L_0x0030
            int r2 = r2 / 2
            r3.f357a = r2
        L_0x0030:
            java.lang.String r2 = "__container"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0056
            u.f r0 = r0.f21971b
            r0.getClass()
            u.a r1 = new u.a
            r1.<init>((u.f) r0)
            boolean r0 = r1.hasNext()
            if (r0 != 0) goto L_0x0049
            goto L_0x0056
        L_0x0049:
            java.lang.Object r0 = r1.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.b.n():void");
    }

    public final void o(s1.e eVar) {
        this.f23983v.remove(eVar);
    }

    public void q(boolean z9) {
        if (z9 && this.f23986z == null) {
            this.f23986z = new C1603a();
        }
        this.f23985y = z9;
    }

    public void r(float f9) {
        q qVar = this.f23984w;
        s1.e eVar = qVar.j;
        if (eVar != null) {
            eVar.i(f9);
        }
        s1.e eVar2 = qVar.f23187m;
        if (eVar2 != null) {
            eVar2.i(f9);
        }
        s1.e eVar3 = qVar.f23188n;
        if (eVar3 != null) {
            eVar3.i(f9);
        }
        s1.e eVar4 = qVar.f23181f;
        if (eVar4 != null) {
            eVar4.i(f9);
        }
        s1.e eVar5 = qVar.f23182g;
        if (eVar5 != null) {
            eVar5.i(f9);
        }
        s1.e eVar6 = qVar.f23183h;
        if (eVar6 != null) {
            eVar6.i(f9);
        }
        s1.e eVar7 = qVar.f23184i;
        if (eVar7 != null) {
            eVar7.i(f9);
        }
        i iVar = qVar.f23185k;
        if (iVar != null) {
            iVar.i(f9);
        }
        i iVar2 = qVar.f23186l;
        if (iVar2 != null) {
            iVar2.i(f9);
        }
        V v9 = this.f23978q;
        int i6 = 0;
        if (v9 != null) {
            int i9 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) v9.f16482b;
                if (i9 >= arrayList.size()) {
                    break;
                }
                ((s1.e) arrayList.get(i9)).i(f9);
                i9++;
            }
        }
        i iVar3 = this.f23979r;
        if (iVar3 != null) {
            iVar3.i(f9);
        }
        b bVar = this.f23980s;
        if (bVar != null) {
            bVar.r(f9);
        }
        while (true) {
            ArrayList arrayList2 = this.f23983v;
            if (i6 < arrayList2.size()) {
                ((s1.e) arrayList2.get(i6)).i(f9);
                i6++;
            } else {
                return;
            }
        }
    }

    public final void c(List list, List list2) {
    }

    public void p(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
    }
}
