package M4;

import H7.r;
import L7.d;
import N7.j;
import V3.g;
import V7.p;
import f8.C0964u;

public final class S extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public B f3972e;

    /* renamed from: f  reason: collision with root package name */
    public U f3973f;

    /* renamed from: g  reason: collision with root package name */
    public P f3974g;

    /* renamed from: h  reason: collision with root package name */
    public g f3975h;

    /* renamed from: i  reason: collision with root package name */
    public N f3976i;
    public Q4.j j;

    /* renamed from: k  reason: collision with root package name */
    public int f3977k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ U f3978l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ N f3979m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S(U u9, N n5, d dVar) {
        super(2, dVar);
        this.f3978l = u9;
        this.f3979m = n5;
    }

    public final d d(d dVar, Object obj) {
        return new S(this.f3978l, this.f3979m, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3977k
            M4.U r3 = r0.f3978l
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r6) goto L_0x0036
            if (r2 == r5) goto L_0x0030
            if (r2 != r4) goto L_0x0028
            Q4.j r1 = r0.j
            M4.N r2 = r0.f3976i
            V3.g r3 = r0.f3975h
            M4.P r4 = r0.f3974g
            M4.U r5 = r0.f3973f
            M4.B r6 = r0.f3972e
            com.bumptech.glide.c.p(r18)
            r7 = r3
            r3 = r5
            r5 = r4
            r4 = r18
            goto L_0x0082
        L_0x0028:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0030:
            com.bumptech.glide.c.p(r18)
            r2 = r18
            goto L_0x005d
        L_0x0036:
            com.bumptech.glide.c.p(r18)
            r2 = r18
            goto L_0x0048
        L_0x003c:
            com.bumptech.glide.c.p(r18)
            r0.f3977k = r6
            java.lang.Object r2 = M4.U.a(r3, r0)
            if (r2 != r1) goto L_0x0048
            return r1
        L_0x0048:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0106
            M4.A r2 = M4.B.f3930c
            r0.f3977k = r5
            C4.e r5 = r3.f3987b
            java.lang.Object r2 = r2.a(r5, r0)
            if (r2 != r1) goto L_0x005d
            return r1
        L_0x005d:
            r6 = r2
            M4.B r6 = (M4.B) r6
            M4.P r2 = M4.P.f3970a
            N4.c r5 = N4.c.f4282a
            r0.f3972e = r6
            r0.f3973f = r3
            r0.f3974g = r2
            V3.g r7 = r3.f3986a
            r0.f3975h = r7
            M4.N r8 = r0.f3979m
            r0.f3976i = r8
            Q4.j r9 = r3.f3988c
            r0.j = r9
            r0.f3977k = r4
            java.lang.Object r4 = r5.b(r0)
            if (r4 != r1) goto L_0x007f
            return r1
        L_0x007f:
            r5 = r2
            r2 = r8
            r1 = r9
        L_0x0082:
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r15 = r6.f3931a
            r5.getClass()
            java.lang.String r5 = "firebaseApp"
            kotlin.jvm.internal.k.f(r7, r5)
            java.lang.String r5 = "sessionDetails"
            kotlin.jvm.internal.k.f(r2, r5)
            java.lang.String r5 = "sessionsSettings"
            kotlin.jvm.internal.k.f(r1, r5)
            java.lang.String r5 = "subscribers"
            kotlin.jvm.internal.k.f(r4, r5)
            java.lang.String r5 = r6.f3932b
            java.lang.String r6 = "firebaseAuthenticationToken"
            kotlin.jvm.internal.k.f(r5, r6)
            M4.O r6 = new M4.O
            M4.Y r14 = new M4.Y
            M4.k r12 = new M4.k
            N4.d r8 = N4.d.f4285b
            java.lang.Object r8 = r4.get(r8)
            h4.j r8 = (h4.j) r8
            M4.j r9 = M4.C0128j.COLLECTION_DISABLED
            M4.j r10 = M4.C0128j.COLLECTION_ENABLED
            M4.j r11 = M4.C0128j.COLLECTION_SDK_NOT_INSTALLED
            if (r8 != 0) goto L_0x00bc
            r8 = r11
            goto L_0x00c7
        L_0x00bc:
            D8.a r8 = r8.f16953a
            boolean r8 = r8.n()
            if (r8 == 0) goto L_0x00c6
            r8 = r10
            goto L_0x00c7
        L_0x00c6:
            r8 = r9
        L_0x00c7:
            N4.d r13 = N4.d.f4284a
            java.lang.Object r4 = r4.get(r13)
            h4.j r4 = (h4.j) r4
            if (r4 != 0) goto L_0x00d3
            r9 = r11
            goto L_0x00dc
        L_0x00d3:
            D8.a r4 = r4.f16953a
            boolean r4 = r4.n()
            if (r4 == 0) goto L_0x00dc
            r9 = r10
        L_0x00dc:
            double r10 = r1.a()
            r12.<init>(r8, r9, r10)
            java.lang.String r9 = r2.f3964a
            java.lang.String r10 = r2.f3965b
            int r11 = r2.f3966c
            long r1 = r2.f3967d
            r8 = r14
            r4 = r12
            r12 = r1
            r1 = r14
            r14 = r4
            r16 = r5
            r8.<init>(r9, r10, r11, r12, r14, r15, r16)
            M4.b r2 = M4.P.a(r7)
            r6.<init>(r1, r2)
            int r1 = M4.U.f3985g
            r3.getClass()
            M4.l r1 = r3.f3989d     // Catch:{ RuntimeException -> 0x0106 }
            r1.a(r6)     // Catch:{ RuntimeException -> 0x0106 }
        L_0x0106:
            H7.r r1 = H7.r.f2055a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.S.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((S) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
