package f0;

import N7.j;
import V7.p;
import i8.C1136g;

/* renamed from: f0.s  reason: case insensitive filesystem */
public final class C0911s implements C1136g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16078a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16079b;

    public /* synthetic */ C0911s(Object obj, int i6) {
        this.f16078a = i6;
        this.f16079b = obj;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [N7.j, h1.m] */
    /* JADX WARNING: type inference failed for: r9v14, types: [N7.j, V7.p] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(i8.C1137h r9, L7.d r10) {
        /*
            r8 = this;
            int r0 = r8.f16078a
            switch(r0) {
                case 0: goto L_0x00b4;
                case 1: goto L_0x0080;
                case 2: goto L_0x001b;
                default: goto L_0x0005;
            }
        L_0x0005:
            f0.r r0 = new f0.r
            r1 = 1
            r0.<init>(r9, r1)
            java.lang.Object r9 = r8.f16079b
            I0.q r9 = (I0.C0060q) r9
            java.lang.Object r9 = r9.b(r0, r10)
            M7.a r10 = M7.a.f4149a
            if (r9 != r10) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            H7.r r9 = H7.r.f2055a
        L_0x001a:
            return r9
        L_0x001b:
            boolean r0 = r10 instanceof i8.C1130a
            if (r0 == 0) goto L_0x002e
            r0 = r10
            i8.a r0 = (i8.C1130a) r0
            int r1 = r0.f17483g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x002e
            int r1 = r1 - r2
            r0.f17483g = r1
            goto L_0x0033
        L_0x002e:
            i8.a r0 = new i8.a
            r0.<init>(r8, r10)
        L_0x0033:
            java.lang.Object r10 = r0.f17481e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17483g
            H7.r r3 = H7.r.f2055a
            r4 = 1
            if (r2 == 0) goto L_0x0050
            if (r2 != r4) goto L_0x0048
            j8.t r9 = r0.f17480d
            com.bumptech.glide.c.p(r10)     // Catch:{ all -> 0x0046 }
            goto L_0x0071
        L_0x0046:
            r10 = move-exception
            goto L_0x007c
        L_0x0048:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0050:
            com.bumptech.glide.c.p(r10)
            j8.t r10 = new j8.t
            L7.i r2 = r0.f4370b
            kotlin.jvm.internal.k.c(r2)
            r10.<init>(r9, r2)
            r0.f17480d = r10     // Catch:{ all -> 0x007a }
            r0.f17483g = r4     // Catch:{ all -> 0x007a }
            java.lang.Object r9 = r8.f16079b     // Catch:{ all -> 0x007a }
            N7.j r9 = (N7.j) r9     // Catch:{ all -> 0x007a }
            java.lang.Object r9 = r9.invoke(r10, r0)     // Catch:{ all -> 0x007a }
            if (r9 != r1) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r9 = r3
        L_0x006d:
            if (r9 != r1) goto L_0x0070
            goto L_0x0075
        L_0x0070:
            r9 = r10
        L_0x0071:
            r9.i()
            r1 = r3
        L_0x0075:
            return r1
        L_0x0076:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L_0x007c
        L_0x007a:
            r9 = move-exception
            goto L_0x0076
        L_0x007c:
            r9.i()
            throw r10
        L_0x0080:
            h1.l r2 = new h1.l
            java.lang.Object r0 = r8.f16079b
            r1 = r0
            i8.g[] r1 = (i8.C1136g[]) r1
            r0 = 0
            r2.<init>(r1, r0)
            h1.m r3 = new h1.m
            r0 = 3
            r4 = 0
            r3.<init>(r0, r4)
            j8.n r6 = new j8.n
            r5 = 0
            r0 = r6
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            j8.p r9 = new j8.p
            L7.i r0 = r10.getContext()
            r9.<init>(r10, r0)
            r10 = 1
            java.lang.Object r9 = Q2.e.A(r9, r10, r9, r6)
            M7.a r10 = M7.a.f4149a
            H7.r r0 = H7.r.f2055a
            if (r9 != r10) goto L_0x00af
            goto L_0x00b0
        L_0x00af:
            r9 = r0
        L_0x00b0:
            if (r9 != r10) goto L_0x00b3
            r0 = r9
        L_0x00b3:
            return r0
        L_0x00b4:
            f0.r r0 = new f0.r
            r1 = 0
            r0.<init>(r9, r1)
            java.lang.Object r9 = r8.f16079b
            I0.q r9 = (I0.C0060q) r9
            java.lang.Object r9 = r9.b(r0, r10)
            M7.a r10 = M7.a.f4149a
            if (r9 != r10) goto L_0x00c7
            goto L_0x00c9
        L_0x00c7:
            H7.r r9 = H7.r.f2055a
        L_0x00c9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0911s.b(i8.h, L7.d):java.lang.Object");
    }

    public C0911s(p pVar) {
        this.f16078a = 2;
        this.f16079b = (j) pVar;
    }
}
