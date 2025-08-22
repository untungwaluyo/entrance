package r1;

import android.graphics.ColorFilter;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import p1.y;
import s1.j;
import s1.r;
import u.g;
import x1.b;

public final class i extends b {

    /* renamed from: A  reason: collision with root package name */
    public r f22723A;

    /* renamed from: q  reason: collision with root package name */
    public final String f22724q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f22725r;

    /* renamed from: s  reason: collision with root package name */
    public final g f22726s;

    /* renamed from: t  reason: collision with root package name */
    public final g f22727t;

    /* renamed from: u  reason: collision with root package name */
    public final RectF f22728u;

    /* renamed from: v  reason: collision with root package name */
    public final int f22729v;

    /* renamed from: w  reason: collision with root package name */
    public final int f22730w;
    public final j x;

    /* renamed from: y  reason: collision with root package name */
    public final j f22731y;

    /* renamed from: z  reason: collision with root package name */
    public final j f22732z;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i(p1.u r13, x1.b r14, w1.C1813e r15) {
        /*
            r12 = this;
            int r0 = r15.f23826h
            int r0 = z.e.d(r0)
            r1 = 1
            if (r0 == 0) goto L_0x0012
            if (r0 == r1) goto L_0x000f
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
        L_0x000d:
            r5 = r0
            goto L_0x0015
        L_0x000f:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto L_0x000d
        L_0x0012:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
            goto L_0x000d
        L_0x0015:
            int r0 = r15.f23827i
            int r0 = z.e.d(r0)
            if (r0 == 0) goto L_0x002b
            if (r0 == r1) goto L_0x0028
            r1 = 2
            if (r0 == r1) goto L_0x0025
            r0 = 0
        L_0x0023:
            r6 = r0
            goto L_0x002e
        L_0x0025:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L_0x0023
        L_0x0028:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L_0x0023
        L_0x002b:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
            goto L_0x0023
        L_0x002e:
            v1.a r8 = r15.f23822d
            java.util.ArrayList r10 = r15.f23828k
            v1.b r11 = r15.f23829l
            float r7 = r15.j
            v1.b r9 = r15.f23825g
            r2 = r12
            r3 = r13
            r4 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            u.g r0 = new u.g
            r0.<init>()
            r12.f22726s = r0
            u.g r0 = new u.g
            r0.<init>()
            r12.f22727t = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r12.f22728u = r0
            java.lang.String r0 = r15.f23819a
            r12.f22724q = r0
            int r0 = r15.f23820b
            r12.f22729v = r0
            boolean r0 = r15.f23830m
            r12.f22725r = r0
            p1.h r13 = r13.f22067a
            float r13 = r13.b()
            r0 = 1107296256(0x42000000, float:32.0)
            float r13 = r13 / r0
            int r13 = (int) r13
            r12.f22730w = r13
            v1.a r13 = r15.f23821c
            s1.e r13 = r13.f()
            r0 = r13
            s1.j r0 = (s1.j) r0
            r12.x = r0
            r13.a(r12)
            r14.d(r13)
            v1.a r13 = r15.f23823e
            s1.e r13 = r13.f()
            r0 = r13
            s1.j r0 = (s1.j) r0
            r12.f22731y = r0
            r13.a(r12)
            r14.d(r13)
            v1.a r13 = r15.f23824f
            s1.e r13 = r13.f()
            r15 = r13
            s1.j r15 = (s1.j) r15
            r12.f22732z = r15
            r13.a(r12)
            r14.d(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.i.<init>(p1.u, x1.b, w1.e):void");
    }

    public final int[] d(int[] iArr) {
        r rVar = this.f22723A;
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
        super.f(colorFilter, cVar);
        if (colorFilter == y.f22105G) {
            r rVar = this.f22723A;
            b bVar = this.f22664f;
            if (rVar != null) {
                bVar.o(rVar);
            }
            r rVar2 = new r(cVar, (Object) null);
            this.f22723A = rVar2;
            rVar2.a(this);
            bVar.d(this.f22723A);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: android.graphics.LinearGradient} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(android.graphics.Canvas r18, android.graphics.Matrix r19, int r20, B1.a r21) {
        /*
            r17 = this;
            r0 = r17
            boolean r1 = r0.f22725r
            if (r1 == 0) goto L_0x0007
            return
        L_0x0007:
            android.graphics.RectF r1 = r0.f22728u
            r2 = 0
            r3 = r19
            r0.a(r1, r3, r2)
            int r1 = r0.f22729v
            r2 = 1
            s1.j r4 = r0.x
            s1.j r5 = r0.f22732z
            s1.j r6 = r0.f22731y
            if (r1 != r2) goto L_0x0059
            int r1 = r17.i()
            long r1 = (long) r1
            u.g r7 = r0.f22726s
            java.lang.Object r8 = r7.d(r1)
            android.graphics.LinearGradient r8 = (android.graphics.LinearGradient) r8
            if (r8 == 0) goto L_0x002b
            goto L_0x00a0
        L_0x002b:
            java.lang.Object r6 = r6.e()
            android.graphics.PointF r6 = (android.graphics.PointF) r6
            java.lang.Object r5 = r5.e()
            android.graphics.PointF r5 = (android.graphics.PointF) r5
            java.lang.Object r4 = r4.e()
            w1.c r4 = (w1.C1811c) r4
            int[] r8 = r4.f23810b
            int[] r14 = r0.d(r8)
            float r10 = r6.x
            float r11 = r6.y
            float r12 = r5.x
            float r13 = r5.y
            android.graphics.LinearGradient r8 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r16 = android.graphics.Shader.TileMode.CLAMP
            float[] r15 = r4.f23809a
            r9 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r7.h(r1, r8)
            goto L_0x00a0
        L_0x0059:
            int r1 = r17.i()
            long r1 = (long) r1
            u.g r7 = r0.f22727t
            java.lang.Object r8 = r7.d(r1)
            android.graphics.RadialGradient r8 = (android.graphics.RadialGradient) r8
            if (r8 == 0) goto L_0x0069
            goto L_0x00a0
        L_0x0069:
            java.lang.Object r6 = r6.e()
            android.graphics.PointF r6 = (android.graphics.PointF) r6
            java.lang.Object r5 = r5.e()
            android.graphics.PointF r5 = (android.graphics.PointF) r5
            java.lang.Object r4 = r4.e()
            w1.c r4 = (w1.C1811c) r4
            int[] r8 = r4.f23810b
            int[] r13 = r0.d(r8)
            float r10 = r6.x
            float r11 = r6.y
            float r6 = r5.x
            float r5 = r5.y
            float r6 = r6 - r10
            double r8 = (double) r6
            float r5 = r5 - r11
            double r5 = (double) r5
            double r5 = java.lang.Math.hypot(r8, r5)
            float r12 = (float) r5
            android.graphics.RadialGradient r5 = new android.graphics.RadialGradient
            android.graphics.Shader$TileMode r15 = android.graphics.Shader.TileMode.CLAMP
            float[] r14 = r4.f23809a
            r9 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r7.h(r1, r5)
            r8 = r5
        L_0x00a0:
            q1.a r1 = r0.f22667i
            r1.setShader(r8)
            super.g(r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.i.g(android.graphics.Canvas, android.graphics.Matrix, int, B1.a):void");
    }

    public final String getName() {
        return this.f22724q;
    }

    public final int i() {
        int i6;
        float f9 = this.f22731y.f23142d;
        float f10 = (float) this.f22730w;
        int round = Math.round(f9 * f10);
        int round2 = Math.round(this.f22732z.f23142d * f10);
        int round3 = Math.round(this.x.f23142d * f10);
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
