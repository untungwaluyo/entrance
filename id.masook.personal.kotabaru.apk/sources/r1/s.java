package r1;

import B1.a;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import p1.y;
import q1.C1603a;
import s1.f;
import s1.r;
import x1.b;

public final class s extends b {

    /* renamed from: q  reason: collision with root package name */
    public final b f22784q;

    /* renamed from: r  reason: collision with root package name */
    public final String f22785r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f22786s;

    /* renamed from: t  reason: collision with root package name */
    public final f f22787t;

    /* renamed from: u  reason: collision with root package name */
    public r f22788u;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public s(p1.u r13, x1.b r14, w1.C1823o r15) {
        /*
            r12 = this;
            int r0 = r15.f23876g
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
            int r0 = r15.f23877h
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
            v1.a r8 = r15.f23874e
            java.util.ArrayList r10 = r15.f23872c
            v1.b r11 = r15.f23871b
            float r7 = r15.f23878i
            v1.b r9 = r15.f23875f
            r2 = r12
            r3 = r13
            r4 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f22784q = r14
            java.lang.String r13 = r15.f23870a
            r12.f22785r = r13
            boolean r13 = r15.j
            r12.f22786s = r13
            v1.a r13 = r15.f23873d
            s1.e r13 = r13.f()
            r15 = r13
            s1.f r15 = (s1.f) r15
            r12.f22787t = r15
            r13.a(r12)
            r14.d(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.s.<init>(p1.u, x1.b, w1.o):void");
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        super.f(colorFilter, cVar);
        PointF pointF = y.f22110a;
        f fVar = this.f22787t;
        if (colorFilter == 2) {
            fVar.j(cVar);
        } else if (colorFilter == y.f22104F) {
            r rVar = this.f22788u;
            b bVar = this.f22784q;
            if (rVar != null) {
                bVar.o(rVar);
            }
            r rVar2 = new r(cVar, (Object) null);
            this.f22788u = rVar2;
            rVar2.a(this);
            bVar.d(fVar);
        }
    }

    public final void g(Canvas canvas, Matrix matrix, int i6, a aVar) {
        if (!this.f22786s) {
            f fVar = this.f22787t;
            int l5 = fVar.l(fVar.f23141c.e(), fVar.c());
            C1603a aVar2 = this.f22667i;
            aVar2.setColor(l5);
            r rVar = this.f22788u;
            if (rVar != null) {
                aVar2.setColorFilter((ColorFilter) rVar.e());
            }
            super.g(canvas, matrix, i6, aVar);
        }
    }

    public final String getName() {
        return this.f22785r;
    }
}
