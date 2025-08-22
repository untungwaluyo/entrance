package x1;

import B1.m;
import D8.a;
import E2.q;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import io.sentry.C1219j1;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1.h;
import p1.u;
import p1.y;
import q1.C1603a;
import s1.e;
import s1.f;
import s1.i;
import s1.p;
import s1.r;
import u.g;
import u1.C1752b;
import u1.C1753c;
import u1.C1754d;
import v1.C1782a;
import v1.C1783b;

public final class j extends b {

    /* renamed from: D  reason: collision with root package name */
    public final StringBuilder f24042D = new StringBuilder(2);

    /* renamed from: E  reason: collision with root package name */
    public final RectF f24043E = new RectF();

    /* renamed from: F  reason: collision with root package name */
    public final Matrix f24044F = new Matrix();

    /* renamed from: G  reason: collision with root package name */
    public final C1603a f24045G;

    /* renamed from: H  reason: collision with root package name */
    public final C1603a f24046H;

    /* renamed from: I  reason: collision with root package name */
    public final HashMap f24047I;

    /* renamed from: J  reason: collision with root package name */
    public final g f24048J;

    /* renamed from: K  reason: collision with root package name */
    public final ArrayList f24049K;

    /* renamed from: L  reason: collision with root package name */
    public final f f24050L;

    /* renamed from: M  reason: collision with root package name */
    public final u f24051M;

    /* renamed from: N  reason: collision with root package name */
    public final h f24052N;

    /* renamed from: O  reason: collision with root package name */
    public final int f24053O;

    /* renamed from: P  reason: collision with root package name */
    public final f f24054P;
    public r Q;

    /* renamed from: R  reason: collision with root package name */
    public final f f24055R;

    /* renamed from: S  reason: collision with root package name */
    public r f24056S;

    /* renamed from: T  reason: collision with root package name */
    public final i f24057T;

    /* renamed from: U  reason: collision with root package name */
    public r f24058U;

    /* renamed from: V  reason: collision with root package name */
    public final i f24059V;

    /* renamed from: W  reason: collision with root package name */
    public r f24060W;

    /* renamed from: X  reason: collision with root package name */
    public final f f24061X;

    /* renamed from: Y  reason: collision with root package name */
    public r f24062Y;

    /* renamed from: Z  reason: collision with root package name */
    public r f24063Z;

    /* renamed from: a0  reason: collision with root package name */
    public final f f24064a0;

    /* renamed from: b0  reason: collision with root package name */
    public final f f24065b0;

    /* renamed from: c0  reason: collision with root package name */
    public final f f24066c0;

    public j(u uVar, e eVar) {
        super(uVar, eVar);
        q qVar;
        q qVar2;
        C1782a aVar;
        q qVar3;
        C1782a aVar2;
        q qVar4;
        C1782a aVar3;
        a aVar4;
        C1782a aVar5;
        a aVar6;
        C1783b bVar;
        a aVar7;
        C1783b bVar2;
        a aVar8;
        C1782a aVar9;
        a aVar10;
        C1782a aVar11;
        C1603a aVar12 = new C1603a(1, 1);
        aVar12.setStyle(Paint.Style.FILL);
        this.f24045G = aVar12;
        C1603a aVar13 = new C1603a(1, 2);
        aVar13.setStyle(Paint.Style.STROKE);
        this.f24046H = aVar13;
        this.f24047I = new HashMap();
        this.f24048J = new g();
        this.f24049K = new ArrayList();
        this.f24053O = 2;
        this.f24051M = uVar;
        this.f24052N = eVar.f24008b;
        f fVar = new f(2, (List) eVar.f24022q.f2148b);
        this.f24050L = fVar;
        fVar.a(this);
        d(fVar);
        C1219j1 j1Var = eVar.f24023r;
        if (!(j1Var == null || (aVar10 = (a) j1Var.f19015b) == null || (aVar11 = (C1782a) aVar10.f671c) == null)) {
            e f9 = aVar11.f();
            this.f24054P = (f) f9;
            f9.a(this);
            d(f9);
        }
        if (!(j1Var == null || (aVar8 = (a) j1Var.f19015b) == null || (aVar9 = (C1782a) aVar8.f672d) == null)) {
            e f10 = aVar9.f();
            this.f24055R = (f) f10;
            f10.a(this);
            d(f10);
        }
        if (!(j1Var == null || (aVar7 = (a) j1Var.f19015b) == null || (bVar2 = (C1783b) aVar7.f673e) == null)) {
            i n5 = bVar2.f();
            this.f24057T = n5;
            n5.a(this);
            d(n5);
        }
        if (!(j1Var == null || (aVar6 = (a) j1Var.f19015b) == null || (bVar = (C1783b) aVar6.f674f) == null)) {
            i n9 = bVar.f();
            this.f24059V = n9;
            n9.a(this);
            d(n9);
        }
        if (!(j1Var == null || (aVar4 = (a) j1Var.f19015b) == null || (aVar5 = (C1782a) aVar4.f670b) == null)) {
            e f11 = aVar5.f();
            this.f24061X = (f) f11;
            f11.a(this);
            d(f11);
        }
        if (!(j1Var == null || (qVar4 = (q) j1Var.f19016c) == null || (aVar3 = (C1782a) qVar4.f986b) == null)) {
            e f12 = aVar3.f();
            this.f24064a0 = (f) f12;
            f12.a(this);
            d(f12);
        }
        if (!(j1Var == null || (qVar3 = (q) j1Var.f19016c) == null || (aVar2 = (C1782a) qVar3.f987c) == null)) {
            e f13 = aVar2.f();
            this.f24065b0 = (f) f13;
            f13.a(this);
            d(f13);
        }
        if (!(j1Var == null || (qVar2 = (q) j1Var.f19016c) == null || (aVar = (C1782a) qVar2.f988d) == null)) {
            e f14 = aVar.f();
            this.f24066c0 = (f) f14;
            f14.a(this);
            d(f14);
        }
        if (j1Var != null && (qVar = (q) j1Var.f19016c) != null) {
            this.f24053O = qVar.f985a;
        }
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        super.a(rectF, matrix, z9);
        h hVar = this.f24052N;
        rectF.set(0.0f, 0.0f, (float) hVar.f22006k.width(), (float) hVar.f22006k.height());
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [java.lang.Object, C1.b] */
    /* JADX WARNING: type inference failed for: r1v1, types: [u1.b, java.lang.Object] */
    public final void f(ColorFilter colorFilter, c cVar) {
        super.f(colorFilter, cVar);
        PointF pointF = y.f22110a;
        if (colorFilter == 1) {
            r rVar = this.Q;
            if (rVar != null) {
                o(rVar);
            }
            r rVar2 = new r(cVar, (Object) null);
            this.Q = rVar2;
            rVar2.a(this);
            d(this.Q);
        } else if (colorFilter == 2) {
            r rVar3 = this.f24056S;
            if (rVar3 != null) {
                o(rVar3);
            }
            r rVar4 = new r(cVar, (Object) null);
            this.f24056S = rVar4;
            rVar4.a(this);
            d(this.f24056S);
        } else if (colorFilter == y.f22122n) {
            r rVar5 = this.f24058U;
            if (rVar5 != null) {
                o(rVar5);
            }
            r rVar6 = new r(cVar, (Object) null);
            this.f24058U = rVar6;
            rVar6.a(this);
            d(this.f24058U);
        } else if (colorFilter == y.f22123o) {
            r rVar7 = this.f24060W;
            if (rVar7 != null) {
                o(rVar7);
            }
            r rVar8 = new r(cVar, (Object) null);
            this.f24060W = rVar8;
            rVar8.a(this);
            d(this.f24060W);
        } else if (colorFilter == y.f22099A) {
            r rVar9 = this.f24062Y;
            if (rVar9 != null) {
                o(rVar9);
            }
            r rVar10 = new r(cVar, (Object) null);
            this.f24062Y = rVar10;
            rVar10.a(this);
            d(this.f24062Y);
        } else if (colorFilter == y.f22106H) {
            r rVar11 = this.f24063Z;
            if (rVar11 != null) {
                o(rVar11);
            }
            r rVar12 = new r(cVar, (Object) null);
            this.f24063Z = rVar12;
            rVar12.a(this);
            d(this.f24063Z);
        } else if (colorFilter == y.f22108J) {
            f fVar = this.f24050L;
            fVar.getClass();
            fVar.j(new p(new Object(), cVar, new Object()));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x03da  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(android.graphics.Canvas r30, android.graphics.Matrix r31, int r32, B1.a r33) {
        /*
            r29 = this;
            r7 = r29
            r8 = r30
            r9 = r32
            s1.f r0 = r7.f24050L
            java.lang.Object r0 = r0.e()
            r10 = r0
            u1.b r10 = (u1.C1752b) r10
            p1.h r11 = r7.f24052N
            java.util.HashMap r0 = r11.f22002f
            java.lang.String r1 = r10.f23421b
            java.lang.Object r0 = r0.get(r1)
            r12 = r0
            u1.c r12 = (u1.C1753c) r12
            if (r12 != 0) goto L_0x001f
            return
        L_0x001f:
            r30.save()
            r30.concat(r31)
            r13 = 0
            r7.s(r10, r9, r13)
            p1.u r14 = r7.f24051M
            java.util.Map r0 = r14.j
            s1.i r1 = r7.f24059V
            java.lang.String r2 = "\n"
            java.lang.String r3 = "\u0003"
            java.lang.String r4 = "\r"
            java.lang.String r5 = "\r\n"
            q1.a r15 = r7.f24045G
            q1.a r6 = r7.f24046H
            r16 = -1
            r17 = 1092616192(0x41200000, float:10.0)
            r18 = 3
            r19 = 2
            r20 = r6
            r21 = 1120403456(0x42c80000, float:100.0)
            java.lang.String r6 = r12.f23434c
            r23 = r6
            java.lang.String r6 = r12.f23432a
            if (r0 != 0) goto L_0x0256
            p1.h r0 = r14.f22067a
            u.j r0 = r0.f22004h
            int r0 = r0.f23411c
            if (r0 <= 0) goto L_0x0256
            s1.r r0 = r7.f24062Y
            if (r0 == 0) goto L_0x0066
            java.lang.Object r0 = r0.e()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0068
        L_0x0066:
            float r0 = r10.f23422c
        L_0x0068:
            float r0 = r0 / r21
            B1.l r21 = B1.m.f392e
            java.lang.Object r21 = r21.get()
            r24 = r0
            r0 = r21
            float[] r0 = (float[]) r0
            r21 = 0
            r0[r13] = r21
            r22 = 1
            r0[r22] = r21
            float r25 = B1.m.f393f
            r0[r19] = r25
            r0[r18] = r25
            r13 = r31
            r13.mapPoints(r0)
            r13 = r0[r19]
            r19 = 0
            r25 = r0[r19]
            float r13 = r13 - r25
            r18 = r0[r18]
            r0 = r0[r22]
            float r0 = r18 - r0
            r25 = r14
            double r13 = (double) r13
            double r8 = (double) r0
            java.lang.Math.hypot(r13, r8)
            java.lang.String r0 = r10.f23420a
            java.lang.String r0 = r0.replaceAll(r5, r4)
            java.lang.String r0 = r0.replaceAll(r3, r4)
            java.lang.String r0 = r0.replaceAll(r2, r4)
            java.lang.String[] r0 = r0.split(r4)
            java.util.List r8 = java.util.Arrays.asList(r0)
            int r9 = r8.size()
            int r0 = r10.f23424e
            float r0 = (float) r0
            float r0 = r0 / r17
            s1.r r2 = r7.f24060W
            if (r2 == 0) goto L_0x00ce
            java.lang.Object r1 = r2.e()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L_0x00cb:
            float r0 = r0 + r1
        L_0x00cc:
            r13 = r0
            goto L_0x00db
        L_0x00ce:
            if (r1 == 0) goto L_0x00cc
            java.lang.Object r1 = r1.e()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L_0x00cb
        L_0x00db:
            r14 = 0
        L_0x00dc:
            if (r14 >= r9) goto L_0x0252
            java.lang.Object r0 = r8.get(r14)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r10.f23431m
            if (r0 != 0) goto L_0x00eb
            r2 = 0
            goto L_0x00ee
        L_0x00eb:
            float r0 = r0.x
            r2 = r0
        L_0x00ee:
            r17 = 1
            r5 = r24
            r0 = r29
            r3 = r12
            r4 = r5
            r31 = r8
            r8 = r5
            r5 = r13
            r18 = r9
            r19 = r14
            r9 = r20
            r14 = r6
            r20 = r12
            r12 = r23
            r6 = r17
            java.util.List r0 = r0.y(r1, r2, r3, r4, r5, r6)
            r1 = 0
        L_0x010c:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x0236
            java.lang.Object r2 = r0.get(r1)
            x1.i r2 = (x1.i) r2
            int r3 = r16 + 1
            r30.save()
            float r4 = r2.f24041b
            r6 = r30
            boolean r4 = r7.x(r6, r10, r3, r4)
            if (r4 == 0) goto L_0x0218
            java.lang.String r2 = r2.f24040a
            r4 = 0
        L_0x012a:
            int r5 = r2.length()
            if (r4 >= r5) goto L_0x0218
            char r5 = r2.charAt(r4)
            int r5 = u1.C1754d.a(r5, r14, r12)
            r17 = r0
            u.j r0 = r11.f22004h
            java.lang.Object r0 = r0.c(r5)
            u1.d r0 = (u1.C1754d) r0
            if (r0 != 0) goto L_0x0152
            r28 = r1
            r16 = r2
            r21 = r3
            r24 = r12
            r26 = r14
            r1 = r25
            goto L_0x0206
        L_0x0152:
            r5 = r32
            r7.s(r10, r5, r4)
            r16 = r2
            java.util.HashMap r2 = r7.f24047I
            boolean r21 = r2.containsKey(r0)
            if (r21 == 0) goto L_0x0172
            java.lang.Object r2 = r2.get(r0)
            java.util.List r2 = (java.util.List) r2
            r28 = r1
            r21 = r3
            r24 = r12
            r26 = r14
            r1 = r25
            goto L_0x01af
        L_0x0172:
            r21 = r3
            java.util.ArrayList r3 = r0.f23436a
            int r5 = r3.size()
            r24 = r12
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r5)
            r26 = r14
            r14 = 0
        L_0x0184:
            if (r14 >= r5) goto L_0x01a7
            java.lang.Object r22 = r3.get(r14)
            r27 = r3
            r3 = r22
            w1.m r3 = (w1.C1821m) r3
            r22 = r5
            r1.d r5 = new r1.d
            r28 = r1
            r1 = r25
            r5.<init>(r1, r7, r3, r11)
            r12.add(r5)
            int r14 = r14 + 1
            r5 = r22
            r3 = r27
            r1 = r28
            goto L_0x0184
        L_0x01a7:
            r28 = r1
            r1 = r25
            r2.put(r0, r12)
            r2 = r12
        L_0x01af:
            r3 = 0
        L_0x01b0:
            int r5 = r2.size()
            if (r3 >= r5) goto L_0x01f6
            java.lang.Object r5 = r2.get(r3)
            r1.d r5 = (r1.d) r5
            android.graphics.Path r5 = r5.e()
            android.graphics.RectF r12 = r7.f24043E
            r14 = 0
            r5.computeBounds(r12, r14)
            android.graphics.Matrix r12 = r7.f24044F
            r12.reset()
            float r14 = r10.f23426g
            float r14 = -r14
            float r22 = B1.m.c()
            float r14 = r14 * r22
            r22 = r2
            r2 = 0
            r12.preTranslate(r2, r14)
            r12.preScale(r8, r8)
            r5.transform(r12)
            boolean r2 = r10.f23429k
            if (r2 == 0) goto L_0x01eb
            u(r5, r15, r6)
            u(r5, r9, r6)
            goto L_0x01f1
        L_0x01eb:
            u(r5, r9, r6)
            u(r5, r15, r6)
        L_0x01f1:
            int r3 = r3 + 1
            r2 = r22
            goto L_0x01b0
        L_0x01f6:
            double r2 = r0.f23438c
            float r0 = (float) r2
            float r0 = r0 * r8
            float r2 = B1.m.c()
            float r2 = r2 * r0
            float r2 = r2 + r13
            r0 = 0
            r6.translate(r2, r0)
        L_0x0206:
            int r4 = r4 + 1
            r25 = r1
            r2 = r16
            r0 = r17
            r3 = r21
            r12 = r24
            r14 = r26
            r1 = r28
            goto L_0x012a
        L_0x0218:
            r17 = r0
            r28 = r1
            r21 = r3
            r24 = r12
            r26 = r14
            r1 = r25
            r30.restore()
            int r0 = r28 + 1
            r25 = r1
            r16 = r21
            r12 = r24
            r14 = r26
            r1 = r0
            r0 = r17
            goto L_0x010c
        L_0x0236:
            r6 = r30
            r24 = r12
            r26 = r14
            r1 = r25
            int r14 = r19 + 1
            r12 = r20
            r23 = r24
            r6 = r26
            r21 = 0
            r24 = r8
            r20 = r9
            r9 = r18
            r8 = r31
            goto L_0x00dc
        L_0x0252:
            r11 = r30
            goto L_0x0519
        L_0x0256:
            r0 = r1
            r26 = r6
            r6 = r8
            r8 = r9
            r1 = r14
            r9 = r20
            r24 = r23
            r22 = 1
            r20 = r12
            s1.r r11 = r7.f24063Z
            if (r11 == 0) goto L_0x0278
            java.lang.Object r11 = r11.e()
            android.graphics.Typeface r11 = (android.graphics.Typeface) r11
            if (r11 == 0) goto L_0x0278
            r24 = r3
            r13 = r20
            r20 = r2
            goto L_0x035c
        L_0x0278:
            java.util.Map r11 = r1.j
            if (r11 == 0) goto L_0x02bf
            r12 = r26
            boolean r13 = r11.containsKey(r12)
            if (r13 == 0) goto L_0x0293
            java.lang.Object r1 = r11.get(r12)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            r11 = r1
            r24 = r3
            r13 = r20
            r20 = r2
            goto L_0x0357
        L_0x0293:
            r13 = r20
            java.lang.String r14 = r13.f23433b
            boolean r20 = r11.containsKey(r14)
            if (r20 == 0) goto L_0x02aa
            java.lang.Object r1 = r11.get(r14)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
        L_0x02a3:
            r11 = r1
            r20 = r2
            r24 = r3
            goto L_0x0357
        L_0x02aa:
            java.lang.String r14 = "-"
            r6 = r24
            java.lang.String r14 = kotlin.jvm.internal.j.g(r12, r14, r6)
            boolean r20 = r11.containsKey(r14)
            if (r20 == 0) goto L_0x02c5
            java.lang.Object r1 = r11.get(r14)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            goto L_0x02a3
        L_0x02bf:
            r13 = r20
            r6 = r24
            r12 = r26
        L_0x02c5:
            D8.a r1 = r1.h()
            if (r1 == 0) goto L_0x0351
            java.lang.Object r11 = r1.f671c
            e4.c r11 = (e4.C0871c) r11
            r11.f15873b = r12
            r11.f15874c = r6
            java.lang.Object r14 = r1.f672d
            java.util.HashMap r14 = (java.util.HashMap) r14
            java.lang.Object r20 = r14.get(r11)
            android.graphics.Typeface r20 = (android.graphics.Typeface) r20
            if (r20 == 0) goto L_0x02e7
            r24 = r3
            r1 = r20
            r20 = r2
            goto L_0x034f
        L_0x02e7:
            java.lang.Object r8 = r1.f673e
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.Object r20 = r8.get(r12)
            android.graphics.Typeface r20 = (android.graphics.Typeface) r20
            if (r20 == 0) goto L_0x02fa
            r24 = r3
            r1 = r20
            r20 = r2
            goto L_0x0326
        L_0x02fa:
            r20 = r2
            android.graphics.Typeface r2 = r13.f23435d
            if (r2 == 0) goto L_0x0304
            r1 = r2
            r24 = r3
            goto L_0x0326
        L_0x0304:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r24 = r3
            java.lang.String r3 = "fonts/"
            r2.<init>(r3)
            r2.append(r12)
            java.lang.Object r3 = r1.f670b
            java.lang.String r3 = (java.lang.String) r3
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object r1 = r1.f674f
            android.content.res.AssetManager r1 = (android.content.res.AssetManager) r1
            android.graphics.Typeface r1 = android.graphics.Typeface.createFromAsset(r1, r2)
            r8.put(r12, r1)
        L_0x0326:
            java.lang.String r2 = "Italic"
            boolean r2 = r6.contains(r2)
            java.lang.String r3 = "Bold"
            boolean r3 = r6.contains(r3)
            if (r2 == 0) goto L_0x0338
            if (r3 == 0) goto L_0x0338
            r6 = 3
            goto L_0x0341
        L_0x0338:
            if (r2 == 0) goto L_0x033c
            r6 = 2
            goto L_0x0341
        L_0x033c:
            if (r3 == 0) goto L_0x0340
            r6 = 1
            goto L_0x0341
        L_0x0340:
            r6 = 0
        L_0x0341:
            int r2 = r1.getStyle()
            if (r2 != r6) goto L_0x0348
            goto L_0x034c
        L_0x0348:
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r1, r6)
        L_0x034c:
            r14.put(r11, r1)
        L_0x034f:
            r11 = r1
            goto L_0x0357
        L_0x0351:
            r20 = r2
            r24 = r3
            r1 = 0
            goto L_0x034f
        L_0x0357:
            if (r11 == 0) goto L_0x035a
            goto L_0x035c
        L_0x035a:
            android.graphics.Typeface r11 = r13.f23435d
        L_0x035c:
            if (r11 != 0) goto L_0x0360
            goto L_0x0252
        L_0x0360:
            java.lang.String r1 = r10.f23420a
            r15.setTypeface(r11)
            s1.r r2 = r7.f24062Y
            if (r2 == 0) goto L_0x0374
            java.lang.Object r2 = r2.e()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L_0x0376
        L_0x0374:
            float r2 = r10.f23422c
        L_0x0376:
            float r3 = B1.m.c()
            float r3 = r3 * r2
            r15.setTextSize(r3)
            android.graphics.Typeface r3 = r15.getTypeface()
            r9.setTypeface(r3)
            float r3 = r15.getTextSize()
            r9.setTextSize(r3)
            int r3 = r10.f23424e
            float r3 = (float) r3
            float r3 = r3 / r17
            s1.r r6 = r7.f24060W
            if (r6 == 0) goto L_0x03a2
            java.lang.Object r0 = r6.e()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
        L_0x03a0:
            float r3 = r3 + r0
            goto L_0x03af
        L_0x03a2:
            if (r0 == 0) goto L_0x03af
            java.lang.Object r0 = r0.e()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x03a0
        L_0x03af:
            float r0 = B1.m.c()
            float r0 = r0 * r3
            float r0 = r0 * r2
            float r8 = r0 / r21
            java.lang.String r0 = r1.replaceAll(r5, r4)
            r1 = r24
            java.lang.String r0 = r0.replaceAll(r1, r4)
            r1 = r20
            java.lang.String r0 = r0.replaceAll(r1, r4)
            java.lang.String[] r0 = r0.split(r4)
            java.util.List r11 = java.util.Arrays.asList(r0)
            int r12 = r11.size()
            r14 = 0
            r19 = 0
        L_0x03d8:
            if (r14 >= r12) goto L_0x0252
            java.lang.Object r0 = r11.get(r14)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r10.f23431m
            if (r0 != 0) goto L_0x03e7
            r2 = 0
            goto L_0x03ea
        L_0x03e7:
            float r0 = r0.x
            r2 = r0
        L_0x03ea:
            r4 = 0
            r6 = 0
            r0 = r29
            r3 = r13
            r5 = r8
            r31 = r11
            r11 = r30
            java.util.List r0 = r0.y(r1, r2, r3, r4, r5, r6)
            r1 = 0
        L_0x03f9:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x0508
            java.lang.Object r2 = r0.get(r1)
            x1.i r2 = (x1.i) r2
            int r3 = r16 + 1
            r30.save()
            java.lang.String r4 = r2.f24040a
            float r4 = r15.measureText(r4)
            boolean r4 = r7.x(r11, r10, r3, r4)
            if (r4 == 0) goto L_0x04e4
            java.lang.String r4 = r2.f24040a
            r5 = 0
        L_0x0419:
            int r6 = r4.length()
            if (r5 >= r6) goto L_0x04e4
            int r6 = r4.codePointAt(r5)
            int r16 = java.lang.Character.charCount(r6)
            int r16 = r16 + r5
            r17 = r0
            r0 = r16
            r16 = r3
        L_0x042f:
            int r3 = r4.length()
            if (r0 >= r3) goto L_0x0479
            int r3 = r4.codePointAt(r0)
            r18 = r12
            int r12 = java.lang.Character.getType(r3)
            r20 = r13
            r13 = 16
            if (r12 == r13) goto L_0x046c
            int r12 = java.lang.Character.getType(r3)
            r13 = 27
            if (r12 == r13) goto L_0x046c
            int r12 = java.lang.Character.getType(r3)
            r13 = 6
            if (r12 == r13) goto L_0x046c
            int r12 = java.lang.Character.getType(r3)
            r13 = 28
            if (r12 == r13) goto L_0x046c
            int r12 = java.lang.Character.getType(r3)
            r13 = 8
            if (r12 == r13) goto L_0x046c
            int r12 = java.lang.Character.getType(r3)
            r13 = 19
            if (r12 != r13) goto L_0x047d
        L_0x046c:
            int r12 = java.lang.Character.charCount(r3)
            int r0 = r0 + r12
            int r6 = r6 * 31
            int r6 = r6 + r3
            r12 = r18
            r13 = r20
            goto L_0x042f
        L_0x0479:
            r18 = r12
            r20 = r13
        L_0x047d:
            long r12 = (long) r6
            u.g r3 = r7.f24048J
            int r6 = r3.f(r12)
            if (r6 < 0) goto L_0x048f
            java.lang.Object r0 = r3.d(r12)
            java.lang.String r0 = (java.lang.String) r0
            r21 = r14
            goto L_0x04b2
        L_0x048f:
            java.lang.StringBuilder r6 = r7.f24042D
            r21 = r14
            r14 = 0
            r6.setLength(r14)
            r14 = r5
        L_0x0498:
            if (r14 >= r0) goto L_0x04ab
            r22 = r0
            int r0 = r4.codePointAt(r14)
            r6.appendCodePoint(r0)
            int r0 = java.lang.Character.charCount(r0)
            int r14 = r14 + r0
            r0 = r22
            goto L_0x0498
        L_0x04ab:
            java.lang.String r0 = r6.toString()
            r3.h(r12, r0)
        L_0x04b2:
            int r3 = r19 + r5
            r6 = r32
            r7.s(r10, r6, r3)
            boolean r3 = r10.f23429k
            if (r3 == 0) goto L_0x04c4
            t(r0, r15, r11)
            t(r0, r9, r11)
            goto L_0x04ca
        L_0x04c4:
            t(r0, r9, r11)
            t(r0, r15, r11)
        L_0x04ca:
            float r3 = r15.measureText(r0)
            float r3 = r3 + r8
            r12 = 0
            r11.translate(r3, r12)
            int r0 = r0.length()
            int r5 = r5 + r0
            r3 = r16
            r0 = r17
            r12 = r18
            r13 = r20
            r14 = r21
            goto L_0x0419
        L_0x04e4:
            r6 = r32
            r17 = r0
            r16 = r3
            r18 = r12
            r20 = r13
            r21 = r14
            r12 = 0
            java.lang.String r0 = r2.f24040a
            int r0 = r0.length()
            int r19 = r0 + r19
            r30.restore()
            int r1 = r1 + 1
            r0 = r17
            r12 = r18
            r13 = r20
            r14 = r21
            goto L_0x03f9
        L_0x0508:
            r6 = r32
            r18 = r12
            r20 = r13
            r21 = r14
            r12 = 0
            int r14 = r21 + 1
            r11 = r31
            r12 = r18
            goto L_0x03d8
        L_0x0519:
            r30.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.j.k(android.graphics.Canvas, android.graphics.Matrix, int, B1.a):void");
    }

    public final void s(C1752b bVar, int i6, int i9) {
        int i10;
        r rVar = this.Q;
        C1603a aVar = this.f24045G;
        if (rVar != null) {
            aVar.setColor(((Integer) rVar.e()).intValue());
        } else {
            f fVar = this.f24054P;
            if (fVar == null || !w(i9)) {
                aVar.setColor(bVar.f23427h);
            } else {
                aVar.setColor(((Integer) fVar.e()).intValue());
            }
        }
        r rVar2 = this.f24056S;
        C1603a aVar2 = this.f24046H;
        if (rVar2 != null) {
            aVar2.setColor(((Integer) rVar2.e()).intValue());
        } else {
            f fVar2 = this.f24055R;
            if (fVar2 == null || !w(i9)) {
                aVar2.setColor(bVar.f23428i);
            } else {
                aVar2.setColor(((Integer) fVar2.e()).intValue());
            }
        }
        e eVar = this.f23984w.j;
        int i11 = 100;
        if (eVar == null) {
            i10 = 100;
        } else {
            i10 = ((Integer) eVar.e()).intValue();
        }
        f fVar3 = this.f24061X;
        if (fVar3 != null && w(i9)) {
            i11 = ((Integer) fVar3.e()).intValue();
        }
        int round = Math.round((((((float) i11) / 100.0f) * ((((float) i10) * 255.0f) / 100.0f)) * ((float) i6)) / 255.0f);
        aVar.setAlpha(round);
        aVar2.setAlpha(round);
        r rVar3 = this.f24058U;
        if (rVar3 != null) {
            aVar2.setStrokeWidth(((Float) rVar3.e()).floatValue());
            return;
        }
        i iVar = this.f24057T;
        if (iVar == null || !w(i9)) {
            aVar2.setStrokeWidth(m.c() * bVar.j);
            return;
        }
        aVar2.setStrokeWidth(((Float) iVar.e()).floatValue());
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [x1.i, java.lang.Object] */
    public final i v(int i6) {
        ArrayList arrayList = this.f24049K;
        for (int size = arrayList.size(); size < i6; size++) {
            ? obj = new Object();
            obj.f24040a = "";
            obj.f24041b = 0.0f;
            arrayList.add(obj);
        }
        return (i) arrayList.get(i6 - 1);
    }

    public final boolean w(int i6) {
        f fVar;
        int length = ((C1752b) this.f24050L.e()).f23420a.length();
        f fVar2 = this.f24064a0;
        if (fVar2 == null || (fVar = this.f24065b0) == null) {
            return true;
        }
        int min = Math.min(((Integer) fVar2.e()).intValue(), ((Integer) fVar.e()).intValue());
        int max = Math.max(((Integer) fVar2.e()).intValue(), ((Integer) fVar.e()).intValue());
        f fVar3 = this.f24066c0;
        if (fVar3 != null) {
            int intValue = ((Integer) fVar3.e()).intValue();
            min += intValue;
            max += intValue;
        }
        if (this.f24053O != 2) {
            float f9 = (((float) i6) / ((float) length)) * 100.0f;
            if (f9 < ((float) min) || f9 >= ((float) max)) {
                return false;
            }
            return true;
        } else if (i6 < min || i6 >= max) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean x(Canvas canvas, C1752b bVar, int i6, float f9) {
        float f10;
        float f11;
        PointF pointF = bVar.f23430l;
        PointF pointF2 = bVar.f23431m;
        float c9 = m.c();
        float f12 = 0.0f;
        if (pointF == null) {
            f10 = 0.0f;
        } else {
            f10 = (bVar.f23425f * c9) + pointF.y;
        }
        float f13 = (((float) i6) * bVar.f23425f * c9) + f10;
        if (this.f24051M.f22086u && pointF2 != null && pointF != null && f13 >= pointF.y + pointF2.y + bVar.f23422c) {
            return false;
        }
        if (pointF == null) {
            f11 = 0.0f;
        } else {
            f11 = pointF.x;
        }
        if (pointF2 != null) {
            f12 = pointF2.x;
        }
        int d9 = z.e.d(bVar.f23423d);
        if (d9 == 0) {
            canvas.translate(f11, f13);
        } else if (d9 == 1) {
            canvas.translate((f11 + f12) - f9, f13);
        } else if (d9 == 2) {
            canvas.translate(((f12 / 2.0f) + f11) - (f9 / 2.0f), f13);
        }
        return true;
    }

    public final List y(String str, float f9, C1753c cVar, float f10, float f11, boolean z9) {
        float f12;
        String str2 = str;
        C1753c cVar2 = cVar;
        float f13 = 0.0f;
        int i6 = 0;
        int i9 = 0;
        boolean z10 = false;
        float f14 = 0.0f;
        int i10 = 0;
        float f15 = 0.0f;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str2.charAt(i11);
            if (z9) {
                C1754d dVar = (C1754d) this.f24052N.f22004h.c(C1754d.a(charAt, cVar2.f23432a, cVar2.f23434c));
                if (dVar == null) {
                } else {
                    f12 = (m.c() * ((float) dVar.f23438c) * f10) + f11;
                }
            } else {
                f12 = this.f24045G.measureText(str2.substring(i11, i11 + 1)) + f11;
            }
            if (charAt == ' ') {
                z10 = true;
                f15 = f12;
            } else if (z10) {
                i10 = i11;
                f14 = f12;
                z10 = false;
            } else {
                f14 += f12;
            }
            f13 += f12;
            if (f9 > 0.0f && f13 >= f9 && charAt != ' ') {
                i6++;
                i v9 = v(i6);
                if (i10 == i9) {
                    String substring = str2.substring(i9, i11);
                    String trim = substring.trim();
                    v9.f24040a = trim;
                    v9.f24041b = (f13 - f12) - (((float) (trim.length() - substring.length())) * f15);
                    i9 = i11;
                    i10 = i9;
                    f13 = f12;
                    f14 = f13;
                } else {
                    String substring2 = str2.substring(i9, i10 - 1);
                    String trim2 = substring2.trim();
                    v9.f24040a = trim2;
                    v9.f24041b = ((f13 - f14) - (((float) (substring2.length() - trim2.length())) * f15)) - f15;
                    f13 = f14;
                    i9 = i10;
                }
            }
        }
        if (f13 > 0.0f) {
            i6++;
            i v10 = v(i6);
            v10.f24040a = str2.substring(i9);
            v10.f24041b = f13;
        }
        return this.f24049K.subList(0, i6);
    }
}
