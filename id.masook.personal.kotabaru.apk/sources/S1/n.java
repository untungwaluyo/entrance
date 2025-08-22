package s1;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import w1.C1819k;

public final class n extends e {

    /* renamed from: i  reason: collision with root package name */
    public final C1819k f23164i = new C1819k();
    public final Path j = new Path();

    /* renamed from: k  reason: collision with root package name */
    public Path f23165k;

    /* renamed from: l  reason: collision with root package name */
    public Path f23166l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f23167m;

    public n(List list) {
        super(list);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:89:0x026a, code lost:
        if (r11 == (r8.size() - 1)) goto L_0x026f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(C1.a r25, float r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r6 = r26
            java.lang.Object r2 = r1.f515b
            w1.k r2 = (w1.C1819k) r2
            java.lang.Object r3 = r1.f516c
            w1.k r3 = (w1.C1819k) r3
            if (r3 != 0) goto L_0x0012
            r4 = r2
            goto L_0x0013
        L_0x0012:
            r4 = r3
        L_0x0013:
            w1.k r5 = r0.f23164i
            android.graphics.PointF r7 = r5.f23855b
            if (r7 != 0) goto L_0x0020
            android.graphics.PointF r7 = new android.graphics.PointF
            r7.<init>()
            r5.f23855b = r7
        L_0x0020:
            boolean r7 = r2.f23856c
            r8 = 1
            if (r7 != 0) goto L_0x002c
            boolean r7 = r4.f23856c
            if (r7 == 0) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            r7 = 0
            goto L_0x002d
        L_0x002c:
            r7 = 1
        L_0x002d:
            r5.f23856c = r7
            java.util.ArrayList r7 = r2.f23854a
            int r10 = r7.size()
            java.util.ArrayList r11 = r4.f23854a
            int r11 = r11.size()
            java.util.ArrayList r12 = r4.f23854a
            if (r10 == r11) goto L_0x0060
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Curves must have the same number of control points. Shape 1: "
            r10.<init>(r11)
            int r11 = r7.size()
            r10.append(r11)
            java.lang.String r11 = "\tShape 2: "
            r10.append(r11)
            int r11 = r12.size()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            B1.c.b(r10)
        L_0x0060:
            int r10 = r7.size()
            int r11 = r12.size()
            int r10 = java.lang.Math.min(r10, r11)
            java.util.ArrayList r11 = r5.f23854a
            int r13 = r11.size()
            if (r13 >= r10) goto L_0x0085
            int r13 = r11.size()
        L_0x0078:
            if (r13 >= r10) goto L_0x009d
            u1.a r14 = new u1.a
            r14.<init>()
            r11.add(r14)
            int r13 = r13 + 1
            goto L_0x0078
        L_0x0085:
            int r13 = r11.size()
            if (r13 <= r10) goto L_0x009d
            int r13 = r11.size()
            int r13 = r13 - r8
        L_0x0090:
            if (r13 < r10) goto L_0x009d
            int r14 = r11.size()
            int r14 = r14 - r8
            r11.remove(r14)
            int r13 = r13 + -1
            goto L_0x0090
        L_0x009d:
            android.graphics.PointF r10 = r2.f23855b
            android.graphics.PointF r4 = r4.f23855b
            float r13 = r10.x
            float r14 = r4.x
            float r13 = B1.g.f(r13, r14, r6)
            float r10 = r10.y
            float r4 = r4.y
            float r4 = B1.g.f(r10, r4, r6)
            r5.a(r13, r4)
            int r4 = r11.size()
            int r4 = r4 - r8
        L_0x00b9:
            if (r4 < 0) goto L_0x012e
            java.lang.Object r10 = r7.get(r4)
            u1.a r10 = (u1.C1751a) r10
            java.lang.Object r13 = r12.get(r4)
            u1.a r13 = (u1.C1751a) r13
            android.graphics.PointF r14 = r10.f23417a
            android.graphics.PointF r15 = r13.f23417a
            java.lang.Object r16 = r11.get(r4)
            r9 = r16
            u1.a r9 = (u1.C1751a) r9
            float r8 = r14.x
            r17 = r5
            float r5 = r15.x
            float r5 = B1.g.f(r8, r5, r6)
            float r8 = r14.y
            float r14 = r15.y
            float r8 = B1.g.f(r8, r14, r6)
            android.graphics.PointF r9 = r9.f23417a
            r9.set(r5, r8)
            java.lang.Object r5 = r11.get(r4)
            u1.a r5 = (u1.C1751a) r5
            android.graphics.PointF r8 = r10.f23418b
            float r9 = r8.x
            android.graphics.PointF r14 = r13.f23418b
            float r15 = r14.x
            float r9 = B1.g.f(r9, r15, r6)
            float r8 = r8.y
            float r14 = r14.y
            float r8 = B1.g.f(r8, r14, r6)
            android.graphics.PointF r5 = r5.f23418b
            r5.set(r9, r8)
            java.lang.Object r5 = r11.get(r4)
            u1.a r5 = (u1.C1751a) r5
            android.graphics.PointF r8 = r10.f23419c
            float r9 = r8.x
            android.graphics.PointF r10 = r13.f23419c
            float r13 = r10.x
            float r9 = B1.g.f(r9, r13, r6)
            float r8 = r8.y
            float r10 = r10.y
            float r8 = B1.g.f(r8, r10, r6)
            android.graphics.PointF r5 = r5.f23419c
            r5.set(r9, r8)
            int r4 = r4 + -1
            r5 = r17
            r8 = 1
            goto L_0x00b9
        L_0x012e:
            r17 = r5
            java.util.ArrayList r4 = r0.f23167m
            if (r4 == 0) goto L_0x03a6
            int r4 = r4.size()
            r5 = 1
            int r4 = r4 - r5
            r5 = r17
        L_0x013c:
            if (r4 < 0) goto L_0x039f
            java.util.ArrayList r7 = r0.f23167m
            java.lang.Object r7 = r7.get(r4)
            r1.q r7 = (r1.q) r7
            r7.getClass()
            java.util.ArrayList r8 = r5.f23854a
            int r9 = r8.size()
            r10 = 2
            if (r9 > r10) goto L_0x015c
        L_0x0152:
            r19 = r2
            r18 = r3
            r22 = r4
            r16 = 1
            goto L_0x0393
        L_0x015c:
            s1.e r9 = r7.f22775b
            java.lang.Object r9 = r9.e()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            r10 = 0
            int r11 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r11 != 0) goto L_0x016e
            goto L_0x0152
        L_0x016e:
            boolean r11 = r5.f23856c
            int r12 = r8.size()
            r13 = 1
            int r12 = r12 - r13
            r13 = 0
        L_0x0177:
            if (r12 < 0) goto L_0x01ce
            java.lang.Object r14 = r8.get(r12)
            u1.a r14 = (u1.C1751a) r14
            int r15 = r12 + -1
            int r10 = r8.size()
            int r10 = r1.q.d(r15, r10)
            java.lang.Object r10 = r8.get(r10)
            u1.a r10 = (u1.C1751a) r10
            if (r12 != 0) goto L_0x0196
            if (r11 != 0) goto L_0x0196
            android.graphics.PointF r15 = r5.f23855b
            goto L_0x0198
        L_0x0196:
            android.graphics.PointF r15 = r10.f23419c
        L_0x0198:
            if (r12 != 0) goto L_0x019e
            if (r11 != 0) goto L_0x019e
            r10 = r15
            goto L_0x01a0
        L_0x019e:
            android.graphics.PointF r10 = r10.f23418b
        L_0x01a0:
            android.graphics.PointF r14 = r14.f23417a
            boolean r6 = r5.f23856c
            if (r6 != 0) goto L_0x01b4
            if (r12 == 0) goto L_0x01b2
            int r6 = r8.size()
            r16 = 1
            int r6 = r6 + -1
            if (r12 != r6) goto L_0x01b4
        L_0x01b2:
            r6 = 1
            goto L_0x01b5
        L_0x01b4:
            r6 = 0
        L_0x01b5:
            boolean r10 = r10.equals(r15)
            if (r10 == 0) goto L_0x01c6
            boolean r10 = r14.equals(r15)
            if (r10 == 0) goto L_0x01c6
            if (r6 != 0) goto L_0x01c6
            int r13 = r13 + 2
            goto L_0x01c8
        L_0x01c6:
            int r13 = r13 + 1
        L_0x01c8:
            int r12 = r12 + -1
            r6 = r26
            r10 = 0
            goto L_0x0177
        L_0x01ce:
            w1.k r6 = r7.f22776c
            if (r6 == 0) goto L_0x01dd
            java.util.ArrayList r6 = r6.f23854a
            int r6 = r6.size()
            if (r6 == r13) goto L_0x01db
            goto L_0x01dd
        L_0x01db:
            r13 = 0
            goto L_0x01fe
        L_0x01dd:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r13)
            r10 = 0
        L_0x01e3:
            if (r10 >= r13) goto L_0x01f0
            u1.a r12 = new u1.a
            r12.<init>()
            r6.add(r12)
            int r10 = r10 + 1
            goto L_0x01e3
        L_0x01f0:
            w1.k r10 = new w1.k
            android.graphics.PointF r12 = new android.graphics.PointF
            r13 = 0
            r12.<init>(r13, r13)
            r13 = 0
            r10.<init>(r12, r13, r6)
            r7.f22776c = r10
        L_0x01fe:
            w1.k r6 = r7.f22776c
            r6.f23856c = r11
            android.graphics.PointF r7 = r5.f23855b
            float r10 = r7.x
            float r7 = r7.y
            r6.a(r10, r7)
            java.util.ArrayList r7 = r6.f23854a
            boolean r10 = r5.f23856c
            r11 = 0
            r12 = 0
        L_0x0211:
            int r14 = r8.size()
            if (r11 >= r14) goto L_0x038a
            java.lang.Object r14 = r8.get(r11)
            u1.a r14 = (u1.C1751a) r14
            int r15 = r11 + -1
            int r13 = r8.size()
            int r13 = r1.q.d(r15, r13)
            java.lang.Object r13 = r8.get(r13)
            u1.a r13 = (u1.C1751a) r13
            int r15 = r11 + -2
            int r1 = r8.size()
            int r1 = r1.q.d(r15, r1)
            java.lang.Object r1 = r8.get(r1)
            u1.a r1 = (u1.C1751a) r1
            if (r11 != 0) goto L_0x0244
            if (r10 != 0) goto L_0x0244
            android.graphics.PointF r15 = r5.f23855b
            goto L_0x0246
        L_0x0244:
            android.graphics.PointF r15 = r13.f23419c
        L_0x0246:
            if (r11 != 0) goto L_0x0250
            if (r10 != 0) goto L_0x0250
            r18 = r3
            r17 = r10
            r10 = r15
            goto L_0x0256
        L_0x0250:
            r17 = r10
            android.graphics.PointF r10 = r13.f23418b
            r18 = r3
        L_0x0256:
            android.graphics.PointF r3 = r14.f23417a
            android.graphics.PointF r1 = r1.f23419c
            r19 = r2
            boolean r2 = r5.f23856c
            if (r2 != 0) goto L_0x0271
            if (r11 == 0) goto L_0x026d
            int r2 = r8.size()
            r16 = 1
            int r2 = r2 + -1
            if (r11 != r2) goto L_0x0273
            goto L_0x026f
        L_0x026d:
            r16 = 1
        L_0x026f:
            r2 = 1
            goto L_0x0274
        L_0x0271:
            r16 = 1
        L_0x0273:
            r2 = 0
        L_0x0274:
            boolean r10 = r10.equals(r15)
            if (r10 == 0) goto L_0x0336
            boolean r3 = r3.equals(r15)
            if (r3 == 0) goto L_0x0336
            if (r2 != 0) goto L_0x0336
            float r2 = r15.x
            float r3 = r1.x
            float r3 = r2 - r3
            float r10 = r15.y
            float r13 = r1.y
            float r13 = r10 - r13
            android.graphics.PointF r14 = r14.f23419c
            r20 = r5
            float r5 = r14.x
            float r5 = r5 - r2
            float r2 = r14.y
            float r2 = r2 - r10
            r10 = r4
            double r3 = (double) r3
            r22 = r10
            r21 = r11
            double r10 = (double) r13
            double r3 = java.lang.Math.hypot(r3, r10)
            float r3 = (float) r3
            double r4 = (double) r5
            double r10 = (double) r2
            double r4 = java.lang.Math.hypot(r4, r10)
            float r2 = (float) r4
            float r3 = r9 / r3
            r4 = 1056964608(0x3f000000, float:0.5)
            float r3 = java.lang.Math.min(r3, r4)
            float r2 = r9 / r2
            float r2 = java.lang.Math.min(r2, r4)
            float r4 = r15.x
            float r5 = r1.x
            float r5 = android.support.v4.media.session.h.g(r5, r4, r3, r4)
            float r10 = r15.y
            float r1 = r1.y
            float r1 = android.support.v4.media.session.h.g(r1, r10, r3, r10)
            float r3 = r14.x
            float r3 = android.support.v4.media.session.h.g(r3, r4, r2, r4)
            float r11 = r14.y
            float r2 = android.support.v4.media.session.h.g(r11, r10, r2, r10)
            float r11 = r5 - r4
            r13 = 1057835346(0x3f0d4952, float:0.5519)
            float r11 = r11 * r13
            float r11 = r5 - r11
            float r14 = r1 - r10
            float r14 = r14 * r13
            float r14 = r1 - r14
            float r4 = r3 - r4
            float r4 = r4 * r13
            float r4 = r3 - r4
            float r10 = r2 - r10
            float r10 = r10 * r13
            float r10 = r2 - r10
            int r13 = r12 + -1
            int r15 = r7.size()
            int r13 = r1.q.d(r13, r15)
            java.lang.Object r13 = r7.get(r13)
            u1.a r13 = (u1.C1751a) r13
            java.lang.Object r15 = r7.get(r12)
            u1.a r15 = (u1.C1751a) r15
            r23 = r8
            android.graphics.PointF r8 = r13.f23418b
            r8.set(r5, r1)
            android.graphics.PointF r8 = r13.f23419c
            r8.set(r5, r1)
            if (r21 != 0) goto L_0x0317
            r6.a(r5, r1)
        L_0x0317:
            android.graphics.PointF r1 = r15.f23417a
            r1.set(r11, r14)
            int r1 = r12 + 1
            java.lang.Object r1 = r7.get(r1)
            u1.a r1 = (u1.C1751a) r1
            android.graphics.PointF r5 = r15.f23418b
            r5.set(r4, r10)
            android.graphics.PointF r4 = r15.f23419c
            r4.set(r3, r2)
            android.graphics.PointF r1 = r1.f23417a
            r1.set(r3, r2)
            int r12 = r12 + 2
            goto L_0x0377
        L_0x0336:
            r22 = r4
            r20 = r5
            r23 = r8
            r21 = r11
            int r1 = r12 + -1
            int r2 = r7.size()
            int r1 = r1.q.d(r1, r2)
            java.lang.Object r1 = r7.get(r1)
            u1.a r1 = (u1.C1751a) r1
            java.lang.Object r2 = r7.get(r12)
            u1.a r2 = (u1.C1751a) r2
            android.graphics.PointF r3 = r13.f23418b
            float r4 = r3.x
            float r3 = r3.y
            android.graphics.PointF r5 = r1.f23418b
            r5.set(r4, r3)
            android.graphics.PointF r3 = r13.f23419c
            float r4 = r3.x
            float r3 = r3.y
            android.graphics.PointF r1 = r1.f23419c
            r1.set(r4, r3)
            android.graphics.PointF r1 = r14.f23417a
            float r3 = r1.x
            float r1 = r1.y
            android.graphics.PointF r2 = r2.f23417a
            r2.set(r3, r1)
            int r12 = r12 + 1
        L_0x0377:
            int r11 = r21 + 1
            r1 = r25
            r10 = r17
            r3 = r18
            r2 = r19
            r5 = r20
            r4 = r22
            r8 = r23
            r13 = 0
            goto L_0x0211
        L_0x038a:
            r19 = r2
            r18 = r3
            r22 = r4
            r16 = 1
            r5 = r6
        L_0x0393:
            int r4 = r22 + -1
            r1 = r25
            r6 = r26
            r3 = r18
            r2 = r19
            goto L_0x013c
        L_0x039f:
            r19 = r2
            r18 = r3
            r20 = r5
            goto L_0x03ac
        L_0x03a6:
            r19 = r2
            r18 = r3
            r5 = r17
        L_0x03ac:
            android.graphics.Path r1 = r0.j
            B1.g.e(r5, r1)
            io.sentry.internal.debugmeta.c r2 = r0.f23143e
            if (r2 == 0) goto L_0x0400
            android.graphics.Path r1 = r0.f23165k
            if (r1 != 0) goto L_0x03c7
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r0.f23165k = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r0.f23166l = r1
        L_0x03c7:
            android.graphics.Path r1 = r0.f23165k
            r2 = r19
            B1.g.e(r2, r1)
            if (r18 == 0) goto L_0x03d8
            android.graphics.Path r1 = r0.f23166l
            r3 = r18
            B1.g.e(r3, r1)
            goto L_0x03da
        L_0x03d8:
            r3 = r18
        L_0x03da:
            io.sentry.internal.debugmeta.c r1 = r0.f23143e
            r2 = r25
            java.lang.Float r4 = r2.f521h
            float r4 = r4.floatValue()
            android.graphics.Path r5 = r0.f23165k
            if (r3 != 0) goto L_0x03ea
            r6 = r5
            goto L_0x03ed
        L_0x03ea:
            android.graphics.Path r3 = r0.f23166l
            r6 = r3
        L_0x03ed:
            float r7 = r24.d()
            float r8 = r0.f23142d
            float r2 = r2.f520g
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r26
            java.lang.Object r1 = r1.t(r2, r3, r4, r5, r6, r7, r8)
            android.graphics.Path r1 = (android.graphics.Path) r1
        L_0x0400:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.n.f(C1.a, float):java.lang.Object");
    }

    public final boolean k() {
        ArrayList arrayList = this.f23167m;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return true;
    }
}
