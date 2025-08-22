package I0;

import N7.j;
import V7.p;
import f0.C0908o;
import i8.C1137h;

/* renamed from: I0.p  reason: case insensitive filesystem */
public final class C0059p implements C1137h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2373a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2374b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2375c;

    public C0059p(C1137h hVar, p pVar) {
        this.f2373a = 5;
        this.f2374b = hVar;
        this.f2375c = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r2v22, types: [N7.j, V7.p] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x017b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(java.lang.Object r11, L7.d r12) {
        /*
            r10 = this;
            int r0 = r10.f2373a
            switch(r0) {
                case 0: goto L_0x01a4;
                case 1: goto L_0x014c;
                case 2: goto L_0x013c;
                case 3: goto L_0x00e7;
                case 4: goto L_0x006a;
                default: goto L_0x0005;
            }
        L_0x0005:
            boolean r0 = r12 instanceof i8.C1153x
            if (r0 == 0) goto L_0x0018
            r0 = r12
            i8.x r0 = (i8.C1153x) r0
            int r1 = r0.f17560e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0018
            int r1 = r1 - r2
            r0.f17560e = r1
            goto L_0x001d
        L_0x0018:
            i8.x r0 = new i8.x
            r0.<init>(r10, r12)
        L_0x001d:
            java.lang.Object r12 = r0.f17559d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17560e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            com.bumptech.glide.c.p(r12)
            goto L_0x0067
        L_0x002f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0037:
            i8.h r11 = r0.f17563h
            java.lang.Object r2 = r0.f17562g
            com.bumptech.glide.c.p(r12)
            goto L_0x0059
        L_0x003f:
            com.bumptech.glide.c.p(r12)
            r0.f17562g = r11
            java.lang.Object r12 = r10.f2374b
            i8.h r12 = (i8.C1137h) r12
            r0.f17563h = r12
            r0.f17560e = r4
            java.lang.Object r2 = r10.f2375c
            N7.j r2 = (N7.j) r2
            java.lang.Object r2 = r2.invoke(r11, r0)
            if (r2 != r1) goto L_0x0057
            goto L_0x0069
        L_0x0057:
            r2 = r11
            r11 = r12
        L_0x0059:
            r12 = 0
            r0.f17562g = r12
            r0.f17563h = r12
            r0.f17560e = r3
            java.lang.Object r11 = r11.c(r2, r0)
            if (r11 != r1) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            H7.r r1 = H7.r.f2055a
        L_0x0069:
            return r1
        L_0x006a:
            boolean r0 = r12 instanceof i8.C1150u
            if (r0 == 0) goto L_0x007d
            r0 = r12
            i8.u r0 = (i8.C1150u) r0
            int r1 = r0.f17551f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x007d
            int r1 = r1 - r2
            r0.f17551f = r1
            goto L_0x0082
        L_0x007d:
            i8.u r0 = new i8.u
            r0.<init>(r10, r12)
        L_0x0082:
            java.lang.Object r12 = r0.f17550e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17551f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x00aa
            if (r2 == r4) goto L_0x009e
            if (r2 != r3) goto L_0x0096
            I0.p r11 = r0.f17549d
            com.bumptech.glide.c.p(r12)
            goto L_0x00dc
        L_0x0096:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x009e:
            java.lang.Object r11 = r0.f17553h
            I0.p r2 = r0.f17549d
            com.bumptech.glide.c.p(r12)
            r9 = r12
            r12 = r11
            r11 = r2
            r2 = r9
            goto L_0x00c1
        L_0x00aa:
            com.bumptech.glide.c.p(r12)
            r0.f17549d = r10
            r0.f17553h = r11
            r0.f17551f = r4
            java.lang.Object r12 = r10.f2375c
            f0.o r12 = (f0.C0908o) r12
            java.lang.Object r12 = r12.invoke(r11, r0)
            if (r12 != r1) goto L_0x00be
            goto L_0x00e0
        L_0x00be:
            r2 = r12
            r12 = r11
            r11 = r10
        L_0x00c1:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x00db
            java.lang.Object r2 = r11.f2374b
            i8.h r2 = (i8.C1137h) r2
            r0.f17549d = r11
            r5 = 0
            r0.f17553h = r5
            r0.f17551f = r3
            java.lang.Object r12 = r2.c(r12, r0)
            if (r12 != r1) goto L_0x00dc
            goto L_0x00e0
        L_0x00db:
            r4 = 0
        L_0x00dc:
            if (r4 == 0) goto L_0x00e1
            H7.r r1 = H7.r.f2055a
        L_0x00e0:
            return r1
        L_0x00e1:
            j8.a r12 = new j8.a
            r12.<init>(r11)
            throw r12
        L_0x00e7:
            boolean r0 = r12 instanceof i8.C1146q
            if (r0 == 0) goto L_0x00fa
            r0 = r12
            i8.q r0 = (i8.C1146q) r0
            int r1 = r0.f17533g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x00fa
            int r1 = r1 - r2
            r0.f17533g = r1
            goto L_0x00ff
        L_0x00fa:
            i8.q r0 = new i8.q
            r0.<init>(r10, r12)
        L_0x00ff:
            java.lang.Object r12 = r0.f17531e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17533g
            r3 = 1
            if (r2 == 0) goto L_0x011a
            if (r2 != r3) goto L_0x0112
            I0.p r11 = r0.f17530d
            com.bumptech.glide.c.p(r12)     // Catch:{ all -> 0x0110 }
            goto L_0x012c
        L_0x0110:
            r12 = move-exception
            goto L_0x0135
        L_0x0112:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x011a:
            com.bumptech.glide.c.p(r12)
            java.lang.Object r12 = r10.f2374b     // Catch:{ all -> 0x0132 }
            i8.h r12 = (i8.C1137h) r12     // Catch:{ all -> 0x0132 }
            r0.f17530d = r10     // Catch:{ all -> 0x012f }
            r0.f17533g = r3     // Catch:{ all -> 0x012f }
            java.lang.Object r11 = r12.c(r11, r0)     // Catch:{ all -> 0x012f }
            if (r11 != r1) goto L_0x012c
            goto L_0x012e
        L_0x012c:
            H7.r r1 = H7.r.f2055a
        L_0x012e:
            return r1
        L_0x012f:
            r12 = move-exception
        L_0x0130:
            r11 = r10
            goto L_0x0135
        L_0x0132:
            r11 = move-exception
            r12 = r11
            goto L_0x0130
        L_0x0135:
            java.lang.Object r11 = r11.f2375c
            kotlin.jvm.internal.t r11 = (kotlin.jvm.internal.t) r11
            r11.f20330a = r12
            throw r12
        L_0x013c:
            h1.c r11 = (h1.C1028c) r11
            java.lang.Object r12 = r10.f2375c
            l1.q r12 = (l1.q) r12
            java.lang.Object r0 = r10.f2374b
            h1.i r0 = (h1.C1034i) r0
            r0.d(r12, r11)
            H7.r r11 = H7.r.f2055a
            return r11
        L_0x014c:
            boolean r0 = r12 instanceof M4.I
            if (r0 == 0) goto L_0x015f
            r0 = r12
            M4.I r0 = (M4.I) r0
            int r1 = r0.f3950e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x015f
            int r1 = r1 - r2
            r0.f3950e = r1
            goto L_0x0164
        L_0x015f:
            M4.I r0 = new M4.I
            r0.<init>(r10, r12)
        L_0x0164:
            java.lang.Object r12 = r0.f3949d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3950e
            r3 = 1
            if (r2 == 0) goto L_0x017b
            if (r2 != r3) goto L_0x0173
            com.bumptech.glide.c.p(r12)
            goto L_0x01a1
        L_0x0173:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x017b:
            com.bumptech.glide.c.p(r12)
            j0.b r11 = (j0.b) r11
            java.lang.Object r12 = r10.f2375c
            M4.L r12 = (M4.L) r12
            r12.getClass()
            M4.v r12 = new M4.v
            j0.f r2 = M4.C0137t.f4111c
            java.lang.Object r11 = r11.c(r2)
            java.lang.String r11 = (java.lang.String) r11
            r12.<init>(r11)
            r0.f3950e = r3
            java.lang.Object r11 = r10.f2374b
            i8.h r11 = (i8.C1137h) r11
            java.lang.Object r11 = r11.c(r12, r0)
            if (r11 != r1) goto L_0x01a1
            goto L_0x01a3
        L_0x01a1:
            H7.r r1 = H7.r.f2055a
        L_0x01a3:
            return r1
        L_0x01a4:
            boolean r0 = r12 instanceof I0.C0058o
            if (r0 == 0) goto L_0x01b7
            r0 = r12
            I0.o r0 = (I0.C0058o) r0
            int r1 = r0.f2362e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x01b7
            int r1 = r1 - r2
            r0.f2362e = r1
            goto L_0x01bc
        L_0x01b7:
            I0.o r0 = new I0.o
            r0.<init>(r10, r12)
        L_0x01bc:
            java.lang.Object r12 = r0.f2361d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2362e
            r3 = 1
            if (r2 == 0) goto L_0x01d3
            if (r2 != r3) goto L_0x01cb
            com.bumptech.glide.c.p(r12)
            goto L_0x0220
        L_0x01cb:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x01d3:
            com.bumptech.glide.c.p(r12)
            java.util.Set r11 = (java.util.Set) r11
            J7.j r12 = new J7.j
            r12.<init>()
            java.lang.Object r2 = r10.f2375c
            java.lang.String[] r2 = (java.lang.String[]) r2
            int r4 = r2.length
            r5 = 0
        L_0x01e3:
            if (r5 >= r4) goto L_0x0204
            r6 = r2[r5]
            java.util.Iterator r7 = r11.iterator()
        L_0x01eb:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0201
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = d8.s.w(r6, r8, r3)
            if (r8 == 0) goto L_0x01eb
            r12.add(r6)
            goto L_0x01eb
        L_0x0201:
            int r5 = r5 + 1
            goto L_0x01e3
        L_0x0204:
            J7.j r11 = android.support.v4.media.session.i.f(r12)
            J7.g r12 = r11.f3221a
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x0211
            r11 = 0
        L_0x0211:
            if (r11 == 0) goto L_0x0220
            r0.f2362e = r3
            java.lang.Object r12 = r10.f2374b
            i8.h r12 = (i8.C1137h) r12
            java.lang.Object r11 = r12.c(r11, r0)
            if (r11 != r1) goto L_0x0220
            goto L_0x0222
        L_0x0220:
            H7.r r1 = H7.r.f2055a
        L_0x0222:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.C0059p.c(java.lang.Object, L7.d):java.lang.Object");
    }

    public /* synthetic */ C0059p(Object obj, Object obj2, int i6) {
        this.f2373a = i6;
        this.f2374b = obj;
        this.f2375c = obj2;
    }

    public C0059p(C0908o oVar, C1137h hVar) {
        this.f2373a = 4;
        this.f2375c = oVar;
        this.f2374b = hVar;
    }
}
