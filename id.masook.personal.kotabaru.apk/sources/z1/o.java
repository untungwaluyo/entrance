package z1;

import B1.g;
import B1.m;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import io.sentry.internal.debugmeta.c;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final LinearInterpolator f24633a = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    public static final c f24634b = c.z("t", "s", "e", "o", "i", "h", "to", "ti");

    /* renamed from: c  reason: collision with root package name */
    public static final c f24635c = c.z("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        pointF.x = g.b(pointF.x, -1.0f, 1.0f);
        pointF.y = g.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = g.b(pointF2.x, -1.0f, 1.0f);
        float b9 = g.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = b9;
        Matrix matrix = m.f388a;
        try {
            return new PathInterpolator(pointF.x, pointF.y, pointF2.x, b9);
        } catch (IllegalArgumentException e9) {
            if ("The Path cannot loop back on itself.".equals(e9.getMessage())) {
                return new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
            }
            return new LinearInterpolator();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e0, code lost:
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e2, code lost:
        r3 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e4, code lost:
        r7 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        r3 = r21;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static C1.a b(A1.d r24, p1.h r25, float r26, z1.C1898D r27, boolean r28, boolean r29) {
        /*
            r0 = r24
            r1 = r26
            r2 = r27
            android.view.animation.LinearInterpolator r3 = f24633a
            io.sentry.internal.debugmeta.c r4 = f24634b
            if (r28 == 0) goto L_0x0224
            if (r29 == 0) goto L_0x0224
            r24.e()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 0
        L_0x001f:
            boolean r20 = r24.t()
            if (r20 == 0) goto L_0x01c2
            int r20 = r0.q0(r4)
            io.sentry.internal.debugmeta.c r5 = f24635c
            r21 = r3
            switch(r20) {
                case 0: goto L_0x01b0;
                case 1: goto L_0x01a3;
                case 2: goto L_0x0194;
                case 3: goto L_0x00f2;
                case 4: goto L_0x004b;
                case 5: goto L_0x0040;
                case 6: goto L_0x003b;
                case 7: goto L_0x0036;
                default: goto L_0x0030;
            }
        L_0x0030:
            r24.s0()
        L_0x0033:
            r3 = r21
            goto L_0x001f
        L_0x0036:
            android.graphics.PointF r8 = z1.n.b(r0, r1)
            goto L_0x0033
        L_0x003b:
            android.graphics.PointF r7 = z1.n.b(r0, r1)
            goto L_0x0033
        L_0x0040:
            int r3 = r24.x()
            r5 = 1
            if (r3 != r5) goto L_0x0049
            r9 = 1
            goto L_0x0033
        L_0x0049:
            r9 = 0
            goto L_0x0033
        L_0x004b:
            int r3 = r24.n0()
            r20 = r4
            r4 = 3
            if (r3 != r4) goto L_0x00e8
            r24.e()
            r3 = 0
            r4 = 0
            r6 = 0
            r15 = 0
        L_0x005b:
            boolean r22 = r24.t()
            if (r22 == 0) goto L_0x00cc
            r22 = r8
            int r8 = r0.q0(r5)
            if (r8 == 0) goto L_0x00a2
            r23 = r7
            r7 = 1
            if (r8 == r7) goto L_0x0076
            r24.s0()
        L_0x0071:
            r8 = r22
            r7 = r23
            goto L_0x005b
        L_0x0076:
            int r4 = r24.n0()
            r7 = 7
            if (r4 != r7) goto L_0x0084
            double r7 = r24.w()
            float r15 = (float) r7
            r4 = r15
            goto L_0x0071
        L_0x0084:
            r24.b()
            double r7 = r24.w()
            float r4 = (float) r7
            int r7 = r24.n0()
            r8 = 7
            if (r7 != r8) goto L_0x009b
            r7 = r9
            double r8 = r24.w()
            float r8 = (float) r8
            r15 = r8
            goto L_0x009d
        L_0x009b:
            r7 = r9
            r15 = r4
        L_0x009d:
            r24.n()
        L_0x00a0:
            r9 = r7
            goto L_0x0071
        L_0x00a2:
            r23 = r7
            r7 = r9
            int r3 = r24.n0()
            r6 = 7
            if (r3 != r6) goto L_0x00b3
            double r8 = r24.w()
            float r3 = (float) r8
            r6 = r3
            goto L_0x00a0
        L_0x00b3:
            r24.b()
            double r8 = r24.w()
            float r3 = (float) r8
            int r8 = r24.n0()
            if (r8 != r6) goto L_0x00c7
            double r8 = r24.w()
            float r6 = (float) r8
            goto L_0x00c8
        L_0x00c7:
            r6 = r3
        L_0x00c8:
            r24.n()
            goto L_0x00a0
        L_0x00cc:
            r23 = r7
            r22 = r8
            r7 = r9
            android.graphics.PointF r5 = new android.graphics.PointF
            r5.<init>(r3, r4)
            android.graphics.PointF r3 = new android.graphics.PointF
            r3.<init>(r6, r15)
            r24.p()
            r6 = r3
            r15 = r5
        L_0x00e0:
            r4 = r20
        L_0x00e2:
            r3 = r21
        L_0x00e4:
            r7 = r23
            goto L_0x001f
        L_0x00e8:
            r23 = r7
            r22 = r8
            r7 = r9
            android.graphics.PointF r11 = z1.n.b(r0, r1)
            goto L_0x00e0
        L_0x00f2:
            r20 = r4
            r23 = r7
            r22 = r8
            r7 = r9
            int r3 = r24.n0()
            r4 = 3
            if (r3 != r4) goto L_0x018d
            r24.e()
            r3 = 0
            r4 = 0
            r8 = 0
            r9 = 0
        L_0x0107:
            boolean r12 = r24.t()
            if (r12 == 0) goto L_0x0175
            int r12 = r0.q0(r5)
            if (r12 == 0) goto L_0x014a
            r14 = 1
            if (r12 == r14) goto L_0x011a
            r24.s0()
            goto L_0x0107
        L_0x011a:
            int r4 = r24.n0()
            r12 = 7
            if (r4 != r12) goto L_0x012c
            r28 = r13
            double r12 = r24.w()
            float r9 = (float) r12
            r13 = r28
            r4 = r9
            goto L_0x0107
        L_0x012c:
            r28 = r13
            r24.b()
            double r12 = r24.w()
            float r4 = (float) r12
            int r9 = r24.n0()
            r12 = 7
            if (r9 != r12) goto L_0x0143
            double r13 = r24.w()
            float r9 = (float) r13
            goto L_0x0144
        L_0x0143:
            r9 = r4
        L_0x0144:
            r24.n()
        L_0x0147:
            r13 = r28
            goto L_0x0107
        L_0x014a:
            r28 = r13
            r12 = 7
            int r3 = r24.n0()
            if (r3 != r12) goto L_0x015c
            double r13 = r24.w()
            float r8 = (float) r13
            r13 = r28
            r3 = r8
            goto L_0x0107
        L_0x015c:
            r24.b()
            double r13 = r24.w()
            float r3 = (float) r13
            int r8 = r24.n0()
            if (r8 != r12) goto L_0x0170
            double r13 = r24.w()
            float r8 = (float) r13
            goto L_0x0171
        L_0x0170:
            r8 = r3
        L_0x0171:
            r24.n()
            goto L_0x0147
        L_0x0175:
            r28 = r13
            android.graphics.PointF r12 = new android.graphics.PointF
            r12.<init>(r3, r4)
            android.graphics.PointF r14 = new android.graphics.PointF
            r14.<init>(r8, r9)
            r24.p()
        L_0x0184:
            r9 = r7
            r4 = r20
            r3 = r21
            r8 = r22
            goto L_0x00e4
        L_0x018d:
            r28 = r13
            android.graphics.PointF r10 = z1.n.b(r0, r1)
            goto L_0x0184
        L_0x0194:
            r20 = r4
            r23 = r7
            r22 = r8
            r7 = r9
            r28 = r13
            java.lang.Object r19 = r2.a(r0, r1)
            goto L_0x00e2
        L_0x01a3:
            r20 = r4
            r23 = r7
            r22 = r8
            r7 = r9
            java.lang.Object r13 = r2.a(r0, r1)
            goto L_0x00e2
        L_0x01b0:
            r20 = r4
            r23 = r7
            r22 = r8
            r7 = r9
            r28 = r13
            double r3 = r24.w()
            float r3 = (float) r3
            r17 = r3
            goto L_0x00e0
        L_0x01c2:
            r21 = r3
            r23 = r7
            r22 = r8
            r7 = r9
            r28 = r13
            r24.p()
            if (r7 == 0) goto L_0x01d6
            r14 = r28
        L_0x01d2:
            r15 = 0
            r16 = 0
            goto L_0x01fa
        L_0x01d6:
            if (r10 == 0) goto L_0x01e3
            if (r11 == 0) goto L_0x01e3
            android.view.animation.Interpolator r3 = a(r10, r11)
            r21 = r3
        L_0x01e0:
            r14 = r19
            goto L_0x01d2
        L_0x01e3:
            if (r12 == 0) goto L_0x01e0
            if (r14 == 0) goto L_0x01e0
            if (r15 == 0) goto L_0x01e0
            if (r6 == 0) goto L_0x01e0
            android.view.animation.Interpolator r0 = a(r12, r15)
            android.view.animation.Interpolator r1 = a(r14, r6)
            r15 = r0
            r16 = r1
            r14 = r19
            r21 = 0
        L_0x01fa:
            if (r15 == 0) goto L_0x020b
            if (r16 == 0) goto L_0x020b
            C1.a r0 = new C1.a
            r11 = r0
            r12 = r25
            r13 = r28
            r11.<init>((p1.h) r12, (java.lang.Object) r13, (java.lang.Object) r14, (android.view.animation.Interpolator) r15, (android.view.animation.Interpolator) r16, (float) r17)
        L_0x0208:
            r7 = r23
            goto L_0x021d
        L_0x020b:
            C1.a r0 = new C1.a
            r1 = 0
            r11 = r0
            r12 = r25
            r13 = r28
            r15 = r21
            r16 = r17
            r17 = r1
            r11.<init>((p1.h) r12, (java.lang.Object) r13, (java.lang.Object) r14, (android.view.animation.Interpolator) r15, (float) r16, (java.lang.Float) r17)
            goto L_0x0208
        L_0x021d:
            r0.f527o = r7
            r8 = r22
            r0.f528p = r8
            return r0
        L_0x0224:
            r21 = r3
            r20 = r4
            if (r28 == 0) goto L_0x02a7
            r24.e()
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r18 = 0
        L_0x0236:
            boolean r7 = r24.t()
            if (r7 == 0) goto L_0x0281
            r7 = r20
            int r11 = r0.q0(r7)
            r12 = 1065353216(0x3f800000, float:1.0)
            switch(r11) {
                case 0: goto L_0x027a;
                case 1: goto L_0x0274;
                case 2: goto L_0x026e;
                case 3: goto L_0x0268;
                case 4: goto L_0x0262;
                case 5: goto L_0x0257;
                case 6: goto L_0x0252;
                case 7: goto L_0x024d;
                default: goto L_0x0247;
            }
        L_0x0247:
            r24.s0()
        L_0x024a:
            r20 = r7
            goto L_0x0236
        L_0x024d:
            android.graphics.PointF r10 = z1.n.b(r0, r1)
            goto L_0x024a
        L_0x0252:
            android.graphics.PointF r9 = z1.n.b(r0, r1)
            goto L_0x024a
        L_0x0257:
            int r5 = r24.x()
            r11 = 1
            if (r5 != r11) goto L_0x0260
            r5 = 1
            goto L_0x024a
        L_0x0260:
            r5 = 0
            goto L_0x024a
        L_0x0262:
            r11 = 1
            android.graphics.PointF r4 = z1.n.b(r0, r12)
            goto L_0x024a
        L_0x0268:
            r11 = 1
            android.graphics.PointF r8 = z1.n.b(r0, r12)
            goto L_0x024a
        L_0x026e:
            r11 = 1
            java.lang.Object r18 = r2.a(r0, r1)
            goto L_0x024a
        L_0x0274:
            r11 = 1
            java.lang.Object r3 = r2.a(r0, r1)
            goto L_0x024a
        L_0x027a:
            r11 = 1
            double r12 = r24.w()
            float r6 = (float) r12
            goto L_0x024a
        L_0x0281:
            r24.p()
            if (r5 == 0) goto L_0x028a
            r4 = r3
        L_0x0287:
            r5 = r21
            goto L_0x0299
        L_0x028a:
            if (r8 == 0) goto L_0x0296
            if (r4 == 0) goto L_0x0296
            android.view.animation.Interpolator r0 = a(r8, r4)
            r5 = r0
            r4 = r18
            goto L_0x0299
        L_0x0296:
            r4 = r18
            goto L_0x0287
        L_0x0299:
            C1.a r0 = new C1.a
            r7 = 0
            r1 = r0
            r2 = r25
            r1.<init>((p1.h) r2, (java.lang.Object) r3, (java.lang.Object) r4, (android.view.animation.Interpolator) r5, (float) r6, (java.lang.Float) r7)
            r0.f527o = r9
            r0.f528p = r10
            return r0
        L_0x02a7:
            java.lang.Object r0 = r2.a(r0, r1)
            C1.a r1 = new C1.a
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.o.b(A1.d, p1.h, float, z1.D, boolean, boolean):C1.a");
    }
}
