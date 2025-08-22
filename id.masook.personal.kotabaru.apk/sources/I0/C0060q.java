package I0;

import N7.j;
import V7.p;
import i8.C1136g;

/* renamed from: I0.q  reason: case insensitive filesystem */
public final class C0060q implements C1136g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2379a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2380b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2381c;

    public /* synthetic */ C0060q(Object obj, Object obj2, int i6) {
        this.f2379a = i6;
        this.f2380b = obj;
        this.f2381c = obj2;
    }

    /* JADX WARNING: type inference failed for: r10v0, types: [N7.j, d1.k] */
    /* JADX WARNING: type inference failed for: r0v18, types: [kotlin.jvm.internal.q, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v23, types: [N7.j, V7.p] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01d9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(i8.C1137h r14, L7.d r15) {
        /*
            r13 = this;
            int r0 = r13.f2379a
            switch(r0) {
                case 0: goto L_0x0250;
                case 1: goto L_0x0236;
                case 2: goto L_0x01b7;
                case 3: goto L_0x014f;
                case 4: goto L_0x009c;
                case 5: goto L_0x007e;
                case 6: goto L_0x001e;
                default: goto L_0x0005;
            }
        L_0x0005:
            I0.p r0 = new I0.p
            java.lang.Object r1 = r13.f2381c
            N7.j r1 = (N7.j) r1
            r0.<init>((i8.C1137h) r14, (V7.p) r1)
            java.lang.Object r14 = r13.f2380b
            i8.g r14 = (i8.C1136g) r14
            java.lang.Object r14 = r14.b(r0, r15)
            M7.a r15 = M7.a.f4149a
            if (r14 != r15) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            H7.r r14 = H7.r.f2055a
        L_0x001d:
            return r14
        L_0x001e:
            boolean r0 = r15 instanceof i8.C1149t
            if (r0 == 0) goto L_0x0031
            r0 = r15
            i8.t r0 = (i8.C1149t) r0
            int r1 = r0.f17546e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0031
            int r1 = r1 - r2
            r0.f17546e = r1
            goto L_0x0036
        L_0x0031:
            i8.t r0 = new i8.t
            r0.<init>(r13, r15)
        L_0x0036:
            java.lang.Object r15 = r0.f17545d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17546e
            r3 = 1
            if (r2 == 0) goto L_0x0051
            if (r2 != r3) goto L_0x0049
            I0.p r14 = r0.f17548g
            com.bumptech.glide.c.p(r15)     // Catch:{ a -> 0x0047 }
            goto L_0x007a
        L_0x0047:
            r15 = move-exception
            goto L_0x006e
        L_0x0049:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0051:
            com.bumptech.glide.c.p(r15)
            java.lang.Object r15 = r13.f2380b
            I0.q r15 = (I0.C0060q) r15
            I0.p r2 = new I0.p
            java.lang.Object r4 = r13.f2381c
            f0.o r4 = (f0.C0908o) r4
            r2.<init>((f0.C0908o) r4, (i8.C1137h) r14)
            r0.f17548g = r2     // Catch:{ a -> 0x006c }
            r0.f17546e = r3     // Catch:{ a -> 0x006c }
            java.lang.Object r14 = r15.b(r2, r0)     // Catch:{ a -> 0x006c }
            if (r14 != r1) goto L_0x007a
            goto L_0x007c
        L_0x006c:
            r15 = move-exception
            r14 = r2
        L_0x006e:
            i8.h r1 = r15.f19732a
            if (r1 != r14) goto L_0x007d
            L7.i r14 = r0.f4370b
            kotlin.jvm.internal.k.c(r14)
            f8.C0966w.h(r14)
        L_0x007a:
            H7.r r1 = H7.r.f2055a
        L_0x007c:
            return r1
        L_0x007d:
            throw r15
        L_0x007e:
            kotlin.jvm.internal.q r0 = new kotlin.jvm.internal.q
            r0.<init>()
            i8.e r1 = new i8.e
            java.lang.Object r2 = r13.f2381c
            f0.p r2 = (f0.C0909p) r2
            r1.<init>((kotlin.jvm.internal.q) r0, (i8.C1137h) r14, (f0.C0909p) r2)
            java.lang.Object r14 = r13.f2380b
            I0.q r14 = (I0.C0060q) r14
            java.lang.Object r14 = r14.b(r1, r15)
            M7.a r15 = M7.a.f4149a
            if (r14 != r15) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            H7.r r14 = H7.r.f2055a
        L_0x009b:
            return r14
        L_0x009c:
            boolean r0 = r15 instanceof i8.C1147r
            if (r0 == 0) goto L_0x00af
            r0 = r15
            i8.r r0 = (i8.C1147r) r0
            int r1 = r0.f17535e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x00af
            int r1 = r1 - r2
            r0.f17535e = r1
            goto L_0x00b4
        L_0x00af:
            i8.r r0 = new i8.r
            r0.<init>(r13, r15)
        L_0x00b4:
            java.lang.Object r15 = r0.f17534d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17535e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x00e3
            if (r2 == r4) goto L_0x00d7
            if (r2 != r3) goto L_0x00cf
            long r5 = r0.j
            java.lang.Throwable r14 = r0.f17539i
            i8.h r2 = r0.f17538h
            I0.q r7 = r0.f17537g
            com.bumptech.glide.c.p(r15)
            goto L_0x0137
        L_0x00cf:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x00d7:
            long r5 = r0.j
            i8.h r14 = r0.f17538h
            I0.q r2 = r0.f17537g
            com.bumptech.glide.c.p(r15)
            r7 = r2
        L_0x00e1:
            r2 = r14
            goto L_0x0102
        L_0x00e3:
            com.bumptech.glide.c.p(r15)
            r5 = 0
            r15 = r13
        L_0x00e9:
            java.lang.Object r2 = r15.f2380b
            K0.l r2 = (K0.l) r2
            r0.f17537g = r15
            r0.f17538h = r14
            r7 = 0
            r0.f17539i = r7
            r0.j = r5
            r0.f17535e = r4
            java.io.Serializable r2 = i8.C1124C.c(r2, r14, r0)
            if (r2 != r1) goto L_0x00ff
            goto L_0x014c
        L_0x00ff:
            r7 = r15
            r15 = r2
            goto L_0x00e1
        L_0x0102:
            r14 = r15
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            if (r14 == 0) goto L_0x0146
            java.lang.Object r15 = r7.f2381c
            d1.k r15 = (d1.k) r15
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r5)
            r0.f17537g = r7
            r0.f17538h = r2
            r0.f17539i = r14
            r0.j = r5
            r0.f17535e = r3
            r15.getClass()
            java.lang.Number r8 = (java.lang.Number) r8
            long r8 = r8.longValue()
            r15 = r0
            L7.d r15 = (L7.d) r15
            d1.k r10 = new d1.k
            r11 = 4
            r10.<init>(r11, r15)
            r10.f15615f = r8
            H7.r r15 = H7.r.f2055a
            java.lang.Object r15 = r10.g(r15)
            if (r15 != r1) goto L_0x0137
            goto L_0x014c
        L_0x0137:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L_0x0145
            r14 = 1
            long r5 = r5 + r14
            r15 = r7
            r14 = 1
            goto L_0x0148
        L_0x0145:
            throw r14
        L_0x0146:
            r14 = 0
            r15 = r7
        L_0x0148:
            if (r14 != 0) goto L_0x014d
            H7.r r1 = H7.r.f2055a
        L_0x014c:
            return r1
        L_0x014d:
            r14 = r2
            goto L_0x00e9
        L_0x014f:
            boolean r0 = r15 instanceof i8.C1144o
            if (r0 == 0) goto L_0x0162
            r0 = r15
            i8.o r0 = (i8.C1144o) r0
            int r1 = r0.f17523e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0162
            int r1 = r1 - r2
            r0.f17523e = r1
            goto L_0x0167
        L_0x0162:
            i8.o r0 = new i8.o
            r0.<init>(r13, r15)
        L_0x0167:
            java.lang.Object r15 = r0.f17522d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17523e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0189
            if (r2 == r4) goto L_0x0181
            if (r2 != r3) goto L_0x0179
            com.bumptech.glide.c.p(r15)
            goto L_0x01b4
        L_0x0179:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0181:
            i8.h r14 = r0.f17526h
            I0.q r2 = r0.f17525g
            com.bumptech.glide.c.p(r15)
            goto L_0x019e
        L_0x0189:
            com.bumptech.glide.c.p(r15)
            r0.f17525g = r13
            r0.f17526h = r14
            r0.f17523e = r4
            java.lang.Object r15 = r13.f2380b
            i8.g r15 = (i8.C1136g) r15
            java.io.Serializable r15 = i8.C1124C.c(r15, r14, r0)
            if (r15 != r1) goto L_0x019d
            goto L_0x01b6
        L_0x019d:
            r2 = r13
        L_0x019e:
            java.lang.Throwable r15 = (java.lang.Throwable) r15
            if (r15 == 0) goto L_0x01b4
            java.lang.Object r2 = r2.f2381c
            M4.H r2 = (M4.H) r2
            r4 = 0
            r0.f17525g = r4
            r0.f17526h = r4
            r0.f17523e = r3
            java.lang.Object r14 = r2.a(r14, r15, r0)
            if (r14 != r1) goto L_0x01b4
            goto L_0x01b6
        L_0x01b4:
            H7.r r1 = H7.r.f2055a
        L_0x01b6:
            return r1
        L_0x01b7:
            boolean r0 = r15 instanceof i8.C1143n
            if (r0 == 0) goto L_0x01ca
            r0 = r15
            i8.n r0 = (i8.C1143n) r0
            int r1 = r0.f17517e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x01ca
            int r1 = r1 - r2
            r0.f17517e = r1
            goto L_0x01cf
        L_0x01ca:
            i8.n r0 = new i8.n
            r0.<init>(r13, r15)
        L_0x01cf:
            java.lang.Object r15 = r0.f17516d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17517e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x01f7
            if (r2 == r4) goto L_0x01eb
            if (r2 != r3) goto L_0x01e3
            com.bumptech.glide.c.p(r15)
            H7.r r1 = H7.r.f2055a
            goto L_0x022d
        L_0x01e3:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x01eb:
            j8.t r14 = r0.f17521i
            i8.h r2 = r0.f17520h
            I0.q r4 = r0.f17519g
            com.bumptech.glide.c.p(r15)     // Catch:{ all -> 0x01f5 }
            goto L_0x021a
        L_0x01f5:
            r15 = move-exception
            goto L_0x0232
        L_0x01f7:
            com.bumptech.glide.c.p(r15)
            j8.t r15 = new j8.t
            L7.i r2 = r0.f4370b
            kotlin.jvm.internal.k.c(r2)
            r15.<init>(r14, r2)
            java.lang.Object r2 = r13.f2380b     // Catch:{ all -> 0x022e }
            f0.n r2 = (f0.C0907n) r2     // Catch:{ all -> 0x022e }
            r0.f17519g = r13     // Catch:{ all -> 0x022e }
            r0.f17520h = r14     // Catch:{ all -> 0x022e }
            r0.f17521i = r15     // Catch:{ all -> 0x022e }
            r0.f17517e = r4     // Catch:{ all -> 0x022e }
            java.lang.Object r2 = r2.invoke(r15, r0)     // Catch:{ all -> 0x022e }
            if (r2 != r1) goto L_0x0217
            goto L_0x022d
        L_0x0217:
            r4 = r13
            r2 = r14
            r14 = r15
        L_0x021a:
            r14.i()
            java.lang.Object r14 = r4.f2381c
            i8.F r14 = (i8.C1127F) r14
            r15 = 0
            r0.f17519g = r15
            r0.f17520h = r15
            r0.f17521i = r15
            r0.f17517e = r3
            r14.b(r2, r0)
        L_0x022d:
            return r1
        L_0x022e:
            r14 = move-exception
            r12 = r15
            r15 = r14
            r14 = r12
        L_0x0232:
            r14.i()
            throw r15
        L_0x0236:
            I0.p r0 = new I0.p
            java.lang.Object r1 = r13.f2381c
            M4.L r1 = (M4.L) r1
            r2 = 1
            r0.<init>(r14, r1, r2)
            java.lang.Object r14 = r13.f2380b
            I0.q r14 = (I0.C0060q) r14
            java.lang.Object r14 = r14.b(r0, r15)
            M7.a r15 = M7.a.f4149a
            if (r14 != r15) goto L_0x024d
            goto L_0x024f
        L_0x024d:
            H7.r r14 = H7.r.f2055a
        L_0x024f:
            return r14
        L_0x0250:
            I0.p r0 = new I0.p
            java.lang.Object r1 = r13.f2381c
            java.lang.String[] r1 = (java.lang.String[]) r1
            r2 = 0
            r0.<init>(r14, r1, r2)
            java.lang.Object r14 = r13.f2380b
            i8.B r14 = (i8.C1123B) r14
            r14.b(r0, r15)
            M7.a r14 = M7.a.f4149a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.C0060q.b(i8.h, L7.d):java.lang.Object");
    }

    public C0060q(C1136g gVar, p pVar) {
        this.f2379a = 7;
        this.f2380b = gVar;
        this.f2381c = (j) pVar;
    }
}
