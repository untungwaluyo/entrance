package z1;

import io.sentry.internal.debugmeta.c;

/* renamed from: z1.c  reason: case insensitive filesystem */
public abstract class C1901c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24602a = c.z("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b  reason: collision with root package name */
    public static final c f24603b = c.z("k");

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        r6 = k4.u0.t(r0, r8, r9);
        r5 = (java.util.List) r6.f2148b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (r5.isEmpty() == false) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0067, code lost:
        r11 = r1;
        r18 = r6;
        r26 = r7;
        r1 = new C1.a(r28, (java.lang.Object) java.lang.Float.valueOf(0.0f), (java.lang.Object) java.lang.Float.valueOf(0.0f), (android.view.animation.Interpolator) null, 0.0f, java.lang.Float.valueOf(r8.f22008m));
        r5.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0094, code lost:
        r9 = r5;
        r18 = r6;
        r26 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a2, code lost:
        if (((C1.a) r9.get(0)).f515b != null) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a4, code lost:
        r9.set(0, new C1.a(r28, (java.lang.Object) java.lang.Float.valueOf(0.0f), (java.lang.Object) java.lang.Float.valueOf(0.0f), (android.view.animation.Interpolator) null, 0.0f, java.lang.Float.valueOf(r8.f22008m)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00c0, code lost:
        r1 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00c2, code lost:
        r7 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00c4, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0191, code lost:
        if (r0.f537b == 1.0f) goto L_0x0197;
     */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v1.C1785d a(A1.e r27, p1.h r28) {
        /*
            r0 = r27
            r8 = r28
            int r1 = r27.n0()
            r2 = 3
            r9 = 0
            if (r1 != r2) goto L_0x000f
            r1 = 1
            r10 = 1
            goto L_0x0010
        L_0x000f:
            r10 = 0
        L_0x0010:
            if (r10 == 0) goto L_0x0015
            r27.e()
        L_0x0015:
            r1 = 0
            r7 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r21 = 0
            r22 = 0
            r23 = 0
        L_0x0021:
            boolean r2 = r27.t()
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r2 == 0) goto L_0x0101
            io.sentry.internal.debugmeta.c r2 = f24602a
            int r2 = r0.q0(r2)
            switch(r2) {
                case 0: goto L_0x00de;
                case 1: goto L_0x00d7;
                case 2: goto L_0x00c7;
                case 3: goto L_0x0053;
                case 4: goto L_0x0058;
                case 5: goto L_0x004e;
                case 6: goto L_0x0049;
                case 7: goto L_0x0044;
                case 8: goto L_0x003f;
                case 9: goto L_0x003a;
                default: goto L_0x0033;
            }
        L_0x0033:
            r27.r0()
            r27.s0()
            goto L_0x0021
        L_0x003a:
            v1.b r7 = k4.u0.t(r0, r8, r9)
            goto L_0x0021
        L_0x003f:
            v1.b r15 = k4.u0.t(r0, r8, r9)
            goto L_0x0021
        L_0x0044:
            v1.b r23 = k4.u0.t(r0, r8, r9)
            goto L_0x0021
        L_0x0049:
            v1.b r22 = k4.u0.t(r0, r8, r9)
            goto L_0x0021
        L_0x004e:
            v1.a r21 = k4.u0.v(r27, r28)
            goto L_0x0021
        L_0x0053:
            java.lang.String r1 = "Lottie doesn't support 3D layers."
            r8.a(r1)
        L_0x0058:
            v1.b r6 = k4.u0.t(r0, r8, r9)
            java.lang.Object r1 = r6.f2148b
            r5 = r1
            java.util.List r5 = (java.util.List) r5
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L_0x0094
            C1.a r3 = new C1.a
            java.lang.Float r16 = java.lang.Float.valueOf(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            float r1 = r8.f22008m
            java.lang.Float r17 = java.lang.Float.valueOf(r1)
            r18 = 0
            r19 = 0
            r1 = r3
            r2 = r28
            r11 = r3
            r3 = r16
            r9 = r5
            r5 = r18
            r18 = r6
            r6 = r19
            r26 = r7
            r7 = r17
            r1.<init>((p1.h) r2, (java.lang.Object) r3, (java.lang.Object) r4, (android.view.animation.Interpolator) r5, (float) r6, (java.lang.Float) r7)
            r9.add(r11)
        L_0x0092:
            r2 = 0
            goto L_0x00c0
        L_0x0094:
            r9 = r5
            r18 = r6
            r26 = r7
            r1 = 0
            java.lang.Object r2 = r9.get(r1)
            C1.a r2 = (C1.a) r2
            java.lang.Object r1 = r2.f515b
            if (r1 != 0) goto L_0x0092
            C1.a r11 = new C1.a
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            float r1 = r8.f22008m
            java.lang.Float r7 = java.lang.Float.valueOf(r1)
            r5 = 0
            r6 = 0
            r1 = r11
            r2 = r28
            r1.<init>((p1.h) r2, (java.lang.Object) r3, (java.lang.Object) r4, (android.view.animation.Interpolator) r5, (float) r6, (java.lang.Float) r7)
            r2 = 0
            r9.set(r2, r11)
        L_0x00c0:
            r1 = r18
        L_0x00c2:
            r7 = r26
        L_0x00c4:
            r9 = 0
            goto L_0x0021
        L_0x00c7:
            r26 = r7
            r2 = 0
            v1.a r14 = new v1.a
            z1.f r4 = z1.C1904f.f24612g
            java.util.ArrayList r3 = z1.p.a(r0, r8, r3, r4, r2)
            r2 = 4
            r14.<init>(r2, r3)
            goto L_0x00c2
        L_0x00d7:
            r26 = r7
            v1.e r13 = z1.C1899a.b(r27, r28)
            goto L_0x00c4
        L_0x00de:
            r26 = r7
            r27.e()
        L_0x00e3:
            boolean r2 = r27.t()
            if (r2 == 0) goto L_0x00fd
            io.sentry.internal.debugmeta.c r2 = f24603b
            int r2 = r0.q0(r2)
            if (r2 == 0) goto L_0x00f8
            r27.r0()
            r27.s0()
            goto L_0x00e3
        L_0x00f8:
            V1.c r12 = z1.C1899a.a(r27, r28)
            goto L_0x00e3
        L_0x00fd:
            r27.p()
            goto L_0x00c2
        L_0x0101:
            r26 = r7
            if (r10 == 0) goto L_0x0108
            r27.p()
        L_0x0108:
            if (r12 == 0) goto L_0x0127
            boolean r0 = r12.i()
            if (r0 == 0) goto L_0x0124
            java.util.ArrayList r0 = r12.f5900a
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            boolean r0 = r0.equals(r4, r4)
            if (r0 == 0) goto L_0x0124
            goto L_0x0127
        L_0x0124:
            r17 = r12
            goto L_0x0129
        L_0x0127:
            r17 = 0
        L_0x0129:
            if (r13 == 0) goto L_0x014e
            boolean r0 = r13 instanceof v1.C1784c
            if (r0 != 0) goto L_0x014b
            boolean r0 = r13.i()
            if (r0 == 0) goto L_0x014b
            java.util.List r0 = r13.h()
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            boolean r0 = r0.equals(r4, r4)
            if (r0 == 0) goto L_0x014b
            goto L_0x014e
        L_0x014b:
            r18 = r13
            goto L_0x0150
        L_0x014e:
            r18 = 0
        L_0x0150:
            if (r1 == 0) goto L_0x016f
            boolean r0 = r1.i()
            if (r0 == 0) goto L_0x0170
            java.lang.Object r0 = r1.f2148b
            java.util.List r0 = (java.util.List) r0
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0170
        L_0x016f:
            r1 = 0
        L_0x0170:
            if (r14 == 0) goto L_0x0197
            boolean r0 = r14.i()
            if (r0 == 0) goto L_0x0194
            java.lang.Object r0 = r14.f2148b
            java.util.List r0 = (java.util.List) r0
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            C1.c r0 = (C1.c) r0
            float r2 = r0.f536a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0194
            float r0 = r0.f537b
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0194
            goto L_0x0197
        L_0x0194:
            r19 = r14
            goto L_0x0199
        L_0x0197:
            r19 = 0
        L_0x0199:
            if (r15 == 0) goto L_0x01be
            boolean r0 = r15.i()
            if (r0 == 0) goto L_0x01b9
            java.lang.Object r0 = r15.f2148b
            java.util.List r0 = (java.util.List) r0
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x01b9
            goto L_0x01be
        L_0x01b9:
            r24 = r15
            r7 = r26
            goto L_0x01c2
        L_0x01be:
            r7 = r26
            r24 = 0
        L_0x01c2:
            if (r7 == 0) goto L_0x01e5
            boolean r0 = r7.i()
            if (r0 == 0) goto L_0x01e2
            java.lang.Object r0 = r7.f2148b
            java.util.List r0 = (java.util.List) r0
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            C1.a r0 = (C1.a) r0
            java.lang.Object r0 = r0.f515b
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x01e2
            goto L_0x01e5
        L_0x01e2:
            r25 = r7
            goto L_0x01e7
        L_0x01e5:
            r25 = 0
        L_0x01e7:
            v1.d r0 = new v1.d
            r16 = r0
            r20 = r1
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.C1901c.a(A1.e, p1.h):v1.d");
    }
}
